package com.ss.android.ugc.aweme.c2page.common.c2_image.ab;

import X.C319830CYw;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;

@ABKey("fall_chunk_image_opt")
/* loaded from: classes53.dex */
public final class C2FallChunkImgOpt {
    public static final C2FallChunkImgOpt LIZ = new C2FallChunkImgOpt();

    @Group(isDefault = true, value = "默认")
    public static final C319830CYw LIZIZ = new C319830CYw(0);
    public static final Lazy LIZJ;
    public static final boolean LIZLLL;

    static {
        boolean z = true;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(727));
        LIZJ = lazy;
        Integer numLIZ = ((C319830CYw) lazy.getValue()).LIZ();
        if (numLIZ == null || numLIZ.intValue() != 1) {
            z = false;
        }
        LIZLLL = z;
    }
}
