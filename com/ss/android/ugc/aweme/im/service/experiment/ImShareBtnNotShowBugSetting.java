package com.ss.android.ugc.aweme.im.service.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("im_share_btn_not_show_bug_setting")
/* loaded from: classes.dex */
public final class ImShareBtnNotShowBugSetting {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((ImShareBtnNotShowBugSetting$ENABLE$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.im.service.experiment.ImShareBtnNotShowBugSetting$ENABLE$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean booleanValue = true;
            try {
                booleanValue = SettingsManager.getInstance().getBooleanValue("im_share_btn_not_show_bug_setting", true);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.se.ex.ImShareBtnNotShowBugSetting$ENABLE$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                Lazy lazy = ImShareBtnNotShowBugSetting.LIZ;
            }
            return Boolean.valueOf(booleanValue);
        }
    });
}
