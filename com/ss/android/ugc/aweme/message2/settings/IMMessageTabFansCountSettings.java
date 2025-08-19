package com.ss.android.ugc.aweme.message2.settings;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("im_message_tab_fans_count")
/* loaded from: classes.dex */
public final class IMMessageTabFansCountSettings {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((IMMessageTabFansCountSettings$value$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.message2.settings.IMMessageTabFansCountSettings$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            int intValue = 5000;
            try {
                intValue = SettingsManager.getInstance().getIntValue("im_message_tab_fans_count", 5000);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mes11.set1.IMMessageTabFansCountSettings$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                Lazy lazy = IMMessageTabFansCountSettings.LIZ;
            }
            return Integer.valueOf(intValue);
        }
    });
}
