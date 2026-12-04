package kr.classguard.app;

/** 서버(Firebase) 설정과 동작 주기. */
final class Cfg {
    private Cfg() {}

    // ★ 학교 설정은 저장소 맨 위 school-setup.js 에서 빌드할 때 읽어 와요 (여기는 고치지 않아도 돼요)
    static final String API_KEY = BuildConfig.FB_API_KEY;
    static final String DB_URL = BuildConfig.FB_DB_URL;
    static final String SCHOOL_NAME = BuildConfig.SCHOOL_NAME;

    static final int GRADE = BuildConfig.SCHOOL_GRADE;
    static final int CLASS_COUNT = BuildConfig.SCHOOL_CLASSES;
    static final int MAX_NUM = BuildConfig.SCHOOL_MAX_NUM;

    static final long IDLE_POLL_MS = 30_000;    // 수업이 없을 때: 30초마다 "수업 시작했나?" 확인
    static final long ACTIVE_POLL_MS = 2_000;   // 수업 중: 2초마다 선생님 명령 확인
    static final long STATUS_MS = 15_000;       // 수업 중 상태 보고 주기
    static final long IDLE_SEEN_MS = 5 * 60_000; // 대기 중 "켜져 있음" 보고 주기

    static final String DEFAULT_PIN = "0000";   // 선생님이 비밀번호를 정하기 전 기본값 (선생님 사이트 ⚙️ 관리에서 꼭 바꾸세요)

    static boolean configured() {
        return API_KEY.startsWith("AIza") && DB_URL.startsWith("https://");
    }
}
