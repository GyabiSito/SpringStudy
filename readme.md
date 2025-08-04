# ☕ Spring & Spring Boot Master README

Este documento recopila y organiza TODO lo necesario para construir aplicaciones modernas, profesionales y productivas usando Spring, Spring Boot, JPA, Testing, REST APIs y buenas prácticas. Si sos desarrollador Java o tech lead y querés hacer las cosas bien desde el inicio, este README es para vos.

---

## 📌 Tabla de Contenidos

1. [🔧 Spring Framework - Fundamentos esenciales](#-spring-framework---fundamentos-esenciales)
2. [🚀 Spring Boot - Productividad extrema](#-spring-boot---productividad-extrema)
3. [📂 JPA + Hibernate - Persistencia moderna](#-jpa--hibernate---persistencia-moderna)
4. [🧪 JUnit & Mockito - Testing que vale la pena](#-junit--mockito---testing-que-vale-la-pena)
5. [🌐 REST API con Spring Boot](#-rest-api-con-spring-boot)
6. [🧠 Arquitectura y Buenas Prácticas](#-arquitectura-y-buenas-prácticas)
7. [🛠️ Troubleshooting y Tips](#-troubleshooting-y-tips)
8. [📚 Recursos y Referencias](#-recursos-y-referencias)

---

## 🔧 Spring Framework - Fundamentos esenciales

### 🧠 Conceptos Clave

* **IoC (Inversión de Control)**: Spring se encarga de instanciar e inyectar dependencias.
* **Beans**: Objetos gestionados por Spring.
* **@Component**: Marca una clase para que sea registrada como bean.
* **@Autowired**: Inyecta dependencias en propiedades, constructores o métodos.
* **@ComponentScan**: Indica a Spring dónde buscar beans.
* **ApplicationContext**: Contenedor principal de Spring que maneja el ciclo de vida de los beans.

### 🎮 Ejemplo Práctico: Gaming App

1. Acoplamiento fuerte (GameRunner depende de una implementación concreta).
2. Introducimos interfaces (`GamingConsole`) para desacoplar.
3. Usamos Spring para inyectar dependencias con `@Component` y `@Autowired`.

---

## 🚀 Spring Boot - Productividad extrema

### 🚨 Por qué usar Spring Boot

* Elimina la necesidad de configurar XML y Web.xml.
* Incluye **autoconfiguración**.
* Proporciona **Starter Projects** para comenzar rápido.
* Incluye servidores embebidos como Tomcat o Jetty.
* Integrado con herramientas como Spring DevTools y Actuator.

### 📁 Anotaciones clave

* `@SpringBootApplication`: Anotación combinada que incluye:

  * `@Configuration`
  * `@EnableAutoConfiguration`
  * `@ComponentScan`

### 📃 Archivos importantes

* `application.properties` o `application.yml`: configuración centralizada.
* `pom.xml`: incluye dependencias como `spring-boot-starter-*`

### 🎉 Auto Configuración

Detecta clases en el classpath y configura:

* Beans
* Serializadores JSON
* Servidor embebido
* Configuración REST por default

---

## 📂 JPA + Hibernate - Persistencia moderna

### ✅ De JDBC a JPA

1. JDBC puro: mucho SQL manual y manejo de conexiones.
2. Spring JDBC: mejora un poco la vida pero aún requiere SQL.
3. JPA: define entidades y deja que el framework genere las queries.
4. Spring Data JPA: casi magia, solo definís interfaces.

### 🔎 Conceptos clave

* `@Entity`: define una tabla.
* `@Id`, `@GeneratedValue`: clave primaria.
* `JpaRepository<T, ID>`: interfaz para operaciones CRUD automáticas.
* `@Repository`: identifica un componente DAO.
* `data.sql` / `schema.sql`: carga automática de datos.

---

## 🧪 JUnit & Mockito - Testing que vale la pena

### 🔬 JUnit

* `@Test`, `@BeforeEach`, `@AfterEach`, etc.
* `assertEquals`, `assertTrue`, `assertFalse`, etc.

### 🩺 Mockito

* `@Mock`, `@InjectMocks`, `when().thenReturn()`
* Mocks para servicios, DAOs, listas, etc.

### ✨ En Spring Boot

Con `spring-boot-starter-test` tenés todo listo:

* JUnit 5
* Mockito
* Spring Test (con soporte para contextos, WebMvcTest, etc.)

---

## 🌐 REST API con Spring Boot

### 📖 Verbos HTTP

* GET: Leer
* POST: Crear
* PUT/PATCH: Actualizar
* DELETE: Borrar

### 📢 Endpoints típicos

```http
GET /users
GET /users/{id}
GET /users/{id}/todos
POST /users/{id}/todos
PUT /users/{id}/todos/{todoId}
DELETE /users/{id}/todos/{todoId}
```

### 🛠️ Validaciones

* `@Valid`, `@NotNull`, `@Size`
* `BindingResult` para obtener errores de validación

---

## 🧠 Arquitectura y Buenas Prácticas

### 🏡 Arquitectura por capas

* `@Controller`: capa de presentación
* `@Service`: lógica de negocio
* `@Repository`: acceso a datos

### 🔄 Ciclo de vida y Scope

* Singleton (por default)
* Request
* Session (cuidado con leaks)

### 🌎 Historia

* Modelo 1: JSPs con lógica mezclada (evitar).
* Modelo 2: MVC moderno con Front Controller (Spring MVC).

---

## 🛠️ Troubleshooting y Tips

### ⚠️ Problemas comunes

* IntelliJ/Eclipse no detecta Spring
* `@Component` no funciona
* El proyecto no compila

### ✔️ Soluciones

* Verificá las versiones en `pom.xml`
* Ejecutá `mvn clean compile`
* Asegurate de usar `spring-boot-starter-parent`
* IntelliJ: "Invalidate Caches & Restart"

---


## 🖐️ Lombok para evitar boilerplate

[Lombok](https://projectlombok.org/) es una librería Java que elimina código repetitivo como getters, setters, constructores y más.

### 🔍 Anotaciones típicas

* `@Getter` / `@Setter`: genera getters y setters automáticamente.
* `@AllArgsConstructor`, `@NoArgsConstructor`, `@RequiredArgsConstructor`
* `@Builder`: permite usar el patrón builder sin escribirlo a mano.
* `@Data`: incluye getters, setters, `equals()`, `hashCode()`, `toString()` y constructores.

### 📚 Ejemplo simple

```java
@Data
@Entity
public class User {
  @Id
  @GeneratedValue
  private Long id;
  private String name;
  private String email;
}
```

Con eso, no necesitás escribir absolutamente ningún getter, setter ni constructor. Ideal para modelos, DTOs y entidades.

---


## 📚 Recursos y Referencias

* [Spring Initializr](https://start.spring.io)
* [Documentación Oficial Spring](https://spring.io/projects/spring-boot)
* Curso recomendado: in28minutes - Udemy

---

## 💬 Cierre y Reflexión

Spring Framework te enseña a manejar la complejidad. Spring Boot te ayuda a esconderla. Con esta combinación podés pasar de pelearte con configuraciones a entregar productos reales, mantenibles y escalables.

🔹 Arquitectura limpia
🔹 Testing desde el inicio
🔹 APIs REST profesionales
🔹 Persistencia moderna con JPA

Ya no hay excusas para no hacer las cosas bien.

---


