# 점심 메뉴 추천 SPA 에디션

### 프로젝트 개요

HTML과 JavaScript만으로 구현한 점심 메뉴 추천 웹앱입니다.     
사용자가 메뉴를 등록하고, 등록된 메뉴를 조회, 수정, 삭제할 수 있는 기능을 실습하며 데이터 처리와 화면 렌더링을 직접 체험합니다.

---

### 학습 목표
**1. JSON 기반 데이터 구조와 배열 관리 이해**     
메뉴 정보를 객체(JSON) 형태로 저장하고, 관리하며 추가/수정/삭제를 구현합니다.     
데이터 구조와 배열 관리 방식을 이해함으로써 실제 애플리케이션에서 상태 관리 개념을 학습합니다.    

**2. DOM 조작 및 이벤트 처리 심화**    
HTML 요소를 JavaScript로 동적으로 조작하고, 사용자 입력과 이벤트에 따라 화면을 실시간으로 업데이트합니다.    
이벤트 리스너, innerHTML, appendChild 등 다양한 DOM 조작 방법을 익히고, UI와 데이터 동기화 원리를 학습합니다.     

--- 

### 개발 환경

- HTML / CSS / JavaScript
- IntelliJ IDEA
- Tomcat 9.0.107

---

### 폴더 구조 
```
📁 LunchMenuSPA
└── 📁 src
    └── 📁 main
        ├── 📁 java
        │   └── 📁 Menu
        │       ├── 📄 Menu.java                
        │       ├── 📄 MenuService.java         
        │       ├── 📄 MenuRegisterController.java 
        │       └── 📄 MenuSearchController.java     
        └── 📁 webapp
            └── 📁 WEB-INF
                └── 📁 jsp
                    ├── 📄 index.jsp         
                    └── 📄 list.jsp           
```

---

### 실행 방법

1. IDE에서 Tomcat 서버 실행
    * Edit Configurations 설정 필요
2. 브라우저에서 아래 URL 접속    
   http://localhost:8080/

--- 

### 실행 화면

[메뉴 등록 화면]
<img width="1167" height="449" alt="image" src="https://github.com/user-attachments/assets/da7ee7bd-b174-4b9c-bf54-5ac4e81fe6be" />

[메뉴 목록 조회 화면]
<img width="1096" height="289" alt="image" src="https://github.com/user-attachments/assets/b35f953e-495f-4eb3-8dc2-cce9a301ed36" />

---

### 트러블 슈팅

메뉴 등록 후 목록 페이지에서 새 메뉴가 보이지 않는 문제가 발생했습니다.     
원인은 각 페이지에서 데이터가 독립적으로 관리되어 공유되지 않았기 때문입니다.           
해결 방법으로 싱글턴 패턴으로 구현된 MenuService를 통해 메뉴 데이터를 중앙에서 관리하고, 모든 페이지에서 동일한 데이터를 참조하도록 하여 문제를 해결했습니다.

[상세 내용은 이곳에서 확인할 수 있습니다](https://j-do-challenge.tistory.com/37)
