package com.ss.android.ugc.aweme.shortvideo.publish;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ugc.clientai.core.api.SmartService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;

@SettingsKey("smart_compile_model_v2")
/* loaded from: classes11.dex */
public final class SmartCompileModelSetting {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(838));

    @JvmStatic
    public static final void LIZIZ() {
        SmartService smartService = (SmartService) LIZ.getValue();
        if (smartService != null) {
            smartService.LJIIIZ();
        }
    }

    public static SmartCompileModel LIZ() {
        try {
            return (SmartCompileModel) SettingsManager.getInstance().getValue("smart_compile_model_v2", SmartCompileModel.class);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.pu.sma60", "gsmacom4mod", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return null;
        }
    }
}
