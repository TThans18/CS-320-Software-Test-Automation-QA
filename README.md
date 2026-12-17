# CS-320 Software Test, Automation QA

## Artifacts
- Contact.java, ContactService.java, ContactTest.java and ContactServiceTest.java: the contact service from Project One and its JUnit tests
- Project two - CS 320: my summary and reflections report on the testing approach I used for the contact, task and appointment services

## Reflection

**How can I ensure that my code, program, or software is functional and secure?**
Testing is the biggest part of it for me. For the contact service, I wrote JUnit tests for every requirement, plus tests that break each rule on purpose, like a phone number that's too short or a first name that's 11 characters long. My coverage report showed 100% for Contact and ContactService, so every line ran at least once during testing. I also check what happens when something goes wrong. A bad update throws an error and leaves the old data alone instead of saving something invalid. On the security side, my software security class taught me to validate all input, keep error details away from users and keep libraries up to date.

**How do I interpret user needs and incorporate them into a program?**
I start by breaking the requirements down into small rules I can check one at a time. The contact requirements said the ID can't be longer than 10 characters, can't be null and can't be updated, so each of those became a check in Contact.java and a test in ContactTest.java. Writing the tests straight from the requirements also helped me catch spots where my code didn't quite match what the customer asked for. When a requirement isn't clear, I think it's better to ask than to guess.

**How do I approach designing software?**
I try to keep each class focused
