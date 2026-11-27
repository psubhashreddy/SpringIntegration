package nl.icscards.springintegration;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties = {
		"spring.icscards.origin.directory=${java.io.tmpdir}",
		"spring.icscards.destination.directory=${java.io.tmpdir}",
		"spring.icscards.pvtkey.directory=${java.io.tmpdir}/private.der",
		"spring.icscards.pubkey.directory=${java.io.tmpdir}/public.der"
})
public class XMLDigitalSignerTests {

	@Test
	public void contextLoads() {
	}

}
