# Lesson: Creating a JPA Entity and Spring Data JPA Repository
## Junie:
1. In the directory `spring-template` create a new package called `entities`. Add a new JPA entity called
   Greeting. Add an ID property with the type of Integer and create a String property called greeting. Add getters and
   setters.
2. In the directory `spring-template` create a new package called `repositories`. Add a new Spring Data
   JPA repository for Greeting called GreetingRepository.
3. Create a `@DataJpaTest` and test CRUD operations using the GreetingRepository.