package com.bytedance.kmp.live.commonui.feed;

import X.C0F1O;
import X.C0F1P;
import X.C0F24;
import X.C0F3W;
import X.C0F4V;
import X.C0F4W;
import X.C0F5S;
import X.C0F5V;
import X.C0F5X;
import X.C0F5Y;
import X.C0F6K;
import X.C0F80;
import X.C0FH2;
import X.C0FI8;
import X.C0FIE;
import X.C0FRQ;
import X.C1IOV;
import X.C1IP8;
import X.C371090Ea0;
import X.C385660ExV;
import X.C387080Ezn;
import X.C387810F2i;
import X.C388350F4k;
import X.C389450F8q;
import X.InterfaceC370670EYk;
import X.InterfaceC387190Ezy;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.node.ComposeUiNode;
import com.ss.ttm.player.MediaPlayer;
import douyinkmp.douyin_business.business_modules.live.live_community.generated.resources.CommonMainString0;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS23S0202000_8;
import kotlin.jvm.internal.ALambdaS37S0102000_8;
import kotlin.jvm.internal.ALambdaS6S0302000_8;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class DuxListFooterLayoutKt {
    public static final void LIZIZ(int i, int i2, C0F5S c0f5s, InterfaceC387190Ezy interfaceC387190Ezy) {
        InterfaceC387190Ezy interfaceC387190Ezy2 = interfaceC387190Ezy;
        ComposerImpl composerImplLJIJJLI = c0f5s.LJIJJLI(-741814103);
        if ((i & 1) == 0 && composerImplLJIJJLI.LJIIZILJ()) {
            composerImplLJIJJLI.LJIJ();
        } else {
            if ((i2 & 1) != 0) {
                interfaceC387190Ezy2 = InterfaceC387190Ezy.LIZ;
            }
            Intrinsics.checkNotNullParameter(C387810F2i.LIZ, "<this>");
            TextKt.LIZ(C389450F8q.LIZ((C0F80) CommonMainString0.LJIIL.getValue(), composerImplLJIJJLI), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new C0FI8(C0F6K.LIZ(composerImplLJIJJLI).LJIILLIIL(), C0FIE.LIZJ(14), null, 0L, 16777212), composerImplLJIJJLI, 0, 0, 65534);
        }
        C1IOV c1iovLJJJJJL = composerImplLJIJJLI.LJJJJJL();
        if (c1iovLJJJJJL != null) {
            c1iovLJJJJJL.LIZLLL = new ALambdaS37S0102000_8(interfaceC387190Ezy2, i, i2, 0);
        }
    }

    public static final void LJ(int i, int i2, C0F5S c0f5s, InterfaceC387190Ezy interfaceC387190Ezy) {
        int i3;
        int i4;
        ComposerImpl composerImplLJIJJLI = c0f5s.LJIJJLI(-60696272);
        int i5 = i2 & 1;
        if (i5 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            if (composerImplLJIJJLI.LJIIJJI(interfaceC387190Ezy)) {
                i4 = 4;
            } else {
                i4 = 2;
            }
            i3 = i4 | i;
        } else {
            i3 = i;
        }
        if ((i3 & 3) == 2 && composerImplLJIJJLI.LJIIZILJ()) {
            composerImplLJIJJLI.LJIJ();
        } else {
            if (i5 != 0) {
                interfaceC387190Ezy = InterfaceC387190Ezy.LIZ;
            }
            C0F24.LIZ.getClass();
            C0F1P c0f1p = C0F1O.LJFF;
            InterfaceC387190Ezy interfaceC387190EzyLIZJ = C0F3W.LIZJ(interfaceC387190Ezy);
            composerImplLJIJJLI.LJIILJJIL(733328855);
            C0FH2 c0fh2LIZJ = BoxKt.LIZJ(c0f1p, false, composerImplLJIJJLI);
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
                C388350F4k.LIZ(composerImplLJIJJLI, c0fh2LIZJ, ComposeUiNode.Companion.LJ);
                C388350F4k.LIZ(composerImplLJIJJLI, c0frqLJJIZ, ComposeUiNode.Companion.LIZLLL);
                Function2<ComposeUiNode, Integer, Unit> function2 = ComposeUiNode.Companion.LJFF;
                if (composerImplLJIJJLI.LJJJI || !Intrinsics.areEqual(composerImplLJIJJLI.LJII(), Integer.valueOf(iLIZ))) {
                    composerImplLJIJJLI.LJIILIIL(Integer.valueOf(iLIZ));
                    composerImplLJIJJLI.LJJI(Integer.valueOf(iLIZ), function2);
                }
                composableLambdaImplLIZ.invoke(new C0F4V(composerImplLJIJJLI), composerImplLJIJJLI, 0);
                composerImplLJIJJLI.LJIILJJIL(2058660585);
                FlexStatusViewKt.LIZJ(0, 1, composerImplLJIJJLI, null);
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
            c1iovLJJJJJL.LIZLLL = new ALambdaS37S0102000_8(interfaceC387190Ezy, i, i2, 1);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0098  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZ(int r34, int r35, X.C0F5S r36, X.InterfaceC387190Ezy r37, kotlin.jvm.functions.Function0 r38) {
        /*
            Method dump skipped, instructions count: 263
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.kmp.live.commonui.feed.DuxListFooterLayoutKt.LIZ(int, int, X.0F5S, X.0Ezy, kotlin.jvm.functions.Function0):void");
    }

    public static final void LIZJ(int i, int i2, C0F5S c0f5s, InterfaceC387190Ezy interfaceC387190Ezy, Function0 loadMore) {
        int i3;
        int i4;
        int i5;
        boolean z;
        InterfaceC387190Ezy interfaceC387190Ezy2 = interfaceC387190Ezy;
        Intrinsics.checkNotNullParameter(loadMore, "loadMore");
        ComposerImpl composerImplLJIJJLI = c0f5s.LJIJJLI(1345587078);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            if (composerImplLJIJJLI.LIZLLL(loadMore)) {
                i4 = 4;
            } else {
                i4 = 2;
            }
            i3 = i4 | i;
        } else {
            i3 = i;
        }
        int i6 = i2 & 2;
        if (i6 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            if (composerImplLJIJJLI.LJIIJJI(interfaceC387190Ezy2)) {
                i5 = 32;
            } else {
                i5 = 16;
            }
            i3 |= i5;
        }
        if ((i3 & 19) == 18 && composerImplLJIJJLI.LJIIZILJ()) {
            composerImplLJIJJLI.LJIJ();
        } else {
            if (i6 != 0) {
                interfaceC387190Ezy2 = InterfaceC387190Ezy.LIZ;
            }
            composerImplLJIJJLI.LJIILJJIL(-104094692);
            Object objLJII = composerImplLJIJJLI.LJII();
            C0F5S.LIZ.getClass();
            C0F5Y c0f5y = C0F5X.LIZIZ;
            if (objLJII == c0f5y) {
                objLJII = new C371090Ea0();
                composerImplLJIJJLI.LJIILIIL(objLJII);
            }
            InterfaceC370670EYk interfaceC370670EYk = (InterfaceC370670EYk) objLJII;
            composerImplLJIJJLI.LJJJJ(false);
            Intrinsics.checkNotNullParameter(C387810F2i.LIZ, "<this>");
            String strLIZ = C389450F8q.LIZ((C0F80) CommonMainString0.LJIIJJI.getValue(), composerImplLJIJJLI);
            C0FI8 c0fi8 = new C0FI8(C0F6K.LIZ(composerImplLJIJJLI).LJIILLIIL(), C0FIE.LIZJ(14), null, 0L, 16777212);
            composerImplLJIJJLI.LJIILJJIL(-104083101);
            if ((i3 & 14) == 4) {
                z = true;
            } else {
                z = false;
            }
            Object objLJII2 = composerImplLJIJJLI.LJII();
            if (z || objLJII2 == c0f5y) {
                objLJII2 = new ALambdaS839S0100000_8(loadMore, 85);
                composerImplLJIJJLI.LJIILIIL(objLJII2);
            }
            composerImplLJIJJLI.LJJJJ(false);
            InterfaceC387190Ezy interfaceC387190EzyLIZJ = C0F3W.LIZJ(C387080Ezn.LIZ(interfaceC387190Ezy2, interfaceC370670EYk, null, true, null, null, (Function0) objLJII2));
            C0F24.LIZ.getClass();
            TextKt.LIZ(strLIZ, C0F3W.LJIIL(interfaceC387190EzyLIZJ, C0F1O.LJFF, 2), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c0fi8, composerImplLJIJJLI, 0, 0, 65532);
        }
        C1IOV c1iovLJJJJJL = composerImplLJIJJLI.LJJJJJL();
        if (c1iovLJJJJJL != null) {
            c1iovLJJJJJL.LIZLLL = new ALambdaS23S0202000_8(loadMore, (Function0<Unit>) interfaceC387190Ezy2, (InterfaceC387190Ezy) i, i2, 4);
        }
    }

    public static final void LIZLLL(DuxListFooterStatusEnum status, FlexListFooterStatusInfo flexListFooterStatusInfo, InterfaceC387190Ezy interfaceC387190Ezy, C0F5S c0f5s, int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        InterfaceC387190Ezy interfaceC387190EzyLIZJ = interfaceC387190Ezy;
        Intrinsics.checkNotNullParameter(status, "status");
        ComposerImpl composerImplLJIJJLI = c0f5s.LJIJJLI(-1290865849);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            if (composerImplLJIJJLI.LJIIJJI(status)) {
                i4 = 4;
            } else {
                i4 = 2;
            }
            i3 = i4 | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            if (composerImplLJIJJLI.LIZLLL(flexListFooterStatusInfo)) {
                i5 = 32;
            } else {
                i5 = 16;
            }
            i3 |= i5;
        }
        int i7 = i2 & 4;
        if (i7 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            if (composerImplLJIJJLI.LJIIJJI(interfaceC387190EzyLIZJ)) {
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
                interfaceC387190EzyLIZJ = C0F3W.LIZJ(InterfaceC387190Ezy.LIZ);
            }
            if (flexListFooterStatusInfo == null) {
                C1IOV c1iovLJJJJJL = composerImplLJIJJLI.LJJJJJL();
                if (c1iovLJJJJJL != null) {
                    c1iovLJJJJJL.LIZLLL = new ALambdaS6S0302000_8(status, flexListFooterStatusInfo, interfaceC387190EzyLIZJ, i, i2, 3);
                    return;
                }
                return;
            }
            C0F24.LIZ.getClass();
            C0F1P c0f1p = C0F1O.LJFF;
            InterfaceC387190Ezy interfaceC387190EzyLJ = C0F3W.LJ(C0F3W.LIZLLL(interfaceC387190EzyLIZJ), 46);
            composerImplLJIJJLI.LJIILJJIL(733328855);
            C0FH2 c0fh2LIZJ = BoxKt.LIZJ(c0f1p, false, composerImplLJIJJLI);
            composerImplLJIJJLI.LJIILJJIL(-1323940314);
            int iLIZ = C0F5V.LIZ(composerImplLJIJJLI);
            C0FRQ c0frqLJJIZ = composerImplLJIJJLI.LJJIZ();
            ComposeUiNode.LJFF.getClass();
            Function0<ComposeUiNode> function0 = ComposeUiNode.Companion.LIZIZ;
            ComposableLambdaImpl composableLambdaImplLIZ = C0F4W.LIZ(interfaceC387190EzyLJ);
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
                int i8 = C385660ExV.LIZ[status.ordinal()];
                if (i8 != 1) {
                    if (i8 != 2) {
                        if (i8 != 3) {
                            if (i8 != 4) {
                                composerImplLJIJJLI.LJIILJJIL(-1503862636);
                                composerImplLJIJJLI.LJJJJ(false);
                            } else {
                                composerImplLJIJJLI.LJIILJJIL(-1503929255);
                                flexListFooterStatusInfo.LIZLLL.invoke(composerImplLJIJJLI, 0);
                                composerImplLJIJJLI.LJJJJ(false);
                            }
                        } else {
                            composerImplLJIJJLI.LJIILJJIL(-1504039305);
                            flexListFooterStatusInfo.LIZJ.invoke(composerImplLJIJJLI, 0);
                            composerImplLJIJJLI.LJJJJ(false);
                        }
                    } else {
                        composerImplLJIJJLI.LJIILJJIL(-1504146534);
                        flexListFooterStatusInfo.LIZIZ.invoke(composerImplLJIJJLI, 0);
                        composerImplLJIJJLI.LJJJJ(false);
                    }
                } else {
                    composerImplLJIJJLI.LJIILJJIL(-1504252616);
                    flexListFooterStatusInfo.LIZ.invoke(composerImplLJIJJLI, 0);
                    composerImplLJIJJLI.LJJJJ(false);
                }
                composerImplLJIJJLI.LJJJJ(false);
                composerImplLJIJJLI.LJJJJ(true);
                composerImplLJIJJLI.LJJJJ(false);
                composerImplLJIJJLI.LJJJJ(false);
            } else {
                C0F5V.LIZIZ();
                throw null;
            }
        }
        C1IOV c1iovLJJJJJL2 = composerImplLJIJJLI.LJJJJJL();
        if (c1iovLJJJJJL2 != null) {
            c1iovLJJJJJL2.LIZLLL = new ALambdaS6S0302000_8(status, flexListFooterStatusInfo, interfaceC387190EzyLIZJ, i, i2, 4);
        }
    }
}
