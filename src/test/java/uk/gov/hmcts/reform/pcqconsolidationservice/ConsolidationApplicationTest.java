package uk.gov.hmcts.reform.pcqconsolidationservice;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import uk.gov.hmcts.reform.pcq.commons.exception.ExternalApiException;

import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class ConsolidationApplicationTest {

    @InjectMocks
    private ConsolidationApplication testConsolidationApplication;

    @Mock
    private ConsolidationComponent testConsolidationComponent;

    @Test
    void testApplicationExecuted() throws Exception {
        testConsolidationApplication.run(null);
        verify(testConsolidationComponent, times(1)).execute();
    }

    @Test
    void testExceptionPropagated() throws Exception {
        doThrow(new ExternalApiException(HttpStatus.BAD_REQUEST, "Not available")).when(testConsolidationComponent)
                .execute();
        testConsolidationApplication.run(null);
        verify(testConsolidationComponent, times(1)).execute();
    }
}
