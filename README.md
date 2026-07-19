# Java Contact Service & JUnit Suite

A robust, production-ready contact management service built in Java. This project emphasizes the "fail-fast" philosophy, featuring 100% path coverage via JUnit 5 to ensure business rule integrity and system stability.

### 🛠️ Core Technologies
* **Language:** Java
* **Testing Framework:** JUnit 5
* **Methodologies:** Boundary Value Analysis (BVA), Equivalence Partitioning, Negative Testing, White-Box Testing

### 🚀 Key Features
* **Business Rule Enforcement:** Implements strict validation for field constraints, including immutability of IDs and exact character-limit requirements.
* **Comprehensive Test Suite:** Achieves full functional coverage by testing both "happy path" scenarios and complex negative cases (null values, out-of-bounds inputs, and duplicate entries).
* **Modular "Fail-Fast" Design:** Each service acts as an independent, indestructible building block, preventing downstream data corruption.
* **Professional Testing Rigor:** Utilizes advanced JUnit techniques like `@BeforeEach` for setup efficiency and `assertAll()` for comprehensive, multi-point validation in single test passes.

### 🧠 Quality Assurance Philosophy
This project demonstrates a disciplined approach to software quality, moving beyond functional code to focus on system robustness:
* **Structural Testing:** Leverages White-Box testing to identify and resolve logic flaws during the initial development phase.
* **Edge-Case Resilience:** Employs Boundary Value Analysis to guard against common vulnerabilities, such as buffer-related issues and unchecked input fields.
* **Technical Debt Prevention:** Adheres to a "test-as-you-go" methodology, ensuring that code is stable and predictable before moving to integration.
