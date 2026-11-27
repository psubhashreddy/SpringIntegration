package nl.icscards.xmldsigning.key;

import java.io.File;
import java.io.IOException;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import org.bouncycastle.util.io.pem.PemObject;
import org.bouncycastle.util.io.pem.PemReader;

import nl.icscards.xmldsigning.constants.AppConstants;

public class KeyUtil {
	

	public static PrivateKey readPrivateKeyDER(final File privateKeyDERFile) throws IOException, NoSuchAlgorithmException, InvalidKeySpecException
	{
		byte[] keyBytes = Files.readAllBytes(privateKeyDERFile.toPath());

		PKCS8EncodedKeySpec spec = new PKCS8EncodedKeySpec(keyBytes);
		KeyFactory kf = KeyFactory.getInstance(AppConstants.ALGORITHM);
		return kf.generatePrivate(spec);
	}

	public static PrivateKey readPrivateKeyPEM(final File privateKeyPEMFile) throws IOException, NoSuchAlgorithmException, InvalidKeySpecException
	{
		byte[] content = readPEMKey(privateKeyPEMFile);

		PKCS8EncodedKeySpec spec = new PKCS8EncodedKeySpec(content);
		KeyFactory kf = KeyFactory.getInstance(AppConstants.ALGORITHM);
		return kf.generatePrivate(spec);
	}

	public static PublicKey readPublicKeyDER(final File publicKeyDERFile) throws IOException, NoSuchAlgorithmException, InvalidKeySpecException
	{
		byte[] keyBytes = Files.readAllBytes(publicKeyDERFile.toPath());

		X509EncodedKeySpec spec = new X509EncodedKeySpec(keyBytes);
		KeyFactory kf = KeyFactory.getInstance(AppConstants.ALGORITHM);
		return kf.generatePublic(spec);
	}

	public static PublicKey readPublicKeyPEM(final File publicKeyPEMFile) throws IOException, NoSuchAlgorithmException, InvalidKeySpecException
	{
		byte[] binKey = readPEMKey(publicKeyPEMFile);

		X509EncodedKeySpec spec = new X509EncodedKeySpec(binKey);
		KeyFactory kf = KeyFactory.getInstance(AppConstants.ALGORITHM);
		return kf.generatePublic(spec);
	}

	private static byte[] readPEMKey(final File privateKeyPEMFile) throws IOException
	{
		PemObject readPemObject;
		try (Reader reader = Files.newBufferedReader(privateKeyPEMFile.toPath(), StandardCharsets.UTF_8);
				PemReader pemReader = new PemReader(reader)) {
			readPemObject = pemReader.readPemObject();
		}
		if (readPemObject == null) {
			throw new IOException("Invalid PEM file: " + privateKeyPEMFile);
		}
		byte[] content = readPemObject.getContent();
		return content;
	}

}
