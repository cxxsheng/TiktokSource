package com.bytedance.scx.utils;

import X.C12SJ;
import X.C19802412Tb;
import android.util.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scx.engine.sc.ipc.SCXMainIpcProvider;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class SCXMonitor {
    public static C12SJ LIZ;
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(288));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(96));

    @JvmStatic
    public static final void LIZJ(JSONObject data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (((Boolean) LIZJ.getValue()).booleanValue()) {
            C12SJ c12sj = LIZ;
            if (c12sj != null) {
                c12sj.LIZJ(data);
                return;
            }
            return;
        }
        ((SCXMainIpcProvider) LIZIZ.getValue()).monitorTimeStatistics(data);
    }

    @JvmStatic
    public static final void LIZIZ(String scene, Throwable th) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        LIZ(scene, Log.getStackTraceString(th));
    }

    @JvmStatic
    public static final void LIZ(String scene, String str) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("monitorException, scene:");
        sb.append(scene);
        sb.append(", detail:");
        sb.append(str);
        C19802412Tb.LIZIZ("SCXMonitor", StringBuilderCache.release(sb));
        if (((Boolean) LIZJ.getValue()).booleanValue()) {
            C12SJ c12sj = LIZ;
            if (c12sj != null) {
                c12sj.LIZIZ(scene, str);
                return;
            }
            return;
        }
        SCXMainIpcProvider sCXMainIpcProvider = (SCXMainIpcProvider) LIZIZ.getValue();
        if (sCXMainIpcProvider == null) {
            return;
        }
        sCXMainIpcProvider.monitorException(scene, str);
    }
}
