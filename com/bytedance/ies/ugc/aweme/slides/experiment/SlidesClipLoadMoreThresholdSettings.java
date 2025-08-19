package com.bytedance.ies.ugc.aweme.slides.experiment;

import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;

@SettingsKey("familiar_clips_load_more_threshold")
/* loaded from: classes28.dex */
public final class SlidesClipLoadMoreThresholdSettings {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(56));

    public static int LIZ() {
        return ((Number) LIZ.getValue()).intValue();
    }
}
