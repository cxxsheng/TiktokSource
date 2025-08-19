package com.ss.android.ugc.aweme.ab;

import X.C087A;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.Intrinsics;

@ABKey("slide_degree_opt")
/* loaded from: classes45.dex */
public final class SlideDegreeOpt {
    public static final SlideDegreeOpt LIZ = new SlideDegreeOpt();

    @Group(english = "open", isDefault = true, value = "默认滑动范围90度")
    public static final C087A[] LIZIZ;
    public static final Lazy LIZJ;
    public static final int LIZLLL;

    static {
        C087A c087a = new C087A();
        c087a.LIZLLL("all");
        C087A[] c087aArr = {c087a};
        LIZIZ = c087aArr;
        C087A c087a2 = new C087A();
        c087a2.LIZLLL("homepage_hot");
        c087a2.LJ(0);
        c087a2.LJFF(new float[]{1.0f, 0.8f, 0.5f, 1.0f});
        C087A c087a3 = new C087A();
        c087a3.LIZLLL("all");
        c087a3.LIZJ();
        c087a3.LJ(-1);
        c087a3.LJFF(new float[]{1.0f, 0.6f, 0.4f, 0.6f});
        C087A c087a4 = new C087A();
        c087a4.LIZLLL("all");
        c087a4.LJFF(new float[]{1.0f, 0.6f, 0.7f, 0.3f});
        LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(157));
        Intrinsics.checkNotNull(c087aArr[0].LIZ());
        LIZLLL = 1;
    }
}
