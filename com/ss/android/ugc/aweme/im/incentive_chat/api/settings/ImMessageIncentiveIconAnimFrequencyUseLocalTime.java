package com.ss.android.ugc.aweme.im.incentive_chat.api.settings;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("im_message_incentive_icon_anim_frequency_use_local_time")
/* loaded from: classes.dex */
public final class ImMessageIncentiveIconAnimFrequencyUseLocalTime {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((ImMessageIncentiveIconAnimFrequencyUseLocalTime$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.im.incentive_chat.api.settings.ImMessageIncentiveIconAnimFrequencyUseLocalTime$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            Object objCreateFailure;
            try {
                objCreateFailure = Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("im_message_incentive_icon_anim_frequency_use_local_time", false));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.incentive_chat.api.set1.ImMessageIncentiveIconAnimFrequencyUseLocalTime$enable$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Boolean bool = Boolean.FALSE;
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = bool;
            }
            return (Boolean) objCreateFailure;
        }
    });
}
