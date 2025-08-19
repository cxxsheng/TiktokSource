package com.bytedance.kmp.live.ug.reflow.ui;

import X.C0F4K;
import X.C0F5S;
import X.C0F85;
import X.C1IOV;
import X.C389210F7s;
import X.InterfaceC387190Ezy;
import androidx.compose.runtime.ComposerImpl;
import com.bytedance.kmp.image.KImage_androidKt;
import kotlin.jvm.internal.ALambdaS12S1102000_8;

/* loaded from: classes54.dex */
public final class LiveShareReflowCardKt {
    public static final void LIZ(String str, InterfaceC387190Ezy interfaceC387190Ezy, C0F5S c0f5s, int i, int i2) {
        int i3;
        int i4;
        int i5;
        InterfaceC387190Ezy interfaceC387190Ezy2 = interfaceC387190Ezy;
        ComposerImpl composerImplLJIJJLI = c0f5s.LJIJJLI(2137673997);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            if (composerImplLJIJJLI.LJIIJJI(str)) {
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
            if (str != null && str.length() != 0) {
                C0F85 c0f85 = new C0F85(str);
                C389210F7s c389210F7s = new C389210F7s();
                c389210F7s.LIZLLL(C0F4K.LIZIZ);
                KImage_androidKt.LIZ(c0f85, null, null, c389210F7s, interfaceC387190Ezy2, composerImplLJIJJLI, (i3 << 9) & 57344, 6);
            } else {
                C1IOV c1iovLJJJJJL = composerImplLJIJJLI.LJJJJJL();
                if (c1iovLJJJJJL != null) {
                    c1iovLJJJJJL.LIZLLL = new ALambdaS12S1102000_8(str, interfaceC387190Ezy2, i, i2, 0);
                    return;
                }
                return;
            }
        }
        C1IOV c1iovLJJJJJL2 = composerImplLJIJJLI.LJJJJJL();
        if (c1iovLJJJJJL2 != null) {
            c1iovLJJJJJL2.LIZLLL = new ALambdaS12S1102000_8(str, interfaceC387190Ezy2, i, i2, 1);
        }
    }
}
