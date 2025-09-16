import java.util.*;

interface QueryEngine {
    List<String> query(String q);
}

interface Indexer {
    List<String> index(String path);
}

interface MaintenanceOps {
    void warmupCache();
    void rebuildAll();
}

class SimpleSearchEngine implements QueryEngine, Indexer, MaintenanceOps {
    private final List<String> data = new ArrayList<>();

    @Override
    public List<String> query(String q) {
        return data.stream()
                .filter(s -> s.startsWith(q.replace("*", "")))
                .toList();
    }

    @Override
    public List<String> index(String path) {
        data.add(path);
        return data;
    }

    @Override
    public void warmupCache() {
        System.out.println("Cache aquecido!");
    }

    @Override
    public void rebuildAll() {
        System.out.println("Rebuild executado!");
    }
}

class AutocompleteService {
    private final QueryEngine engine;

    public AutocompleteService(QueryEngine engine) {
        this.engine = engine;
    }

    List<String> suggest(String prefix) {
        return engine.query(prefix + "*");
    }
}

class Main8 {
    public static void main(String[] args) {
        SimpleSearchEngine engine = new SimpleSearchEngine();
        engine.index("banana");
        engine.index("batata");
        engine.index("bola");

        AutocompleteService autocomplete = new AutocompleteService(engine);

        System.out.println(autocomplete.suggest("ba"));
    }
}