package com.ss.android.ugc.aweme.im.incentive_chat.impl.settings;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("im_incentive_approve_invite_opt")
/* loaded from: classes.dex */
public final class IMIncentiveApproveInviteOpt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((IMIncentiveApproveInviteOpt$value$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.im.incentive_chat.impl.settings.IMIncentiveApproveInviteOpt$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean booleanValue = true;
            try {
                booleanValue = SettingsManager.getInstance().getBooleanValue("im_incentive_approve_invite_opt", true);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.incentive_chat.im.set1.IMIncentiveApproveInviteOpt$value$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                Lazy lazy = IMIncentiveApproveInviteOpt.LIZ;
            }
            return Boolean.valueOf(booleanValue);
        }
    });
}
