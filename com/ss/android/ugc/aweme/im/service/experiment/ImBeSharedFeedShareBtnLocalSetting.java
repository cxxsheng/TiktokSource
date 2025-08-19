package com.ss.android.ugc.aweme.im.service.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("im_local_be_shared_share_btn_setting")
/* loaded from: classes.dex */
public final class ImBeSharedFeedShareBtnLocalSetting {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((ImBeSharedFeedShareBtnLocalSetting$VALUE$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.im.service.experiment.ImBeSharedFeedShareBtnLocalSetting$VALUE$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean booleanValue = false;
            try {
                booleanValue = SettingsManager.getInstance().getBooleanValue("im_local_be_shared_share_btn_setting", false);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.se.ex.ImBeSharedFeedShareBtnLocalSetting$VALUE$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                Lazy lazy = ImBeSharedFeedShareBtnLocalSetting.LIZ;
            }
            return Boolean.valueOf(booleanValue);
        }
    });
}
