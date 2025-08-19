package com.bytedance.kmp.live.ug.livetab.skylight.tabs;

import X.AnonymousClass0974;
import X.C0F1O;
import X.C0F24;
import X.C0F3B;
import X.C0F3W;
import X.C0F4V;
import X.C0F4W;
import X.C0F5S;
import X.C0F5V;
import X.C0F5X;
import X.C0F5Y;
import X.C0FH2;
import X.C0FRQ;
import X.C1IOV;
import X.C1IP8;
import X.C385280Ewt;
import X.C385290Ewu;
import X.C387120Ezr;
import X.C387180Ezx;
import X.C388350F4k;
import X.C388910F6o;
import X.InterfaceC371120Ea3;
import X.InterfaceC387190Ezy;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS198S0101000_8;
import kotlin.jvm.internal.ALambdaS1S0700000_8;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes54.dex */
public final class SkylightTabsComponentKt {
    public static final void LIZ(SkylightTabsViewModel viewModel, C0F5S c0f5s, int i) {
        int i2;
        int i3;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        ComposerImpl composerImplLJIJJLI = c0f5s.LJIJJLI(-2070720049);
        if ((i & 6) == 0) {
            if (composerImplLJIJJLI.LIZLLL(viewModel)) {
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
            AnonymousClass0974 anonymousClass0974LIZ = C388910F6o.LIZ(viewModel.LJI.LIZ, composerImplLJIJJLI);
            composerImplLJIJJLI.LJIILJJIL(804978740);
            Object objLJII = composerImplLJIJJLI.LJII();
            C0F5S.LIZ.getClass();
            C0F5Y c0f5y = C0F5X.LIZIZ;
            if (objLJII == c0f5y) {
                objLJII = viewModel.LJI.LIZJ;
                composerImplLJIJJLI.LJIILIIL(objLJII);
            }
            LazyListState lazyListState = (LazyListState) objLJII;
            composerImplLJIJJLI.LJJJJ(false);
            composerImplLJIJJLI.LJIILJJIL(773894976);
            composerImplLJIJJLI.LJIILJJIL(-492369756);
            Object objLJII2 = composerImplLJIJJLI.LJII();
            if (objLJII2 == c0f5y) {
                objLJII2 = new C385280Ewt(C385290Ewu.LJFF(EmptyCoroutineContext.INSTANCE, composerImplLJIJJLI));
                composerImplLJIJJLI.LJIILIIL(objLJII2);
            }
            composerImplLJIJJLI.LJJJJ(false);
            CoroutineScope coroutineScope = ((C385280Ewt) objLJII2).a;
            composerImplLJIJJLI.LJJJJ(false);
            Ref.IntRef intRef = new Ref.IntRef();
            Ref.IntRef intRef2 = new Ref.IntRef();
            Ref.FloatRef floatRef = new Ref.FloatRef();
            float f = 8;
            floatRef.element = ((InterfaceC371120Ea3) composerImplLJIJJLI.LJIILLIIL(CompositionLocalsKt.LJ)).LJJLIIIJJIZ(f);
            composerImplLJIJJLI.LJIILJJIL(804987348);
            boolean zLIZLLL = composerImplLJIJJLI.LIZLLL(viewModel) | composerImplLJIJJLI.LJIIJJI(anonymousClass0974LIZ);
            Object objLJII3 = composerImplLJIJJLI.LJII();
            if (zLIZLLL || objLJII3 == c0f5y) {
                objLJII3 = new SkylightTabsComponentKt$SkylightTabsComponent$1$1(lazyListState, viewModel, anonymousClass0974LIZ, null);
                composerImplLJIJJLI.LJIILIIL(objLJII3);
            }
            composerImplLJIJJLI.LJJJJ(false);
            C385290Ewu.LIZLLL(lazyListState, (Function2) objLJII3, composerImplLJIJJLI);
            Object value = anonymousClass0974LIZ.getValue();
            composerImplLJIJJLI.LJIILJJIL(805023895);
            boolean zLIZLLL2 = composerImplLJIJJLI.LIZLLL(viewModel);
            Object objLJII4 = composerImplLJIJJLI.LJII();
            if (zLIZLLL2 || objLJII4 == c0f5y) {
                objLJII4 = new SkylightTabsComponentKt$SkylightTabsComponent$2$1(viewModel, lazyListState, null);
                composerImplLJIJJLI.LJIILIIL(objLJII4);
            }
            composerImplLJIJJLI.LJJJJ(false);
            C385290Ewu.LIZLLL(value, (Function2) objLJII4, composerImplLJIJJLI);
            composerImplLJIJJLI.LJIILJJIL(733328855);
            C387180Ezx c387180Ezx = InterfaceC387190Ezy.LIZ;
            C0F24.LIZ.getClass();
            C0FH2 c0fh2LIZJ = BoxKt.LIZJ(C0F1O.LIZIZ, false, composerImplLJIJJLI);
            composerImplLJIJJLI.LJIILJJIL(-1323940314);
            int iLIZ = C0F5V.LIZ(composerImplLJIJJLI);
            C0FRQ c0frqLJJIZ = composerImplLJIJJLI.LJJIZ();
            ComposeUiNode.LJFF.getClass();
            Function0<ComposeUiNode> function0 = ComposeUiNode.Companion.LIZIZ;
            ComposableLambdaImpl composableLambdaImplLIZ = C0F4W.LIZ(c387180Ezx);
            if (composerImplLJIJJLI.LIZIZ instanceof C1IP8) {
                composerImplLJIJJLI.LJIIJ();
                if (composerImplLJIJJLI.LJJJI) {
                    composerImplLJIJJLI.LJIIIIZZ(function0);
                } else {
                    composerImplLJIJJLI.LJFF();
                }
                C388350F4k.LIZ(composerImplLJIJJLI, c0fh2LIZJ, ComposeUiNode.Companion.LJ);
                C388350F4k.LIZ(composerImplLJIJJLI, c0frqLJJIZ, ComposeUiNode.Companion.LIZLLL);
                Function2<ComposeUiNode, Integer, Unit> function2 = ComposeUiNode.Companion.LJFF;
                if (composerImplLJIJJLI.LJJJI || !Intrinsics.areEqual(composerImplLJIJJLI.LJII(), Integer.valueOf(iLIZ))) {
                    composerImplLJIJJLI.LJIILIIL(Integer.valueOf(iLIZ));
                    composerImplLJIJJLI.LJJI(Integer.valueOf(iLIZ), function2);
                }
                composableLambdaImplLIZ.invoke(new C0F4V(composerImplLJIJJLI), composerImplLJIJJLI, 0);
                composerImplLJIJJLI.LJIILJJIL(2058660585);
                LazyDslKt.LIZIZ(C387120Ezr.LIZ(C0F3W.LIZLLL(c387180Ezx), new ALambdaS892S0100000_8(intRef, 114)), viewModel.LJI.LIZJ, null, false, C0F3B.LJI(f), null, null, false, new ALambdaS1S0700000_8(anonymousClass0974LIZ, viewModel, intRef2, coroutineScope, lazyListState, floatRef, intRef, 1), composerImplLJIJJLI, 24576, 236);
                composerImplLJIJJLI.LJJJJ(false);
                composerImplLJIJJLI.LJJJJ(true);
                composerImplLJIJJLI.LJJJJ(false);
                composerImplLJIJJLI.LJJJJ(false);
            } else {
                C0F5V.LIZIZ();
                throw null;
            }
        }
        C1IOV c1iovLJJJJJL = composerImplLJIJJLI.LJJJJJL();
        if (c1iovLJJJJJL != null) {
            c1iovLJJJJJL.LIZLLL = new ALambdaS198S0101000_8(viewModel, i, 35);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00b4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZIZ(com.bytedance.kmp.live.ug.livetab.skylight.tabs.model.KMPTabUIInfo r31, X.InterfaceC387190Ezy r32, X.C0F5S r33, int r34, int r35) {
        /*
            Method dump skipped, instructions count: 474
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.kmp.live.ug.livetab.skylight.tabs.SkylightTabsComponentKt.LIZIZ(com.bytedance.kmp.live.ug.livetab.skylight.tabs.model.KMPTabUIInfo, X.0Ezy, X.0F5S, int, int):void");
    }
}
