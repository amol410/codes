import heapq


def top_k_potions(potencies, k):
    if k <= 0:
        return []
    min_heap = []
    for p in potencies:
        heapq.heappush(min_heap, p)
        if len(min_heap) > k:
            heapq.heappop(min_heap)
    return sorted(min_heap, reverse=True)


# test cases
def run_tests():
    tests = [
        ("sample 1", [20, 10, 30, 50, 40], 3, [50, 40, 30]),
        ("sample 2", [5, 8, 12, 3], 2, [12, 8]),
        ("k equals length", [3, 1, 2], 3, [3, 2, 1]),
        ("k larger than length", [4, 9], 5, [9, 4]),
        ("k is zero", [1, 2, 3], 0, []),
        ("empty array", [], 2, []),
        ("duplicates", [7, 7, 3, 7, 1], 2, [7, 7]),
        ("negative numbers", [-5, -1, -9, -3], 2, [-1, -3]),
        ("k is one", [6, 2, 11, 4], 1, [11]),
    ]
    passed = failed = 0
    for name, potencies, k, expected in tests:
        actual = top_k_potions(potencies, k)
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
