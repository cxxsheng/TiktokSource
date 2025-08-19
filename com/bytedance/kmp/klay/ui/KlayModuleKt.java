package com.bytedance.kmp.klay.ui;

import X.C0F1O;
import X.C0F24;
import X.C0F3W;
import X.C0F5S;
import X.C1IOV;
import X.C385010EwS;
import X.C385950Exy;
import X.C389190F7q;
import X.InterfaceC387190Ezy;
import X.InterfaceC387730F2a;
import X.InterfaceC388170F3s;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.CompositionLocalKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class KlayModuleKt {
    public static final C385950Exy LIZ = CompositionLocalKt.LIZJ(AFLambdaS304S0000000_8.get$arr$(101));

    /* JADX WARN: Removed duplicated region for block: B:67:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0183  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZIZ(final X.InterfaceC388170F3s r15, final X.InterfaceC387190Ezy r16, final X.C0F24 r17, final com.bytedance.kmp.klay.ui.Visibility r18, final kotlin.jvm.functions.Function3<? super X.InterfaceC387730F2a, ? super X.C0F5S, ? super java.lang.Integer, kotlin.Unit> r19, X.C0F5S r20, int r21) {
        /*
            Method dump skipped, instructions count: 475
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.kmp.klay.ui.KlayModuleKt.LIZIZ(X.0F3s, X.0Ezy, X.0F24, com.bytedance.kmp.klay.ui.Visibility, kotlin.jvm.functions.Function3, X.0F5S, int):void");
    }

    public static final void LIZ(InterfaceC388170F3s interfaceC388170F3s, InterfaceC387190Ezy interfaceC387190Ezy, C0F24 c0f24, Visibility visibility, final Function3<? super InterfaceC387730F2a, ? super C0F5S, ? super Integer, Unit> content, C0F5S c0f5s, final int i, final int i2) {
        int i3;
        boolean zLIZLLL;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        final C0F24 c0f242 = c0f24;
        final Visibility visibility2 = visibility;
        final InterfaceC387190Ezy interfaceC387190EzyLJIIL = interfaceC387190Ezy;
        final InterfaceC388170F3s interfaceC388170F3s2 = interfaceC388170F3s;
        Intrinsics.checkNotNullParameter(content, "content");
        ComposerImpl composerImplLJIJJLI = c0f5s.LJIJJLI(1526251856);
        int i9 = i2 & 1;
        if (i9 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            if ((i & 8) == 0) {
                zLIZLLL = composerImplLJIJJLI.LJIIJJI(interfaceC388170F3s2);
            } else {
                zLIZLLL = composerImplLJIJJLI.LIZLLL(interfaceC388170F3s2);
            }
            if (zLIZLLL) {
                i4 = 4;
            } else {
                i4 = 2;
            }
            i3 = i4 | i;
        } else {
            i3 = i;
        }
        int i10 = i2 & 2;
        if (i10 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            if (composerImplLJIJJLI.LJIIJJI(interfaceC387190EzyLJIIL)) {
                i5 = 32;
            } else {
                i5 = 16;
            }
            i3 |= i5;
        }
        int i11 = i2 & 4;
        if (i11 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            if (composerImplLJIJJLI.LJIIJJI(c0f242)) {
                i6 = 256;
            } else {
                i6 = 128;
            }
            i3 |= i6;
        }
        int i12 = i2 & 8;
        if (i12 != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            if (composerImplLJIJJLI.LJIIJJI(visibility2)) {
                i7 = 2048;
            } else {
                i7 = 1024;
            }
            i3 |= i7;
        }
        if ((i2 & 16) != 0) {
            i3 |= 24576;
        } else if ((i & 24576) == 0) {
            if (composerImplLJIJJLI.LIZLLL(content)) {
                i8 = 16384;
            } else {
                i8 = 8192;
            }
            i3 |= i8;
        }
        if ((i3 & 9363) == 9362 && composerImplLJIJJLI.LJIIZILJ()) {
            composerImplLJIJJLI.LJIJ();
        } else {
            if (i9 != 0) {
                interfaceC388170F3s2 = C389190F7q.LIZ;
            }
            if (i10 != 0) {
                interfaceC387190EzyLJIIL = C0F3W.LJIIL(InterfaceC387190Ezy.LIZ, null, 3);
            }
            if (i11 != 0) {
                C0F24.LIZ.getClass();
                c0f242 = C0F1O.LIZIZ;
            }
            if (i12 != 0) {
                visibility2 = Visibility.Visible;
            }
            LIZIZ(interfaceC388170F3s2, interfaceC387190EzyLJIIL, c0f242, visibility2, content, composerImplLJIJJLI, (i3 & 14) | (i3 & 112) | (i3 & 896) | (i3 & 7168) | (57344 & i3));
        }
        C1IOV c1iovLJJJJJL = composerImplLJIJJLI.LJJJJJL();
        if (c1iovLJJJJJL != null) {
            c1iovLJJJJJL.LIZLLL = new Function2<C0F5S, Integer, Unit>() { // from class: com.bytedance.kmp.klay.ui.KlayModuleKt$Klay$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(C0F5S c0f5s2, Integer num) {
                    num.intValue();
                    KlayModuleKt.LIZ(interfaceC388170F3s2, interfaceC387190EzyLJIIL, c0f242, visibility2, content, c0f5s2, C385010EwS.LIZ(i | 1), i2);
                    return Unit.INSTANCE;
                }
            };
        }
    }
}
