import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Getter
public class Link <T>{
    private final Node<T> source;
    private final Node<T> destination;

}
