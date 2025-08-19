package com.bytedance.kmp.live.commonui.feed;

import X.AnonymousClass0974;
import X.C0EV9;
import X.C0F0H;
import X.C0F0Y;
import X.C0F1H;
import X.C0F1L;
import X.C0F1O;
import X.C0F24;
import X.C0F3B;
import X.C0F3L;
import X.C0F3W;
import X.C0F4V;
import X.C0F4W;
import X.C0F5S;
import X.C0F5V;
import X.C0F5X;
import X.C0F5Y;
import X.C0FAH;
import X.C0FH2;
import X.C0FRQ;
import X.C1IOV;
import X.C1IP8;
import X.C385290Ewu;
import X.C385460ExB;
import X.C385640ExT;
import X.C385680ExX;
import X.C385720Exb;
import X.C385730Exc;
import X.C388250F4a;
import X.C388350F4k;
import X.C388650F5o;
import X.C388680F5r;
import X.C388910F6o;
import X.InterfaceC385540ExJ;
import X.InterfaceC387190Ezy;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt;
import androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.kmp.live.commonui.feed.vm.FlexListViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS198S0101000_8;
import kotlin.jvm.internal.ALambdaS231S0300000_8;
import kotlin.jvm.internal.ALambdaS88S0400000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class FlexListFeedKt {
    public static final <P, R> void LIZ(C385460ExB<P, R> config, C0F5S c0f5s, int i) {
        int i2;
        LazyListState lazyListStateLIZ;
        LazyStaggeredGridState lazyStaggeredGridStateLIZ;
        boolean z;
        int i3;
        Intrinsics.checkNotNullParameter(config, "config");
        ComposerImpl composerImplLJIJJLI = c0f5s.LJIJJLI(1080539076);
        if ((i & 6) == 0) {
            if (composerImplLJIJJLI.LIZLLL(config)) {
                i3 = 4;
            } else {
                i3 = 2;
            }
            i2 = i3 | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerImplLJIJJLI.LJIIZILJ()) {
            composerImplLJIJJLI.LJIJ();
        } else {
            composerImplLJIJJLI.LJIILJJIL(-1542111762);
            Object objLJII = composerImplLJIJJLI.LJII();
            C0F5S.LIZ.getClass();
            C0F5Y c0f5y = C0F5X.LIZIZ;
            if (objLJII == c0f5y) {
                objLJII = new FlexListViewModel(config);
                composerImplLJIJJLI.LJIILIIL(objLJII);
            }
            FlexListViewModel flexListViewModel = (FlexListViewModel) objLJII;
            composerImplLJIJJLI.LJJJJ(false);
            AnonymousClass0974 anonymousClass0974LIZ = C388250F4a.LIZ(flexListViewModel.d, composerImplLJIJJLI);
            AnonymousClass0974 anonymousClass0974LIZ2 = C388910F6o.LIZ(flexListViewModel.e, composerImplLJIJJLI);
            LifecycleOwner lifecycleOwner = (LifecycleOwner) composerImplLJIJJLI.LJIILLIIL(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner());
            if (config.LIZLLL.LIZ instanceof C385730Exc) {
                composerImplLJIJJLI.LJIILJJIL(-560539102);
                composerImplLJIJJLI.LJIILJJIL(-1542102256);
                Object objLJII2 = composerImplLJIJJLI.LJII();
                if (objLJII2 == c0f5y) {
                    Object obj = config.LIZLLL.LIZ;
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.kmp.live.commonui.feed.FlexListStyle.List");
                    objLJII2 = ((C385730Exc) obj).LIZLLL;
                    composerImplLJIJJLI.LJIILIIL(objLJII2);
                }
                lazyListStateLIZ = (LazyListState) objLJII2;
                composerImplLJIJJLI.LJJJJ(false);
                composerImplLJIJJLI.LJJJJ(false);
            } else {
                composerImplLJIJJLI.LJIILJJIL(-560447373);
                lazyListStateLIZ = C0F0Y.LIZ(0, 0, composerImplLJIJJLI, 3);
                composerImplLJIJJLI.LJJJJ(false);
            }
            if (config.LIZLLL.LIZ instanceof C385720Exb) {
                composerImplLJIJJLI.LJIILJJIL(-560316460);
                composerImplLJIJJLI.LJIILJJIL(-1542095074);
                Object objLJII3 = composerImplLJIJJLI.LJII();
                if (objLJII3 == c0f5y) {
                    C385720Exb c385720Exb = config.LIZLLL.LIZ;
                    Intrinsics.checkNotNull(c385720Exb, "null cannot be cast to non-null type com.bytedance.kmp.live.commonui.feed.FlexListStyle.Staggered");
                    objLJII3 = c385720Exb.LJFF;
                    composerImplLJIJJLI.LJIILIIL(objLJII3);
                }
                lazyStaggeredGridStateLIZ = (LazyStaggeredGridState) objLJII3;
                composerImplLJIJJLI.LJJJJ(false);
                composerImplLJIJJLI.LJJJJ(false);
            } else {
                composerImplLJIJJLI.LJIILJJIL(-560210998);
                lazyStaggeredGridStateLIZ = C0F1H.LIZ(composerImplLJIJJLI);
                composerImplLJIJJLI.LJJJJ(false);
            }
            Unit unit = Unit.INSTANCE;
            composerImplLJIJJLI.LJIILJJIL(-1542087809);
            boolean zLIZLLL = composerImplLJIJJLI.LIZLLL(config) | composerImplLJIJJLI.LJIIJJI(anonymousClass0974LIZ);
            Object objLJII4 = composerImplLJIJJLI.LJII();
            if (zLIZLLL || objLJII4 == c0f5y) {
                objLJII4 = new FlexListFeedKt$FlexListFeed$1$1(config, anonymousClass0974LIZ, null);
                composerImplLJIJJLI.LJIILIIL(objLJII4);
            }
            composerImplLJIJJLI.LJJJJ(false);
            C385290Ewu.LIZLLL(unit, (Function2) objLJII4, composerImplLJIJJLI);
            composerImplLJIJJLI.LJIILJJIL(-1542029724);
            boolean zLIZLLL2 = composerImplLJIJJLI.LIZLLL(config) | composerImplLJIJJLI.LJIIJJI(lazyListStateLIZ);
            Object objLJII5 = composerImplLJIJJLI.LJII();
            if (zLIZLLL2 || objLJII5 == c0f5y) {
                objLJII5 = new FlexListFeedKt$FlexListFeed$2$1(config, lazyListStateLIZ, null);
                composerImplLJIJJLI.LJIILIIL(objLJII5);
            }
            composerImplLJIJJLI.LJJJJ(false);
            C385290Ewu.LIZLLL(lazyListStateLIZ, (Function2) objLJII5, composerImplLJIJJLI);
            composerImplLJIJJLI.LJIILJJIL(-1542009005);
            boolean zLIZLLL3 = composerImplLJIJJLI.LIZLLL(config) | composerImplLJIJJLI.LIZLLL(lazyStaggeredGridStateLIZ);
            Object objLJII6 = composerImplLJIJJLI.LJII();
            if (zLIZLLL3 || objLJII6 == c0f5y) {
                objLJII6 = new FlexListFeedKt$FlexListFeed$3$1(config, lazyStaggeredGridStateLIZ, null);
                composerImplLJIJJLI.LJIILIIL(objLJII6);
            }
            composerImplLJIJJLI.LJJJJ(false);
            C0FAH c0fah = LazyStaggeredGridState.LJIL;
            C385290Ewu.LIZLLL(lazyStaggeredGridStateLIZ, (Function2) objLJII6, composerImplLJIJJLI);
            InterfaceC387190Ezy interfaceC387190EzyLIZJ = C0F3W.LIZJ(InterfaceC387190Ezy.LIZ);
            composerImplLJIJJLI.LJIILJJIL(-483455358);
            C0F3L c0f3l = C0F3B.LIZJ;
            C0F24.LIZ.getClass();
            C0FH2 c0fh2LIZ = C388650F5o.LIZ(c0f3l, C0F1O.LJIIL, composerImplLJIJJLI);
            composerImplLJIJJLI.LJIILJJIL(-1323940314);
            int iLIZ = C0F5V.LIZ(composerImplLJIJJLI);
            C0FRQ c0frqLJJIZ = composerImplLJIJJLI.LJJIZ();
            ComposeUiNode.LJFF.getClass();
            Function0<ComposeUiNode> function0 = ComposeUiNode.Companion.LIZIZ;
            ComposableLambdaImpl composableLambdaImplLIZ = C0F4W.LIZ(interfaceC387190EzyLIZJ);
            if (composerImplLJIJJLI.LIZIZ instanceof C1IP8) {
                composerImplLJIJJLI.LJIIJ();
                if (composerImplLJIJJLI.LJJJI) {
                    composerImplLJIJJLI.LJIIIIZZ(function0);
                } else {
                    composerImplLJIJJLI.LJFF();
                }
                C388350F4k.LIZ(composerImplLJIJJLI, c0fh2LIZ, ComposeUiNode.Companion.LJ);
                C388350F4k.LIZ(composerImplLJIJJLI, c0frqLJJIZ, ComposeUiNode.Companion.LIZLLL);
                Function2<ComposeUiNode, Integer, Unit> function2 = ComposeUiNode.Companion.LJFF;
                if (composerImplLJIJJLI.LJJJI || !Intrinsics.areEqual(composerImplLJIJJLI.LJII(), Integer.valueOf(iLIZ))) {
                    composerImplLJIJJLI.LJIILIIL(Integer.valueOf(iLIZ));
                    composerImplLJIJJLI.LJJI(Integer.valueOf(iLIZ), function2);
                }
                composableLambdaImplLIZ.invoke(new C0F4V(composerImplLJIJJLI), composerImplLJIJJLI, 0);
                composerImplLJIJJLI.LJIILJJIL(2058660585);
                FlexStatusViewKt.LIZ(((C385640ExT) anonymousClass0974LIZ.getValue()).LIZIZ, config.LIZLLL.LIZIZ, null, composerImplLJIJJLI, 0, 4);
                composerImplLJIJJLI.LJIILJJIL(-1826277171);
                C385720Exb c385720Exb2 = config.LIZLLL.LIZ;
                if (c385720Exb2 instanceof C385730Exc) {
                    composerImplLJIJJLI.LJIILJJIL(-1710189772);
                    C388680F5r c388680F5r = c385720Exb2.LIZIZ;
                    C0F3L c0f3l2 = c385720Exb2.LIZJ;
                    composerImplLJIJJLI.LJIILJJIL(-2133370313);
                    boolean zLJIIJJI = composerImplLJIJJLI.LJIIJJI(anonymousClass0974LIZ) | composerImplLJIJJLI.LIZLLL(config) | composerImplLJIJJLI.LJIIJJI(anonymousClass0974LIZ2);
                    Object objLJII7 = composerImplLJIJJLI.LJII();
                    if (zLJIIJJI || objLJII7 == c0f5y) {
                        objLJII7 = new ALambdaS231S0300000_8(anonymousClass0974LIZ, config, anonymousClass0974LIZ2, (C0EV9<C385680ExX>) 14);
                        composerImplLJIJJLI.LJIILIIL(objLJII7);
                    }
                    composerImplLJIJJLI.LJJJJ(false);
                    LazyDslKt.LIZ(null, lazyListStateLIZ, c388680F5r, false, c0f3l2, null, null, false, (Function1) objLJII7, composerImplLJIJJLI, 0, 233);
                    composerImplLJIJJLI.LJJJJ(false);
                    z = false;
                } else if (c385720Exb2 instanceof C385720Exb) {
                    composerImplLJIJJLI.LJIILJJIL(-1709716309);
                    InterfaceC385540ExJ interfaceC385540ExJ = c385720Exb2.LIZLLL;
                    float f = 4;
                    InterfaceC387190Ezy interfaceC387190EzyLJFF = PaddingKt.LJFF(c385720Exb2.LIZ, f, 0.0f, 2);
                    C388680F5r c388680F5r2 = c385720Exb2.LIZIZ;
                    C0F0H c0f0hLJI = C0F3B.LJI(f);
                    composerImplLJIJJLI.LJIILJJIL(-2133348995);
                    boolean zLJIIJJI2 = composerImplLJIJJLI.LJIIJJI(anonymousClass0974LIZ) | composerImplLJIJJLI.LIZLLL(config) | composerImplLJIJJLI.LIZLLL(c385720Exb2) | composerImplLJIJJLI.LJIIJJI(anonymousClass0974LIZ2);
                    Object objLJII8 = composerImplLJIJJLI.LJII();
                    if (zLJIIJJI2 || objLJII8 == c0f5y) {
                        objLJII8 = new ALambdaS88S0400000_8((C0EV9) anonymousClass0974LIZ, (C385460ExB) config, (C0F1L) c385720Exb2, (C0F1L) anonymousClass0974LIZ2, (C0EV9<C385680ExX>) 4);
                        composerImplLJIJJLI.LJIILIIL(objLJII8);
                    }
                    composerImplLJIJJLI.LJJJJ(false);
                    LazyStaggeredGridDslKt.LIZ(interfaceC385540ExJ, interfaceC387190EzyLJFF, lazyStaggeredGridStateLIZ, c388680F5r2, false, f, c0f0hLJI, null, false, (Function1) objLJII8, composerImplLJIJJLI, 1769984, 400);
                    z = false;
                    composerImplLJIJJLI.LJJJJ(false);
                } else {
                    z = false;
                    composerImplLJIJJLI.LJIILJJIL(-1709090822);
                    composerImplLJIJJLI.LJJJJ(false);
                }
                composerImplLJIJJLI.LJJJJ(z);
                composerImplLJIJJLI.LJJJJ(z);
                composerImplLJIJJLI.LJJJJ(true);
                composerImplLJIJJLI.LJJJJ(z);
                composerImplLJIJJLI.LJJJJ(z);
                composerImplLJIJJLI.LJIILJJIL(-1541943276);
                boolean zLIZLLL4 = composerImplLJIJJLI.LIZLLL(config) | composerImplLJIJJLI.LIZLLL(flexListViewModel) | composerImplLJIJJLI.LIZLLL(lifecycleOwner);
                Object objLJII9 = composerImplLJIJJLI.LJII();
                if (zLIZLLL4 || objLJII9 == c0f5y) {
                    objLJII9 = new ALambdaS231S0300000_8(lifecycleOwner, (LifecycleOwner) config, flexListViewModel, 15);
                    composerImplLJIJJLI.LJIILIIL(objLJII9);
                }
                composerImplLJIJJLI.LJJJJ(z);
                C385290Ewu.LIZIZ(lifecycleOwner, (Function1) objLJII9, composerImplLJIJJLI);
            } else {
                C0F5V.LIZIZ();
                throw null;
            }
        }
        C1IOV c1iovLJJJJJL = composerImplLJIJJLI.LJJJJJL();
        if (c1iovLJJJJJL != null) {
            c1iovLJJJJJL.LIZLLL = new ALambdaS198S0101000_8(config, i, 16);
        }
    }
}
