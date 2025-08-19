package com.ss.android.ugc.aweme.poi.anchor.ab;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;

@ABKey("video_channel_prefetch")
/* loaded from: classes33.dex */
public final class PoiVideoChannelPrefetch {
    public static final Lazy LIZ;
    public static final int LIZIZ;

    static {
        int iIntValue;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(490));
        LIZ = lazy;
        Integer num = (Integer) lazy.getValue();
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        LIZIZ = iIntValue;
    }
}
