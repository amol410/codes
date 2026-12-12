#include <iostream>
#include <stack>
#include <string>
#include <utility>
#include <climits>
#include <algorithm>
using namespace std;

struct TreeNode {
    int val;
    TreeNode *left, *right;
    TreeNode(int v, TreeNode* l = nullptr, TreeNode* r = nullptr)
        : val(v), left(l), right(r) {}
    ~TreeNode() { delete left; delete right; }
};

long long maxPathSum(TreeNode* root) {
    if (!root) return 0;
    long long best = LLONG_MIN;
    stack<pair<TreeNode*, long long>> st;
    st.push({root, root->val});
    while (!st.empty()) {
        TreeNode* node = st.top().first;
        long long curr = st.top().second;
        st.pop();
        if (!node->left && !node->right) best = max(best, curr);
        if (node->left)  st.push({node->left,  curr + node->left->val});
        if (node->right) st.push({node->right, curr + node->right->val});
    }
    return best;
}

// test cases
int passed = 0, failed = 0;

void check(const string& name, TreeNode* root, long long expected) {
    long long actual = maxPathSum(root);
    if (actual == expected) {
        passed++;
        cout << "PASS " << name << ": " << actual << "\n";
    } else {
        failed++;
        cout << "FAIL " << name << ": got " << actual << ", expected " << expected << "\n";
    }
    delete root;
}

int main() {
    check("sample tree", new TreeNode(10,
        new TreeNode(20, new TreeNode(15), new TreeNode(25)),
        new TreeNode(5, nullptr, new TreeNode(30))), 55);

    check("empty tree", nullptr, 0);

    check("single node", new TreeNode(7), 7);

    check("single negative node", new TreeNode(-3), -3);

    check("all negative values", new TreeNode(-10,
        new TreeNode(-2), new TreeNode(-5, new TreeNode(-1))), -12);

    check("left skewed", new TreeNode(1,
        new TreeNode(2, new TreeNode(3, new TreeNode(4)))), 10);

    check("internal node is not a leaf", new TreeNode(5,
        new TreeNode(100, nullptr, new TreeNode(-200)), new TreeNode(1)), 6);

    check("no int overflow", new TreeNode(INT_MAX, new TreeNode(INT_MAX)),
        2LL * INT_MAX);

    cout << passed << " passed, " << failed << " failed\n";
    return failed > 0 ? 1 : 0;
}
