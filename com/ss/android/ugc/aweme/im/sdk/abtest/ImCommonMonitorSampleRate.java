package com.ss.android.ugc.aweme.im.sdk.abtest;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("im_common_monitor_config")
/* loaded from: classes12.dex */
public final class ImCommonMonitorSampleRate {
    public static final ImCommonMonitorSampleRate LIZ = new ImCommonMonitorSampleRate();

    @Group
    public static final ImCommonMonitorConfig LIZIZ = new ImCommonMonitorConfig(false, null);
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(606));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(605));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(604));

    @JvmStatic
    public static final boolean LIZ(float f, String event) {
        Intrinsics.checkNotNullParameter(event, "event");
        LIZ.getClass();
        if (!((Boolean) LJ.getValue()).booleanValue()) {
            IMLog.LIZIZ("ImCommonMonitorSampleRate", "enableReport, disable report.");
            return false;
        }
        Lazy lazy = LIZLLL;
        if (((HashMap) lazy.getValue()).isEmpty()) {
            IMLog.LIZIZ("ImCommonMonitorSampleRate", "enableReport, rate map is empty.");
            return false;
        }
        Float fValueOf = (Float) ((HashMap) lazy.getValue()).get(event);
        if (fValueOf == null || fValueOf.floatValue() < 0.0f) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sampleRate: ");
            sb.append(fValueOf);
            sb.append(", defaultRate: ");
            sb.append(f);
            IMLog.LIZIZ("ImCommonMonitorSampleRate", StringBuilderCache.release(sb));
            fValueOf = Float.valueOf(f);
        }
        if (fValueOf.floatValue() <= 0.0f) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("enable report, disable report, sampleRate: ");
            sb2.append(fValueOf);
            IMLog.LIZIZ("ImCommonMonitorSampleRate", StringBuilderCache.release(sb2));
            return false;
        }
        if (fValueOf.floatValue() >= 1.0f) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("enableReport, event: ");
            sb3.append(event);
            sb3.append(", sampleRate: ");
            sb3.append(fValueOf);
            IMLog.LIZIZ("ImCommonMonitorSampleRate", StringBuilderCache.release(sb3));
            return true;
        }
        if (System.currentTimeMillis() % ((long) (1 / fValueOf.floatValue())) != 1) {
            return false;
        }
        return true;
    }
}
