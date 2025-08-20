import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Set;

public class YaspaTest {

    Graph<String> graph;
    Node<String> animal;
    Node<String> rat;
    Node<String> rabbit;
    Node<String> blackRat;

    @BeforeEach
    void setUp() {
        graph = new Graph<>();
        animal = new Node<>("Animal");
        rat = new Node<>("Rat");
        blackRat = new Node<>("Black Rat");
        rabbit = new Node<>("Rabbit");

    }

    @Test
    void testAddLink() {
        graph.addLink(animal, rat);
        graph.addLink(animal, rabbit);
        Assertions.assertTrue(graph.getChildren(animal).containsAll(Set.of(rat, rabbit)));
    }

    @Test
    void testGetChildren() {
        graph.addLink(animal, rat);
        graph.addLink(animal, rabbit);
        Assertions.assertTrue(graph.getChildren(animal).containsAll(Set.of(rat, rabbit)));
    }

    @Test
    void testGetParents() {
        Node<String> fluffy = new Node<>("Fluffy");
        graph.addLink(animal, rabbit);
        graph.addLink(fluffy, rabbit);
        Assertions.assertTrue(graph.getParents(rabbit).containsAll(Set.of(animal, fluffy)));
    }

    @Test
    void testGetChildrenIsUnmodifiable() {
        graph.addLink(animal, rat);
        graph.addLink(animal, rabbit);
        Set<Node<String>> unModifiableChildren = graph.getChildren(animal);
        Assertions.assertThrows(UnsupportedOperationException.class, () -> unModifiableChildren.add(null));
    }

    @Test
    void testGetDescendents() {
        Node<String> greyRat = new Node<>("Grey Rat");
        Node<String> babyGreyRat = new Node<>("Baby Grey Rat");
        graph.addLink(animal, rat);
        graph.addLink(animal, rabbit);
        graph.addLink(rat, blackRat);
        graph.addLink(rat, greyRat);
        graph.addLink(greyRat, babyGreyRat);
        Assertions.assertTrue(graph.getDescendents(animal).containsAll(Set.of(rat, greyRat, blackRat, rabbit, babyGreyRat)));
    }

    @Test
    void testGetAncestors() {
        Node<String> greyRat = new Node<>("Grey Rat");
        Node<String> babyGreyRat = new Node<>("Baby Grey Rat");
        graph.addLink(animal, rat);
        graph.addLink(animal, rabbit);
        graph.addLink(rat, blackRat);
        graph.addLink(rat, greyRat);
        graph.addLink(greyRat, babyGreyRat);
        Assertions.assertTrue(graph.getAncestors(babyGreyRat).containsAll(Set.of(rat, greyRat, animal)));
    }

    @Test
    void testCanNotAddLinkIfMakeCycle() {
        graph.addLink(animal, rat);
        graph.addLink(animal, rabbit);
        graph.addLink(rat, blackRat);
        Assertions.assertThrows(IllegalArgumentException.class, () -> graph.addLink(blackRat, animal));
    }


}
