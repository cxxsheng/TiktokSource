package com.bytedance.kmp.live.commonui.feed;

import X.AnonymousClass0974;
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
import X.C0FH2;
import X.C0FRQ;
import X.C1IOV;
import X.C1IP8;
import X.C385280Ewt;
import X.C385290Ewu;
import X.C385670ExW;
import X.C385960Exz;
import X.C388350F4k;
import X.C388910F6o;
import X.InterfaceC387190Ezy;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.node.ComposeUiNode;
import com.ss.ttm.player.MediaPlayer;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS37S0102000_8;
import kotlin.jvm.internal.ALambdaS6S0302000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes54.dex */
public final class FlexStatusViewKt {
    public static final void LIZIZ(int i, int i2, C0F5S c0f5s, InterfaceC387190Ezy interfaceC387190Ezy) {
        int i3;
        int i4;
        ComposerImpl composerImplLJIJJLI = c0f5s.LJIJJLI(3342735);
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
            C0F1P c0f1p = C0F1O.LIZJ;
            InterfaceC387190Ezy interfaceC387190EzyLJII = PaddingKt.LJII(C0F3W.LIZJ(interfaceC387190Ezy), 0.0f, 120, 0.0f, 0.0f, 13);
            composerImplLJIJJLI.LJIILJJIL(733328855);
            C0FH2 c0fh2LIZJ = BoxKt.LIZJ(c0f1p, false, composerImplLJIJJLI);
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
                LIZJ(0, 1, composerImplLJIJJLI, null);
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
            c1iovLJJJJJL.LIZLLL = new ALambdaS37S0102000_8(interfaceC387190Ezy, i, i2, 2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0108  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZJ(int r26, int r27, X.C0F5S r28, X.InterfaceC387190Ezy r29) {
        /*
            Method dump skipped, instructions count: 385
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.kmp.live.commonui.feed.FlexStatusViewKt.LIZJ(int, int, X.0F5S, X.0Ezy):void");
    }

    public static final void LIZ(DuxStatusEnum status, FlexDuxStatusInfo flexDuxStatusInfo, InterfaceC387190Ezy interfaceC387190Ezy, C0F5S c0f5s, int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        InterfaceC387190Ezy interfaceC387190Ezy2 = interfaceC387190Ezy;
        Intrinsics.checkNotNullParameter(status, "status");
        ComposerImpl composerImplLJIJJLI = c0f5s.LJIJJLI(-32703178);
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
            if (composerImplLJIJJLI.LIZLLL(flexDuxStatusInfo)) {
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
            if (composerImplLJIJJLI.LJIIJJI(interfaceC387190Ezy2)) {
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
            if (flexDuxStatusInfo == null) {
                C1IOV c1iovLJJJJJL = composerImplLJIJJLI.LJJJJJL();
                if (c1iovLJJJJJL != null) {
                    c1iovLJJJJJL.LIZLLL = new ALambdaS6S0302000_8(status, flexDuxStatusInfo, interfaceC387190Ezy2, i, i2, 6);
                    return;
                }
                return;
            }
            if (status == DuxStatusEnum.HIDE) {
                C1IOV c1iovLJJJJJL2 = composerImplLJIJJLI.LJJJJJL();
                if (c1iovLJJJJJL2 != null) {
                    c1iovLJJJJJL2.LIZLLL = new ALambdaS6S0302000_8(status, flexDuxStatusInfo, interfaceC387190Ezy2, i, i2, 7);
                    return;
                }
                return;
            }
            composerImplLJIJJLI.LJIILJJIL(773894976);
            composerImplLJIJJLI.LJIILJJIL(-492369756);
            Object objLJII = composerImplLJIJJLI.LJII();
            C0F5S.LIZ.getClass();
            C0F5Y c0f5y = C0F5X.LIZIZ;
            if (objLJII == c0f5y) {
                objLJII = new C385280Ewt(C385290Ewu.LJFF(EmptyCoroutineContext.INSTANCE, composerImplLJIJJLI));
                composerImplLJIJJLI.LJIILIIL(objLJII);
            }
            composerImplLJIJJLI.LJJJJ(false);
            CoroutineScope coroutineScope = ((C385280Ewt) objLJII).a;
            composerImplLJIJJLI.LJJJJ(false);
            composerImplLJIJJLI.LJIILJJIL(1017669955);
            Object objLJII2 = composerImplLJIJJLI.LJII();
            if (objLJII2 == c0f5y) {
                C388910F6o.LJIILIIL();
                objLJII2 = C388910F6o.LJ(120, C385960Exz.LIZ);
                composerImplLJIJJLI.LJIILIIL(objLJII2);
            }
            AnonymousClass0974 anonymousClass0974 = (AnonymousClass0974) objLJII2;
            composerImplLJIJJLI.LJJJJ(false);
            composerImplLJIJJLI.LJIILJJIL(1017671912);
            Object objLJII3 = composerImplLJIJJLI.LJII();
            if (objLJII3 == c0f5y) {
                objLJII3 = new FlexStatusViewKt$FlexStatusView$3$1(anonymousClass0974, null);
                composerImplLJIJJLI.LJIILIIL(objLJII3);
            }
            composerImplLJIJJLI.LJJJJ(false);
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, (Function2) objLJII3, 3, null);
            C0F24.LIZ.getClass();
            C0F1P c0f1p = C0F1O.LIZJ;
            InterfaceC387190Ezy interfaceC387190EzyLJII = PaddingKt.LJII(PaddingKt.LJFF(C0F3W.LIZJ(interfaceC387190Ezy2), 32, 0.0f, 2), 0.0f, ((Number) anonymousClass0974.getValue()).intValue(), 0.0f, 0.0f, 13);
            composerImplLJIJJLI.LJIILJJIL(733328855);
            C0FH2 c0fh2LIZJ = BoxKt.LIZJ(c0f1p, false, composerImplLJIJJLI);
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
                int i8 = C385670ExW.LIZ[status.ordinal()];
                if (i8 != 1) {
                    if (i8 != 2) {
                        if (i8 != 3) {
                            composerImplLJIJJLI.LJIILJJIL(-1412155074);
                            composerImplLJIJJLI.LJJJJ(false);
                        } else {
                            composerImplLJIJJLI.LJIILJJIL(-1412228854);
                            flexDuxStatusInfo.LIZIZ.invoke(composerImplLJIJJLI, 0);
                            composerImplLJIJJLI.LJJJJ(false);
                        }
                    } else {
                        composerImplLJIJJLI.LJIILJJIL(-1412319126);
                        flexDuxStatusInfo.LIZ.invoke(composerImplLJIJJLI, 0);
                        composerImplLJIJJLI.LJJJJ(false);
                    }
                } else {
                    composerImplLJIJJLI.LJIILJJIL(-1412411320);
                    flexDuxStatusInfo.LIZJ.invoke(composerImplLJIJJLI, 0);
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
        C1IOV c1iovLJJJJJL3 = composerImplLJIJJLI.LJJJJJL();
        if (c1iovLJJJJJL3 != null) {
            c1iovLJJJJJL3.LIZLLL = new ALambdaS6S0302000_8(status, flexDuxStatusInfo, interfaceC387190Ezy2, i, i2, 8);
        }
    }
}
