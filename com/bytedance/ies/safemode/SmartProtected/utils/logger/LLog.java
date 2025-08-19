package com.bytedance.ies.safemode.SmartProtected.utils.logger;

import X.C454430Hl8;
import android.util.Log;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class LLog {
    public static final LLog LIZ = new LLog();
    public static boolean LIZIZ;
    public static final C454430Hl8 LIZJ;
    public static final String LIZLLL;

    private final native void nativePrintCompleteLog(String str, String str2);

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0Hl8] */
    static {
        new AtomicBoolean(false);
        new AtomicBoolean(false);
        LIZJ = new Object() { // from class: X.0Hl8
        };
        LIZLLL = System.getProperty("line.separator");
    }

    public static void LIZIZ(String tag, String msg, Object... obj) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(obj, "obj");
        C454430Hl8 c454430Hl8 = LIZJ;
        Object[] obj2 = Arrays.copyOf(obj, obj.length);
        c454430Hl8.getClass();
        Intrinsics.checkNotNullParameter(obj2, "obj");
        if (obj2.length != 0) {
            Object[] objArrCopyOf = Arrays.copyOf(obj2, obj2.length);
            Intrinsics.checkNotNullExpressionValue(String.format(msg, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length)), "format(...)");
        }
    }

    @JvmStatic
    public static final void LIZ(String tag, String msg, Object... obj) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(obj, "obj");
        if (LIZIZ) {
            C454430Hl8 c454430Hl8 = LIZJ;
            Object[] obj2 = Arrays.copyOf(obj, obj.length);
            c454430Hl8.getClass();
            Intrinsics.checkNotNullParameter(obj2, "obj");
            LIZ.getClass();
            if (LIZIZ && obj2.length != 0) {
                Object[] objArrCopyOf = Arrays.copyOf(obj2, obj2.length);
                Intrinsics.checkNotNullExpressionValue(String.format(msg, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length)), "format(...)");
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZLLL(java.lang.String r6, java.lang.String r7, java.lang.String r8) throws org.json.JSONException {
        /*
            java.lang.String r0 = "tag"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            boolean r0 = com.bytedance.ies.safemode.SmartProtected.utils.logger.LLog.LIZIZ
            if (r0 == 0) goto L72
            r5 = 0
            if (r7 == 0) goto L36
            java.lang.String r0 = "{"
            r3 = 0
            r2 = 2
            boolean r0 = kotlin.text.StringsKt.startsWith$default(r7, r0, r5, r2, r3)     // Catch: org.json.JSONException -> L39
            r1 = 4
            if (r0 == 0) goto L23
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: org.json.JSONException -> L39
            r0.<init>(r7)     // Catch: org.json.JSONException -> L39
            java.lang.String r7 = r0.toString(r1)     // Catch: org.json.JSONException -> L39
            goto L34
        L23:
            java.lang.String r0 = "["
            boolean r0 = kotlin.text.StringsKt.startsWith$default(r7, r0, r5, r2, r3)     // Catch: org.json.JSONException -> L39
            if (r0 == 0) goto L47
            org.json.JSONArray r0 = new org.json.JSONArray     // Catch: org.json.JSONException -> L39
            r0.<init>(r7)     // Catch: org.json.JSONException -> L39
            java.lang.String r7 = r0.toString(r1)     // Catch: org.json.JSONException -> L39
        L34:
            if (r7 != 0) goto L47
        L36:
            java.lang.String r7 = ""
            goto L47
        L39:
            r4 = move-exception
            java.lang.String r3 = "org/json/JSONException"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.ie.sa.sm.ut.log3.LLog$mDebugLog$1"
            java.lang.String r0 = "printJson"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L47:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = com.bytedance.ies.safemode.SmartProtected.utils.logger.LLog.LIZLLL
            java.lang.String r3 = O.O.C(r8, r1, r7)
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto L72
            r0 = 1
            java.lang.String[] r4 = new java.lang.String[r0]
            r4[r5] = r1
            r7 = 6
            r8 = 0
            r6 = r5
            java.util.List r1 = kotlin.text.StringsKt.split$default(r3, r4, r5, r6, r7, r8)
            java.lang.String[] r0 = new java.lang.String[r5]
            java.lang.Object[] r0 = r1.toArray(r0)
            java.lang.String[] r0 = (java.lang.String[]) r0
            int r0 = r0.length
        L6d:
            if (r5 >= r0) goto L72
            int r5 = r5 + 1
            goto L6d
        L72:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.safemode.SmartProtected.utils.logger.LLog.LIZLLL(java.lang.String, java.lang.String, java.lang.String):void");
    }

    @JvmStatic
    public static final void LIZJ(String tag, Throwable tr, String str, Object... obj) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(tr, "tr");
        Intrinsics.checkNotNullParameter(obj, "obj");
        C454430Hl8 c454430Hl8 = LIZJ;
        Object[] obj2 = Arrays.copyOf(obj, obj.length);
        c454430Hl8.getClass();
        Intrinsics.checkNotNullParameter(obj2, "obj");
        if (obj2.length != 0) {
            Object[] objArrCopyOf = Arrays.copyOf(obj2, obj2.length);
            str = String.format(str, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("  ");
        sb.append(Log.getStackTraceString(tr));
        StringBuilderCache.release(sb);
    }
}
