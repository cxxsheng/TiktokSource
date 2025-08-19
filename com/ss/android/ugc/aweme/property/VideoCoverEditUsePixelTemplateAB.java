package com.ss.android.ugc.aweme.property;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;

@ABKey("video_cover_edit_use_pixel_template_style")
/* loaded from: classes24.dex */
public final class VideoCoverEditUsePixelTemplateAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(490));

    public static int LIZIZ() {
        return ((Number) LIZ.getValue()).intValue();
    }

    public static boolean LIZ() {
        if (LIZIZ() == 1 || LIZIZ() == 2 || LIZIZ() == 3) {
            return true;
        }
        return false;
    }
}
