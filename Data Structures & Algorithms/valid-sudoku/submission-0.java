class Solution {
    public boolean isValidSudoku(char[][] board) {
        Set<Character> valuesLine = new HashSet<>();
        List<Set<Character>> listValuesCol = new ArrayList<>(board.length);
        List<Set<Character>> listValuesBox = new ArrayList<>(board.length);
        for (int i = 0; i < board.length; i++) {
            listValuesCol.add(new HashSet<>());
            listValuesBox.add(new HashSet<>());
        }
       
        for(int i = 0; i<board.length; i++){
            valuesLine.clear();
            for(int j = 0; j<board.length; j++){
                char current = board[i][j];
                // Ignora células vazias
                if (current == '.') {
                    continue;
                }

                // Calcula qual dos 9 blocos 3x3 estamos (0 a 8)
                int boxIndex = (i / 3) * 3 + (j / 3);

                if (!valuesLine.add(current) || 
                    !listValuesCol.get(j).add(current) || 
                    !listValuesBox.get(boxIndex).add(current)) {
                    return false;
                }
            }
        }
        return true;
    }
}
 