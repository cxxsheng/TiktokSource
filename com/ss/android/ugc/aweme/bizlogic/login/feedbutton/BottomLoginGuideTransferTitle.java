package com.ss.android.ugc.aweme.bizlogic.login.feedbutton;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("bottom_login_guide_transfer_title")
/* loaded from: classes.dex */
public final class BottomLoginGuideTransferTitle {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((BottomLoginGuideTransferTitle$config$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.bizlogic.login.feedbutton.BottomLoginGuideTransferTitle$config$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            String stringValue = SettingsManager.getInstance().getStringValue("bottom_login_guide_transfer_title", "登录后体验完整功能");
            Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
            return stringValue;
        }
    });
}
