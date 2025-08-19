package com.bytedance.kmp.live.room.media;

import X.C0F5S;
import X.C0FAK;
import X.C1695306dg;
import X.C1IOV;
import androidx.compose.runtime.ComposerImpl;
import kotlin.jvm.internal.ALambdaS140S0201000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class MediaTopAreaElement implements C0FAK<C1695306dg> {
    @Override // X.C0FAK
    public final /* bridge */ /* synthetic */ void LIZ(Object obj, C0F5S c0f5s) {
        LIZIZ((C1695306dg) obj, c0f5s, 0);
    }

    public final void LIZIZ(C1695306dg param, C0F5S c0f5s, int i) {
        int i2;
        int i3;
        Intrinsics.checkNotNullParameter(param, "param");
        ComposerImpl composerImplLJIJJLI = c0f5s.LJIJJLI(725195198);
        if ((i & 6) == 0) {
            if (composerImplLJIJJLI.LIZLLL(param)) {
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
            MediaTopAreaElementKt.LIZIZ(param, composerImplLJIJJLI, i2 & 14);
        }
        C1IOV c1iovLJJJJJL = composerImplLJIJJLI.LJJJJJL();
        if (c1iovLJJJJJL != null) {
            c1iovLJJJJJL.LIZLLL = new ALambdaS140S0201000_8(this, param, i, 11);
        }
    }
}
