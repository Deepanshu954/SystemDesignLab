# System Design Lab

A study site for system design interviews: case studies, a capacity calculator, a technology comparison and practice questions. The site is built with Next.js. A Spring Boot API with PostgreSQL stores the content and does the calculations.

**[Open the live site](https://systemdes.vercel.app)** · [![CI](https://github.com/Deepanshu954/SystemDesignLab/actions/workflows/ci.yml/badge.svg)](https://github.com/Deepanshu954/SystemDesignLab/actions/workflows/ci.yml)

| Capacity calculator | Case study |
| :--: | :--: |
| ![Calculator with sliders for users and requests, and results for requests per second, storage and bandwidth](docs/images/capacity-calculator.png) | ![URL shortener case study with sizing numbers, a diagram and a table of contents](docs/images/case-study.png) |

## What is on the site

- **Capacity calculator:** enter users, requests, read/write ratio and payload size. It works out requests per second, storage, bandwidth and cache size, with four example systems to start from.
- **Case studies:** a URL shortener in 24 sections, a rate limiter, and shorter ones on notifications and chat.
- **Decision matrix:** compares PostgreSQL, DynamoDB, Redis, Kafka, Cassandra and Elasticsearch.
- **Fundamentals:** estimation, caching, load balancing, replication and sharding.
- **Interview practice:** a beginner guide and a searchable list of questions.

## How it is built

```mermaid
flowchart LR
    U["Browser"] --> F["Next.js 14<br/>TypeScript, Tailwind"]
    F -->|"REST"| B["Spring Boot 3.3<br/>Java 21"]
    B --> D[("PostgreSQL 16<br/>Flyway")]
    F -.->|"API not reachable"| L["Content and calculator<br/>built into the site"]
```

- The site keeps working without the API. It then uses its own copy of the content and calculates in the browser.
- The API also has registration, login (JWT), bookmarks and feedback. The site has no screens for these yet.
- The backend is split by topic under [`backend/src/main/java/com/app/modules`](backend/src/main/java/com/app/modules), each with its own controller, service and repository.

## Run it

With Docker Compose:

```bash
git clone https://github.com/Deepanshu954/SystemDesignLab.git
cd SystemDesignLab
cp .env.example .env
docker compose up -d --build
```

| Address | What it is |
| --- | --- |
| <http://localhost:3000> | The site |
| <http://localhost:8080/swagger-ui/index.html> | API documentation |

`./build-and-run.sh` (or `build-and-run.bat` on Windows) puts the site, the API and the database into one container instead. [`render.yaml`](render.yaml) deploys that container to Render.

## Tests

```bash
cd backend && mvn test
cd frontend && npm test
```

The backend tests cover the calculator, the content API, login and bookmarks. The frontend tests cover the calculator and the main components. Both run on every pull request.
