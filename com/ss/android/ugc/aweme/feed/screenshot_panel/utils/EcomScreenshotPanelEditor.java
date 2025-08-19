package com.ss.android.ugc.aweme.feed.screenshot_panel.utils;

import X.C1213710ha2;
import android.graphics.Bitmap;
import io.reactivex.subjects.BehaviorSubject;

/* loaded from: classes20.dex */
public final class EcomScreenshotPanelEditor {
    public static BehaviorSubject<C1213710ha2> LIZ;
    public static Integer LIZIZ;
    public static Long LIZJ;
    public static String LIZLLL;

    public static BehaviorSubject LIZ() {
        if (LIZ == null) {
            LIZ = BehaviorSubject.createDefault(new C1213710ha2(null, null));
        }
        return LIZ;
    }

    public static void LIZIZ() {
        C1213710ha2 value;
        Bitmap bitmap;
        BehaviorSubject<C1213710ha2> behaviorSubject = LIZ;
        if (behaviorSubject != null && (value = behaviorSubject.getValue()) != null && (bitmap = value.LIZIZ) != null) {
            bitmap.recycle();
        }
        LIZ = null;
        LIZIZ = null;
        LIZJ = null;
        LIZLLL = null;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:(9:37|(0)(1:40)|36|52|41|(1:45)|46|49|50)(1:32)|33|(1:35)(0)|36|52|41|(2:43|45)|46|49|50) */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00ba, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00bb, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, "c.s.a.u.aw.f.scr7.ut.EcomScreenshotPanelEditor", "requestPhotoSearch", "java/lang/Exception", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4);
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0052 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0093 A[PHI: r2
      0x0093: PHI (r2v1 android.view.View) = (r2v0 android.view.View), (r2v8 android.view.View) binds: [B:38:0x0090, B:34:0x006e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r0v8, types: [T, org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r2v7, types: [T, org.json.JSONObject] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(X.InterfaceC1659530tB6 r9) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 296
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.screenshot_panel.utils.EcomScreenshotPanelEditor.LIZJ(X.0tB6):void");
    }
}
