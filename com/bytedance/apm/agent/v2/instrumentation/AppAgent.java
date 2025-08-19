package com.bytedance.apm.agent.v2.instrumentation;

import X.C1286370jTE;
import android.text.TextUtils;
import com.bytedance.apm.ApmContext;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes21.dex */
public class AppAgent {
    public static long LIZ;
    public static long LIZIZ;
    public static long LIZJ;
    public static long LIZLLL;
    public static long LJ;

    public static void onTrace(String str, boolean z) {
        if (TextUtils.equals(str, "<init>")) {
            if (z) {
                LIZ = System.currentTimeMillis();
                return;
            } else {
                LIZIZ = System.currentTimeMillis();
                return;
            }
        }
        if (TextUtils.equals(str, "attachBaseContext")) {
            if (z) {
                LIZJ = System.currentTimeMillis();
                return;
            } else {
                LIZLLL = System.currentTimeMillis();
                return;
            }
        }
        if (!TextUtils.equals(str, "onCreate")) {
            return;
        }
        if (z) {
            LJ = System.currentTimeMillis();
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = LIZ;
        long j2 = LIZIZ;
        long j3 = LIZJ;
        long j4 = LIZLLL;
        long j5 = LJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("assignAppTime: ");
        sb.append(C1286370jTE.LJFF);
        StringBuilderCache.release(sb);
        ApmContext.isDebugMode();
        C1286370jTE.LIZ = j;
        C1286370jTE.LIZIZ = j2;
        C1286370jTE.LIZJ = j3;
        C1286370jTE.LIZLLL = j4;
        C1286370jTE.LJ = j5;
        C1286370jTE.LJFF = jCurrentTimeMillis;
        ApmContext.setAppLaunchStartTimestamp(j);
    }
}
