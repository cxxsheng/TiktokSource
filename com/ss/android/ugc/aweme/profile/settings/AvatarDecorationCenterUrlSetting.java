package com.ss.android.ugc.aweme.profile.settings;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("avatar_decoration_center_url")
/* loaded from: classes.dex */
public final class AvatarDecorationCenterUrlSetting {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((AvatarDecorationCenterUrlSetting$url$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.profile.settings.AvatarDecorationCenterUrlSetting$url$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            Object objCreateFailure;
            try {
                objCreateFailure = SettingsManager.getInstance().getStringValue("avatar_decoration_center_url", "https://interactive.douyin.com/falcon/fe_douyin_ad_react/pages/avatar_decoration_square/index.html?hide_nav_bar=1&should_full_screen=1");
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.set1.AvatarDecorationCenterUrlSetting$url$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            String str = (String) objCreateFailure;
            if (str == null) {
                Lazy lazy = AvatarDecorationCenterUrlSetting.LIZ;
                return "https://interactive.douyin.com/falcon/fe_douyin_ad_react/pages/avatar_decoration_square/index.html?hide_nav_bar=1&should_full_screen=1";
            }
            return str;
        }
    });
}
