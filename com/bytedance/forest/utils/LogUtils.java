package com.bytedance.forest.utils;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;

/* loaded from: classes26.dex */
public final class LogUtils {
    public static final LogUtils INSTANCE = new LogUtils();
    public static Function4<? super Integer, ? super String, ? super String, ? super Throwable, Unit> LIZ;

    public final void setListener(Function4<? super Integer, ? super String, ? super String, ? super Throwable, Unit> function4) {
        LIZ = function4;
    }

    public static Map LJII(String str, String str2, Map map) {
        if (map == null) {
            map = new HashMap(2);
        }
        map.put("name", str);
        map.put("message", str2);
        return map;
    }

    public final int e(String str, String str2, Throwable th) {
        Function4<? super Integer, ? super String, ? super String, ? super Throwable, Unit> function4 = LIZ;
        if (function4 != null) {
            function4.invoke(6, str, str2, th);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Forest_");
        sb.append(str);
        StringBuilderCache.release(sb);
        return 0;
    }

    public static int LIZ(String str, String str2, boolean z, Function3 function3, String str3, Map map) {
        Map mapLJII = LJII(str3, str2, map);
        String string = mapLJII.toString();
        Function4<? super Integer, ? super String, ? super String, ? super Throwable, Unit> function4 = LIZ;
        if (function4 != null) {
            function4.invoke(3, str, string, null);
        }
        int i = 0;
        if (z) {
            if (function3 != null) {
                try {
                    if (str3.length() > 0) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Forest_");
                        sb.append(str);
                        function3.invoke(3, StringBuilderCache.release(sb), mapLJII);
                        return 1;
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.for2.ut.LogUtils", "d", "java/lang/Throwable", ProfileManager.VERSION);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Forest_");
                    sb2.append(str);
                    StringBuilderCache.release(sb2);
                    return i;
                }
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("Forest_");
            sb3.append(str);
            ALog.d(StringBuilderCache.release(sb3), string);
            i = 1;
            return 1;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("Forest_");
        sb4.append(str);
        StringBuilderCache.release(sb4);
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0035 A[Catch: all -> 0x0047, TRY_LEAVE, TryCatch #0 {all -> 0x0047, blocks: (B:8:0x001b, B:11:0x0023, B:12:0x0035), top: B:18:0x001b }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJFF(java.lang.String r6, java.lang.String r7, boolean r8, kotlin.jvm.functions.Function3 r9, java.lang.String r10, java.util.Map r11) {
        /*
            java.util.Map r4 = LJII(r10, r7, r11)
            java.lang.String r3 = r4.toString()
            kotlin.jvm.functions.Function4<? super java.lang.Integer, ? super java.lang.String, ? super java.lang.String, ? super java.lang.Throwable, kotlin.Unit> r2 = com.bytedance.forest.utils.LogUtils.LIZ
            r0 = 4
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            if (r2 == 0) goto L15
            r0 = 0
            r2.invoke(r1, r6, r3, r0)
        L15:
            java.lang.String r5 = "Forest_"
            if (r8 == 0) goto L53
            if (r9 == 0) goto L35
            int r0 = r10.length()     // Catch: java.lang.Throwable -> L47
            if (r0 <= 0) goto L35
            if (r11 == 0) goto L35
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> L47
            r0.append(r5)     // Catch: java.lang.Throwable -> L47
            r0.append(r6)     // Catch: java.lang.Throwable -> L47
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)     // Catch: java.lang.Throwable -> L47
            r9.invoke(r1, r0, r4)     // Catch: java.lang.Throwable -> L47
            goto L53
        L35:
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> L47
            r0.append(r5)     // Catch: java.lang.Throwable -> L47
            r0.append(r6)     // Catch: java.lang.Throwable -> L47
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)     // Catch: java.lang.Throwable -> L47
            com.ss.android.agilelogger.ALog.i(r0, r3)     // Catch: java.lang.Throwable -> L47
            goto L53
        L47:
            r4 = move-exception
            java.lang.String r3 = "c.b.for2.ut.LogUtils"
            java.lang.String r2 = "i"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        L53:
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r5)
            r0.append(r6)
            com.bytedance.memoryx.StringBuilderCache.release(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.forest.utils.LogUtils.LJFF(java.lang.String, java.lang.String, boolean, kotlin.jvm.functions.Function3, java.lang.String, java.util.Map):void");
    }

    public static int LIZJ(String str, String str2, Throwable th, boolean z, Function3 function3, String str3, Map map) {
        Map mapLJII = LJII(str3, str2, map);
        String string = mapLJII.toString();
        Function4<? super Integer, ? super String, ? super String, ? super Throwable, Unit> function4 = LIZ;
        if (function4 != null) {
            function4.invoke(6, str, string, th);
        }
        int i = 0;
        if (z) {
            if (function3 != null) {
                try {
                    if (str3.length() > 0 && map != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Forest_");
                        sb.append(str);
                        function3.invoke(6, StringBuilderCache.release(sb), mapLJII);
                        return 1;
                    }
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.for2.ut.LogUtils", "e", "java/lang/Throwable", ProfileManager.VERSION);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Forest_");
                    sb2.append(str);
                    StringBuilderCache.release(sb2);
                    return i;
                }
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("Forest_");
            sb3.append(str);
            ALog.e(StringBuilderCache.release(sb3), string, th);
            i = 1;
            return 1;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("Forest_");
        sb4.append(str);
        StringBuilderCache.release(sb4);
        return 0;
    }
}
