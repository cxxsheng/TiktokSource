package com.bytedance.ies.ugc.aweme.commercialize.splash.ab;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("topview_logo_block_time_out")
/* loaded from: classes.dex */
public final class TopViewTimeOutDelaySettings {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((TopViewTimeOutDelaySettings$delayTime$2) new Function0<Integer>() { // from class: com.bytedance.ies.ugc.aweme.commercialize.splash.ab.TopViewTimeOutDelaySettings$delayTime$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            Object objCreateFailure;
            int iIntValue = Constants.ASSEMBLE_PUSH_RETRY_INTERVAL;
            try {
                objCreateFailure = Integer.valueOf(SettingsManager.getInstance().getIntValue("topview_logo_block_time_out", Constants.ASSEMBLE_PUSH_RETRY_INTERVAL));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.com1.spl.ab.TopViewTimeOutDelaySettings$delayTime$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            Integer num = (Integer) objCreateFailure;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                Lazy lazy = TopViewTimeOutDelaySettings.LIZ;
            }
            return Integer.valueOf(iIntValue);
        }
    });
}
