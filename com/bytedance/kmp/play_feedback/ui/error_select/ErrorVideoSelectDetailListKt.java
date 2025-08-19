package com.bytedance.kmp.play_feedback.ui.error_select;

import X.AnonymousClass0974;
import X.C0F0H;
import X.C0F1O;
import X.C0F1R;
import X.C0F24;
import X.C0F3B;
import X.C0F3E;
import X.C0F3W;
import X.C0F4V;
import X.C0F4W;
import X.C0F5S;
import X.C0F5V;
import X.C0F5X;
import X.C0F5Y;
import X.C0FH2;
import X.C0FRQ;
import X.C1ILX;
import X.C1IOV;
import X.C1IP8;
import X.C385290Ewu;
import X.C385960Exz;
import X.C387920F2t;
import X.C388350F4k;
import X.C388650F5o;
import X.C388910F6o;
import X.InterfaceC387190Ezy;
import X.InterfaceC387740F2b;
import Y.AObjectS176S0300000_8;
import Y.AObjectS1S0302000_8;
import androidx.compose.foundation.lazy.grid.LazyGridDslKt;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.node.ComposeUiNode;
import com.bytedance.kmp.aweme.AwemeStructV2;
import com.bytedance.kmp.play_feedback.model.VideoHistoryResp;
import com.ss.ttm.player.MediaPlayer;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class ErrorVideoSelectDetailListKt {
    public static final void LIZ(InterfaceC387190Ezy interfaceC387190Ezy, Function1<? super List<AwemeStructV2>, Unit> onAwemeListChange, Function1<? super Map<Integer, Boolean>, Unit> onSelectedItemsChange, C0F5S c0f5s, int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        boolean z;
        boolean z2;
        InterfaceC387190Ezy interfaceC387190Ezy2 = interfaceC387190Ezy;
        Intrinsics.checkNotNullParameter(onAwemeListChange, "onAwemeListChange");
        Intrinsics.checkNotNullParameter(onSelectedItemsChange, "onSelectedItemsChange");
        ComposerImpl composerImplLJIJJLI = c0f5s.LJIJJLI(-1122157816);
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
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            if (composerImplLJIJJLI.LIZLLL(onAwemeListChange)) {
                i5 = 32;
            } else {
                i5 = 16;
            }
            i3 |= i5;
        }
        if ((i2 & 4) != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            if (composerImplLJIJJLI.LIZLLL(onSelectedItemsChange)) {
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
            composerImplLJIJJLI.LJIILJJIL(1297076719);
            Object objLJII = composerImplLJIJJLI.LJII();
            C0F5S.LIZ.getClass();
            C0F5Y c0f5y = C0F5X.LIZIZ;
            if (objLJII == c0f5y) {
                Boolean bool = Boolean.FALSE;
                C388910F6o.LJIILIIL();
                objLJII = C388910F6o.LJ(bool, C385960Exz.LIZ);
                composerImplLJIJJLI.LJIILIIL(objLJII);
            }
            AnonymousClass0974 anonymousClass0974 = (AnonymousClass0974) objLJII;
            composerImplLJIJJLI.LJJJJ(false);
            composerImplLJIJJLI.LJIILJJIL(1297078619);
            Object objLJII2 = composerImplLJIJJLI.LJII();
            if (objLJII2 == c0f5y) {
                objLJII2 = new C1ILX();
                composerImplLJIJJLI.LJIILIIL(objLJII2);
            }
            C1ILX c1ilx = (C1ILX) objLJII2;
            composerImplLJIJJLI.LJJJJ(false);
            composerImplLJIJJLI.LJIILJJIL(1297081724);
            Object objLJII3 = composerImplLJIJJLI.LJII();
            if (objLJII3 == c0f5y) {
                VideoHistoryResp videoHistoryResp = new VideoHistoryResp();
                C388910F6o.LJIILIIL();
                objLJII3 = C388910F6o.LJ(videoHistoryResp, C385960Exz.LIZ);
                composerImplLJIJJLI.LJIILIIL(objLJII3);
            }
            AnonymousClass0974 anonymousClass09742 = (AnonymousClass0974) objLJII3;
            composerImplLJIJJLI.LJJJJ(false);
            Unit unit = Unit.INSTANCE;
            composerImplLJIJJLI.LJIILJJIL(1297084569);
            if ((i3 & 112) == 32) {
                z = true;
            } else {
                z = false;
            }
            Object objLJII4 = composerImplLJIJJLI.LJII();
            if (z || objLJII4 == c0f5y) {
                objLJII4 = new ErrorVideoSelectDetailListKt$ErrorVideoSelectDetailList$1$1(onAwemeListChange, anonymousClass0974, anonymousClass09742, null);
                composerImplLJIJJLI.LJIILIIL(objLJII4);
            }
            composerImplLJIJJLI.LJJJJ(false);
            C385290Ewu.LIZLLL(unit, (Function2) objLJII4, composerImplLJIJJLI);
            if (((Boolean) anonymousClass0974.getValue()).booleanValue()) {
                composerImplLJIJJLI.LJIILJJIL(1555467870);
                if (((VideoHistoryResp) anonymousClass09742.getValue()).LIZ != null) {
                    InterfaceC387740F2b interfaceC387740F2b = new InterfaceC387740F2b() { // from class: X.0F1l
                        public final int LIZ = 3;

                        public final int hashCode() {
                            return -this.LIZ;
                        }

                        public final boolean equals(Object obj) {
                            if ((obj instanceof C387580F1l) && this.LIZ == ((C387580F1l) obj).LIZ) {
                                return true;
                            }
                            return false;
                        }

                        @Override // X.InterfaceC387740F2b
                        public final List LIZ(int i8, int i9) {
                            int i10;
                            int i11 = this.LIZ;
                            int i12 = i8 - (i9 * (i11 - 1));
                            int i13 = i12 / i11;
                            int i14 = i12 % i11;
                            ArrayList arrayList = new ArrayList(i11);
                            for (int i15 = 0; i15 < i11; i15++) {
                                if (i15 < i14) {
                                    i10 = 1;
                                } else {
                                    i10 = 0;
                                }
                                arrayList.add(Integer.valueOf(i10 + i13));
                            }
                            return arrayList;
                        }
                    };
                    float f = 2;
                    C0F0H c0f0hLJI = C0F3B.LJI(f);
                    C0F0H c0f0hLJI2 = C0F3B.LJI(f);
                    composerImplLJIJJLI.LJIILJJIL(1387241858);
                    if ((i3 & 896) == 256) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    Object objLJII5 = composerImplLJIJJLI.LJII();
                    if (z2 || objLJII5 == c0f5y) {
                        objLJII5 = new AObjectS176S0300000_8(anonymousClass09742, c1ilx, onSelectedItemsChange, 2);
                        composerImplLJIJJLI.LJIILIIL(objLJII5);
                    }
                    composerImplLJIJJLI.LJJJJ(false);
                    LazyGridDslKt.LIZ(interfaceC387740F2b, interfaceC387190Ezy2, null, null, false, c0f0hLJI, c0f0hLJI2, null, false, (Function1) objLJII5, composerImplLJIJJLI, ((i3 << 3) & 112) | 1769472, 412);
                }
                composerImplLJIJJLI.LJJJJ(false);
            } else {
                composerImplLJIJJLI.LJIILJJIL(1556241568);
                InterfaceC387190Ezy interfaceC387190EzyLIZJ = C0F3W.LIZJ(InterfaceC387190Ezy.LIZ);
                C0F24.LIZ.getClass();
                C0F1R c0f1r = C0F1O.LJIILIIL;
                C0F3E c0f3e = C0F3B.LJ;
                composerImplLJIJJLI.LJIILJJIL(-483455358);
                C0FH2 c0fh2LIZ = C388650F5o.LIZ(c0f3e, c0f1r, composerImplLJIJJLI);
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
                    C387920F2t.LIZ(true, false, composerImplLJIJJLI, 6, 2);
                    composerImplLJIJJLI.LJJJJ(false);
                    composerImplLJIJJLI.LJJJJ(true);
                    composerImplLJIJJLI.LJJJJ(false);
                    composerImplLJIJJLI.LJJJJ(false);
                    composerImplLJIJJLI.LJJJJ(false);
                } else {
                    C0F5V.LIZIZ();
                    throw null;
                }
            }
        }
        C1IOV c1iovLJJJJJL = composerImplLJIJJLI.LJJJJJL();
        if (c1iovLJJJJJL != null) {
            c1iovLJJJJJL.LIZLLL = new AObjectS1S0302000_8(interfaceC387190Ezy2, onAwemeListChange, onSelectedItemsChange, i, i2, 1);
        }
    }
}
