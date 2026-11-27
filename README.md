# MT940 XML Digital Signing Application

This Spring Integration application watches a configured directory for XML files, computes a SHA-256 digest, signs it with an RSA private key, and writes the signed XML plus the Base64-encoded source XML to an output directory.

## Requirements

- JDK 17 or newer
- Maven 3.9 or newer
- An RSA private/public key pair in DER or PEM format

## Configuration

The defaults are in `src/main/resources/application.properties`:

```properties
spring.main.banner-mode=off
spring.icscards.origin.directory=///D://Executions//input
spring.icscards.destination.directory=///D://Executions//output
spring.icscards.pvtkey.directory=///D://Executions//keys//PRIVATEKEY.unprotected.der
spring.icscards.pubkey.directory=///D://Executions//keys//PUBLICKEY.der
```

Override these values with environment variables or JVM properties. For example:

```powershell
java -jar target/mt940-xmldigitalsigning-application-1.0.0-SNAPSHOT.jar `
  --spring.icscards.origin.directory=C:/Executions/input `
  --spring.icscards.destination.directory=C:/Executions/output `
  --spring.icscards.pvtkey.directory=C:/Executions/keys/private.der `
  --spring.icscards.pubkey.directory=C:/Executions/keys/public.der
```

The key format is selected from the private-key file extension. Use `.pem` for PEM keys and `.der` for DER keys. Private PEM files must contain PKCS#8 `PRIVATE KEY` data; public PEM files must contain X.509 `PUBLIC KEY` data.

Keep private-key files outside application directories and restrict them to the service account. Never store private keys in source control.

## Build and run

```powershell
mvn clean package
java -jar target/mt940-xmldigitalsigning-application-1.0.0-SNAPSHOT.jar
```

Run tests with:

```powershell
mvn test
```

## Processing behavior

- Polling interval: 5 seconds.
- Input pattern: `*.xml`.
- Successfully processed files are copied to a `success` subdirectory and removed from the source directory.
- Failed files are copied to a `failed` subdirectory and removed from the source directory.
- XML document parsing and transformation reject external DTDs, external entities, XInclude, and external stylesheet access.
- RSA/SHA-256 XML signatures are used rather than the deprecated RSA/SHA-1 algorithm.
