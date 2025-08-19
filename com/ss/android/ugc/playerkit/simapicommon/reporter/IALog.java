package com.ss.android.ugc.playerkit.simapicommon.reporter;

import org.json.JSONObject;

/* loaded from: classes36.dex */
public interface IALog {
    public static final IALog DEF = new IALog() { // from class: com.ss.android.ugc.playerkit.simapicommon.reporter.IALog.1
        @Override // com.ss.android.ugc.playerkit.simapicommon.reporter.IALog
        public final /* synthetic */ void d(String str) {
            CC.$default$d(this, str);
        }

        @Override // com.ss.android.ugc.playerkit.simapicommon.reporter.IALog
        public final /* synthetic */ void d(String str, JSONObject jSONObject) {
            CC.$default$d(this, str, jSONObject);
        }

        @Override // com.ss.android.ugc.playerkit.simapicommon.reporter.IALog
        public final /* synthetic */ void e(String str, String str2) {
            CC.$default$e(this, str, str2);
        }

        @Override // com.ss.android.ugc.playerkit.simapicommon.reporter.IALog
        public final /* synthetic */ void e(String str, JSONObject jSONObject) {
            CC.$default$e(this, str, jSONObject);
        }

        @Override // com.ss.android.ugc.playerkit.simapicommon.reporter.IALog
        public final /* synthetic */ void i(String str, JSONObject jSONObject) {
            CC.$default$i(this, str, jSONObject);
        }

        @Override // com.ss.android.ugc.playerkit.simapicommon.reporter.IALog
        public final /* synthetic */ boolean isEnabled() {
            return CC.$default$isEnabled(this);
        }

        @Override // com.ss.android.ugc.playerkit.simapicommon.reporter.IALog
        public final /* synthetic */ void v(String str, JSONObject jSONObject) {
            CC.$default$v(this, str, jSONObject);
        }

        @Override // com.ss.android.ugc.playerkit.simapicommon.reporter.IALog
        public final /* synthetic */ void w(String str, JSONObject jSONObject) {
            CC.$default$w(this, str, jSONObject);
        }
    };

    /* renamed from: com.ss.android.ugc.playerkit.simapicommon.reporter.IALog$-CC, reason: invalid class name */
    /* loaded from: classes50.dex */
    public final /* synthetic */ class CC {
        public static void $default$d(IALog iALog, String str) {
        }

        public static void $default$d(IALog iALog, String str, JSONObject jSONObject) {
        }

        public static void $default$e(IALog iALog, String str, String str2) {
        }

        public static void $default$e(IALog iALog, String str, JSONObject jSONObject) {
        }

        public static void $default$i(IALog iALog, String str, JSONObject jSONObject) {
        }

        public static boolean $default$isEnabled(IALog iALog) {
            return false;
        }

        public static void $default$v(IALog iALog, String str, JSONObject jSONObject) {
        }

        public static void $default$w(IALog iALog, String str, JSONObject jSONObject) {
        }
    }

    void d(String str);

    void d(String str, JSONObject jSONObject);

    void e(String str, String str2);

    void e(String str, JSONObject jSONObject);

    void i(String str, JSONObject jSONObject);

    boolean isEnabled();

    void v(String str, JSONObject jSONObject);

    void w(String str, JSONObject jSONObject);
}
