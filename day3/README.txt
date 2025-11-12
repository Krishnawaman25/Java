Array:
Array is a collection of Homogenous Items or similar data, stored in consecutive memory locations.
Arrays in JAVA are objects hence they are created on heap memory.

Steps to create an Array:
1. declare array type with its reference. //int[] array;(Declaration)
2. create an object and assign it to reference. //array=new int[3]; (Object Creation)
3. assign values to array elements. //array[0]=10; (Initialization)

Size of Array once it is declared, it is fixed.

Advanced for Loop:
When we want to iterate over arrays, collections sequentially from beginning to end use enhanced for loop.
Syntax:
for(data_type variable: array_name){}

final keyword:
If used with a variable value of variable cannot be changed.(It is used to declare a constant).
If used with a method that method can't be overridden.
If used with a class that class cannot be inherited. 

Naming convention for constant:
1. Every letter should be in uppercase.
2. If it consist of more than one word separate each word by underscore
ex. final int MAX_HEIGHT=5;

Enum:
When we want user to pick a value from given enumerated list we use Enum.
Enums were added in JDK-5.
Enums constants are by default static and final.
ex. gender

Naming convention for Enum:
1. First letter of each word should be in uppercase.
2. Enum name should be noun suffixed with Type.
3. ex. GenderType, MessageType

Syntax to declare Enum is:
enum enum_name{ constants separted by ,}


Setter Method:
This method is use to change value of a specific attribute.

Naming Convention for setter:
1. methods should be public
2. return type should be void.
3. method name should start with set followed by name of the Attribute where first letter should be in uppercase.
4. method should accept an argument of same type as the attribute type.


Getter Method:
It is use to get a value of a specific attribute.
It is convention and best practise to write setter getter method for each private field or attribute of a class.
This setter,getter are used typically by frameworks such as spring, hibernate

Naming Convention for getter:
1. It should be public.
2. Should have return type matching to attribute type.
3. Method name should start with get followed by name of the attribute where first letter is in the uppercase.
4. Method should not accept any argument.
5. Method should return value of attribute.

class{
	//attribute-->first
	//constructor-->second
	//setter, getter-->third
	//methods-->fourth
}

How to overcome problem of same variable and same method in different classes.


Inheritance:
Inheritance is a major pilar of OOP.(Object-Oriented-Paradigm)
Using Inheritance we implement “is-a” relationship.
In other words when we have is-a relationship we use inheritance to implement it.
In Java inheritance is implemented using extends keyword.
Inheritance allows us to create new class by inheriting properties of existing class.
existing class is known as Base Class/Super Class/Parent Class.
and the new class is known as Derived Class/Sub Class/Child Class.
Base class contain common properties and methods

Benefits of Inheritance:
1. Code reusability
2. Inheritance gives polymorphism

Note:
When we create an object of a subclass constructors are executed from top to bottom hierarchy(parent to child).
First statement in child class constructor is called to super.

By default call to super is call to no argument constructor of super class.
If no argument constructor in super class is not present then compilation error occurs.

Child inherits properties from parent in addition to that child can declare its own specific properties.
super class has no idea about child specific properties.
Inheritance allows to create an hierarchy where:
Top-most super class is most Generalized class and the bottom-most sub class is most Specialized class.

Method overriding:
If we want to change implementation of base class method in child class we use method overriding.

Method overriding rules:
1. Method name must be same.
2. Method signature must be same.
3. access specifier cannot be more restrictive.
4. cannot add new broader checked exceptions in throws clause.

Dynamic overriding
method overriding gives us dynamic polymorphism also known as run time polymorphism.

In Java by default selection of method for execution happens at runtime based on the type of object created.(Runtime Polymorphism)

Every class in Java is extending Object class if not explicitly extending any other class.
Every class in Java is directly or indirectly subclass of Object.

Java does not support Multiple-Inheritance using class extends.


final classes cannot be inherited
built-in final classes ex. String, System

toString():
1. each class should override toString().
2. It is use to return useful information.
3. This method is present in object super class.









