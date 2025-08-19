package com.ss.android.ugc.aweme.experiment;

import X.C01LY;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("gecko_low_space_down_white_list")
/* loaded from: classes.dex */
public final class GeckoLowSpaceDownWhiteList {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((GeckoLowSpaceDownWhiteList$value$2) new Function0<C01LY>() { // from class: com.ss.android.ugc.aweme.experiment.GeckoLowSpaceDownWhiteList$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C01LY invoke() {
            try {
                return (C01LY) SettingsManager.getInstance().getValue("gecko_low_space_down_white_list", C01LY.class);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ex.GeckoLowSpaceDownWhiteList$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                return null;
            }
        }
    });
}
