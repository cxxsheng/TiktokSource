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

@SettingsKey("im_incentive_notice_wallet_schema_append_params")
/* loaded from: classes.dex */
public final class IncentiveNoticeWalletSchemaAppendParams {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((IncentiveNoticeWalletSchemaAppendParams$value$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.im.incentive_chat.api.settings.IncentiveNoticeWalletSchemaAppendParams$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            Object objCreateFailure;
            Lazy lazy = IncentiveNoticeWalletSchemaAppendParams.LIZ;
            boolean zBooleanValue = true;
            try {
                objCreateFailure = Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("im_incentive_notice_wallet_schema_append_params", true));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.incentive_chat.api.set1.IncentiveNoticeWalletSchemaAppendParams$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            Boolean bool = (Boolean) objCreateFailure;
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                Lazy lazy2 = IncentiveNoticeWalletSchemaAppendParams.LIZ;
            }
            return Boolean.valueOf(zBooleanValue);
        }
    });
}
