class Solution {

    public List<String> addOperators(String num, int target) {
        List<String> result = new ArrayList<>();

        backtrack(
            result,
            new StringBuilder(),
            num,
            target,
            0,
            0,
            0
        );

        return result;
    }

    private void backtrack(
            List<String> result,
            StringBuilder path,
            String num,
            long target,
            int index,
            long currentValue,
            long lastOperand) {

        if (index == num.length()) {
            if (currentValue == target) {
                result.add(path.toString());
            }
            return;
        }

        for (int i = index; i < num.length(); i++) {

            if (i > index && num.charAt(index) == '0') {
                break;
            }

            String part = num.substring(index, i + 1);
            long value = Long.parseLong(part);

            int length = path.length();

            if (index == 0) {

                path.append(part);

                backtrack(
                    result, path, num, target,
                    i + 1, value, value
                );

                path.setLength(length);

            } else {

                path.append("+").append(part);

                backtrack(
                    result, path, num, target,
                    i + 1,
                    currentValue + value,
                    value
                );

                path.setLength(length);

                path.append("-").append(part);

                backtrack(
                    result, path, num, target,
                    i + 1,
                    currentValue - value,
                    -value
                );

                path.setLength(length);

                path.append("*").append(part);

                backtrack(
                    result, path, num, target,
                    i + 1,
                    currentValue - lastOperand
                        + lastOperand * value,
                    lastOperand * value
                );

                path.setLength(length);
            }
        }
    }
}