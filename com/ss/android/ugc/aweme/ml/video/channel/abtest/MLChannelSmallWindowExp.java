package com.ss.android.ugc.aweme.ml.video.channel.abtest;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;

@ABKey("homepage_mediumvideo_window_play_style")
/* loaded from: classes37.dex */
public final class MLChannelSmallWindowExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(498));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(499));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(LivePhotoEditExperiments.DEFAULT));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(501));

    public static int LIZ() {
        return ((Number) LIZLLL.getValue()).intValue();
    }
}
