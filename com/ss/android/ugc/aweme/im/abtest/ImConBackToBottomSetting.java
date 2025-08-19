package com.ss.android.ugc.aweme.im.abtest;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("im_delay_hide_bottom_tips_seconds")
/* loaded from: classes.dex */
public final class ImConBackToBottomSetting {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((ImConBackToBottomSetting$config$2) new Function0<Float>() { // from class: com.ss.android.ugc.aweme.im.abtest.ImConBackToBottomSetting$config$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Float invoke() {
            float floatValue = 3.0f;
            try {
                floatValue = SettingsManager.getInstance().getFloatValue("im_delay_hide_bottom_tips_seconds", 3.0f);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.ab.ImConBackToBottomSetting$config$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                Lazy lazy = ImConBackToBottomSetting.LIZ;
            }
            return Float.valueOf(floatValue);
        }
    });
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((ImConBackToBottomSetting$delayMills$2) new Function0<Long>() { // from class: com.ss.android.ugc.aweme.im.abtest.ImConBackToBottomSetting$delayMills$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Long invoke() {
            Lazy lazy = ImConBackToBottomSetting.LIZ;
            return Long.valueOf((long) (((Number) ImConBackToBottomSetting.LIZ.getValue()).floatValue() * 1000));
        }
    });
}
