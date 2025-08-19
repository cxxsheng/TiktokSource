package com.bytedance.kmp.live.ug.livetab.skylight;

import X.AnonymousClass0974;
import X.C0F1O;
import X.C0F24;
import X.C0F27;
import X.C0F3B;
import X.C0F3J;
import X.C0F3W;
import X.C0F4V;
import X.C0F4W;
import X.C0F4Y;
import X.C0F5S;
import X.C0F5V;
import X.C0F5X;
import X.C0F5Y;
import X.C0FA5;
import X.C0FB9;
import X.C0FH2;
import X.C0FKW;
import X.C0FRQ;
import X.C1IOV;
import X.C1IP8;
import X.C384320EvL;
import X.C385290Ewu;
import X.C386450Eym;
import X.C387180Ezx;
import X.C388350F4k;
import X.C388640F5n;
import X.C388910F6o;
import X.InterfaceC384520Evf;
import X.InterfaceC387190Ezy;
import androidx.compose.animation.core.Animatable;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.IntrinsicSize;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.material.DividerKt;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.node.ComposeUiNode;
import com.bytedance.kmp.live.ug.livetab.skylight.appointment.ui.SkyLightAppointmentComponentKt;
import com.bytedance.kmp.live.ug.livetab.skylight.oftenwatchskylight.ui.SkyLightOftenWatchComponentKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS140S0201000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class LiveTabSkylightUserComponentKt {
    public static final void LIZ(LiveTabSkylightViewModel viewModel, C384320EvL uiState, C0F5S c0f5s, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(uiState, "uiState");
        ComposerImpl composerImplLJIJJLI = c0f5s.LJIJJLI(-1001022501);
        if ((i & 6) == 0) {
            if (composerImplLJIJJLI.LJIIJJI(viewModel)) {
                i6 = 4;
            } else {
                i6 = 2;
            }
            i2 = i6 | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            if (composerImplLJIJJLI.LIZLLL(uiState)) {
                i5 = 32;
            } else {
                i5 = 16;
            }
            i2 |= i5;
        }
        if ((i2 & 19) == 18 && composerImplLJIJJLI.LJIIZILJ()) {
            composerImplLJIJJLI.LJIJ();
        } else {
            composerImplLJIJJLI.LJIILJJIL(-931491047);
            Object objLJII = composerImplLJIJJLI.LJII();
            C0F5S.LIZ.getClass();
            C0F5Y c0f5y = C0F5X.LIZIZ;
            if (objLJII == c0f5y) {
                objLJII = C386450Eym.LIZ(0.0f);
                composerImplLJIJJLI.LJIILIIL(objLJII);
            }
            Animatable animatable = (Animatable) objLJII;
            composerImplLJIJJLI.LJJJJ(false);
            AnonymousClass0974 anonymousClass0974LIZ = C388910F6o.LIZ(viewModel.LIZIZ.LIZJ, composerImplLJIJJLI);
            InterfaceC384520Evf interfaceC384520Evf = (InterfaceC384520Evf) composerImplLJIJJLI.LJIILLIIL(C0FA5.LIZ);
            Boolean boolValueOf = Boolean.valueOf(uiState.LIZIZ);
            composerImplLJIJJLI.LJIILJJIL(-931484896);
            boolean zLIZLLL = composerImplLJIJJLI.LIZLLL(uiState) | composerImplLJIJJLI.LIZLLL(interfaceC384520Evf);
            Object objLJII2 = composerImplLJIJJLI.LJII();
            if (zLIZLLL || objLJII2 == c0f5y) {
                objLJII2 = new LiveTabSkylightUserComponentKt$LiveTabSkylightUserComponent$1$1(uiState, interfaceC384520Evf, null);
                composerImplLJIJJLI.LJIILIIL(objLJII2);
            }
            composerImplLJIJJLI.LJJJJ(false);
            C385290Ewu.LIZLLL(boolValueOf, (Function2) objLJII2, composerImplLJIJJLI);
            Boolean boolValueOf2 = Boolean.valueOf(((Boolean) anonymousClass0974LIZ.getValue()).booleanValue());
            composerImplLJIJJLI.LJIILJJIL(-931480469);
            boolean zLJIIJJI = composerImplLJIJJLI.LJIIJJI(anonymousClass0974LIZ) | composerImplLJIJJLI.LIZLLL(animatable);
            Object objLJII3 = composerImplLJIJJLI.LJII();
            if (zLJIIJJI || objLJII3 == c0f5y) {
                objLJII3 = new LiveTabSkylightUserComponentKt$LiveTabSkylightUserComponent$2$1(animatable, anonymousClass0974LIZ, null);
                composerImplLJIJJLI.LJIILIIL(objLJII3);
            }
            composerImplLJIJJLI.LJJJJ(false);
            C385290Ewu.LIZLLL(boolValueOf2, (Function2) objLJII3, composerImplLJIJJLI);
            if (uiState.LIZIZ) {
                C387180Ezx c387180Ezx = InterfaceC387190Ezy.LIZ;
                InterfaceC387190Ezy interfaceC387190EzyLIZLLL = C0F3W.LIZLLL(c387180Ezx);
                composerImplLJIJJLI.LJIILJJIL(693286680);
                C0F3J c0f3j = C0F3B.LIZ;
                C0F24.LIZ.getClass();
                C0FH2 c0fh2LIZ = C388640F5n.LIZ(c0f3j, C0F1O.LJIIIZ, composerImplLJIJJLI);
                composerImplLJIJJLI.LJIILJJIL(-1323940314);
                int iLIZ = C0F5V.LIZ(composerImplLJIJJLI);
                C0FRQ c0frqLJJIZ = composerImplLJIJJLI.LJJIZ();
                ComposeUiNode.LJFF.getClass();
                Function0<ComposeUiNode> function0 = ComposeUiNode.Companion.LIZIZ;
                ComposableLambdaImpl composableLambdaImplLIZ = C0F4W.LIZ(interfaceC387190EzyLIZLLL);
                if (composerImplLJIJJLI.LIZIZ instanceof C1IP8) {
                    composerImplLJIJJLI.LJIIJ();
                    if (composerImplLJIJJLI.LJJJI) {
                        composerImplLJIJJLI.LJIIIIZZ(function0);
                    } else {
                        composerImplLJIJJLI.LJFF();
                    }
                    Function2<ComposeUiNode, C0FH2, Unit> function2 = ComposeUiNode.Companion.LJ;
                    C388350F4k.LIZ(composerImplLJIJJLI, c0fh2LIZ, function2);
                    Function2<ComposeUiNode, C0FKW, Unit> function22 = ComposeUiNode.Companion.LIZLLL;
                    C388350F4k.LIZ(composerImplLJIJJLI, c0frqLJJIZ, function22);
                    Function2<ComposeUiNode, Integer, Unit> function23 = ComposeUiNode.Companion.LJFF;
                    if (composerImplLJIJJLI.LJJJI || !Intrinsics.areEqual(composerImplLJIJJLI.LJII(), Integer.valueOf(iLIZ))) {
                        composerImplLJIJJLI.LJIILIIL(Integer.valueOf(iLIZ));
                        composerImplLJIJJLI.LJJI(Integer.valueOf(iLIZ), function23);
                    }
                    composableLambdaImplLIZ.invoke(new C0F4V(composerImplLJIJJLI), composerImplLJIJJLI, 0);
                    composerImplLJIJJLI.LJIILJJIL(2058660585);
                    composerImplLJIJJLI.LJIILJJIL(1546430087);
                    if (uiState.LIZJ) {
                        InterfaceC387190Ezy interfaceC387190EzyLIZ = C0F27.LIZ(c387180Ezx, IntrinsicSize.Max);
                        if (!uiState.LIZJ) {
                            i4 = 0;
                        } else {
                            i4 = uiState.LJIIJJI + uiState.LJIIL + uiState.LJIILIIL;
                        }
                        InterfaceC387190Ezy interfaceC387190EzyLIZJ = SkyLightOftenWatchComponentKt.LIZJ(PaddingKt.LJII(C0F3W.LJ(interfaceC387190EzyLIZ, i4), 0.0f, uiState.LJIIL, 0.0f, uiState.LJIILIIL, 5));
                        composerImplLJIJJLI.LJIILJJIL(733328855);
                        C0FH2 c0fh2LIZJ = BoxKt.LIZJ(C0F1O.LIZIZ, false, composerImplLJIJJLI);
                        composerImplLJIJJLI.LJIILJJIL(-1323940314);
                        int iLIZ2 = C0F5V.LIZ(composerImplLJIJJLI);
                        C0FRQ c0frqLJJIZ2 = composerImplLJIJJLI.LJJIZ();
                        ComposableLambdaImpl composableLambdaImplLIZ2 = C0F4W.LIZ(interfaceC387190EzyLIZJ);
                        if (composerImplLJIJJLI.LIZIZ instanceof C1IP8) {
                            composerImplLJIJJLI.LJIIJ();
                            if (composerImplLJIJJLI.LJJJI) {
                                composerImplLJIJJLI.LJIIIIZZ(function0);
                            } else {
                                composerImplLJIJJLI.LJFF();
                            }
                            C388350F4k.LIZ(composerImplLJIJJLI, c0fh2LIZJ, function2);
                            C388350F4k.LIZ(composerImplLJIJJLI, c0frqLJJIZ2, function22);
                            if (composerImplLJIJJLI.LJJJI || !Intrinsics.areEqual(composerImplLJIJJLI.LJII(), Integer.valueOf(iLIZ2))) {
                                composerImplLJIJJLI.LJIILIIL(Integer.valueOf(iLIZ2));
                                composerImplLJIJJLI.LJJI(Integer.valueOf(iLIZ2), function23);
                            }
                            composableLambdaImplLIZ2.invoke(new C0F4V(composerImplLJIJJLI), composerImplLJIJJLI, 0);
                            composerImplLJIJJLI.LJIILJJIL(2058660585);
                            SkyLightAppointmentComponentKt.LIZ(viewModel.LJFF, animatable, composerImplLJIJJLI, 64);
                            composerImplLJIJJLI.LJJJJ(false);
                            composerImplLJIJJLI.LJJJJ(true);
                            composerImplLJIJJLI.LJJJJ(false);
                            composerImplLJIJJLI.LJJJJ(false);
                        } else {
                            C0F5V.LIZIZ();
                            throw null;
                        }
                    }
                    composerImplLJIJJLI.LJJJJ(false);
                    composerImplLJIJJLI.LJIILJJIL(1546445081);
                    if (uiState.LIZJ) {
                        C0F4Y.LIZ(C0F3W.LJIIIZ(c387180Ezx, 6), composerImplLJIJJLI);
                        DividerKt.LIZ(PaddingKt.LJII(C0F3W.LJIIIZ(C0F3W.LJ(c387180Ezx, 59), 1), 0.0f, 35, 0.0f, 0.0f, 13), C0FB9.LIZIZ(536870911), 0.0f, 0.0f, composerImplLJIJJLI, 54, 12);
                        C0F4Y.LIZ(C0F3W.LJIIIZ(c387180Ezx, 11), composerImplLJIJJLI);
                    }
                    composerImplLJIJJLI.LJJJJ(false);
                    FillElement fillElement = C0F3W.LIZ;
                    if (!uiState.LIZIZ) {
                        i3 = 0;
                    } else {
                        i3 = uiState.LJIIIIZZ + uiState.LJIIIZ + uiState.LJIIJ;
                    }
                    InterfaceC387190Ezy interfaceC387190EzyLJ = C0F3W.LJ(fillElement, i3);
                    float f = 0;
                    InterfaceC387190Ezy interfaceC387190EzyLJI = PaddingKt.LJI(interfaceC387190EzyLJ, f, uiState.LJIIIZ, f, uiState.LJIIJ);
                    composerImplLJIJJLI.LJIILJJIL(733328855);
                    C0FH2 c0fh2LIZJ2 = BoxKt.LIZJ(C0F1O.LIZIZ, false, composerImplLJIJJLI);
                    composerImplLJIJJLI.LJIILJJIL(-1323940314);
                    int iLIZ3 = C0F5V.LIZ(composerImplLJIJJLI);
                    C0FRQ c0frqLJJIZ3 = composerImplLJIJJLI.LJJIZ();
                    ComposableLambdaImpl composableLambdaImplLIZ3 = C0F4W.LIZ(interfaceC387190EzyLJI);
                    if (composerImplLJIJJLI.LIZIZ instanceof C1IP8) {
                        composerImplLJIJJLI.LJIIJ();
                        if (composerImplLJIJJLI.LJJJI) {
                            composerImplLJIJJLI.LJIIIIZZ(function0);
                        } else {
                            composerImplLJIJJLI.LJFF();
                        }
                        C388350F4k.LIZ(composerImplLJIJJLI, c0fh2LIZJ2, function2);
                        C388350F4k.LIZ(composerImplLJIJJLI, c0frqLJJIZ3, function22);
                        if (composerImplLJIJJLI.LJJJI || !Intrinsics.areEqual(composerImplLJIJJLI.LJII(), Integer.valueOf(iLIZ3))) {
                            composerImplLJIJJLI.LJIILIIL(Integer.valueOf(iLIZ3));
                            composerImplLJIJJLI.LJJI(Integer.valueOf(iLIZ3), function23);
                        }
                        composableLambdaImplLIZ3.invoke(new C0F4V(composerImplLJIJJLI), composerImplLJIJJLI, 0);
                        composerImplLJIJJLI.LJIILJJIL(2058660585);
                        SkyLightOftenWatchComponentKt.LIZ(viewModel.LIZJ, animatable, uiState.LIZJ, composerImplLJIJJLI, 64);
                        composerImplLJIJJLI.LJJJJ(false);
                        composerImplLJIJJLI.LJJJJ(true);
                        composerImplLJIJJLI.LJJJJ(false);
                        composerImplLJIJJLI.LJJJJ(false);
                        composerImplLJIJJLI.LJJJJ(false);
                        composerImplLJIJJLI.LJJJJ(true);
                        composerImplLJIJJLI.LJJJJ(false);
                        composerImplLJIJJLI.LJJJJ(false);
                    } else {
                        C0F5V.LIZIZ();
                        throw null;
                    }
                } else {
                    C0F5V.LIZIZ();
                    throw null;
                }
            }
        }
        C1IOV c1iovLJJJJJL = composerImplLJIJJLI.LJJJJJL();
        if (c1iovLJJJJJL != null) {
            c1iovLJJJJJL.LIZLLL = new ALambdaS140S0201000_8(viewModel, uiState, i, 20);
        }
    }
}
