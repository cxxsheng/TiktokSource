package com.bytedance.squirtle.security.sfw.monitor;

import X.C0GE1;
import X.C0GE2;
import X.C1235140i8b;
import X.C1235150i8c;
import X.C1235170i8e;
import X.C1235190i8g;
import X.C1235200i8h;
import X.C1235220i8j;
import X.C1236240iAN;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.squirtle.security.sfw.config.SfwUploadSettings;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class PerformanceMetrics {
    public static final C1235190i8g LIZ = SfwUploadSettings.LIZ().LJFF();

    public static void LIZ(C0GE2 c0ge2) {
        boolean z = C1236240iAN.LIZ;
        C1236240iAN.LIZJ(LIZ.LIZ(), "sec_flow_perf", new ALambdaS850S0100000_19(c0ge2, 94));
    }

    public static void LIZIZ(C1235140i8b c1235140i8b) {
        boolean z = C1236240iAN.LIZ;
        C1236240iAN.LIZJ(LIZ.LIZLLL(), "sec_flow_perf", new ALambdaS850S0100000_19(c1235140i8b, 95));
    }

    public static void LIZJ(C1235220i8j c1235220i8j) {
        boolean z = C1236240iAN.LIZ;
        C1236240iAN.LIZJ(LIZ.LIZJ(), "sec_flow_perf", new ALambdaS850S0100000_19(c1235220i8j, 96));
    }

    public static C1235200i8h LJ(Function0 function0) {
        return new C1235200i8h((System.nanoTime() - System.nanoTime()) / 1000, function0.invoke());
    }

    public static void LIZLLL(C0GE1 c0ge1, C1235170i8e c1235170i8e) {
        int i;
        AtomicInteger atomicInteger;
        c0ge1.LIZIZ(c1235170i8e.LIZ.LIZJ.get());
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            for (Map.Entry entry : ((ConcurrentHashMap) c1235170i8e.LIZIZ).entrySet()) {
                Object key = entry.getKey();
                Intrinsics.checkExpressionValueIsNotNull(key, "it.key");
                C1235150i8c c1235150i8c = (C1235150i8c) entry.getValue();
                if (c1235150i8c != null && (atomicInteger = c1235150i8c.LIZJ) != null) {
                    i = atomicInteger.get();
                } else {
                    i = 0;
                }
                linkedHashMap.put(key, Integer.valueOf(i));
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.squirtle.sec.sf.lab.LabelCacheAndProvider", "getChildSize", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        c0ge1.LIZLLL = linkedHashMap;
        boolean z = C1236240iAN.LIZ;
        C1236240iAN.LIZJ(LIZ.LIZIZ(), "sec_flow_perf", new ALambdaS850S0100000_19(c0ge1, 97));
    }
}
