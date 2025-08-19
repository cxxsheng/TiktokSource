package com.ss.android.ugc.aweme.feed.experiment;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("aweme_long_press_ad_experiences_schema")
/* loaded from: classes.dex */
public final class LongPressAdFeedbackUrlSettings {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((LongPressAdFeedbackUrlSettings$value$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.feed.experiment.LongPressAdFeedbackUrlSettings$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            String stringValue = SettingsManager.getInstance().getStringValue("aweme_long_press_ad_experiences_schema", "aweme://lynxview?hide_nav_bar=1&bundle=app/template.js&channel=fe_ad_lynx_feedback");
            Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
            return stringValue;
        }
    });
}
