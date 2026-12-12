#include <iostream>
#include <vector>
#include <queue>
#include <string>
#include <functional>
#include <algorithm>
using namespace std;

vector<int> topKPotions(const vector<int>& potencies, int k) {
    vector<int> result;
    if (k <= 0) return result;
    priority_queue<int, vector<int>, greater<int>> minHeap;
    for (int p : potencies) {
        minHeap.push(p);
        if ((int)minHeap.size() > k) minHeap.pop();
    }
    while (!minHeap.empty()) {
        result.push_back(minHeap.top());
        minHeap.pop();
    }
    reverse(result.begin(), result.end());
    return result;
}

string toString(const vector<int>& v) {
    string s = "[";
    for (size_t i = 0; i < v.size(); i++) {
        s += to_string(v[i]);
        if (i + 1 < v.size()) s += ", ";
    }
    return s + "]";
}

// test cases
int passed = 0, failed = 0;

void check(const string& name, const vector<int>& input, int k, const vector<int>& expected) {
    vector<int> actual = topKPotions(input, k);
    if (actual == expected) {
        passed++;
        cout << "PASS " << name << ": " << toString(actual) << "\n";
    } else {
        failed++;
        cout << "FAIL " << name << ": got " << toString(actual)
             << ", expected " << toString(expected) << "\n";
    }
}

int main() {
    check("sample 1", {20, 10, 30, 50, 40}, 3, {50, 40, 30});
    check("sample 2", {5, 8, 12, 3}, 2, {12, 8});
    check("k equals length", {3, 1, 2}, 3, {3, 2, 1});
    check("k larger than length", {4, 9}, 5, {9, 4});
    check("k is zero", {1, 2, 3}, 0, {});
    check("empty array", {}, 2, {});
    check("duplicates", {7, 7, 3, 7, 1}, 2, {7, 7});
    check("negative numbers", {-5, -1, -9, -3}, 2, {-1, -3});
    check("k is one", {6, 2, 11, 4}, 1, {11});

    cout << passed << " passed, " << failed << " failed\n";
    return failed > 0 ? 1 : 0;
}
