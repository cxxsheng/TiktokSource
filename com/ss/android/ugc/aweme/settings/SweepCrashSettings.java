package com.ss.android.ugc.aweme.settings;

import X.C1988807jv;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("sweep_crash_report")
/* loaded from: classes45.dex */
public final class SweepCrashSettings {

    @Group(isDefault = true, value = "default")
    public static final C1988807jv LIZ = new C1988807jv(false);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(898));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(897));

    @JvmStatic
    public static final void LIZ() {
        C1988807jv c1988807jv;
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            c1988807jv = LIZ;
            C1988807jv c1988807jv2 = (C1988807jv) settingsManager.getValueSafely("sweep_crash_report", C1988807jv.class, c1988807jv);
            if (c1988807jv2 != null) {
                c1988807jv = c1988807jv2;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set1.swe2", "ucon", "java/lang/Exception", ProfileManager.VERSION);
            c1988807jv = LIZ;
        }
        Object value = LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ((Keva) value).storeBoolean("scs_enable_java_crash", c1988807jv.LIZ());
    }
}
