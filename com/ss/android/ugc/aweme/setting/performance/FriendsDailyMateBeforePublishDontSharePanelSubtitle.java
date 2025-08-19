package com.ss.android.ugc.aweme.setting.performance;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("friends_daily_mate_before_publish_dont_share_panel_subtitle")
/* loaded from: classes.dex */
public final class FriendsDailyMateBeforePublishDontSharePanelSubtitle {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((FriendsDailyMateBeforePublishDontSharePanelSubtitle$text$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.setting.performance.FriendsDailyMateBeforePublishDontSharePanelSubtitle$text$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            return ABManager.getInstance().getStringValue(true, "friends_daily_mate_before_publish_dont_share_panel_subtitle", 31744, "选中的朋友不可见");
        }
    });
}
