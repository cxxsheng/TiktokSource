package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("friends_daily_publish_page_support_permission_dialog_subtitle")
/* loaded from: classes.dex */
public final class FriendsDailyPublishPageSupportPermissionDialogSubtitle {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((FriendsDailyPublishPageSupportPermissionDialogSubtitle$text$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.experiment.FriendsDailyPublishPageSupportPermissionDialogSubtitle$text$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            return ABManager.getInstance().getStringValue(true, "friends_daily_publish_page_support_permission_dialog_subtitle", 31744, "以下可见权限设置只对发作品生效");
        }
    });
}
