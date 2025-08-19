package com.ss.android.ugc.aweme.bizlogic.login.otherprofile;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("user_detail_login_guide_alert_title")
/* loaded from: classes.dex */
public final class OtherProfileLoginGuideDialogTitle {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((OtherProfileLoginGuideDialogTitle$value$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.bizlogic.login.otherprofile.OtherProfileLoginGuideDialogTitle$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            return SettingsManager.getInstance().getStringValue("user_detail_login_guide_alert_title", "登录查看更多内容");
        }
    });
}
