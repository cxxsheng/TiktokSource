package com.ss.android.ugc.aweme.im.sdk.monitor;

import X.C1866710yZG;
import android.os.SystemClock;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;

/* loaded from: classes31.dex */
public final class ImMemoryMonitor {
    public static int LIZ;
    public static int LIZIZ;
    public static long LIZJ;
    public static long LIZLLL;
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS334S0000000_36.get$arr$(599));

    public static long LIZIZ() {
        long jUptimeMillis = SystemClock.uptimeMillis();
        Lazy lazy = LJ;
        long jFreeMemory = ((Runtime) lazy.getValue()).totalMemory() - ((Runtime) lazy.getValue()).freeMemory();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("calculation time cost: ");
        sb.append(SystemClock.uptimeMillis() - jUptimeMillis);
        IMLog.LIZ(StringBuilderCache.release(sb));
        return jFreeMemory;
    }

    @JvmStatic
    public static final void LIZ(int i, int i2) {
        if (LIZLLL <= 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("memoryBeforeEnterChat=");
            sb.append(LIZLLL);
            IMLog.i(StringBuilderCache.release(sb));
            return;
        }
        long jCurrentTimeMillis = (System.currentTimeMillis() - PlatformAbility.LIZIZ.getBootLog().LIZIZ()) / 1000;
        long jLIZIZ = LIZIZ();
        long j = jLIZIZ - LIZLLL;
        LIZLLL = 0L;
        int i3 = LIZIZ + 1;
        LIZIZ = i3;
        C1866710yZG.LJFF("im_memory_stat", MapsKt__MapsKt.mapOf(TuplesKt.to(Scene.SCENE_SERVICE, "enter_chat"), TuplesKt.to("app_uptime_sec", String.valueOf(jCurrentTimeMillis)), TuplesKt.to("used_memory", String.valueOf(jLIZIZ)), TuplesKt.to("delta_memory", String.valueOf(j)), TuplesKt.to("count", String.valueOf(i3)), TuplesKt.to("msg_count", String.valueOf(i)), TuplesKt.to("chat_type", String.valueOf(i2))));
    }
}
