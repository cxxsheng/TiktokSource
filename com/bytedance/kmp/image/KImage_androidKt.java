package com.bytedance.kmp.image;

import X.C0F1O;
import X.C0F24;
import X.C0F5S;
import X.C0F8A;
import X.C0FBO;
import X.C1IOV;
import X.C385010EwS;
import X.C389210F7s;
import X.InterfaceC387190Ezy;
import androidx.compose.foundation.ImageKt;
import androidx.compose.runtime.ComposerImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class KImage_androidKt {
    public static final void LIZ(final C0F8A imageSource, String str, C0F24 c0f24, C389210F7s c389210F7s, InterfaceC387190Ezy interfaceC387190Ezy, C0F5S c0f5s, final int i, final int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        C389210F7s c389210F7s2 = c389210F7s;
        InterfaceC387190Ezy interfaceC387190Ezy2 = interfaceC387190Ezy;
        C0F24 c0f242 = c0f24;
        String str2 = str;
        Intrinsics.checkNotNullParameter(imageSource, "imageSource");
        ComposerImpl composerImplLJIJJLI = c0f5s.LJIJJLI(1153751279);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            if (composerImplLJIJJLI.LJIIJJI(imageSource)) {
                i4 = 4;
            } else {
                i4 = 2;
            }
            i3 = i4 | i;
        } else {
            i3 = i;
        }
        int i9 = i2 & 2;
        if (i9 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            if (composerImplLJIJJLI.LJIIJJI(str2)) {
                i5 = 32;
            } else {
                i5 = 16;
            }
            i3 |= i5;
        }
        int i10 = i2 & 4;
        if (i10 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            if (composerImplLJIJJLI.LJIIJJI(c0f242)) {
                i6 = 256;
            } else {
                i6 = 128;
            }
            i3 |= i6;
        }
        if ((i & 3072) == 0) {
            if ((i2 & 8) == 0 && composerImplLJIJJLI.LJIIJJI(c389210F7s2)) {
                i8 = 2048;
            } else {
                i8 = 1024;
            }
            i3 |= i8;
        }
        int i11 = i2 & 16;
        if (i11 != 0) {
            i3 |= 24576;
        } else if ((i & 24576) == 0) {
            if (composerImplLJIJJLI.LJIIJJI(interfaceC387190Ezy2)) {
                i7 = 16384;
            } else {
                i7 = 8192;
            }
            i3 |= i7;
        }
        if ((i3 & 9363) == 9362 && composerImplLJIJJLI.LJIIZILJ()) {
            composerImplLJIJJLI.LJIJ();
        } else {
            composerImplLJIJJLI.LJJLIL();
            if ((i & 1) != 0 && !composerImplLJIJJLI.LJJJLIIL()) {
                composerImplLJIJJLI.LJIJ();
                if ((i2 & 8) != 0) {
                    i3 &= -7169;
                }
            } else {
                if (i9 != 0) {
                    str2 = null;
                }
                if (i10 != 0) {
                    C0F24.LIZ.getClass();
                    c0f242 = C0F1O.LJFF;
                }
                if ((i2 & 8) != 0) {
                    c389210F7s2 = new C389210F7s();
                    i3 &= -7169;
                }
                if (i11 != 0) {
                    interfaceC387190Ezy2 = InterfaceC387190Ezy.LIZ;
                }
            }
            composerImplLJIJJLI.LJJJJI();
            ImageKt.LIZ(C0FBO.LIZ(imageSource, c389210F7s2, composerImplLJIJJLI), str2, interfaceC387190Ezy2, c0f242, null, 0.0f, null, composerImplLJIJJLI, ((i3 >> 6) & 896) | (i3 & 112) | ((i3 << 3) & 7168), 112);
        }
        C1IOV c1iovLJJJJJL = composerImplLJIJJLI.LJJJJJL();
        if (c1iovLJJJJJL != null) {
            final String str3 = str2;
            final C0F24 c0f243 = c0f242;
            final C389210F7s c389210F7s3 = c389210F7s2;
            final InterfaceC387190Ezy interfaceC387190Ezy3 = interfaceC387190Ezy2;
            c1iovLJJJJJL.LIZLLL = new Function2<C0F5S, Integer, Unit>() { // from class: com.bytedance.kmp.image.KImage_androidKt$KImage$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(C0F5S c0f5s2, Integer num) {
                    num.intValue();
                    KImage_androidKt.LIZ(imageSource, str3, c0f243, c389210F7s3, interfaceC387190Ezy3, c0f5s2, C385010EwS.LIZ(i | 1), i2);
                    return Unit.INSTANCE;
                }
            };
        }
    }
}
