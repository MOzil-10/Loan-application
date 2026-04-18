package com.loan.app;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties = {
		"camunda.bpm.generic-properties.history-time-to-live=P180D"
})
class AppApplicationTests {

	@Test
	void contextLoads() {
	}

}
