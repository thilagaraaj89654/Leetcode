public class Codec {

    public String serialize(TreeNode root) {
        if (root == null) {
            return "#";
        }
        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);
        StringBuilder sb = new StringBuilder();
        while (!q.isEmpty()) {
            TreeNode temp = q.poll();
            if (temp == null) {
                sb.append("# ");
                continue;
            }
            sb.append(temp.val).append(" ");
            q.add(temp.left);
            q.add(temp.right);
        }
        return sb.toString().trim();
    }

    public TreeNode deserialize(String data) {
        if (data == null || data.isEmpty() || data.equals("#")) {
            return null;
        }
        String[] arr = data.split(" ");
        Queue<TreeNode> q = new LinkedList<>();
        TreeNode root = new TreeNode(Integer.parseInt(arr[0]));
        q.add(root);
        int i = 1;
        while (!q.isEmpty() && i < arr.length) {
            TreeNode temp = q.poll();
            if (arr[i].equals("#")) {
                temp.left = null;
            } else {
                temp.left = new TreeNode(Integer.parseInt(arr[i]));
                q.add(temp.left);
            }
            i++;
            if (i < arr.length) {
                if (arr[i].equals("#")) {
                    temp.right = null;
                } else {
                    temp.right = new TreeNode(Integer.parseInt(arr[i]));
                    q.add(temp.right);
                }
                i++;
            }
        }
        return root;
    }
}