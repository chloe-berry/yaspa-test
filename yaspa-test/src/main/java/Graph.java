import lombok.Getter;

import java.util.*;

public class Graph <T> {

    private final Map<Node<T>, Set<Node<T>>> childrenMap = new HashMap<>();
    private final Map<Node<T>, Set<Node<T>>> parentMap = new HashMap<>();


    private void addNode(Node<T> node) {
        Objects.requireNonNull(node, "Node must not be null");
        childrenMap.putIfAbsent(node, new HashSet<>());
        parentMap.putIfAbsent(node, new HashSet<>());
    }

    public void addLink(Node<T> parent, Node<T> child) {
        addNode(parent);
        addNode(child);
        Link<T> link = new Link<T>(parent, child);
        Objects.requireNonNull(link, "Link must not be null");
        Node<T> source = link.getSource();
        Node<T> destination = link.getDestination();
        if(!childrenMap.containsKey(source) || !childrenMap.containsKey(destination)
        || !parentMap.containsKey(source) || !parentMap.containsKey(destination))
            throw new IllegalArgumentException("Nodes must exist before they are linked");

        if(canReach(destination, source))
            throw new IllegalArgumentException("Creating this link would make a cycle!!");

        childrenMap.get(source).add(destination);
        parentMap.get(destination).add(source);
    }

    public Set<Node<T>> getChildren(Node<T> node) {
        return Collections.unmodifiableSet(childrenMap.getOrDefault(node, new HashSet<>()));
    }

    public Set<Node<T>> getParents(Node<T> node) {
        return Collections.unmodifiableSet(parentMap.getOrDefault(node, new HashSet<>()));
    }

    public Set<Node<T>> getDescendents(Node<T> node) {
        Set<Node<T>> descendents = new HashSet<>();
        collectDescendents(node, descendents);
        return descendents;
    }

    public void collectDescendents(Node<T> node, Set<Node<T>> descendents) {
        Set<Node<T>> children = getChildren(node);
        for(Node<T> child: children) {
            if(descendents.add(child))
                collectDescendents(child, descendents);
        }
    }

    public Set<Node<T>> getAncestors(Node<T> node) {
        Set<Node<T>> ancestors = new HashSet<>();
        collectAncestors(node, ancestors);
        return ancestors;
    }

    public void collectAncestors(Node<T> node, Set<Node<T>> ancestors) {
        Set<Node<T>> parents = getParents(node);
        for(Node<T> parent: parents) {
            if(ancestors.add(parent))
                collectAncestors(parent, ancestors);
        }
    }

    public boolean canReach(Node<T> source, Node<T> destination) {
        Set<Node<T>> visited = new HashSet<>();
        return canReachRecursive(source, destination, visited);
    }

    public boolean canReachRecursive(Node<T> source, Node<T> target, Set<Node<T>> visited) {
        if(!visited.add(source))
            return false;
        Set<Node<T>> children = getChildren(source);
        for(Node<T> child: children) {
            if (child.equals(target) || canReachRecursive(child, target, visited))
                return true;
        }
        return false;
    }
}
