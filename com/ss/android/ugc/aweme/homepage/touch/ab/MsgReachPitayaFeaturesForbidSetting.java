package com.ss.android.ugc.aweme.homepage.touch.ab;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;

@SettingsKey("inner_data_pitaya_forbid")
/* loaded from: classes.dex */
public final class MsgReachPitayaFeaturesForbidSetting {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.homepage.touch.ab.MsgReachPitayaFeaturesForbidSetting$forbid$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean booleanValue = false;
            try {
                booleanValue = SettingsManager.getInstance().getBooleanValue("inner_data_pitaya_forbid", false);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.tou.ab.MsgReachPitayaFeaturesForbidSetting$forbid$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                Lazy lazy = MsgReachPitayaFeaturesForbidSetting.LIZ;
            }
            return Boolean.valueOf(booleanValue);
        }
    });
}
