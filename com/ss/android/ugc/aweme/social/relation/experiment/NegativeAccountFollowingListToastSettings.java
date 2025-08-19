package com.ss.android.ugc.aweme.social.relation.experiment;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;

@SettingsKey("negative_account_follow_toast")
/* loaded from: classes.dex */
public final class NegativeAccountFollowingListToastSettings {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0<String>() { // from class: com.ss.android.ugc.aweme.social.relation.experiment.NegativeAccountFollowingListToastSettings$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            return SettingsManager.getInstance().getStringValue("negative_account_follow_toast", "你的账号存在风险行为，不可查看关注列表");
        }
    });
}
