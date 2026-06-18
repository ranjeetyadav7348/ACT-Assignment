# Problem Solutions

---

## Problem 1 — Parking Dilemma

### Problem Statement

A parking lot is a straight line with spots at every integer position. Given `n` cars parked at distinct positions and an integer `k`, find the minimum length of a contiguous roof that covers at least `k` cars.

### Intuition

If the roof must cover at least `k` cars, the cheapest way is to cover `k` cars that are **as close together as possible**. Cars that are far apart waste roof length on empty spots between them.

Once the cars are **sorted**, the `k` closest cars will always be some contiguous group in that sorted order — say positions `cars[i]` through `cars[i+k-1]`. The roof length for that group is simply `cars[i+k-1] - cars[i] + 1` (the `+1` is because the roof must span from the start of the first spot to the end of the last spot).

So the problem reduces to: **slide a window of size `k` across the sorted array and find the window with the smallest span.**

### Algorithm

1. **Sort** the car positions.
2. **Slide** a window of size `k` from left to right.
3. For each window `[i, i+k-1]`, compute `cars[i+k-1] - cars[i] + 1`.
4. **Return** the minimum value seen.

### Complexity

| | |
|---|---|
| **Time** | $O(n \log n)$ — dominated by the sort; the sliding window is $O(n)$ |
| **Space** | $O(1)$ extra (sort is in-place) |

### Walkthrough (Example)

```
cars = [6, 2, 12, 7], k = 3

Sorted: [2, 6, 7, 12]

Window [2, 6, 7]  → roof = 7 - 2 + 1 = 6
Window [6, 7, 12] → roof = 12 - 6 + 1 = 7

Minimum = 6 ✓
```

### Key Details

- Car positions can be up to $10^{14}$, so `long` is used instead of `int` to avoid overflow.
- `Arrays.sort()` modifies the input array in place. If the original order matters to the caller, sort a `.clone()` instead.

---

## Problem 2 — Counting Connected Regions ("Countries")

### Problem Statement

Given an $N \times M$ grid of integers (colors), count the number of distinct **countries**. A country is a maximal connected region of cells sharing the same color, where connectivity is 4-directional (up, down, left, right — no diagonals).

### Intuition

This is the classic **connected components on a grid** problem. Think of the grid as a graph:

- Each cell is a node.
- An edge exists between two adjacent cells **only if they have the same color**.

The number of countries is simply the **number of connected components** in this graph. The standard way to count them is a **flood fill**: iterate through every cell; when you find one that hasn't been visited yet, that's a new country — flood outward from it (BFS or DFS) to mark all cells in that country as visited.

### Algorithm

1. Create a `visited[][]` grid, initially all `false`.
2. For each cell `(r, c)`:
   - If already visited, skip.
   - Otherwise, increment `countries` and start a **BFS** from `(r, c)`.
   - The BFS enqueues only neighbors that are in-bounds, unvisited, and share the same color.
   - Every cell dequeued is marked visited.
3. Return `countries`.

### Why BFS over recursive DFS?

The grid can have up to 300,000 cells. In the worst case (e.g., a single-row grid of the same color), a recursive DFS would create a call stack 300,000 frames deep — causing a **stack overflow**. Iterative BFS with an `ArrayDeque` keeps everything on the heap and avoids this.

### Complexity

| | |
|---|---|
| **Time** | $O(N \times M)$ — each cell is visited exactly once |
| **Space** | $O(N \times M)$ — for the `visited` array and the BFS queue |

### Walkthrough (Example)

```
Grid (7×3):
  5  4  4
  4  3  4
  3  2  4
  2  2  2
  3  3  4
  1  4  4
  4  1  1

Countries (labeled A–K):

  A  B  B
  C  D  B
  E  F  B
  G  G  G
  H  H  I
  J  I  I
  K  L  L

Count = 11 ✓
```

Note: the `4`s in column 2 (rows 0–3) form one connected region (B), while the `4`s in rows 4–5 column 1–2 form a separate region (I) because the `2`s in row 3 break the path.

### Key Details

- Cell values range from $-10^9$ to $10^9$ — fits comfortably in Java's `int` (no overflow risk).
- Each queued cell is stored as `new int[]{r, c}`. An alternative is encoding as `r * cols + c` in a primitive `int` array, which avoids small-object allocation overhead — a useful micro-optimization for tighter time limits but unnecessary here.
