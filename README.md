# 🏫 수업 관리 (학생 태블릿 관리) 배포판

수업 시간에 학생 태블릿 화면을 보고, 유튜브·AI·게임을 막고, 잠그고, 링크·자료를 보내고, 과제를 받는 프로그램이에요.

- **학생 앱**: 안드로이드(갤럭시탭). 깃허브가 자동으로 만들어 줘요.
- **선생님 사이트**: 인터넷 주소로 들어가요. 설치할 것 없어요.
- **서버**: 각 학교 선생님의 무료 파이어베이스 (학교마다 따로, 서로 섞이지 않아요)

> 📘 **처음이라면 이 저장소의 「설치 안내서.pdf」를 열어 순서대로 따라 하세요.** (40분 정도)

## 내 학교용으로 만들기 (요약)

1. 오른쪽 위 초록색 **Use this template → Create a new repository** → 이름 짓고 **Public** → Create
2. 내 저장소 **Settings → Pages** → Branch `main` / `(root)` → Save
3. 내 저장소 **Settings → Secrets and variables → Actions → New repository secret** → 이름 `APP_KEY_PASSWORD`, 값은 내가 정한 비밀번호(8자 이상, 꼭 적어 두기)
4. **파이어베이스**: 프로젝트 → Realtime Database(싱가포르, 잠금 모드) → `database.rules.json` 내용을 「규칙」에 붙여 넣고 게시 → Authentication에서 Google·익명 켜기 → 승인된 도메인에 `내아이디.github.io` → 웹 앱 등록 후 `firebaseConfig` 복사
5. 내 저장소 **`school-setup.js`** → 연필(✏️) → 학교 정보와 파이어베이스 설정 붙여 넣기 → **Commit changes**
6. **Actions**가 초록 체크가 되면 `https://내아이디.github.io/저장소이름/` 에서 구글 로그인 → **관리자 등록** → ⚙️ 관리에서 비밀번호·명단·선생님 추가 → 설치 안내 QR로 학생 앱 설치

## 알아 두기
- `TabletCheck/app/school-key.enc`는 학생 앱 서명키를 **비밀번호(APP_KEY_PASSWORD)로 잠근 파일**이에요. 비밀번호 없이는 쓸 수 없어요. 지우거나 비밀번호를 바꾸면 학생 앱 업데이트가 안 되니 그대로 두세요.
- 코드는 누구나 볼 수 있지만, 학교 데이터는 각 학교 파이어베이스에 보안 규칙으로 잠겨 있어 다른 사람이 볼 수 없어요.

## 라이선스 · 책임 안내
- **CC BY-NC 4.0** (출처 표시, 비영리) — 자세한 내용은 `LICENSE` 파일을 보세요.
- 비영리 교육용으로 「있는 그대로」 제공돼요. **지원 의무가 없고**, 사용으로 생긴 문제에 대해 만든 사람은 책임지지 않아요.
- 각 학교가 직접 운영하며 학생 정보 관리 책임도 각 학교에 있어요. 사용 전 **학교 승인**을 받고 **학생·학부모에게 안내**해 주세요.

---

## About

**Class Guard** was created by **Park Hongkyun**, a 6th-grade teacher at **Gangbuk Elementary School in Daegu, Korea**, to help teachers manage student tablets during lessons — watching screens, blocking YouTube, AI and games, locking tablets, sending links and files, and collecting assignments.

It was built in December 2026 for real classroom use and shared free of charge for non-commercial education (CC BY-NC 4.0). When you share or adapt it, please credit:

> Park Hongkyun · Gangbuk Elementary School, Daegu, Korea · github.com/phk6601-ship-it/class-guard
