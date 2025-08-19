package com.ss.android.ugc.aweme.story2;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("push_setting_mutual_friends_online_item_key")
/* loaded from: classes.dex */
public final class NoticeSettingsPagePushFriendOnlineItemTextConfig {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((NoticeSettingsPagePushFriendOnlineItemTextConfig$innerValue$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.story2.NoticeSettingsPagePushFriendOnlineItemTextConfig$innerValue$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            return ABManager.getInstance().getStringValue(true, "push_setting_mutual_friends_online_item_key", 31744, "朋友上线通知");
        }
    });
}
