package com.bytedance.kmp.touch_infra.commonsubscibe.ui_layer.compose.page.impl;

import X.C0F1O;
import X.C0F1S;
import X.C0F24;
import X.C0F3B;
import X.C0F3J;
import X.C0F3L;
import X.C0F3W;
import X.C0F49;
import X.C0F4V;
import X.C0F4W;
import X.C0F4Y;
import X.C0F5S;
import X.C0F5V;
import X.C0F5X;
import X.C0F5Y;
import X.C0F5Z;
import X.C0F6K;
import X.C0F99;
import X.C0FH2;
import X.C0FIE;
import X.C0FIR;
import X.C0FKW;
import X.C0FRQ;
import X.C1IOV;
import X.C1IP8;
import X.C2405571IzY;
import X.C371090Ea0;
import X.C385040EwV;
import X.C385110Ewc;
import X.C387080Ezn;
import X.C387180Ezx;
import X.C387990F3a;
import X.C388350F4k;
import X.C388550F5e;
import X.C388600F5j;
import X.C388640F5n;
import X.C388650F5o;
import X.C388710F5u;
import X.C388810F6e;
import X.C389280F7z;
import X.C389380F8j;
import X.InterfaceC370670EYk;
import X.InterfaceC387190Ezy;
import Y.AObjectS326S0200000_8;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.node.ComposeUiNode;
import com.bytedance.kmp.klay.ui.KlayModuleKt;
import com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.ServiceAccount;
import com.bytedance.kmp.touch_infra.commonsubscibe.ui_layer.compose.page.impl.CommonSubscribeManagePageComposeKt;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes54.dex */
public final class CommonSubscribeManagePageComposeKt {
    /* JADX WARN: Removed duplicated region for block: B:15:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00bf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZIZ(X.C0F5S r19, int r20) {
        /*
            r0 = -1390800807(0xffffffffad1a1059, float:-8.757516E-12)
            r1 = r19
            androidx.compose.runtime.ComposerImpl r2 = r1.LJIJJLI(r0)
            r3 = r20
            if (r3 != 0) goto L25
            boolean r0 = r2.LJIIZILJ()
            if (r0 == 0) goto L25
            r2.LJIJ()
        L16:
            X.1IOV r2 = r2.LJJJJJL()
            if (r2 == 0) goto L24
            Y.AObjectS12S0001000_8 r1 = new Y.AObjectS12S0001000_8
            r0 = 2
            r1.<init>(r3, r0)
            r2.LIZLLL = r1
        L24:
            return
        L25:
            r0 = 953113748(0x38cf5c94, float:9.887773E-5)
            r2.LJIILJJIL(r0)
            X.0F3a r1 = X.C387990F3a.LIZ
            X.0Exy r0 = com.bytedance.kmp.klay.ui.KlayModuleKt.LIZ
            r2.LJIILLIIL(r0)
            r0 = -801674517(0xffffffffd0376aeb, float:-1.230895E10)
            r2.LJIILJJIL(r0)
            java.lang.Class<X.0F99> r0 = X.C0F99.class
            kotlin.reflect.KClass r0 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r0)
            r9 = 0
            kotlin.Lazy r5 = X.C388810F6e.LIZ(r0, r1, r9, r2)
            r4 = 0
            r2.LJJJJ(r4)
            r2.LJJJJ(r4)
            r0 = 3
            androidx.compose.foundation.lazy.LazyListState r10 = X.C0F0Y.LIZ(r4, r4, r2, r0)
            int r0 = r10.LJI()
            java.lang.Integer r8 = java.lang.Integer.valueOf(r0)
            int r0 = r10.LJII()
            java.lang.Integer r7 = java.lang.Integer.valueOf(r0)
            r0 = -1191210600(0xffffffffb8ff9198, float:-1.21864665E-4)
            r2.LJIILJJIL(r0)
            boolean r6 = r2.LJIIJJI(r10)
            boolean r0 = r2.LIZLLL(r5)
            r6 = r6 | r0
            java.lang.Object r1 = r2.LJII()
            if (r6 != 0) goto L7d
            X.0F5X r0 = X.C0F5S.LIZ
            r0.getClass()
            X.0F5Y r0 = X.C0F5X.LIZIZ
            if (r1 != r0) goto L85
        L7d:
            com.bytedance.kmp.touch_infra.commonsubscibe.ui_layer.compose.page.impl.CommonSubscribeManagePageComposeKt$CommonSubscribeManagePageContent$1$1 r1 = new com.bytedance.kmp.touch_infra.commonsubscibe.ui_layer.compose.page.impl.CommonSubscribeManagePageComposeKt$CommonSubscribeManagePageContent$1$1
            r1.<init>(r10, r5, r9)
            r2.LJIILIIL(r1)
        L85:
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            r2.LJJJJ(r4)
            X.C385290Ewu.LIZJ(r8, r7, r1, r2)
            X.0Ezx r0 = X.InterfaceC387190Ezy.LIZ
            X.0Ezy r9 = X.C0F3W.LIZJ(r0)
            java.lang.Object r0 = r5.getValue()
            X.0F99 r0 = (X.C0F99) r0
            com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.SubScribeManagerPageEnterParam r0 = r0.b
            int r0 = r0.LIZLLL
            float r1 = (float) r0
            float r0 = (float) r4
            X.0F5r r11 = new X.0F5r
            r11.<init>(r0, r0, r0, r1)
            r12 = 0
            r13 = 0
            r0 = -1191193796(0xffffffffb8ffd33c, float:-1.2198693E-4)
            r2.LJIILJJIL(r0)
            boolean r0 = r2.LIZLLL(r5)
            java.lang.Object r1 = r2.LJII()
            if (r0 != 0) goto Lbf
            X.0F5X r0 = X.C0F5S.LIZ
            r0.getClass()
            X.0F5Y r0 = X.C0F5X.LIZIZ
            if (r1 != r0) goto Lc9
        Lbf:
            Y.AObjectS299S0100000_8 r1 = new Y.AObjectS299S0100000_8
            r0 = 23
            r1.<init>(r5, r0)
            r2.LJIILIIL(r1)
        Lc9:
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            r2.LJJJJ(r4)
            r19 = 6
            r20 = 248(0xf8, float:3.48E-43)
            r14 = r13
            r15 = r13
            r16 = r12
            r18 = r2
            r17 = r1
            androidx.compose.foundation.lazy.LazyDslKt.LIZ(r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20)
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.kmp.touch_infra.commonsubscibe.ui_layer.compose.page.impl.CommonSubscribeManagePageComposeKt.LIZIZ(X.0F5S, int):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x022d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZ(com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.SubScribeManagerPageEnterParam r11, X.C0F5S r12, int r13) {
        /*
            Method dump skipped, instructions count: 601
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.kmp.touch_infra.commonsubscibe.ui_layer.compose.page.impl.CommonSubscribeManagePageComposeKt.LIZ(com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.SubScribeManagerPageEnterParam, X.0F5S, int):void");
    }

    public static final void LIZJ(final ServiceAccount serviceAccount, boolean z, C0F5S c0f5s, final int i, final int i2) {
        int i3;
        int i4;
        int i5;
        final boolean z2 = z;
        Intrinsics.checkNotNullParameter(serviceAccount, "serviceAccount");
        ComposerImpl composerImplLJIJJLI = c0f5s.LJIJJLI(-1800649086);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            if (composerImplLJIJJLI.LIZLLL(serviceAccount)) {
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
            if (composerImplLJIJJLI.LJJII(z2)) {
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
                z2 = true;
            }
            composerImplLJIJJLI.LJIILJJIL(953113748);
            C387990F3a c387990F3a = C387990F3a.LIZ;
            composerImplLJIJJLI.LJIILLIIL(KlayModuleKt.LIZ);
            composerImplLJIJJLI.LJIILJJIL(-801674517);
            Lazy lazyLIZ = C388810F6e.LIZ(Reflection.getOrCreateKotlinClass(C0F99.class), c387990F3a, null, composerImplLJIJJLI);
            composerImplLJIJJLI.LJJJJ(false);
            composerImplLJIJJLI.LJJJJ(false);
            float fLIZJ = C0FIR.LIZJ(C0FIE.LIZJ(28));
            composerImplLJIJJLI.LJIILJJIL(-485117966);
            Object objLJII = composerImplLJIJJLI.LJII();
            C0F5S.LIZ.getClass();
            C0F5Y c0f5y = C0F5X.LIZIZ;
            if (objLJII == c0f5y) {
                objLJII = new C371090Ea0();
                composerImplLJIJJLI.LJIILIIL(objLJII);
            }
            InterfaceC370670EYk interfaceC370670EYk = (InterfaceC370670EYk) objLJII;
            composerImplLJIJJLI.LJJJJ(false);
            C387180Ezx c387180Ezx = InterfaceC387190Ezy.LIZ;
            C385040EwV c385040EwVLIZ = C385110Ewc.LIZ(C0F6K.LIZ(composerImplLJIJJLI).LJ(), composerImplLJIJJLI);
            composerImplLJIJJLI.LJIILJJIL(-485110004);
            boolean zLIZLLL = composerImplLJIJJLI.LIZLLL(lazyLIZ) | composerImplLJIJJLI.LIZLLL(serviceAccount);
            Object objLJII2 = composerImplLJIJJLI.LJII();
            if (zLIZLLL || objLJII2 == c0f5y) {
                objLJII2 = new AObjectS326S0200000_8(serviceAccount, lazyLIZ, 5);
                composerImplLJIJJLI.LJIILIIL(objLJII2);
            }
            composerImplLJIJJLI.LJJJJ(false);
            InterfaceC387190Ezy interfaceC387190EzyLIZ = C387080Ezn.LIZ(c387180Ezx, interfaceC370670EYk, c385040EwVLIZ, true, null, null, (Function0) objLJII2);
            composerImplLJIJJLI.LJIILJJIL(-483455358);
            C0F3L c0f3l = C0F3B.LIZJ;
            C0F24.LIZ.getClass();
            C0FH2 c0fh2LIZ = C388650F5o.LIZ(c0f3l, C0F1O.LJIIL, composerImplLJIJJLI);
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
                float f = 12;
                InterfaceC387190Ezy interfaceC387190EzyLIZLLL = PaddingKt.LIZLLL(C0F3W.LIZLLL(c387180Ezx), f);
                C0F1S c0f1s = C0F1O.LJIIJ;
                composerImplLJIJJLI.LJIILJJIL(693286680);
                C0F3J c0f3j = C0F3B.LIZ;
                C0FH2 c0fh2LIZ2 = C388640F5n.LIZ(c0f3j, c0f1s, composerImplLJIJJLI);
                composerImplLJIJJLI.LJIILJJIL(-1323940314);
                int iLIZ2 = C0F5V.LIZ(composerImplLJIJJLI);
                C0FRQ c0frqLJJIZ2 = composerImplLJIJJLI.LJJIZ();
                ComposableLambdaImpl composableLambdaImplLIZ2 = C0F4W.LIZ(interfaceC387190EzyLIZLLL);
                if (composerImplLJIJJLI.LIZIZ instanceof C1IP8) {
                    composerImplLJIJJLI.LJIIJ();
                    if (composerImplLJIJJLI.LJJJI) {
                        composerImplLJIJJLI.LJIIIIZZ(function0);
                    } else {
                        composerImplLJIJJLI.LJFF();
                    }
                    C388350F4k.LIZ(composerImplLJIJJLI, c0fh2LIZ2, function2);
                    C388350F4k.LIZ(composerImplLJIJJLI, c0frqLJJIZ2, function22);
                    if (composerImplLJIJJLI.LJJJI || !Intrinsics.areEqual(composerImplLJIJJLI.LJII(), Integer.valueOf(iLIZ2))) {
                        composerImplLJIJJLI.LJIILIIL(Integer.valueOf(iLIZ2));
                        composerImplLJIJJLI.LJJI(Integer.valueOf(iLIZ2), function23);
                    }
                    composableLambdaImplLIZ2.invoke(new C0F4V(composerImplLJIJJLI), composerImplLJIJJLI, 0);
                    composerImplLJIJJLI.LJIILJJIL(2058660585);
                    C388550F5e.LIZ(serviceAccount.LIZJ, C389380F8j.LIZLLL(C0F3W.LJII(c387180Ezx, fLIZJ), Integer.valueOf(serviceAccount.LJIIIIZZ)), composerImplLJIJJLI, 0, 0);
                    String str = serviceAccount.LIZIZ;
                    if (str == null) {
                        str = "";
                    }
                    C388600F5j.LIZ(str, PaddingKt.LJFF(C388710F5u.LIZ.LIZIZ(c387180Ezx, true), f, 0.0f, 2), C0F6K.LIZ(composerImplLJIJJLI).LJIIZILJ(), C0F6K.LIZIZ(composerImplLJIJJLI).LJ, null, 0L, null, null, 0L, 2, false, 1, 0, null, composerImplLJIJJLI, 805306368, 48, 13808);
                    float f2 = 4;
                    C388600F5j.LIZ(((C0F99) lazyLIZ.getValue()).al1(serviceAccount), PaddingKt.LJII(c387180Ezx, 0.0f, 0.0f, f2, 0.0f, 11), C0F6K.LIZ(composerImplLJIJJLI).LJIILLIIL(), C0F6K.LIZIZ(composerImplLJIJJLI).LJFF, null, 0L, null, null, 0L, 0, false, 0, 0, null, composerImplLJIJJLI, 48, 0, 16368);
                    Intrinsics.checkNotNullParameter(C0F5Z.LIZ, "<this>");
                    C0F49.LIZ((C389280F7z) C2405571IzY.LIZIZ.getValue(), null, null, C0F6K.LIZ(composerImplLJIJJLI).LJIILLIIL(), C0FIR.LIZJ(C0FIE.LIZJ(12)), composerImplLJIJJLI, 0, 6);
                    C0F4Y.LIZ(C0F3W.LJIIIZ(c387180Ezx, f2), composerImplLJIJJLI);
                    composerImplLJIJJLI.LJJJJ(false);
                    composerImplLJIJJLI.LJJJJ(true);
                    composerImplLJIJJLI.LJJJJ(false);
                    composerImplLJIJJLI.LJJJJ(false);
                    composerImplLJIJJLI.LJIILJJIL(-1177113360);
                    if (z2) {
                        InterfaceC387190Ezy interfaceC387190EzyLJII = PaddingKt.LJII(c387180Ezx, f, 0.0f, 0.0f, 0.0f, 14);
                        composerImplLJIJJLI.LJIILJJIL(693286680);
                        C0FH2 c0fh2LIZ3 = C388640F5n.LIZ(c0f3j, C0F1O.LJIIIZ, composerImplLJIJJLI);
                        composerImplLJIJJLI.LJIILJJIL(-1323940314);
                        int iLIZ3 = C0F5V.LIZ(composerImplLJIJJLI);
                        C0FRQ c0frqLJJIZ3 = composerImplLJIJJLI.LJJIZ();
                        ComposableLambdaImpl composableLambdaImplLIZ3 = C0F4W.LIZ(interfaceC387190EzyLJII);
                        if (composerImplLJIJJLI.LIZIZ instanceof C1IP8) {
                            composerImplLJIJJLI.LJIIJ();
                            if (composerImplLJIJJLI.LJJJI) {
                                composerImplLJIJJLI.LJIIIIZZ(function0);
                            } else {
                                composerImplLJIJJLI.LJFF();
                            }
                            C388350F4k.LIZ(composerImplLJIJJLI, c0fh2LIZ3, function2);
                            C388350F4k.LIZ(composerImplLJIJJLI, c0frqLJJIZ3, function22);
                            if (composerImplLJIJJLI.LJJJI || !Intrinsics.areEqual(composerImplLJIJJLI.LJII(), Integer.valueOf(iLIZ3))) {
                                composerImplLJIJJLI.LJIILIIL(Integer.valueOf(iLIZ3));
                                composerImplLJIJJLI.LJJI(Integer.valueOf(iLIZ3), function23);
                            }
                            composableLambdaImplLIZ3.invoke(new C0F4V(composerImplLJIJJLI), composerImplLJIJJLI, 0);
                            composerImplLJIJJLI.LJIILJJIL(2058660585);
                            C0F4Y.LIZ(C0F3W.LJIIIZ(c387180Ezx, fLIZJ), composerImplLJIJJLI);
                            C388550F5e.LIZIZ(6, 0, composerImplLJIJJLI, PaddingKt.LJII(c387180Ezx, f, 0.0f, 0.0f, 0.0f, 14));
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
        C1IOV c1iovLJJJJJL = composerImplLJIJJLI.LJJJJJL();
        if (c1iovLJJJJJL != null) {
            c1iovLJJJJJL.LIZLLL = new Function2() { // from class: X.0F6E
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ServiceAccount serviceAccount2 = serviceAccount;
                    boolean z3 = z2;
                    int i7 = i;
                    int i8 = i2;
                    ((Integer) obj2).intValue();
                    CommonSubscribeManagePageComposeKt.LIZJ(serviceAccount2, z3, (C0F5S) obj, C385010EwS.LIZ(i7 | 1), i8);
                    return Unit.INSTANCE;
                }
            };
        }
    }
}
