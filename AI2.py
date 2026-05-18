graph = {
    'A': [('B', 1), ('C', 3)],
    'B': [('D', 3), ('E', 1)],
    'C': [('F', 5)],
    'D': [],
    'E': [('F', 1)],
    'F': []
}

h = {
    'A': 6,
    'B': 4,
    'C': 5,
    'D': 3,
    'E': 1,
    'F': 0
}

open = ['A']
cost = {'A': 0}
parent = {'A': 'A'}

while open:
    n = min(open, key=lambda x: cost[x] + h[x])

    if n == 'F':
        break

    open.remove(n)

    for (m, w) in graph[n]:
        if m not in cost or cost[n] + w < cost[m]:
            cost[m] = cost[n] + w
            parent[m] = n
            open.append(m)

path = []
node = 'F'

while parent[node] != node:
    path.append(node)
    node = parent[node]

path.append('A')
path.reverse()

print("Shortest Path:", path)
print("Cost:", cost['F'])