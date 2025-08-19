package defpackage;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;

@ABKey("vision_search_slides_detail_position")
/* loaded from: classes18.dex */
public final class VisionSearchSlidesDetailPositionExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(1));
    public static final boolean LIZIZ;

    public static int LIZ() {
        return ((Number) LIZ.getValue()).intValue();
    }

    static {
        boolean z = true;
        if (LIZ() != 1) {
            z = false;
        }
        LIZIZ = z;
    }
}
