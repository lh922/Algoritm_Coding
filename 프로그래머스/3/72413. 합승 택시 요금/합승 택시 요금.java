class Solution {
        private static final int INF = 100_000_000;
    
    public int solution(int n, int s, int a, int b, int[][] fares) {
        int answer = INF;
        int[][] dist = new int[n + 1][n + 1];
        
        for(int i = 1; i <= n; i++) {
            for(int j = 1; j <= n; j++) {
                if(i == j) dist[i][j] = 0;
                else dist[i][j] = INF;
            }
        }
        
        for(int i = 0; i < fares.length; i++){
            int n1 = fares[i][0];
            int n2 = fares[i][1];
            int distance = fares[i][2];
            
            dist[n1][n2] = distance;
            dist[n2][n1] = distance;
        }
        
        for(int k = 1; k <= n; k++){
            for(int i = 1; i <= n; i++) {
                for(int j = 1; j <= n; j++) {
                    // dist에 모든 노드의 최단거리 저장
                    dist[i][j] = Math.min(dist[i][j], dist[i][k] + dist[k][j]);
                }
            }
        } 
        
        for(int k = 1; k <= n; k++) {
            answer = Math.min(answer, dist[s][k] + dist[k][a] + dist[k][b]);
        }
        
        return answer;
    }
}