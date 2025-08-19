package com.ss.android.ugc.aweme.im.sdk.abtest;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;

@ABKey("im_nearby_ear_play_audio_v2")
/* loaded from: classes31.dex */
public final class ImNearByEarPlayAudioOpt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(485));

    public static boolean LIZ() {
        if (((Number) LIZ.getValue()).intValue() == 1) {
            return true;
        }
        return false;
    }
}
