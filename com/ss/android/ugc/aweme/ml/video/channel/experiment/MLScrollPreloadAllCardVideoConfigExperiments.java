package com.ss.android.ugc.aweme.ml.video.channel.experiment;

import X.C1B6U;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;

@ABKey("ml_scroll_preload_all_card_video_config")
/* loaded from: classes42.dex */
public final class MLScrollPreloadAllCardVideoConfigExperiments {

    @Group(isDefault = true, value = "线上对照")
    public static final C1B6U LIZ = new C1B6U();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(434));

    public static C1B6U LIZ() {
        return (C1B6U) LIZIZ.getValue();
    }
}
