package com.bytedance.kmp.live.commonui.feed;

import X.C0F1O;
import X.C0F1R;
import X.C0F24;
import X.C0F3B;
import X.C0F3W;
import X.C0F4V;
import X.C0F4W;
import X.C0F5C;
import X.C0F5S;
import X.C0F5V;
import X.C0FH2;
import X.C0FRQ;
import X.C1IOV;
import X.C1IP8;
import X.C387800F2h;
import X.C388350F4k;
import X.C388650F5o;
import X.C389280F7z;
import X.InterfaceC387190Ezy;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.node.ComposeUiNode;
import douyinkmp.douyin_business.business_modules.live.live_community.generated.resources.CommonMainDrawable0;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;
import kotlin.jvm.internal.ALambdaS198S0101000_8;
import kotlin.jvm.internal.ALambdaS945S0100000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class FlexDuxStatusInfo {
    public final ComposableLambdaImpl LIZ = new ComposableLambdaImpl(-9895384, new ALambdaS945S0100000_8(this, 30), true);
    public final ComposableLambdaImpl LIZIZ = new ComposableLambdaImpl(-1564204051, new ALambdaS945S0100000_8(this, 29), true);
    public final ComposableLambdaImpl LIZJ = ComposableSingletons$FlexStatusViewKt.LIZ;
    public Function0<Unit> LIZLLL = AFLambdaS304S0000000_8.get$arr$(103);

    public final void LIZ(C0F5S c0f5s, int i) {
        int i2;
        int i3;
        ComposerImpl composerImplLJIJJLI = c0f5s.LJIJJLI(1894549123);
        if ((i & 6) == 0) {
            if (composerImplLJIJJLI.LIZLLL(this)) {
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
            C0F24.LIZ.getClass();
            C0F1R c0f1r = C0F1O.LJIILIIL;
            InterfaceC387190Ezy interfaceC387190EzyLIZJ = C0F3W.LIZJ(InterfaceC387190Ezy.LIZ);
            composerImplLJIJJLI.LJIILJJIL(-483455358);
            C0FH2 c0fh2LIZ = C388650F5o.LIZ(C0F3B.LIZJ, c0f1r, composerImplLJIJJLI);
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
                Function0<Unit> function02 = this.LIZLLL;
                Intrinsics.checkNotNullParameter(C387800F2h.LIZ, "<this>");
                C0F5C.LIZ(null, "加载失败", null, "重试", function02, null, null, (C389280F7z) CommonMainDrawable0.LLLLLLL.getValue(), composerImplLJIJJLI, 3120, 101);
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
            c1iovLJJJJJL.LIZLLL = new ALambdaS198S0101000_8(this, i, 15);
        }
    }
}
