package com.ss.android.ugc.aweme.c2feed.exp;

import X.C1B83;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;

@ABKey("c2_db_refresh_optimize")
/* loaded from: classes42.dex */
public final class C2EnablePullToRefresh implements C1B83 {
    public static final C2EnablePullToRefresh LIZ = new C2EnablePullToRefresh();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(61));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(62));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(64));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(63));
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(65));
    public static final Lazy LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(66));

    public static int LJJ() {
        return ((Number) LJI.getValue()).intValue();
    }

    @Override // X.C1B83
    public final boolean LIZIZ() {
        return ((Boolean) LJ.getValue()).booleanValue();
    }

    @Override // X.C1B83
    public final boolean LJ() {
        return ((Boolean) LIZJ.getValue()).booleanValue();
    }

    @Override // X.C1B83
    public final boolean LJI() {
        return ((Boolean) LIZLLL.getValue()).booleanValue();
    }

    @Override // X.C1B83
    public final boolean LJIILLIIL() {
        return ((Boolean) LJFF.getValue()).booleanValue();
    }

    @Override // X.C1B83
    public final boolean getEnable() {
        return ((Boolean) LIZIZ.getValue()).booleanValue();
    }
}
