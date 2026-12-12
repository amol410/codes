def max_path_sum(tree):
    if tree is None:
        return 0
    best = float('-inf')
    stack = [(tree, tree["val"])]
    while stack:
        node, curr = stack.pop()
        left, right = node.get("left"), node.get("right")
        if left is None and right is None:
            best = max(best, curr)
        if left is not None:
            stack.append((left, curr + left["val"]))
        if right is not None:
            stack.append((right, curr + right["val"]))
    return best


# test cases
def node(val, left=None, right=None):
    return {"val": val, "left": left, "right": right}


def run_tests():
    tests = [
        ("sample tree",
         node(10, node(20, node(15), node(25)), node(5, None, node(30))), 55),
        ("empty tree", None, 0),
        ("single node", node(7), 7),
        ("single negative node", node(-3), -3),
        ("all negative values",
         node(-10, node(-2), node(-5, node(-1))), -12),
        ("left skewed", node(1, node(2, node(3, node(4)))), 10),
        ("internal node is not a leaf",
         node(5, node(100, None, node(-200)), node(1)), 6),
        ("missing child keys", {"val": 4, "left": {"val": 6}}, 10),
    ]
    passed = failed = 0
    for name, tree, expected in tests:
        actual = max_path_sum(tree)
        if actual == expected:
            passed += 1
            print(f"PASS {name}: {actual}")
        else:
            failed += 1
            print(f"FAIL {name}: got {actual}, expected {expected}")
    print(f"{passed} passed, {failed} failed")
    return failed == 0


if __name__ == "__main__":
    raise SystemExit(0 if run_tests() else 1)
