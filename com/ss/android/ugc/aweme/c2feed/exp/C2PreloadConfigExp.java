package com.ss.android.ugc.aweme.c2feed.exp;

import X.C1B7L;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;

@ABKey("c2_preload_config")
/* loaded from: classes42.dex */
public final class C2PreloadConfigExp extends C2PreloadConfigExpCommon {
    public static final C2PreloadConfigExp LIZJ = new C2PreloadConfigExp();

    @Group(isDefault = true, value = "线上对照")
    public static final C1B7L LIZLLL = new C1B7L();
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(85));
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(75));
    public static final Lazy LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(73));
    public static final Lazy LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(86));
    public static final Lazy LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(87));
    public static final Lazy LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(84));
    public static final Lazy LJIIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(81));
    public static final Lazy LJIIJJI = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(80));
    public static final Lazy LJIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(72));
    public static final Lazy LJIILIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(76));
    public static final Lazy LJIILJJIL = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(74));
    public static final Lazy LJIILL = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(82));
    public static final Lazy LJIILLIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(83));
    public static final Lazy LJIIZILJ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(78));
    public static final Lazy LJIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(77));
    public static final Lazy LJIJI = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(79));

    public static C1B7L LJJ() {
        return (C1B7L) LJ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.c2feed.exp.C2PreloadConfigExpCommon, X.InterfaceC2204071B7y
    public final int LIZJ() {
        return ((Number) LJIILLIIL.getValue()).intValue();
    }

    @Override // com.ss.android.ugc.aweme.c2feed.exp.C2PreloadConfigExpCommon, X.InterfaceC2204071B7y
    public final int LIZLLL() {
        return ((Number) LJI.getValue()).intValue();
    }

    @Override // com.ss.android.ugc.aweme.c2feed.exp.C2PreloadConfigExpCommon, X.InterfaceC2204071B7y
    public final boolean LJFF() {
        return ((Boolean) LJIIIZ.getValue()).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.c2feed.exp.C2PreloadConfigExpCommon, X.InterfaceC2204071B7y
    public final int LJII() {
        return ((Number) LJIJ.getValue()).intValue();
    }

    @Override // com.ss.android.ugc.aweme.c2feed.exp.C2PreloadConfigExpCommon, X.InterfaceC2204071B7y
    public final long LJIIIIZZ() {
        return ((Number) LJIIIIZZ.getValue()).longValue();
    }

    @Override // com.ss.android.ugc.aweme.c2feed.exp.C2PreloadConfigExpCommon, X.InterfaceC2204071B7y
    public final String LJIIJ() {
        return (String) LJIIZILJ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.c2feed.exp.C2PreloadConfigExpCommon, X.InterfaceC2204071B7y
    public final boolean LJIILJJIL() {
        return ((Boolean) LJIIL.getValue()).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.c2feed.exp.C2PreloadConfigExpCommon, X.InterfaceC2204071B7y
    public final int LJIJ() {
        return ((Number) LJIIJ.getValue()).intValue();
    }

    @Override // com.ss.android.ugc.aweme.c2feed.exp.C2PreloadConfigExpCommon, X.InterfaceC2204071B7y
    public final int LJIJI() {
        return ((Number) LJII.getValue()).intValue();
    }

    @Override // com.ss.android.ugc.aweme.c2feed.exp.C2PreloadConfigExpCommon, X.InterfaceC2204071B7y
    public final float LJIJJ() {
        return ((Number) LJIJI.getValue()).floatValue();
    }

    @Override // com.ss.android.ugc.aweme.c2feed.exp.C2PreloadConfigExpCommon, X.InterfaceC2204071B7y
    public final boolean LJIJJLI() {
        return ((Boolean) LJIILL.getValue()).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.c2feed.exp.C2PreloadConfigExpCommon, X.InterfaceC2204071B7y
    public final boolean getEnable() {
        return ((Boolean) LJFF.getValue()).booleanValue();
    }
}
