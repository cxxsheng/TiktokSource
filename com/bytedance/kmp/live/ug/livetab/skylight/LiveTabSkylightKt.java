package com.bytedance.kmp.live.ug.livetab.skylight;

import X.AnonymousClass0974;
import X.C0F1O;
import X.C0F1R;
import X.C0F1W;
import X.C0F24;
import X.C0F3B;
import X.C0F3W;
import X.C0F40;
import X.C0F4V;
import X.C0F4W;
import X.C0F5S;
import X.C0F5V;
import X.C0F5X;
import X.C0F5Y;
import X.C0FB9;
import X.C0FH2;
import X.C0FRQ;
import X.C1IOV;
import X.C1IP8;
import X.C384320EvL;
import X.C385290Ewu;
import X.C388350F4k;
import X.C388650F5o;
import X.C388910F6o;
import X.InterfaceC387190Ezy;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.kmp.live.ug.livetab.skylight.environment.ISkylightViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS198S0101000_8;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;

/* loaded from: classes54.dex */
public final class LiveTabSkylightKt {
    public static final void LIZ(LiveTabSkylightEnvironment environment, C0F5S c0f5s, int i) {
        int i2;
        int i3;
        Intrinsics.checkNotNullParameter(environment, "environment");
        ComposerImpl composerImplLJIJJLI = c0f5s.LJIJJLI(-651579441);
        if ((i & 6) == 0) {
            if (composerImplLJIJJLI.LIZLLL(environment)) {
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
            composerImplLJIJJLI.LJIILJJIL(1986485170);
            Object objLJII = composerImplLJIJJLI.LJII();
            C0F5S.LIZ.getClass();
            C0F5Y c0f5y = C0F5X.LIZIZ;
            if (objLJII == c0f5y) {
                ISkylightViewModel iSkylightViewModel = environment.LJIIJ;
                Intrinsics.checkNotNull(iSkylightViewModel, "null cannot be cast to non-null type com.bytedance.kmp.live.ug.livetab.skylight.LiveTabSkylightViewModel");
                objLJII = (LiveTabSkylightViewModel) iSkylightViewModel;
                composerImplLJIJJLI.LJIILIIL(objLJII);
            }
            LiveTabSkylightViewModel liveTabSkylightViewModel = (LiveTabSkylightViewModel) objLJII;
            composerImplLJIJJLI.LJJJJ(false);
            AnonymousClass0974 anonymousClass0974LIZ = C388910F6o.LIZ(liveTabSkylightViewModel.LIZ, composerImplLJIJJLI);
            LifecycleOwner lifecycleOwner = (LifecycleOwner) composerImplLJIJJLI.LJIILLIIL(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner());
            composerImplLJIJJLI.LJIILJJIL(1986492225);
            boolean zLIZLLL = composerImplLJIJJLI.LIZLLL(lifecycleOwner);
            Object objLJII2 = composerImplLJIJJLI.LJII();
            if (zLIZLLL || objLJII2 == c0f5y) {
                objLJII2 = new ALambdaS892S0100000_8(lifecycleOwner, 110);
                composerImplLJIJJLI.LJIILIIL(objLJII2);
            }
            composerImplLJIJJLI.LJJJJ(false);
            C385290Ewu.LIZIZ(lifecycleOwner, (Function1) objLJII2, composerImplLJIJJLI);
            composerImplLJIJJLI.LJIILJJIL(1986505689);
            boolean zLJIIJJI = composerImplLJIJJLI.LJIIJJI(anonymousClass0974LIZ) | composerImplLJIJJLI.LIZLLL(environment);
            Object objLJII3 = composerImplLJIJJLI.LJII();
            if (zLJIIJJI || objLJII3 == c0f5y) {
                objLJII3 = new LiveTabSkylightKt$LiveTabSkylight$2$1(environment, liveTabSkylightViewModel, anonymousClass0974LIZ, null);
                composerImplLJIJJLI.LJIILIIL(objLJII3);
            }
            composerImplLJIJJLI.LJJJJ(false);
            C385290Ewu.LIZLLL(liveTabSkylightViewModel, (Function2) objLJII3, composerImplLJIJJLI);
            InterfaceC387190Ezy interfaceC387190EzyLIZLLL = C0F3W.LIZLLL(InterfaceC387190Ezy.LIZ);
            String str = environment.LJFF;
            CharsKt.checkRadix(16);
            InterfaceC387190Ezy interfaceC387190EzyLIZIZ = C0F1W.LIZIZ(interfaceC387190EzyLIZLLL, C0FB9.LIZLLL(Long.parseLong(str, 16)), C0F40.LIZ);
            C0F24.LIZ.getClass();
            C0F1R c0f1r = C0F1O.LJIILIIL;
            composerImplLJIJJLI.LJIILJJIL(-483455358);
            C0FH2 c0fh2LIZ = C388650F5o.LIZ(C0F3B.LIZJ, c0f1r, composerImplLJIJJLI);
            composerImplLJIJJLI.LJIILJJIL(-1323940314);
            int iLIZ = C0F5V.LIZ(composerImplLJIJJLI);
            C0FRQ c0frqLJJIZ = composerImplLJIJJLI.LJJIZ();
            ComposeUiNode.LJFF.getClass();
            Function0<ComposeUiNode> function0 = ComposeUiNode.Companion.LIZIZ;
            ComposableLambdaImpl composableLambdaImplLIZ = C0F4W.LIZ(interfaceC387190EzyLIZIZ);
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
                LiveTabSkylightTopAreaComponentKt.LIZ(liveTabSkylightViewModel, (C384320EvL) anonymousClass0974LIZ.getValue(), composerImplLJIJJLI, 6);
                LiveTabSkylightUserComponentKt.LIZ(liveTabSkylightViewModel, (C384320EvL) anonymousClass0974LIZ.getValue(), composerImplLJIJJLI, 6);
                LiveTabSkylightPasterComponentKt.LIZ(liveTabSkylightViewModel, (C384320EvL) anonymousClass0974LIZ.getValue(), composerImplLJIJJLI, 6);
                LiveTabSkylightOperationComponentKt.LIZ(liveTabSkylightViewModel, (C384320EvL) anonymousClass0974LIZ.getValue(), composerImplLJIJJLI, 6);
                LiveTabSkylightTabComponentKt.LIZ(liveTabSkylightViewModel, (C384320EvL) anonymousClass0974LIZ.getValue(), composerImplLJIJJLI, 6);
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
            c1iovLJJJJJL.LIZLLL = new ALambdaS198S0101000_8(environment, i, 25);
        }
    }
}
