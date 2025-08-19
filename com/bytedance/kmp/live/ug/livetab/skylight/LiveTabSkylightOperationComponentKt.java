package com.bytedance.kmp.live.ug.livetab.skylight;

import X.C0F1O;
import X.C0F24;
import X.C0F3W;
import X.C0F4V;
import X.C0F4W;
import X.C0F5S;
import X.C0F5V;
import X.C0FH2;
import X.C0FRQ;
import X.C1IOV;
import X.C1IP8;
import X.C384320EvL;
import X.C388350F4k;
import X.InterfaceC387190Ezy;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.node.ComposeUiNode;
import com.bytedance.kmp.live.ug.livetab.skylight.operation.ui.SkylightOperationComponentKt;
import com.bytedance.kmp.live.ug.livetab.skylight.operation.vm.KMPSkyLightOperationViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS140S0201000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class LiveTabSkylightOperationComponentKt {
    public static final void LIZ(LiveTabSkylightViewModel viewModel, C384320EvL uiState, C0F5S c0f5s, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(uiState, "uiState");
        ComposerImpl composerImplLJIJJLI = c0f5s.LJIJJLI(949775887);
        if ((i & 6) == 0) {
            if (composerImplLJIJJLI.LJIIJJI(viewModel)) {
                i5 = 4;
            } else {
                i5 = 2;
            }
            i2 = i5 | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            if (composerImplLJIJJLI.LIZLLL(uiState)) {
                i4 = 32;
            } else {
                i4 = 16;
            }
            i2 |= i4;
        }
        if ((i2 & 19) == 18 && composerImplLJIJJLI.LJIIZILJ()) {
            composerImplLJIJJLI.LJIJ();
        } else if (uiState.LJ) {
            InterfaceC387190Ezy interfaceC387190EzyLIZLLL = C0F3W.LIZLLL(InterfaceC387190Ezy.LIZ);
            if (!uiState.LJ) {
                i3 = 0;
            } else {
                i3 = uiState.LJIIZILJ + uiState.LJIJ + uiState.LJIJI;
            }
            InterfaceC387190Ezy interfaceC387190EzyLJII = PaddingKt.LJII(C0F3W.LJ(interfaceC387190EzyLIZLLL, i3), 12, uiState.LJIJ, 0.0f, uiState.LJIJI, 4);
            composerImplLJIJJLI.LJIILJJIL(733328855);
            C0F24.LIZ.getClass();
            C0FH2 c0fh2LIZJ = BoxKt.LIZJ(C0F1O.LIZIZ, false, composerImplLJIJJLI);
            composerImplLJIJJLI.LJIILJJIL(-1323940314);
            int iLIZ = C0F5V.LIZ(composerImplLJIJJLI);
            C0FRQ c0frqLJJIZ = composerImplLJIJJLI.LJJIZ();
            ComposeUiNode.LJFF.getClass();
            Function0<ComposeUiNode> function0 = ComposeUiNode.Companion.LIZIZ;
            ComposableLambdaImpl composableLambdaImplLIZ = C0F4W.LIZ(interfaceC387190EzyLJII);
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
                SkylightOperationComponentKt.LIZ((KMPSkyLightOperationViewModel) viewModel.LJI.getValue(), composerImplLJIJJLI, 0);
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
            c1iovLJJJJJL.LIZLLL = new ALambdaS140S0201000_8(viewModel, uiState, i, 16);
        }
    }
}
