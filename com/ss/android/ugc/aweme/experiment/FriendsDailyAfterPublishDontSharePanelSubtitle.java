package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("friends_daily_after_publish_dont_share_panel_subtitle")
/* loaded from: classes.dex */
public final class FriendsDailyAfterPublishDontSharePanelSubtitle {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((FriendsDailyAfterPublishDontSharePanelSubtitle$text$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.experiment.FriendsDailyAfterPublishDontSharePanelSubtitle$text$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            return ABManager.getInstance().getStringValue(true, "friends_daily_after_publish_dont_share_panel_subtitle", 31744, "选中的互关朋友不可见");
        }
    });
}
