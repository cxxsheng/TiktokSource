package com.ss.android.ugc.aweme.feed.search_picture.ab;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;

@ABKey("vision_search_image_longpress_priority")
/* loaded from: classes18.dex */
public final class VisionSearchImageLongpressPriorityExp {
    public static final Lazy LIZ;
    public static final boolean LIZIZ;
    public static final boolean LIZJ;

    static {
        boolean z;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(448));
        LIZ = lazy;
        boolean z2 = false;
        if (((Number) lazy.getValue()).intValue() != 0) {
            z = true;
        } else {
            z = false;
        }
        LIZIZ = z;
        if (((Number) lazy.getValue()).intValue() == 1) {
            z2 = true;
        }
        LIZJ = z2;
    }
}
