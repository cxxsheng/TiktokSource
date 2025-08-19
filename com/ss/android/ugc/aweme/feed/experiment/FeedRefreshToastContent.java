package com.ss.android.ugc.aweme.feed.experiment;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("feed_refresh_toast_content")
/* loaded from: classes.dex */
public final class FeedRefreshToastContent {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((FeedRefreshToastContent$config$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.feed.experiment.FeedRefreshToastContent$config$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            String stringValue = ABManager.getInstance().getStringValue(true, "feed_refresh_toast_content", 31744, "上滑可找回已看视频");
            if (!StringExtKt.isNotNullOrEmpty(stringValue)) {
                return "上滑可找回已看视频";
            }
            return stringValue;
        }
    });
}
