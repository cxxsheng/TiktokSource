package com.bytedance.creativex.recorder.gesture;

import X.AbstractC707570RiS;
import X.C689050Qtg;
import X.C698220RKf;
import X.C707530RiO;
import X.C707540RiP;
import X.C707630RiY;
import X.InterfaceC707610RiW;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class GestureSortImpl implements InterfaceC707610RiW {
    public static final C698220RKf LJIIIIZZ = new C698220RKf(false, false);
    public final C707540RiP LIZ;
    public final List<C689050Qtg> LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final Lazy LJII;

    @Override // X.InterfaceC707610RiW
    public final void clearCache() {
        ((C707630RiY) this.LIZJ.getValue()).LIZIZ = null;
        ((C707630RiY) this.LIZLLL.getValue()).LIZIZ = null;
        ((C707630RiY) this.LJ.getValue()).LIZIZ = null;
        ((C707630RiY) this.LJFF.getValue()).LIZIZ = null;
        ((C707630RiY) this.LJI.getValue()).LIZIZ = null;
        ((C707630RiY) this.LJII.getValue()).LIZIZ = null;
    }

    @Override // X.InterfaceC707610RiW
    public final List<AbstractC707570RiS> LIZ(List<? extends AbstractC707570RiS> list) {
        C698220RKf c698220RKfLIZIZ;
        Intrinsics.checkNotNullParameter(list, "list");
        List<String> listLIZLLL = this.LIZ.LIZLLL();
        C707530RiO c707530RiOLJI = this.LIZ.LJI();
        if (c707530RiOLJI == null || (c698220RKfLIZIZ = c707530RiOLJI.LIZIZ()) == null) {
            c698220RKfLIZIZ = LJIIIIZZ;
        }
        return LJIIIZ(listLIZLLL, list, c698220RKfLIZIZ, "drag");
    }

    @Override // X.InterfaceC707610RiW
    public final List<AbstractC707570RiS> LIZIZ(List<? extends AbstractC707570RiS> list) {
        C698220RKf c698220RKfLJFF;
        Intrinsics.checkNotNullParameter(list, "list");
        List<String> listLJIILIIL = this.LIZ.LJIILIIL();
        C707530RiO c707530RiOLJI = this.LIZ.LJI();
        if (c707530RiOLJI == null || (c698220RKfLJFF = c707530RiOLJI.LJFF()) == null) {
            c698220RKfLJFF = LJIIIIZZ;
        }
        return LJIIIZ(listLJIILIIL, list, c698220RKfLJFF, "tap");
    }

    @Override // X.InterfaceC707610RiW
    public final List<AbstractC707570RiS> LIZJ(List<? extends AbstractC707570RiS> list) {
        C698220RKf c698220RKfLIZ;
        Intrinsics.checkNotNullParameter(list, "list");
        List<String> listLIZ = this.LIZ.LIZ();
        C707530RiO c707530RiOLJI = this.LIZ.LJI();
        if (c707530RiOLJI == null || (c698220RKfLIZ = c707530RiOLJI.LIZ()) == null) {
            c698220RKfLIZ = LJIIIIZZ;
        }
        return LJIIIZ(listLIZ, list, c698220RKfLIZ, "double_tap");
    }

    @Override // X.InterfaceC707610RiW
    public final List<AbstractC707570RiS> LIZLLL(List<? extends AbstractC707570RiS> list) {
        C698220RKf c698220RKfLJ;
        Intrinsics.checkNotNullParameter(list, "list");
        List<String> listLJIIJJI = this.LIZ.LJIIJJI();
        C707530RiO c707530RiOLJI = this.LIZ.LJI();
        if (c707530RiOLJI == null || (c698220RKfLJ = c707530RiOLJI.LJ()) == null) {
            c698220RKfLJ = LJIIIIZZ;
        }
        return LJIIIZ(listLJIIJJI, list, c698220RKfLJ, "pinch");
    }

    @Override // X.InterfaceC707610RiW
    public final List<AbstractC707570RiS> LJ(List<? extends AbstractC707570RiS> list) {
        C698220RKf c698220RKfLIZIZ;
        Intrinsics.checkNotNullParameter(list, "list");
        List<String> listLIZJ = this.LIZ.LIZJ();
        C707530RiO c707530RiOLJI = this.LIZ.LJI();
        if (c707530RiOLJI == null || (c698220RKfLIZIZ = c707530RiOLJI.LIZIZ()) == null) {
            c698220RKfLIZIZ = LJIIIIZZ;
        }
        return LJIIIZ(listLIZJ, list, c698220RKfLIZIZ, "drag");
    }

    @Override // X.InterfaceC707610RiW
    public final List<AbstractC707570RiS> LJFF(List<? extends AbstractC707570RiS> list) {
        C698220RKf c698220RKfLIZLLL;
        Intrinsics.checkNotNullParameter(list, "list");
        List<String> listLJIIL = this.LIZ.LJIIL();
        C707530RiO c707530RiOLJI = this.LIZ.LJI();
        if (c707530RiOLJI == null || (c698220RKfLIZLLL = c707530RiOLJI.LIZLLL()) == null) {
            c698220RKfLIZLLL = LJIIIIZZ;
        }
        return LJIIIZ(listLJIIL, list, c698220RKfLIZLLL, "rotate");
    }

    @Override // X.InterfaceC707610RiW
    public final List<AbstractC707570RiS> LJI(List<? extends AbstractC707570RiS> list) {
        C698220RKf c698220RKfLIZIZ;
        Intrinsics.checkNotNullParameter(list, "list");
        List<String> listLIZIZ = this.LIZ.LIZIZ();
        C707530RiO c707530RiOLJI = this.LIZ.LJI();
        if (c707530RiOLJI == null || (c698220RKfLIZIZ = c707530RiOLJI.LIZIZ()) == null) {
            c698220RKfLIZIZ = LJIIIIZZ;
        }
        return LJIIIZ(listLIZIZ, list, c698220RKfLIZIZ, "drag");
    }

    @Override // X.InterfaceC707610RiW
    public final List<AbstractC707570RiS> LJII(List<? extends AbstractC707570RiS> list) {
        C698220RKf c698220RKfLIZIZ;
        Intrinsics.checkNotNullParameter(list, "list");
        List<String> listLJ = this.LIZ.LJ();
        C707530RiO c707530RiOLJI = this.LIZ.LJI();
        if (c707530RiOLJI == null || (c698220RKfLIZIZ = c707530RiOLJI.LIZIZ()) == null) {
            c698220RKfLIZIZ = LJIIIIZZ;
        }
        return LJIIIZ(listLJ, list, c698220RKfLIZIZ, "drag");
    }

    @Override // X.InterfaceC707610RiW
    public final List<AbstractC707570RiS> LJIIIIZZ(List<? extends AbstractC707570RiS> list) {
        C698220RKf c698220RKfLIZJ;
        Intrinsics.checkNotNullParameter(list, "list");
        List<String> listLJIIIIZZ = this.LIZ.LJIIIIZZ();
        C707530RiO c707530RiOLJI = this.LIZ.LJI();
        if (c707530RiOLJI == null || (c698220RKfLIZJ = c707530RiOLJI.LIZJ()) == null) {
            c698220RKfLIZJ = LJIIIIZZ;
        }
        return LJIIIZ(listLJIIIIZZ, list, c698220RKfLIZJ, "long_tap");
    }

    public GestureSortImpl(C707540RiP config, List<C689050Qtg> anyOne) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(anyOne, "anyOne");
        this.LIZ = config;
        this.LIZIZ = anyOne;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(29));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(33));
        this.LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(30));
        this.LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(28));
        this.LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(32));
        this.LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(31));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0399  */
    /* JADX WARN: Type inference failed for: r20v0, types: [java.lang.Iterable, java.util.Collection, java.util.List<? extends X.0RiS>, java.util.List<X.0RiS>] */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.util.List<? extends X.0RiS>] */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.util.List<? extends X.0RiS>] */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.util.List<? extends X.0RiS>] */
    /* JADX WARN: Type inference failed for: r5v6, types: [java.util.List<? extends X.0RiS>] */
    /* JADX WARN: Type inference failed for: r5v7, types: [java.util.List<? extends X.0RiS>] */
    /* JADX WARN: Type inference failed for: r5v9, types: [java.util.List<? extends X.0RiS>] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<X.AbstractC707570RiS> LJIIIZ(java.util.List<java.lang.String> r19, java.util.List<? extends X.AbstractC707570RiS> r20, X.C698220RKf r21, java.lang.String r22) {
        /*
            Method dump skipped, instructions count: 954
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.creativex.recorder.gesture.GestureSortImpl.LJIIIZ(java.util.List, java.util.List, X.0RKf, java.lang.String):java.util.List");
    }
}
