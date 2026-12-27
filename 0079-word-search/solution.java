class Solution {

    public boolean exist(char[][] board, String word) {
        int m = board.length;
        int n = board[0].length;

        if (word.length() > m * n) {
            return false;
        }

        // Count character frequencies
        int[] count = new int[128];

        for (char[] row : board) {
            for (char c : row) {
                count[c]++;
            }
        }

        for (int i = 0; i < word.length(); i++) {
            if (--count[word.charAt(i)] < 0) {
                return false;
            }
        }

        // Start from the rarer character
        int first = 0, last = 0;

        for (char[] row : board) {
            for (char c : row) {
                if (c == word.charAt(0)) first++;
                if (c == word.charAt(word.length() - 1)) last++;
            }
        }

        if (first > last) {
            word = new StringBuilder(word).reverse().toString();
        }

        char[] target = word.toCharArray();

        // Traverse every cell
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (board[i][j] == target[0]) {
                    if (backtrack(board, target, i, j, 0)) {
                        return true;
                    }
                }
            }
        }

        return false;
    }

    private boolean backtrack(char[][] board, char[] word,
                              int row, int col, int index) {

        if (board[row][col] != word[index]) {
            return false;
        }

        if (index == word.length - 1) {
            return true;
        }

        char temp = board[row][col];

        // Mark visited
        board[row][col] = '#';

        int next = index + 1;
        boolean found = false;

        // Explore four directions
        if (row > 0 &&
            board[row - 1][col] == word[next]) {
            found = backtrack(board, word, row - 1, col, next);
        }

        if (!found && row + 1 < board.length &&
            board[row + 1][col] == word[next]) {
            found = backtrack(board, word, row + 1, col, next);
        }

        if (!found && col > 0 &&
            board[row][col - 1] == word[next]) {
            found = backtrack(board, word, row, col - 1, next);
        }

        if (!found && col + 1 < board[0].length &&
            board[row][col + 1] == word[next]) {
            found = backtrack(board, word, row, col + 1, next);
        }

        // Undo
        board[row][col] = temp;

        return found;
    }
}
