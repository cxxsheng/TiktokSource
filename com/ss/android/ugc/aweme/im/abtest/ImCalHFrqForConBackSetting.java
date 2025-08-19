package com.ss.android.ugc.aweme.im.abtest;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("im_cal_h_frq_for_con_back")
/* loaded from: classes.dex */
public final class ImCalHFrqForConBackSetting {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((ImCalHFrqForConBackSetting$config$2) new Function0<Long>() { // from class: com.ss.android.ugc.aweme.im.abtest.ImCalHFrqForConBackSetting$config$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Long invoke() {
            long longValue = 200;
            try {
                longValue = SettingsManager.getInstance().getLongValue("im_cal_h_frq_for_con_back", 200L);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.ab.ImCalHFrqForConBackSetting$config$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                Lazy lazy = ImCalHFrqForConBackSetting.LIZ;
            }
            return Long.valueOf(longValue);
        }
    });
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((ImCalHFrqForConBackSetting$frqMills$2) new Function0<Long>() { // from class: com.ss.android.ugc.aweme.im.abtest.ImCalHFrqForConBackSetting$frqMills$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Long invoke() {
            Lazy lazy = ImCalHFrqForConBackSetting.LIZ;
            return Long.valueOf(((Number) ImCalHFrqForConBackSetting.LIZ.getValue()).longValue());
        }
    });
}
