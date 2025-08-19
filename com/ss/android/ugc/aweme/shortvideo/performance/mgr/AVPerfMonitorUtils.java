package com.ss.android.ugc.aweme.shortvideo.performance.mgr;

import X.C2268221DjV;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.performance.entity.AVPerfMonitorConfig;
import com.ss.android.ugc.aweme.shortvideo.performance.entity.AVPerfMonitorSwitch;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class AVPerfMonitorUtils {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(844));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(845));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(846));

    public static Context LIZIZ() {
        Application applicationLIZIZ = C2268221DjV.LIZIZ();
        if (applicationLIZIZ != null) {
            return applicationLIZIZ;
        }
        Activity topActivity = ActivityStack.getTopActivity();
        if (topActivity != null) {
            return topActivity.getApplicationContext();
        }
        return null;
    }

    public static boolean LIZJ() {
        if (((Boolean) AVPerformanceMonitorSwitch.LIZ.getValue()).booleanValue() && ((Number) LIZJ.getValue()).intValue() <= ((AVPerfMonitorConfig) LIZ.getValue()).getSampleRate()) {
            return true;
        }
        return false;
    }

    public static boolean LIZLLL(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        String[] strArr = AVPerformanceMonitorSceneList.LIZ;
        String[] strArr2 = (String[]) AVPerformanceMonitorSceneList.LIZIZ.getValue();
        if (strArr2 == null || strArr2.length == 0) {
            return false;
        }
        return ArraysKt___ArraysKt.contains(strArr2, scene);
    }

    public static void LJ(Function0 action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (((AVPerfMonitorSwitch) LIZIZ.getValue()).getEnableGPUPerf()) {
            action.invoke();
        }
    }

    public static String LIZ(String scene, String str) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (str != null && str.length() != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(scene);
            sb.append('-');
            sb.append(str);
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(scene);
        sb2.append("-null");
        return StringBuilderCache.release(sb2);
    }
}
