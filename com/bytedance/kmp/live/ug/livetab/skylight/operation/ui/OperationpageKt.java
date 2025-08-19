package com.bytedance.kmp.live.ug.livetab.skylight.operation.ui;

import X.AbstractC390240FBr;
import X.AnonymousClass0974;
import X.C0F1O;
import X.C0F1P;
import X.C0F1U;
import X.C0F24;
import X.C0F3B;
import X.C0F3L;
import X.C0F3W;
import X.C0F4V;
import X.C0F4W;
import X.C0F4Y;
import X.C0F5S;
import X.C0F5V;
import X.C0F5X;
import X.C0F5Y;
import X.C0F6I;
import X.C0F6S;
import X.C0F7Q;
import X.C0FAT;
import X.C0FAV;
import X.C0FAZ;
import X.C0FBA;
import X.C0FC8;
import X.C0FH2;
import X.C0FIE;
import X.C0FKW;
import X.C0FRQ;
import X.C1IOV;
import X.C1IP8;
import X.C371090Ea0;
import X.C385390Ex4;
import X.C387080Ezn;
import X.C387180Ezx;
import X.C387540F1h;
import X.C388350F4k;
import X.C388650F5o;
import X.C388750F5y;
import X.C388910F6o;
import X.C389200F7r;
import X.C389280F7z;
import X.InterfaceC370670EYk;
import X.InterfaceC387190Ezy;
import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Typeface;
import android.os.Build;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.bytedance.kmp.live.commonui.feed.FlexListFeedKt;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS198S0101000_8;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SpreadBuilder;

