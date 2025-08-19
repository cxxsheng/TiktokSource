package com.ss.android.ugc.aweme.account.business.settings;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("account_jump_to_douyin_url")
/* loaded from: classes.dex */
public final class AccountJumpToDouyinUrlSettings {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((AccountJumpToDouyinUrlSettings$value$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.account.business.settings.AccountJumpToDouyinUrlSettings$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            return SettingsManager.getInstance().getStringValue("account_jump_to_douyin_url", "https://z.douyin.com/TQB2");
        }
    });
}
