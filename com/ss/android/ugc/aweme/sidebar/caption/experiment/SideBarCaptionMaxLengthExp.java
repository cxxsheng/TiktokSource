package com.ss.android.ugc.aweme.sidebar.caption.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;

@ABKey("homepage_leftsidebar_caption_bubble_width")
/* loaded from: classes45.dex */
public final class SideBarCaptionMaxLengthExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(927));

    public static float LIZ() {
        Lazy lazy = LIZ;
        if (((Number) lazy.getValue()).intValue() < 35) {
            return 0.35f;
        }
        if (((Number) lazy.getValue()).intValue() > 77) {
            return 0.77f;
        }
        return ((Number) lazy.getValue()).intValue() / 100.0f;
    }
}
