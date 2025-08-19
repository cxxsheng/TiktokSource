package com.bytedance.kmp.live.room.media;

import X.C0F3W;
import X.C0F4Y;
import X.C0F5S;
import X.C1IOV;
import X.C385010EwS;
import X.C387180Ezx;
import X.InterfaceC387190Ezy;
import androidx.compose.runtime.ComposerImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS76S0001000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class MediaTopAreaElementUtilKt {
    public static final InterfaceC387190Ezy LIZ(C387180Ezx c387180Ezx, C0F5S c0f5s) {
        Intrinsics.checkNotNullParameter(c387180Ezx, "<this>");
        c0f5s.LJIILJJIL(-992351407);
        InterfaceC387190Ezy interfaceC387190EzyLIZLLL = C0F3W.LIZLLL(C0F3W.LJ(c387180Ezx, 52));
        c0f5s.LJJIJIIJI();
        return interfaceC387190EzyLIZLLL;
    }

    public static final void LIZIZ(C0F5S c0f5s, int i) {
        ComposerImpl composerImplLJIJJLI = c0f5s.LJIJJLI(-305479247);
        if (i == 0 && composerImplLJIJJLI.LJIIZILJ()) {
            composerImplLJIJJLI.LJIJ();
        }
        C1IOV c1iovLJJJJJL = composerImplLJIJJLI.LJJJJJL();
        if (c1iovLJJJJJL != null) {
            c1iovLJJJJJL.LIZLLL = new ALambdaS76S0001000_8(i, 1);
        }
    }

    public static final void LIZJ(final boolean z, C0F5S c0f5s, final int i) {
        ComposerImpl composerImplLJIJJLI = c0f5s.LJIJJLI(-1864681684);
        if ((i & 1) == 0 && composerImplLJIJJLI.LJIIZILJ()) {
            composerImplLJIJJLI.LJIJ();
        } else {
            C0F4Y.LIZ(C0F3W.LJIIIZ(InterfaceC387190Ezy.LIZ, 12), composerImplLJIJJLI);
        }
        C1IOV c1iovLJJJJJL = composerImplLJIJJLI.LJJJJJL();
        if (c1iovLJJJJJL != null) {
            c1iovLJJJJJL.LIZLLL = new Function2<C0F5S, Integer, Unit>() { // from class: com.bytedance.kmp.live.room.media.MediaTopAreaElementUtilKt$rowTwoSpaceLeft$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(C0F5S c0f5s2, Integer num) {
                    num.intValue();
                    MediaTopAreaElementUtilKt.LIZJ(z, c0f5s2, C385010EwS.LIZ(i | 1));
                    return Unit.INSTANCE;
                }
            };
        }
    }
}
