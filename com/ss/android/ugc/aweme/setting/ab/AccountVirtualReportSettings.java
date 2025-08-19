package com.ss.android.ugc.aweme.setting.ab;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;

@SettingsKey("virtual_account_report_url")
/* loaded from: classes.dex */
public final class AccountVirtualReportSettings {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, new Function0<String>() { // from class: com.ss.android.ugc.aweme.setting.ab.AccountVirtualReportSettings$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            return SettingsManager.getInstance().getStringValue("virtual_account_report_url", "https://fe.amemv.com/falcon/account_react/pages/aigc/apply_detail/index.html?hide_nav_bar=1&should_full_screen=1&enter_from=account");
        }
    });
}
