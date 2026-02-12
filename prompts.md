# Lesson: Creating a JPA Entity and Spring Data JPA Repository
## Junie:
1. In the directory `spring-template` create a new package called `entities`. Add a new JPA entity called
   Greeting. Add an ID property with the type of Integer and create a String property called greeting. Add getters and
   setters.
2. In the directory `spring-template` create a new package called `repositories`. Add a new Spring Data
   JPA repository for Greeting called GreetingRepository.
3. Create a `@DataJpaTest` and test CRUD operations using the GreetingRepository.

# Lesson: Creating a Service Layer and DTOs
## Junie:
1. In the directory `spring-template` create a new package called `model`. Create a new Java POJO
   called GreetingDto, with properties matching the Greeting JPA Entity.
2. In the directory `spring-template` create a new package called `services`. Create an interface
   called GreetingService with one method called getGreeting that returns a GreetingDto value and has no input parameters.
3. In the directory `spring-template.services` create a new class which implements GreetingService.
   The getGreeting method will use the GreetingRepository to findAll greetings, use the first element of the list,
   Convert the JPA entity to the Dto and return it. If no records are found, return a new Greeting object with the
   greeting property set to not found.
4. Create a unit test for the Greeting Service using Mockito Mocks. Test where a list is returned from the repository
   with entities, and a test case for when an empty list is returned.