/* loaded from: classes54.dex */
public final class OperationpageKt {
    public static final void LIZJ(C385390Ex4 viewModel, C0F5S c0f5s, int i) {
        int i2;
        int i3;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        ComposerImpl composerImplLJIJJLI = c0f5s.LJIJJLI(43260071);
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
            C387180Ezx c387180Ezx = InterfaceC387190Ezy.LIZ;
            InterfaceC387190Ezy interfaceC387190EzyLIZJ = C0F3W.LIZJ(c387180Ezx);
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
                C0F4Y.LIZ(C0F3W.LJ(c387180Ezx, 44), composerImplLJIJJLI);
                LIZ(viewModel.c, composerImplLJIJJLI, 0);
                C0F4Y.LIZ(C0F3W.LJ(c387180Ezx, 12), composerImplLJIJJLI);
                LIZLLL(viewModel, composerImplLJIJJLI, i2 & 14);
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
            c1iovLJJJJJL.LIZLLL = new ALambdaS198S0101000_8(viewModel, i, 30);
        }
    }

    public static final void LIZLLL(C385390Ex4 viewModel, C0F5S c0f5s, int i) {
        int i2;
        int i3;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        ComposerImpl composerImplLJIJJLI = c0f5s.LJIJJLI(525632708);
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
            C388910F6o.LIZ(viewModel.b.LIZ, composerImplLJIJJLI);
            InterfaceC387190Ezy interfaceC387190EzyLIZJ = C0F3W.LIZJ(InterfaceC387190Ezy.LIZ);
            composerImplLJIJJLI.LJIILJJIL(733328855);
            C0F24.LIZ.getClass();
            C0FH2 c0fh2LIZJ = BoxKt.LIZJ(C0F1O.LIZIZ, false, composerImplLJIJJLI);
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
                FlexListFeedKt.LIZ(viewModel.d, composerImplLJIJJLI, 0);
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
            c1iovLJJJJJL.LIZLLL = new ALambdaS198S0101000_8(viewModel, i, 31);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0194  */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZIZ(X.C385390Ex4 r22, X.C0F5S r23, int r24) {
        /*
            Method dump skipped, instructions count: 504
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.kmp.live.ug.livetab.skylight.operation.ui.OperationpageKt.LIZIZ(X.0Ex4, X.0F5S, int):void");
    }

    public static final void LIZ(C0F6S viewModel, C0F5S c0f5s, int i) {
        int i2;
        int i3;
        int i4;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        ComposerImpl composerImplLJIJJLI = c0f5s.LJIJJLI(-1693058798);
        if ((i & 6) == 0) {
            if (composerImplLJIJJLI.LIZLLL(viewModel)) {
                i4 = 4;
            } else {
                i4 = 2;
            }
            i2 = i4 | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerImplLJIJJLI.LJIIZILJ()) {
            composerImplLJIJJLI.LJIJ();
        } else {
            AnonymousClass0974 anonymousClass0974LIZ = C388910F6o.LIZ(viewModel.LIZ, composerImplLJIJJLI);
            C387180Ezx c387180Ezx = InterfaceC387190Ezy.LIZ;
            InterfaceC387190Ezy interfaceC387190EzyLJ = C0F3W.LJ(C0F3W.LIZLLL(c387180Ezx), 44);
            composerImplLJIJJLI.LJIILJJIL(733328855);
            C0F24.LIZ.getClass();
            C0F1P c0f1p = C0F1O.LIZIZ;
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
                Function2<ComposeUiNode, C0FH2, Unit> function2 = ComposeUiNode.Companion.LJ;
                C388350F4k.LIZ(composerImplLJIJJLI, c0fh2LIZJ, function2);
                Function2<ComposeUiNode, C0FKW, Unit> function22 = ComposeUiNode.Companion.LIZLLL;
                C388350F4k.LIZ(composerImplLJIJJLI, c0frqLJJIZ, function22);
                Function2<ComposeUiNode, Integer, Unit> function23 = ComposeUiNode.Companion.LJFF;
                if (composerImplLJIJJLI.LJJJI || !Intrinsics.areEqual(composerImplLJIJJLI.LJII(), Integer.valueOf(iLIZ))) {
                    composerImplLJIJJLI.LJIILIIL(Integer.valueOf(iLIZ));
                    composerImplLJIJJLI.LJJI(Integer.valueOf(iLIZ), function23);
                }
                composableLambdaImplLIZ.invoke(new C0F4V(composerImplLJIJJLI), composerImplLJIJJLI, 0);
                composerImplLJIJJLI.LJIILJJIL(2058660585);
                C0F1U c0f1u = C0F1U.LIZ;
                float f = 7;
                InterfaceC387190Ezy interfaceC387190EzyLJII = PaddingKt.LJII(C0F3W.LIZIZ(C0F3W.LJIIIZ(c387180Ezx, 42)), 12, f, 0.0f, f, 4);
                composerImplLJIJJLI.LJIILJJIL(733328855);
                C0FH2 c0fh2LIZJ2 = BoxKt.LIZJ(c0f1p, false, composerImplLJIJJLI);
                composerImplLJIJJLI.LJIILJJIL(-1323940314);
                int iLIZ2 = C0F5V.LIZ(composerImplLJIJJLI);
                C0FRQ c0frqLJJIZ2 = composerImplLJIJJLI.LJJIZ();
                ComposableLambdaImpl composableLambdaImplLIZ2 = C0F4W.LIZ(interfaceC387190EzyLJII);
                if (composerImplLJIJJLI.LIZIZ instanceof C1IP8) {
                    composerImplLJIJJLI.LJIIJ();
                    if (composerImplLJIJJLI.LJJJI) {
                        composerImplLJIJJLI.LJIIIIZZ(function0);
                    } else {
                        composerImplLJIJJLI.LJFF();
                    }
                    C388350F4k.LIZ(composerImplLJIJJLI, c0fh2LIZJ2, function2);
                    C388350F4k.LIZ(composerImplLJIJJLI, c0frqLJJIZ2, function22);
                    if (composerImplLJIJJLI.LJJJI || !Intrinsics.areEqual(composerImplLJIJJLI.LJII(), Integer.valueOf(iLIZ2))) {
                        composerImplLJIJJLI.LJIILIIL(Integer.valueOf(iLIZ2));
                        composerImplLJIJJLI.LJJI(Integer.valueOf(iLIZ2), function23);
                    }
                    composableLambdaImplLIZ2.invoke(new C0F4V(composerImplLJIJJLI), composerImplLJIJJLI, 0);
                    composerImplLJIJJLI.LJIILJJIL(2058660585);
                    composerImplLJIJJLI.LJIILJJIL(-1750048220);
                    Object objLJII = composerImplLJIJJLI.LJII();
                    C0F5S.LIZ.getClass();
                    C0F5Y c0f5y = C0F5X.LIZIZ;
                    if (objLJII == c0f5y) {
                        objLJII = new C371090Ea0();
                        composerImplLJIJJLI.LJIILIIL(objLJII);
                    }
                    InterfaceC370670EYk interfaceC370670EYk = (InterfaceC370670EYk) objLJII;
                    composerImplLJIJJLI.LJJJJ(false);
                    composerImplLJIJJLI.LJIILJJIL(-1750045921);
                    boolean zLIZLLL = composerImplLJIJJLI.LIZLLL(viewModel);
                    Object objLJII2 = composerImplLJIJJLI.LJII();
                    if (zLIZLLL || objLJII2 == c0f5y) {
                        objLJII2 = new ALambdaS839S0100000_8(viewModel, 111);
                        composerImplLJIJJLI.LJIILIIL(objLJII2);
                    }
                    composerImplLJIJJLI.LJJJJ(false);
                    InterfaceC387190Ezy interfaceC387190EzyLIZ = C387080Ezn.LIZ(c387180Ezx, interfaceC370670EYk, null, true, null, null, (Function0) objLJII2);
                    composerImplLJIJJLI.LJIILJJIL(733328855);
                    C0FH2 c0fh2LIZJ3 = BoxKt.LIZJ(c0f1p, false, composerImplLJIJJLI);
                    composerImplLJIJJLI.LJIILJJIL(-1323940314);
                    int iLIZ3 = C0F5V.LIZ(composerImplLJIJJLI);
                    C0FRQ c0frqLJJIZ3 = composerImplLJIJJLI.LJJIZ();
                    ComposableLambdaImpl composableLambdaImplLIZ3 = C0F4W.LIZ(interfaceC387190EzyLIZ);
                    if (composerImplLJIJJLI.LIZIZ instanceof C1IP8) {
                        composerImplLJIJJLI.LJIIJ();
                        if (composerImplLJIJJLI.LJJJI) {
                            composerImplLJIJJLI.LJIIIIZZ(function0);
                        } else {
                            composerImplLJIJJLI.LJFF();
                        }
                        C388350F4k.LIZ(composerImplLJIJJLI, c0fh2LIZJ3, function2);
                        C388350F4k.LIZ(composerImplLJIJJLI, c0frqLJJIZ3, function22);
                        if (composerImplLJIJJLI.LJJJI || !Intrinsics.areEqual(composerImplLJIJJLI.LJII(), Integer.valueOf(iLIZ3))) {
                            composerImplLJIJJLI.LJIILIIL(Integer.valueOf(iLIZ3));
                            composerImplLJIJJLI.LJJI(Integer.valueOf(iLIZ3), function23);
                        }
                        composableLambdaImplLIZ3.invoke(new C0F4V(composerImplLJIJJLI), composerImplLJIJJLI, 0);
                        composerImplLJIJJLI.LJIILJJIL(2058660585);
                        C389280F7z c389280F7z = ((C388750F5y) anonymousClass0974LIZ.getValue()).LIZ;
                        composerImplLJIJJLI.LJIILJJIL(-144012506);
                        if (c389280F7z == null) {
                            i3 = 733328855;
                        } else {
                            i3 = 733328855;
                            ImageKt.LIZ(C0F6I.LIZ(c389280F7z, composerImplLJIJJLI), "返回", C0F3W.LJII(c387180Ezx, 30), null, null, 0.0f, null, composerImplLJIJJLI, 432, 120);
                        }
                        final int i5 = 0;
                        composerImplLJIJJLI.LJJJJ(false);
                        composerImplLJIJJLI.LJJJJ(false);
                        composerImplLJIJJLI.LJJJJ(true);
                        composerImplLJIJJLI.LJJJJ(false);
                        composerImplLJIJJLI.LJJJJ(false);
                        composerImplLJIJJLI.LJJJJ(false);
                        composerImplLJIJJLI.LJJJJ(true);
                        composerImplLJIJJLI.LJJJJ(false);
                        composerImplLJIJJLI.LJJJJ(false);
                        InterfaceC387190Ezy interfaceC387190EzyLIZ2 = c0f1u.LIZ(C0F3W.LJIIL(c387180Ezx, null, 3), C0F1O.LJFF);
                        composerImplLJIJJLI.LJIILJJIL(i3);
                        C0FH2 c0fh2LIZJ4 = BoxKt.LIZJ(c0f1p, false, composerImplLJIJJLI);
                        composerImplLJIJJLI.LJIILJJIL(-1323940314);
                        int iLIZ4 = C0F5V.LIZ(composerImplLJIJJLI);
                        C0FRQ c0frqLJJIZ4 = composerImplLJIJJLI.LJJIZ();
                        ComposableLambdaImpl composableLambdaImplLIZ4 = C0F4W.LIZ(interfaceC387190EzyLIZ2);
                        if (composerImplLJIJJLI.LIZIZ instanceof C1IP8) {
                            composerImplLJIJJLI.LJIIJ();
                            if (composerImplLJIJJLI.LJJJI) {
                                composerImplLJIJJLI.LJIIIIZZ(function0);
                            } else {
                                composerImplLJIJJLI.LJFF();
                            }
                            C388350F4k.LIZ(composerImplLJIJJLI, c0fh2LIZJ4, function2);
                            C388350F4k.LIZ(composerImplLJIJJLI, c0frqLJJIZ4, function22);
                            if (composerImplLJIJJLI.LJJJI || !Intrinsics.areEqual(composerImplLJIJJLI.LJII(), Integer.valueOf(iLIZ4))) {
                                composerImplLJIJJLI.LJIILIIL(Integer.valueOf(iLIZ4));
                                composerImplLJIJJLI.LJJI(Integer.valueOf(iLIZ4), function23);
                            }
                            composableLambdaImplLIZ4.invoke(new C0F4V(composerImplLJIJJLI), composerImplLJIJJLI, 0);
                            composerImplLJIJJLI.LJIILJJIL(2058660585);
                            String str = ((C388750F5y) anonymousClass0974LIZ.getValue()).LIZIZ;
                            long j = C0FBA.LIZIZ;
                            long jLIZJ = C0FIE.LIZJ(20);
                            C387540F1h c387540F1h = C387540F1h.e;
                            C0FC8[] c0fc8Arr = new C0FC8[1];
                            Intrinsics.checkNotNullParameter(new Object() { // from class: X.0Ewr
                            }, "<this>");
                            C389200F7r resource = (C389200F7r) C0F7Q.LIZ.getValue();
                            Intrinsics.checkNotNullParameter(resource, "resource");
                            composerImplLJIJJLI.LJIILJJIL(1348157200);
                            final C387540F1h c387540F1h2 = C387540F1h.h;
                            final String str2 = resource.LIZ;
                            final AssetManager assets = ((Context) composerImplLJIJJLI.LJIILLIIL(AndroidCompositionLocals_androidKt.LIZIZ)).getAssets();
                            Intrinsics.checkNotNullExpressionValue(assets, "getAssets(...)");
                            C0FAZ[] c0fazArr = new C0FAZ[0];
                            SpreadBuilder spreadBuilder = new SpreadBuilder(3);
                            final int i6 = c387540F1h2.a;
                            if (1 <= i6 && i6 < 1001) {
                                spreadBuilder.add(new C0FAZ(i6) { // from class: X.0FAX
                                    public final String LIZ = "wght";
                                    public final int LIZIZ;

                                    @Override // X.C0FAZ
                                    public final void LIZIZ() {
                                    }

                                    @Override // X.C0FAZ
                                    public final float LIZ() {
                                        return this.LIZIZ;
                                    }

                                    @Override // X.C0FAZ
                                    public final String LIZJ() {
                                        return this.LIZ;
                                    }

                                    public final int hashCode() {
                                        return (this.LIZ.hashCode() * 31) + this.LIZIZ;
                                    }

                                    public final String toString() {
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("FontVariation.Setting(axisName='");
                                        sb.append(this.LIZ);
                                        sb.append("', value=");
                                        sb.append(this.LIZIZ);
                                        sb.append(')');
                                        return StringBuilderCache.release(sb);
                                    }

                                    {
                                        this.LIZIZ = i6;
                                    }

                                    public final boolean equals(Object obj) {
                                        if (this == obj) {
                                            return true;
                                        }
                                        if (!(obj instanceof C0FAX)) {
                                            return false;
                                        }
                                        C0FAX c0fax = (C0FAX) obj;
                                        if (Intrinsics.areEqual(this.LIZ, c0fax.LIZ) && this.LIZIZ == c0fax.LIZIZ) {
                                            return true;
                                        }
                                        return false;
                                    }
                                });
                                final float f2 = 0;
                                if (0.0f <= f2 && f2 <= 1.0f) {
                                    spreadBuilder.add(new C0FAZ(f2) { // from class: X.0FAW
                                        public final String LIZ = "ital";
                                        public final float LIZIZ;

                                        @Override // X.C0FAZ
                                        public final void LIZIZ() {
                                        }

                                        @Override // X.C0FAZ
                                        public final float LIZ() {
                                            return this.LIZIZ;
                                        }

                                        @Override // X.C0FAZ
                                        public final String LIZJ() {
                                            return this.LIZ;
                                        }

                                        public final int hashCode() {
                                            return (this.LIZ.hashCode() * 31) + Float.floatToIntBits(this.LIZIZ);
                                        }

                                        public final String toString() {
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append("FontVariation.Setting(axisName='");
                                            sb.append(this.LIZ);
                                            sb.append("', value=");
                                            sb.append(this.LIZIZ);
                                            sb.append(')');
                                            return StringBuilderCache.release(sb);
                                        }

                                        {
                                            this.LIZIZ = f2;
                                        }

                                        public final boolean equals(Object obj) {
                                            if (this == obj) {
                                                return true;
                                            }
                                            if (!(obj instanceof C0FAW)) {
                                                return false;
                                            }
                                            C0FAW c0faw = (C0FAW) obj;
                                            if (Intrinsics.areEqual(this.LIZ, c0faw.LIZ) && this.LIZIZ == c0faw.LIZIZ) {
                                                return true;
                                            }
                                            return false;
                                        }
                                    });
                                    spreadBuilder.addSpread(c0fazArr);
                                    final C0FAV c0fav = new C0FAV((C0FAZ[]) spreadBuilder.toArray(new C0FAZ[spreadBuilder.size()]));
                                    AbstractC390240FBr abstractC390240FBr = new AbstractC390240FBr(assets, str2, c387540F1h2, i5, c0fav) { // from class: X.0FBq
                                        public final AssetManager LJII;
                                        public final String LJIIIIZZ;

                                        public final int hashCode() {
                                            return (this.LJIIIIZZ.hashCode() * 31) + this.LIZJ.hashCode();
                                        }

                                        public final String toString() {
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append("Font(assetManager, path=");
                                            sb.append(this.LJIIIIZZ);
                                            sb.append(", weight=");
                                            sb.append(this.LIZLLL);
                                            sb.append(", style=");
                                            sb.append((Object) C0FD4.LIZ(this.LJ));
                                            sb.append(')');
                                            return StringBuilderCache.release(sb);
                                        }

                                        @Override // X.AbstractC390240FBr
                                        public final Typeface LIZJ(Context context) {
                                            if (Build.VERSION.SDK_INT >= 26) {
                                                return C390220FBp.LIZ.LIZ(this.LJII, this.LJIIIIZZ, context, this.LIZJ);
                                            }
                                            return Typeface.createFromAsset(this.LJII, this.LJIIIIZZ);
                                        }

                                        public final boolean equals(Object obj) {
                                            if (this == obj) {
                                                return true;
                                            }
                                            if (!(obj instanceof C390230FBq)) {
                                                return false;
                                            }
                                            C390230FBq c390230FBq = (C390230FBq) obj;
                                            if (Intrinsics.areEqual(this.LJIIIIZZ, c390230FBq.LJIIIIZZ) && Intrinsics.areEqual(this.LIZJ, c390230FBq.LIZJ)) {
                                                return true;
                                            }
                                            return false;
                                        }

                                        {
                                            super(c387540F1h2, i5, c0fav);
                                            this.LJII = assets;
                                            this.LJIIIIZZ = str2;
                                            this.LJI = LIZJ(null);
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append("asset:");
                                            sb.append(str2);
                                            StringBuilderCache.release(sb);
                                        }
                                    };
                                    composerImplLJIJJLI.LJJJJ(false);
                                    c0fc8Arr[0] = abstractC390240FBr;
                                    TextKt.LIZ(str, null, j, jLIZJ, null, c387540F1h, new C0FAT(ArraysKt___ArraysJvmKt.asList(c0fc8Arr)), 0L, null, null, 0L, 0, false, 0, 0, null, null, composerImplLJIJJLI, 200064, 0, 130962);
                                    composerImplLJIJJLI.LJJJJ(false);
                                    composerImplLJIJJLI.LJJJJ(true);
                                    composerImplLJIJJLI.LJJJJ(false);
                                    composerImplLJIJJLI.LJJJJ(false);
                                    composerImplLJIJJLI.LJJJJ(false);
                                    composerImplLJIJJLI.LJJJJ(true);
                                    composerImplLJIJJLI.LJJJJ(false);
                                    composerImplLJIJJLI.LJJJJ(false);
                                } else {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("'ital' must be in 0.0f..1.0f. Actual: ");
                                    sb.append(f2);
                                    String strRelease = StringBuilderCache.release(sb);
                                    strRelease.toString();
                                    throw new IllegalArgumentException(strRelease);
                                }
                            } else {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("'wght' value must be in [1, 1000]. Actual: ");
                                sb2.append(i6);
                                String strRelease2 = StringBuilderCache.release(sb2);
                                strRelease2.toString();
                                throw new IllegalArgumentException(strRelease2);
                            }
                        } else {
                            C0F5V.LIZIZ();
                            throw null;
                        }
                    } else {
                        C0F5V.LIZIZ();
                        throw null;
                    }
                } else {
                    C0F5V.LIZIZ();
                    throw null;
                }
            } else {
                C0F5V.LIZIZ();
                throw null;
            }
        }
        C1IOV c1iovLJJJJJL = composerImplLJIJJLI.LJJJJJL();
        if (c1iovLJJJJJL != null) {
            c1iovLJJJJJL.LIZLLL = new ALambdaS198S0101000_8(viewModel, i, 28);
        }
    }
}
