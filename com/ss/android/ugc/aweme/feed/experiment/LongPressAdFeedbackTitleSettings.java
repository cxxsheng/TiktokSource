package com.ss.android.ugc.aweme.feed.experiment;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("ad_new_long_press_evaluate_text")
/* loaded from: classes.dex */
public final class LongPressAdFeedbackTitleSettings {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((LongPressAdFeedbackTitleSettings$value$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.feed.experiment.LongPressAdFeedbackTitleSettings$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            String stringValue = SettingsManager.getInstance().getStringValue("ad_new_long_press_evaluate_text", "广告体验评价");
            Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
            return stringValue;
        }
    });
}
