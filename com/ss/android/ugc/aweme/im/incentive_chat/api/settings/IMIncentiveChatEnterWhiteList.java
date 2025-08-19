package com.ss.android.ugc.aweme.im.incentive_chat.api.settings;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("im_incentive_chat_enter_white_list")
/* loaded from: classes.dex */
public final class IMIncentiveChatEnterWhiteList {

    @Group(isDefault = true, value = "默认配置")
    public static final String[] LIZ = {"dylite_task_page", "mango_social_huichang", "mango", "mango_activity"};
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((IMIncentiveChatEnterWhiteList$value$2) new Function0<String[]>() { // from class: com.ss.android.ugc.aweme.im.incentive_chat.api.settings.IMIncentiveChatEnterWhiteList$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String[] invoke() {
            Object objCreateFailure;
            String[] strArr = IMIncentiveChatEnterWhiteList.LIZ;
            try {
                SettingsManager settingsManager = SettingsManager.getInstance();
                objCreateFailure = IMIncentiveChatEnterWhiteList.LIZ;
                String[] strArr2 = (String[]) settingsManager.getValueSafely("im_incentive_chat_enter_white_list", String[].class, objCreateFailure);
                if (strArr2 != null) {
                    objCreateFailure = strArr2;
                }
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.incentive_chat.api.set1.IMIncentiveChatEnterWhiteList$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            String[] strArr3 = (String[]) objCreateFailure;
            if (strArr3 == null) {
                return IMIncentiveChatEnterWhiteList.LIZ;
            }
            return strArr3;
        }
    });
}
