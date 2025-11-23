package software.ulpgc.kata3;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public class Histogram implements Iterable<Integer> {
    private final Map<Integer, Integer> map;

    public Histogram() {
        this.map = new HashMap<>();
    }
    
    public void addTo(int bin) {
        map.put(bin, count(bin) + 1);
    }

    public int count(int bin) {
        return map.getOrDefault(bin, 0);
    }


    @Override
    public Iterator<Integer> iterator() {
        return map.keySet().iterator();
    }

    public Set<Integer> keySet() { return map.keySet(); }

    public int size() { return map.size(); }
}
