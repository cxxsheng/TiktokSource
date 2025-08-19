package com.ss.android.ugc.playerkit.simapicommon.reporter;

import org.json.JSONObject;

/* loaded from: classes36.dex */
public interface IMonitor {
    public static final IMonitor DEF = new IMonitor() { // from class: com.ss.android.ugc.playerkit.simapicommon.reporter.IMonitor.1
        @Override // com.ss.android.ugc.playerkit.simapicommon.reporter.IMonitor
        public final /* synthetic */ void ensureNotReachHere(Throwable th) {
            CC.$default$ensureNotReachHere(this, th);
        }

        @Override // com.ss.android.ugc.playerkit.simapicommon.reporter.IMonitor
        public final /* synthetic */ void ensureNotReachHere(Throwable th, String str) {
            CC.$default$ensureNotReachHere(this, th, str);
        }

        @Override // com.ss.android.ugc.playerkit.simapicommon.reporter.IMonitor
        public final /* synthetic */ void monitorCommonLog(String str, String str2, JSONObject jSONObject) {
            CC.$default$monitorCommonLog(this, str, str2, jSONObject);
        }

        @Override // com.ss.android.ugc.playerkit.simapicommon.reporter.IMonitor
        public final /* synthetic */ void monitorCommonLog(String str, JSONObject jSONObject) {
            CC.$default$monitorCommonLog(this, str, jSONObject);
        }

        @Override // com.ss.android.ugc.playerkit.simapicommon.reporter.IMonitor
        public final /* synthetic */ void monitorEvent(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
            CC.$default$monitorEvent(this, str, jSONObject, jSONObject2, jSONObject3);
        }

        @Override // com.ss.android.ugc.playerkit.simapicommon.reporter.IMonitor
        public final /* synthetic */ void monitorStatusRate(String str, int i, JSONObject jSONObject) {
            CC.$default$monitorStatusRate(this, str, i, jSONObject);
        }
    };

    /* renamed from: com.ss.android.ugc.playerkit.simapicommon.reporter.IMonitor$-CC, reason: invalid class name */
    /* loaded from: classes50.dex */
    public final /* synthetic */ class CC {
        public static void $default$ensureNotReachHere(IMonitor iMonitor, Throwable th) {
        }

        public static void $default$ensureNotReachHere(IMonitor iMonitor, Throwable th, String str) {
        }

        public static void $default$monitorCommonLog(IMonitor iMonitor, String str, String str2, JSONObject jSONObject) {
        }

        public static void $default$monitorCommonLog(IMonitor iMonitor, String str, JSONObject jSONObject) {
        }

        public static void $default$monitorEvent(IMonitor iMonitor, String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        }

        public static void $default$monitorStatusRate(IMonitor iMonitor, String str, int i, JSONObject jSONObject) {
        }
    }

    void ensureNotReachHere(Throwable th);

    void ensureNotReachHere(Throwable th, String str);

    void monitorCommonLog(String str, String str2, JSONObject jSONObject);

    void monitorCommonLog(String str, JSONObject jSONObject);

    void monitorEvent(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3);

    void monitorStatusRate(String str, int i, JSONObject jSONObject);
}
