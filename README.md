# ⚙️ Rodaki API

<img width="1400" height="627" alt="image" src="https://github.com/user-attachments/assets/9d2c00bb-9fb2-4ade-8f5b-8682113c0ea4" />

![Status](https://img.shields.io/badge/status-em%20desenvolvimento-0083fe?style=for-the-badge)
![Java](https://img.shields.io/badge/Java-25-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.2-6DB33F?style=for-the-badge&logo=springboot&logoColor=white)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-4169E1?style=for-the-badge&logo=postgresql&logoColor=white)
![Flyway](https://img.shields.io/badge/Flyway-CC0200?style=for-the-badge&logo=flyway&logoColor=white)
![REST API](https://img.shields.io/badge/API-REST-0b132b?style=for-the-badge&logo=openapiinitiative&logoColor=00fff0)

> [!NOTE]
> 🚧 **Projeto em desenvolvimento ativo** — novos módulos e endpoints (Autenticação, Perfil e Planos) estão sendo implementados gradualmente.

API REST do sistema **Rodaki**, responsável por fornecer os dados das estações de bicicletas e patinetes elétricos consumidos pelo front-end `rodaki-web`.

## Tecnologias

- **Java 25**
- **Spring Boot 4.2** (Spring Web MVC)
- **Spring Data JPA** (Criteria API / `Specification` + projeção direta em DTO `record`)
- **PostgreSQL**
- **Flyway** (migrations versionadas)
- **Lombok**
- **Maven**
- **API Rest**

## Próximas funcionalidades (Roadmap)

- [ ] Cadastro de usuários e autenticação com login e senha (**Spring Security**)
- [ ] Endpoints de **Perfil** do usuário
- [ ] Endpoints de **Planos** e gestão de assinaturas

## Pré-requisitos

- **JDK 25**
- **PostgreSQL** em execução com um banco criado (ex.: `rodaki`)

## Como executar localmente

1. Clone o repositório:
   ```bash
   git clone https://github.com/luizfsb/api-rodaki.git
   cd api-rodaki
   ```

2. Crie o arquivo `.env` na raiz a partir do `.env.example`:
   ```bash
   cp .env.example .env
   ```
   *(No Windows PowerShell: `Copy-Item .env.example .env`)*

3. Configure suas credenciais locais no `.env`:
   ```env
   DB_URL=jdbc:postgresql://localhost:5432/rodaki
   DB_USERNAME=seu_usuario
   DB_PASSWORD=sua_senha
   ```
A API ficará disponível em `http://localhost:8080`. As migrations do Flyway (`src/main/resources/db/migration`) são executadas automaticamente na inicialização.

## Popular dados de exemplo

Após a criação da tabela `public.station` pelo Flyway, você pode executar o SQL abaixo no PostgreSQL para popular algumas estações de teste em Belo Horizonte:

```sql
INSERT INTO public.station (
    station_name,
    station_district,
    station_address,
    position_lat,
    position_lng,
    qtd_bike,
    qtd_scooter
) VALUES
    ('Estação Praça da Savassi', 'Savassi', 'Praça Diogo de Vasconcelos, 100', -19.9386, -43.9345, 8, 5),
    ('Estação Praça da Liberdade', 'Funcionários', 'Praça da Liberdade, 450', -19.9321, -43.9380, 10, 6),
    ('Estação Mercado Central', 'Centro', 'Av. Augusto de Lima, 744', -19.9228, -43.9433, 6, 4),
    ('Estação Parque Municipal', 'Centro', 'Av. Afonso Pena, 1377', -19.9245, -43.9336, 12, 3);
```

## Endpoints implementados

### Buscar estações

`POST /api/station/search`

Filtra estações por nome ou bairro (`searchString`). Envie `null` ou string vazia para listar todas as estações.

**Request:**
```json
{
  "searchString": "Savassi"
}
```

**Response (`200 OK`):**
```json
[
  {
    "stationId": 1,
    "stationName": "Estação Praça da Savassi",
    "stationDistrict": "Savassi",
    "stationAddress": "Praça Diogo de Vasconcelos, 100",
    "positionLat": -19.9386,
    "positionLng": -43.9345,
    "qtdBike": 8,
    "qtdScooter": 5
  }
]
```

## Estrutura do projeto

```text
src/main/
├── java/com/rodaki/api/
│   ├── controller/            # Endpoints REST
│   ├── dto/                   # Records de request e response
│   ├── entity/                # Entidades JPA
│   ├── mapper/                # Mappers
│   ├── repository/            # Repositórios JPA e Specifications
│   └── service/               # Regras de negócio
└── resources/
    ├── application.properties # Configurações da aplicação
    └── db/migration/          # Migrations SQL (Flyway)
```
