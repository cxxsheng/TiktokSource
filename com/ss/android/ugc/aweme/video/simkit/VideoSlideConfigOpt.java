package com.ss.android.ugc.aweme.video.simkit;

import Y.ACallableS427S0100000_40;
import bolts.Task;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;
import kotlin.jvm.internal.Intrinsics;

@ABKey("video_slide_config_opt")
/* loaded from: classes37.dex */
public final class VideoSlideConfigOpt {
    public static VideoSmartSlideConfig LIZ;

    static {
        AFLambdaS339S0000000_41 block = AFLambdaS339S0000000_41.get$arr$(683);
        Intrinsics.checkNotNullParameter(block, "block");
        Task.callInBackground(new ACallableS427S0100000_40((Function0) block, 32));
    }
}
