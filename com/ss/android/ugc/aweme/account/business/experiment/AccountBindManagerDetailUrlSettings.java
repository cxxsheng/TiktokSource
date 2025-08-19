package com.ss.android.ugc.aweme.account.business.experiment;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("bind_management_detail_url")
/* loaded from: classes.dex */
public final class AccountBindManagerDetailUrlSettings {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((AccountBindManagerDetailUrlSettings$value$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.account.business.experiment.AccountBindManagerDetailUrlSettings$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            return SettingsManager.getInstance().getStringValue("bind_management_detail_url", "https://api.amemv.com/ucenter_web/app/douyin/bind-management/bind-detail");
        }
    });
}
