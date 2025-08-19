package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("feed_ad_webView_preload_delay_seconds")
/* loaded from: classes.dex */
public final class FeedAdLandPagePreloadDelaySeconds {

    @Group(isDefault = true)
    public static final int DEFAULT = 0;
    public static final FeedAdLandPagePreloadDelaySeconds INSTANCE = new FeedAdLandPagePreloadDelaySeconds();
    public static final Lazy delaySeconds$delegate = LazyKt__LazyJVMKt.lazy((FeedAdLandPagePreloadDelaySeconds$delaySeconds$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.setting.FeedAdLandPagePreloadDelaySeconds$delaySeconds$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            return Integer.valueOf(ABManager.getInstance().getIntValue(true, "feed_ad_webView_preload_delay_seconds", 31744, 0));
        }
    });

    public final int getDEFAULT() {
        return DEFAULT;
    }

    public final int getDelaySeconds() {
        return ((Number) delaySeconds$delegate.getValue()).intValue();
    }
}
