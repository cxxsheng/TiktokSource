package com.ss.android.ugc.aweme.setting.search.registry.notification;

import X.AbstractC777402u1;
import X.C03BS;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.setting.ab.PushSettingFriendOnlinePushConfig;
import com.ss.android.ugc.aweme.setting.ab.PushSettingFriendOnlinePushSettings;
import com.ss.android.ugc.aweme.story2.NoticeSettingsPagePushFriendOnlineItemTextConfig;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ItemPushFriendOnlineRegistry extends AbstractC777402u1 {
    public static volatile ItemPushFriendOnlineRegistry LIZLLL;
    public final String LIZIZ = "item_push_friend_online";
    public final String LIZJ = "friend_online_push";

    public static ItemPushFriendOnlineRegistry LJI() {
        if (LIZLLL == null) {
            synchronized (ItemPushFriendOnlineRegistry.class) {
                if (LIZLLL == null) {
                    LIZLLL = new ItemPushFriendOnlineRegistry();
                }
            }
        }
        return LIZLLL;
    }

    @Override // X.AbstractC768402sZ, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String LIZLLL() {
        return this.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getId() {
        return this.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getTitle() {
        String str = (String) NoticeSettingsPagePushFriendOnlineItemTextConfig.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(str, "<get-innerValue>(...)");
        if (str.length() == 0) {
            return C03BS.LIZ(R.string.__res_0x7f117ec1);
        }
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [T, java.lang.Boolean] */
    @Override // X.AbstractC768402sZ, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final boolean LIZIZ() {
        boolean awemeEnable;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            if (IMProxy.get().isImReduction()) {
                awemeEnable = false;
            } else {
                awemeEnable = ((PushSettingFriendOnlinePushConfig) PushSettingFriendOnlinePushSettings.LIZIZ.getValue()).getAwemeEnable();
            }
            callResult.value = Boolean.valueOf(awemeEnable);
        }
        return ((Boolean) callScope.getCallResult().value).booleanValue();
    }
}
