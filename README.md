# Book API

API بسيط لإدارة الكتب (Spring Boot + Maven)، مبني على ثلاث طبقات:

| الطبقة | الصنف | المسؤولية |
|--------|-------|-----------|
| العرض | `BookController` | يستقبل طلب HTTP ويمرره للخدمة فقط |
| المنطق | `BookService` / `BookServiceImpl` | قواعد العمل والتحقق |
| البيانات | `BookRepository` / `InMemoryBookRepository` | تخزين الكتب في List داخل الذاكرة |

الـ Controller لا يصل إلى الـ Repository مباشرة، والربط عبر Interface وحقن الاعتمادية بالـ constructor.

## التشغيل عبر Docker

```bash
docker compose up --build
```

التطبيق يعمل على: http://localhost:8080/api/books

صفحة ويب بسيطة للتجربة (إضافة وحذف وعرض): http://localhost:8080

## التشغيل بدون Docker

متطلبات: Java 17 و Maven.

```bash
mvn package
java -jar target/app.jar
```

## الطلبات

| العملية | الطلب |
|---------|-------|
| عرض كل الكتب | `GET /api/books` |
| إضافة كتاب | `POST /api/books` |
| حذف كتاب | `DELETE /api/books/{id}` |

### أمثلة

```bash
# إضافة كتاب
curl -X POST http://localhost:8080/api/books \
  -H "Content-Type: application/json" \
  -d '{"title":"Clean Code","author":"Robert Martin","isbn":"9780132350884","publishedYear":2008}'

# عرض الكتب
curl http://localhost:8080/api/books

# حذف كتاب
curl -X DELETE http://localhost:8080/api/books/1
```

- عنوان أو مؤلف فارغ عند الإضافة: `400` مع رسالة توضح السبب.
- حذف كتاب غير موجود: `404`.

## CI

ملف `.github/workflows/ci.yml` يعمل عند كل Push وينفذ `mvn -B package`.
