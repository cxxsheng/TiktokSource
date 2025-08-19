package com.ss.android.ugc.aweme.im.sdk.abtest;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.awemepaas_adapt.DefaultMessageTabFlavorService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;

@ABKey("im_fold_chatlist_xcount")
/* loaded from: classes31.dex */
public final class AbTestSessionFoldExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(435));
    public static final boolean LIZIZ;
    public static final int LIZJ;

    public static int LIZ() {
        return ((Number) LIZ.getValue()).intValue();
    }

    static {
        boolean z;
        if (LIZ() > 0) {
            z = true;
        } else {
            z = false;
        }
        LIZIZ = z;
        DefaultMessageTabFlavorService.LJIJI().LJIIJJI();
        LIZJ = 20;
    }
}
