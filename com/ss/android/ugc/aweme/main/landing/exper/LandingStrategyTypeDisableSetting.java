package com.ss.android.ugc.aweme.main.landing.exper;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.main.landing.LandingStrategyType;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("landing_strategy_type_disable")
/* loaded from: classes.dex */
public final class LandingStrategyTypeDisableSetting {

    @Group(isDefault = true, value = "default")
    public static final String[] LIZ = new String[0];
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((LandingStrategyTypeDisableSetting$disableList$2) new Function0<String[]>() { // from class: com.ss.android.ugc.aweme.main.landing.exper.LandingStrategyTypeDisableSetting$disableList$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String[] invoke() {
            String[] strArr;
            try {
                strArr = (String[]) SettingsManager.getInstance().getValueSafely("landing_strategy_type_disable", String[].class, LandingStrategyTypeDisableSetting.LIZ);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mai.lan2.exp16.LandingStrategyTypeDisableSetting$disableList$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                strArr = null;
            }
            if (strArr == null) {
                String[] strArr2 = LandingStrategyTypeDisableSetting.LIZ;
                return LandingStrategyTypeDisableSetting.LIZ;
            }
            return strArr;
        }
    });

    public static boolean LIZ(String strategyType) {
        Intrinsics.checkNotNullParameter(strategyType, "strategyType");
        if (Intrinsics.areEqual(strategyType, LandingStrategyType.HomePageBootLandingInterceptor.getType())) {
            return true;
        }
        return ArraysKt___ArraysKt.contains((String[]) LIZIZ.getValue(), strategyType);
    }
}
