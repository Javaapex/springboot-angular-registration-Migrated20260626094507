### Test Plan for Migrated Java Project
#### Unit Test Inventory
* `AAuditTrail` class:
	+ Test constructor initialization of `auditorAware` object
	+ Assert `auditorAware` is not null
* `ABaseAuditTrail` class:
	+ Test `createdBy` field is annotated with `@CreatedBy`
	+ Assert `createdBy` field is not null
* `APIErrorBuilder` class:
	+ Test `notFound` method returns `ResponseAPIErrorDTO` with correct status code (404)
	+ Test `conflict` method returns `ResponseAPIErrorDTO` with correct status code (409)

#### Automated Test Plan
* Integration tests:
	+ Test API endpoints for correct response codes and data
	+ Use tools like Postman or REST Assured for API testing
* API checks:
	+ Test API error handling for different scenarios (e.g. not found, conflict, internal server error)
	+ Use tools like WireMock or MockServer for mocking API responses
* Regression suite:
	+ Run automated tests for entire application to ensure no regressions

#### Manual Test Cases
1. User flow: Create a new audit trail
	* Steps:
		1. Log in to the application
		2. Navigate to the audit trail creation page
		3. Fill in required fields (e.g. created by, created date)
		4. Submit the form
	* Expected results:
		+ Audit trail is created successfully
		+ Created by and created date fields are populated correctly
2. User flow: Update an existing audit trail
	* Steps:
		1. Log in to the application
		2. Navigate to the audit trail update page
		3. Update required fields (e.g. last modified by, last modified date)
		4. Submit the form
	* Expected results:
		+ Audit trail is updated successfully
		+ Last modified by and last modified date fields are populated correctly

#### Version-Migration Focus
* Tests likely to break due to dependency/runtime version changes:
	+ Tests using deprecated APIs or methods
	+ Tests relying on specific Java version features (e.g. Java 8 lambda expressions)
	+ Tests using third-party libraries with version-specific dependencies
* Specific tests to focus on:
	+ `AAuditTrail` constructor initialization test
	+ `ABaseAuditTrail` `createdBy` field annotation test
	+ `APIErrorBuilder` `notFound` and `conflict` method tests