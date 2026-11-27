/**
 * 
 */
package nl.icscards.springintegration.filter;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import nl.icscards.xmldsigning.constants.AppConstants;

/**
 * @author speddyre
 *
 */
@Component
public class TransactionFilter {
	public static final Logger LOG = LoggerFactory.getLogger(TransactionFilter.class);

	/**
	 * This method is invoked when the transaction is successful and committed the process. 
	 * @param file
	 */
	public void transactionAfterCommit(File file){
		LOG.info("In TransactionFilter executing afterCommit method");
		//LOG.info("Source file="+file.getPath());
		try{
			String fileName = file.getName();
			String filePath = file.getParent();
			
			File successDir = new File(filePath+AppConstants.PATH_DELIMITER+AppConstants.SUCCESS+AppConstants.PATH_DELIMITER+fileName);
			Files.createDirectories(successDir.getParentFile().toPath());
			Files.copy(file.toPath(), successDir.toPath(), StandardCopyOption.REPLACE_EXISTING);
			LOG.info("Processing is done and copied "+fileName+" to the path "+successDir);

			Files.deleteIfExists(file.toPath());
		}catch(Exception e){
			LOG.error("Unable to move successfully processed file {}", file, e);
		}
	}
	
	/**
	 * This method is invoked when the transaction is failed and rollback is triggered.
	 * @param file
	 */
	public void transactionRollback(File file){
		LOG.info("In TransactionFilter executing afterCommit method");
		try{
			String fileName = file.getName();
			String filePath = file.getParent();
			
			File failedDir = new File(filePath+AppConstants.PATH_DELIMITER+AppConstants.FAILED+AppConstants.PATH_DELIMITER+fileName);
			
			Files.createDirectories(failedDir.getParentFile().toPath());
			Files.copy(file.toPath(), failedDir.toPath(), StandardCopyOption.REPLACE_EXISTING);
			LOG.info("Processing is failed and copied "+fileName+" to the path "+failedDir);
			Files.deleteIfExists(file.toPath());
		}catch(Exception e){
			LOG.error("Unable to move failed file {}", file, e);
		}
	}
}
