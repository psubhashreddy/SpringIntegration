package nl.icscards.xmldsigning.hash;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

import nl.icscards.xmldsigning.constants.AppConstants;

public class HashUtil {

	public static byte[] sha256(final File input) throws IOException, NoSuchAlgorithmException
	{
		byte[] bytes = Files.readAllBytes(input.toPath());
		MessageDigest digest = MessageDigest.getInstance(AppConstants.HASH_ALGORITHM);
		return digest.digest(bytes);
	}

}
