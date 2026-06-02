class AVLNode {
    int courseId;
    String courseName;
    int height;
    AVLNode left, right;

    AVLNode(int courseId, String courseName) {
        this.courseId = courseId;
        this.courseName = courseName;
        height = 1;
    }
}

public class EduGraphAVL {

    AVLNode root;

    int height(AVLNode node) {
        return (node == null) ? 0 : node.height;
    }

    int getBalance(AVLNode node) {
        return (node == null) ? 0 : height(node.left) - height(node.right);
    }

    AVLNode rightRotate(AVLNode y) {
        AVLNode x = y.left;
        AVLNode t2 = x.right;

        x.right = y;
        y.left = t2;

        y.height = Math.max(height(y.left), height(y.right)) + 1;
        x.height = Math.max(height(x.left), height(x.right)) + 1;

        return x;
    }

    AVLNode leftRotate(AVLNode x) {
        AVLNode y = x.right;
        AVLNode t2 = y.left;

        y.left = x;
        x.right = t2;

        x.height = Math.max(height(x.left), height(x.right)) + 1;
        y.height = Math.max(height(y.left), height(y.right)) + 1;

        return y;
    }

    AVLNode insert(AVLNode node, int courseId, String courseName) {

        if (node == null)
            return new AVLNode(courseId, courseName);

        if (courseId < node.courseId)
            node.left = insert(node.left, courseId, courseName);
        else if (courseId > node.courseId)
            node.right = insert(node.right, courseId, courseName);
        else
            return node;

        node.height = 1 + Math.max(height(node.left), height(node.right));

        int balance = getBalance(node);

        // LL
        if (balance > 1 && courseId < node.left.courseId)
            return rightRotate(node);

        // RR
        if (balance < -1 && courseId > node.right.courseId)
            return leftRotate(node);

        // LR
        if (balance > 1 && courseId > node.left.courseId) {
            node.left = leftRotate(node.left);
            return rightRotate(node);
        }

        // RL
        if (balance < -1 && courseId < node.right.courseId) {
            node.right = rightRotate(node.right);
            return leftRotate(node);
        }

        return node;
    }

    void inorder(AVLNode node) {
        if (node != null) {
            inorder(node.left);
            System.out.println("Course ID: " + node.courseId +
                    " | Course Name: " + node.courseName);
            inorder(node.right);
        }
    }

    AVLNode search(AVLNode node, int id) {
        if (node == null || node.courseId == id)
            return node;

        if (id < node.courseId)
            return search(node.left, id);

        return search(node.right, id);
    }

    public static void main(String[] args) {

        EduGraphAVL tree = new EduGraphAVL();

        tree.root = tree.insert(tree.root, 105, "DSA");
        tree.root = tree.insert(tree.root, 101, "Python");
        tree.root = tree.insert(tree.root, 110, "AI");
        tree.root = tree.insert(tree.root, 103, "DBMS");
        tree.root = tree.insert(tree.root, 120, "Machine Learning");

        System.out.println("Sorted Course List:");
        tree.inorder(tree.root);

        int searchId = 103;
        AVLNode result = tree.search(tree.root, searchId);

        if (result != null)
            System.out.println("\nCourse Found: " + result.courseName);
        else
            System.out.println("\nCourse Not Found");
    }
}