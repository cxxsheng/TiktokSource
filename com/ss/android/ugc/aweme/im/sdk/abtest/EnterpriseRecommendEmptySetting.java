package com.ss.android.ugc.aweme.im.sdk.abtest;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("im_high_intention_recommend_empty_desc")
/* loaded from: classes.dex */
public final class EnterpriseRecommendEmptySetting {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((EnterpriseRecommendEmptySetting$value$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.im.sdk.abtest.EnterpriseRecommendEmptySetting$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            return SettingsManager.getInstance().getStringValue("im_high_intention_recommend_empty_desc", "当前短视频评论量过低\n发布更多视频可吸引用户评论~");
        }
    });
}
