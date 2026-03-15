package service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.skypro.skyshop.model.search.SearchResult;
import org.skypro.skyshop.model.search.Searchable;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.skypro.skyshop.service.SearchService;
import org.skypro.skyshop.service.StorageService;

import java.util.Collection;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class SearchServiceTest {

    @Mock
    private StorageService storageService;

    @InjectMocks
    private SearchService searchService;

    @Test
    void searchReturnsEmptyWhenStorageIsEmpty() {
        when(storageService.getAllSearchables()).thenReturn(List.of());

        Collection<SearchResult> results = searchService.search("anything");

        assertThat(results).isEmpty();
    }

    @Test
    void searchReturnsEmptyWhenNoMatches() {
        Searchable item = new TestSearchable("1", "Milk", "PRODUCT");
        when(storageService.getAllSearchables()).thenReturn(List.of(item));

        Collection<SearchResult> results = searchService.search("Bread");

        assertThat(results).isEmpty();
    }

    @Test
    void searchReturnsOneResultWhenMatchExists() {
        Searchable item = new TestSearchable("1", "TestProduct", "PRODUCT");
        when(storageService.getAllSearchables()).thenReturn(List.of(item));

        Collection<SearchResult> results = searchService.search("Test");

        assertThat(results).hasSize(1);
        SearchResult result = results.iterator().next();
        assertThat(result.getName()).isEqualTo("TestProduct");
    }

    private static class TestSearchable implements Searchable {
        private final String id;
        private final String term;
        private final String type;

        TestSearchable(String id, String term, String type) {
            this.id = id;
            this.term = term;
            this.type = type;
        }

        @Override
        public java.util.UUID getId() {
            return java.util.UUID.fromString("00000000-0000-0000-0000-00000000000" + id);
        }

        @Override
        public String getSearchTerm() {
            return term;
        }

        @Override
        public String getContentType() {
            return type;
        }

        @Override
        public String getName() {
            return term;
        }
    }
}