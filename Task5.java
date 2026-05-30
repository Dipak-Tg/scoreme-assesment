	// FIX : Added Logger
	private static final Logger logger = LoggerFactory.getLogger(DocumentValidator.class);

	public ValidationResult validate(Document doc) {

	    try {

	        if (doc == null) {
	            throw new IllegalArgumentException("Document is null");
	        }

	        String content = doc.extractContent();

	        if (content.isEmpty()) {
	            throw new IllegalArgumentException("Empty content");
	        }

	        return runValidationRules(content);

	    } catch (IllegalArgumentException e) {

	        // FIX: Replace printStackTrace() with SLF4J warn logging for expected validation failures
	        logger.warn("Validation failed: {}", e.getMessage());

	        throw e;

	    } catch (Exception e) {

	        // FIX: Log unexpected runtime errors with full stack trace and rethrow
	        logger.error("Unexpected error during document validation", e);
	        throw e;
	    }
	}

	public void validateBatch(List<Document> docs) {

	    for (Document doc : docs) {

	        try {

	            ValidationResult r = validate(doc);

	         // FIX: Add null-safe check before calling isValid()
	            if (r != null && r.isValid()) {
	                saveResult(r);
	            }

	        } catch (IllegalArgumentException e) {

	            // FIX: Log expected validation failures without stack trace flooding
	            logger.warn("Skipping invalid document: {}", e.getMessage());

	        } catch (Exception e) {

	            // FIX: Do not swallow exceptions; log unexpected errors with stack trace
	            logger.error("Failed to process document in batch", e);
	        }
	    }
	}

// FIX 1:
// Replaced printStackTrace() with SLF4J warn logging for expected validation errors.
// Improves logging consistency and prevents unnecessary stack trace clutter in application logs.

// FIX 2:
// Added error logging with full stack trace for unexpected exceptions.
// Helps troubleshooting by preserving detailed failure information before rethrowing the exception.

// FIX 3:
// Added null check before calling ValidationResult.isValid().
// Prevents NullPointerException when validate() returns a null result unexpectedly.

// FIX 4:
// Removed silent exception handling in batch processing and added proper logging.
// Ensures unexpected document processing failures are recorded without stopping the entire batch.


