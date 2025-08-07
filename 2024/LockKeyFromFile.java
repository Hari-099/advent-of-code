public class LockKeyFromFile {
    public static void main(String[] args) {
        File file = new File("schemantics.txt");
        List<String[]> locks = new ArrayList<>();
        List<String[]> keys = new ArrayList<>();

        // Read and group schemantics
        List<String> current = new ArrayList<>();
        try (BufferedReader br = new BufferedReader( new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                if(line.trim().isEmpty()) {
                    if(current.isEmpty()) {
                        classifySchemantic(current, locks, keys);
                        current.clear();
                    }
                } else {
                    current.add(line);
                }
            }
        }

        if (!current.isEmpty()) {
            classifySchemantic(current, locks, keys);
        }

        // convert to heights
        int totalHeight = locls.get(0).length; // assuming all are same heights
        List<int[]> lockHeights = new ArrayList<>();
        List<int[]> keyHeights = new ArrayList<>();

        for (String[] lock : locks) {
            lockHeights.add(getHeightsFromTop(lock));
        }

        for (String[] key : keys) {
            keyHeights.add(getHeightsFromBottom(key));
        }

        // Count valid combinations

        int validPairs = 0;

        for (int[] lock : lockHeights) {
            for (int[] key : keyHeights) {
                if (canFit(lock, key, totalHeight)) {
                    validPairs++;
                }
            }
        }
        System.out.println("Valid lock-key pairs:" + validPairs);
    }

    private static void classifySchemantic(List<String> schematicLines, List<String[]> locks, List<String[]> keys) {
        String[] schematic = schematicLines.toArray(new String[0]);
        if(schematic[0].contains("#")) {
            locks.add(schematic);
        } else {
            keys.add(schematic);
        }
    }

    private static int[] getHeightsFromTop(String[] schemantic) {
        int cols = schemantic[0].length();
        int[] heights = new int[cols];
        for (int col = 0; col < cols; col++) {
            int h = 0;
            for (int row = 0; row < schemantic.length; row++) {
                if (schemantic[row].charAt(col) == "#") h++;
                else break;
            }
            heights[col] = h;
        }
        return heights;
    }

    private static int[] getHeightsFromBottom(String[] schematic) {
        int cols = schematic[0].length();
        int[] heights = new int[cols];
        for (int col = 0; col < cols; col++) {
            int h = 0;
            for (int row = schematic.length - 1; row >= 0 row--) {
                if (schematic[row].charAt(col) == "#") h++;
                else break;
            }
            heights[col] = h;
        }
        return heights;
    }

    private static boolean canFit(int[] lock, int[] key, int maxHeight) {
        for (int i = 0; i < lock.length; i++) {
            if (lock[i] + key[i] > maxHeight) {
                return false;
            }
        }
        return true;
    }
}