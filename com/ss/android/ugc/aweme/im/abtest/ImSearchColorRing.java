package com.ss.android.ugc.aweme.im.abtest;

import X.C1863660yUL;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;

@ABKey("im_search_result_show_color_ring")
/* loaded from: classes31.dex */
public final class ImSearchColorRing {

    @Group(isDefault = true, value = "默认")
    public static final C1863660yUL LIZ = new C1863660yUL(false, false, false);
    public static final Lazy LIZIZ;
    public static final boolean LIZJ;
    public static final boolean LIZLLL;
    public static final boolean LJ;

    static {
        boolean z;
        boolean z2 = false;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS334S0000000_36.get$arr$(317));
        LIZIZ = lazy;
        LIZJ = ((C1863660yUL) lazy.getValue()).LIZ();
        if (((C1863660yUL) lazy.getValue()).LIZIZ() && ((C1863660yUL) lazy.getValue()).LIZ()) {
            z = true;
        } else {
            z = false;
        }
        LIZLLL = z;
        if (((C1863660yUL) lazy.getValue()).LIZLLL() && ((C1863660yUL) lazy.getValue()).LIZ()) {
            z2 = true;
        }
        LJ = z2;
    }
}
