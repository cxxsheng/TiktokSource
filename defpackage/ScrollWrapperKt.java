package defpackage;

import X.C0F1O;
import X.C0F24;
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
import X.C326830Cko;
import X.C372010EbU;
import X.C372030EbW;
import X.C385290Ewu;
import X.C385940Exx;
import X.C388350F4k;
import X.InterfaceC387190Ezy;
import Y.AObjectS104S0000000_8;
import Y.AObjectS17S0000000_8;
import Y.AObjectS1S0302000_8;
import Y.AObjectS299S0100000_8;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.node.ComposeUiNode;
import com.ss.ttm.player.MediaPlayer;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class ScrollWrapperKt {
    static {
        new C385940Exx(new AObjectS17S0000000_8(60));
    }

    public static final void LIZ(InterfaceC387190Ezy interfaceC387190Ezy, Function1<? super C326830Cko, Unit> function1, Function2<? super C0F5S, ? super Integer, Unit> content, C0F5S c0f5s, int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        boolean z;
        Function1<? super C326830Cko, Unit> function12 = function1;
        InterfaceC387190Ezy interfaceC387190Ezy2 = interfaceC387190Ezy;
        Intrinsics.checkNotNullParameter(content, "content");
        ComposerImpl composerImplLJIJJLI = c0f5s.LJIJJLI(-1673181655);
        int i7 = i2 & 1;
        if (i7 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            if (composerImplLJIJJLI.LJIIJJI(interfaceC387190Ezy2)) {
                i4 = 4;
            } else {
                i4 = 2;
            }
            i3 = i4 | i;
        } else {
            i3 = i;
        }
        int i8 = i2 & 2;
        if (i8 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            if (composerImplLJIJJLI.LIZLLL(function12)) {
                i5 = 32;
            } else {
                i5 = 16;
            }
            i3 |= i5;
        }
        if ((i2 & 4) != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            if (composerImplLJIJJLI.LIZLLL(content)) {
                i6 = 256;
            } else {
                i6 = 128;
            }
            i3 |= i6;
        }
        if ((i3 & MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO) == 146 && composerImplLJIJJLI.LJIIZILJ()) {
            composerImplLJIJJLI.LJIJ();
        } else {
            if (i7 != 0) {
                interfaceC387190Ezy2 = InterfaceC387190Ezy.LIZ;
            }
            if (i8 != 0) {
                composerImplLJIJJLI.LJIILJJIL(1560092776);
                Object objLJII = composerImplLJIJJLI.LJII();
                C0F5S.LIZ.getClass();
                if (objLJII == C0F5X.LIZIZ) {
                    objLJII = new AObjectS104S0000000_8(18);
                    composerImplLJIJJLI.LJIILIIL(objLJII);
                }
                function12 = (Function1) objLJII;
                composerImplLJIJJLI.LJJJJ(false);
            }
            composerImplLJIJJLI.LJIILJJIL(1560095143);
            Object objLJII2 = composerImplLJIJJLI.LJII();
            C0F5S.LIZ.getClass();
            C0F5Y c0f5y = C0F5X.LIZIZ;
            if (objLJII2 == c0f5y) {
                objLJII2 = new C372010EbU();
                composerImplLJIJJLI.LJIILIIL(objLJII2);
            }
            C372010EbU c372010EbU = (C372010EbU) objLJII2;
            composerImplLJIJJLI.LJJJJ(false);
            Unit unit = Unit.INSTANCE;
            composerImplLJIJJLI.LJIILJJIL(1560097731);
            boolean zLIZLLL = composerImplLJIJJLI.LIZLLL(c372010EbU);
            if ((i3 & 112) == 32) {
                z = true;
            } else {
                z = false;
            }
            boolean z2 = z | zLIZLLL;
            Object objLJII3 = composerImplLJIJJLI.LJII();
            if (z2 || objLJII3 == c0f5y) {
                objLJII3 = new ScrollWrapperKt$ScrollWrapper$2$1(c372010EbU, function12, null);
                composerImplLJIJJLI.LJIILIIL(objLJII3);
            }
            composerImplLJIJJLI.LJJJJ(false);
            C385290Ewu.LIZLLL(unit, (Function2) objLJII3, composerImplLJIJJLI);
            composerImplLJIJJLI.LJIILJJIL(1560104562);
            boolean zLIZLLL2 = composerImplLJIJJLI.LIZLLL(c372010EbU);
            Object objLJII4 = composerImplLJIJJLI.LJII();
            if (zLIZLLL2 || objLJII4 == c0f5y) {
                objLJII4 = new AObjectS299S0100000_8(c372010EbU, 30);
                composerImplLJIJJLI.LJIILIIL(objLJII4);
            }
            composerImplLJIJJLI.LJJJJ(false);
            C385290Ewu.LIZIZ(unit, (Function1) objLJII4, composerImplLJIJJLI);
            InterfaceC387190Ezy interfaceC387190EzyLIZ = C372030EbW.LIZ(interfaceC387190Ezy2, c372010EbU.LIZJ);
            composerImplLJIJJLI.LJIILJJIL(733328855);
            C0F24.LIZ.getClass();
            C0FH2 c0fh2LIZJ = BoxKt.LIZJ(C0F1O.LIZIZ, false, composerImplLJIJJLI);
            composerImplLJIJJLI.LJIILJJIL(-1323940314);
            int iLIZ = C0F5V.LIZ(composerImplLJIJJLI);
            C0FRQ c0frqLJJIZ = composerImplLJIJJLI.LJJIZ();
            ComposeUiNode.LJFF.getClass();
            Function0<ComposeUiNode> function0 = ComposeUiNode.Companion.LIZIZ;
            ComposableLambdaImpl composableLambdaImplLIZ = C0F4W.LIZ(interfaceC387190EzyLIZ);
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
                content.invoke(composerImplLJIJJLI, Integer.valueOf((i3 >> 6) & 14));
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
            c1iovLJJJJJL.LIZLLL = new AObjectS1S0302000_8(interfaceC387190Ezy2, function12, content, i, i2, 2);
        }
    }
}
