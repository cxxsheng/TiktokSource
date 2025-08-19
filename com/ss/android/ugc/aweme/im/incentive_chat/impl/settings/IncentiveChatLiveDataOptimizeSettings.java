package com.ss.android.ugc.aweme.im.incentive_chat.impl.settings;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("im_incentive_chat_livedata_optimize")
/* loaded from: classes.dex */
public final class IncentiveChatLiveDataOptimizeSettings {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((IncentiveChatLiveDataOptimizeSettings$value$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.im.incentive_chat.impl.settings.IncentiveChatLiveDataOptimizeSettings$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            Object objCreateFailure;
            Lazy lazy = IncentiveChatLiveDataOptimizeSettings.LIZ;
            try {
                objCreateFailure = Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("im_incentive_chat_livedata_optimize", true));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.incentive_chat.im.set1.IncentiveChatLiveDataOptimizeSettings$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                Lazy lazy2 = IncentiveChatLiveDataOptimizeSettings.LIZ;
                objCreateFailure = Boolean.TRUE;
            }
            return (Boolean) objCreateFailure;
        }
    });

    public static boolean LIZ() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }
}
