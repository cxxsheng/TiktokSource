package com.ss.android.ugc.aweme.im.service.experiment;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("feed_recommend_switch_text")
/* loaded from: classes.dex */
public final class FeedRecommendShareSwitchConfig {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((FeedRecommendShareSwitchConfig$text$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.im.service.experiment.FeedRecommendShareSwitchConfig$text$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            String stringValue = SettingsManager.getInstance().getStringValue("feed_recommend_switch_text", "播放视频时推荐分享给朋友");
            if (stringValue == null) {
                return "播放视频时推荐分享给朋友";
            }
            return stringValue;
        }
    });
}
