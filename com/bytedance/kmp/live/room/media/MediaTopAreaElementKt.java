package com.bytedance.kmp.live.room.media;

import X.C0F1O;
import X.C0F1W;
import X.C0F24;
import X.C0F3W;
import X.C0F5S;
import X.C0FB9;
import X.C0FTM;
import X.C1695306dg;
import X.C1IOV;
import X.C385010EwS;
import X.C388000F3b;
import X.C388020F3d;
import X.C388030F3e;
import X.C388840F6h;
import X.InterfaceC387190Ezy;
import X.InterfaceC388170F3s;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.runtime.ComposerImpl;
import com.bytedance.kmp.klay.ui.KlayModuleKt;
import com.bytedance.kmp.live.bean.UrlModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ttm.player.MediaPlayer;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS198S0101000_8;
import kotlin.jvm.internal.ALambdaS27S1210000_8;
import kotlin.jvm.internal.ALambdaS996S0100000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class MediaTopAreaElementKt {
    public static final String LIZ(String str, boolean z) {
        if (str.length() > 18 && !z) {
            StringBuilder sb = StringBuilderCache.get();
            String strSubstring = str.substring(0, 18);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            sb.append(strSubstring);
            sb.append("...");
            return StringBuilderCache.release(sb);
        }
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x02f1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZLLL(X.C0F5S r46, int r47) {
        /*
            Method dump skipped, instructions count: 1062
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.kmp.live.room.media.MediaTopAreaElementKt.LIZLLL(X.0F5S, int):void");
    }

    public static final void LIZIZ(C1695306dg param, C0F5S c0f5s, int i) {
        int i2;
        int i3;
        Intrinsics.checkNotNullParameter(param, "param");
        ComposerImpl composerImplLJIJJLI = c0f5s.LJIJJLI(35208219);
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
            KlayModuleKt.LIZ(C388030F3e.LIZ, C0F3W.LIZJ(InterfaceC387190Ezy.LIZ), null, null, C0FTM.LIZIZ(composerImplLJIJJLI, -1699611910, new ALambdaS996S0100000_8(param, 5)), composerImplLJIJJLI, 24630, 12);
        }
        C1IOV c1iovLJJJJJL = composerImplLJIJJLI.LJJJJJL();
        if (c1iovLJJJJJL != null) {
            c1iovLJJJJJL.LIZLLL = new ALambdaS198S0101000_8(param, i, 20);
        }
    }

    public static final void LIZJ(InterfaceC387190Ezy modifier, C0F5S c0f5s, int i) {
        int i2;
        int i3;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        ComposerImpl composerImplLJIJJLI = c0f5s.LJIJJLI(-1993526622);
        if ((i & 6) == 0) {
            if (composerImplLJIJJLI.LJIIJJI(modifier)) {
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
            C388000F3b c388000F3b = new InterfaceC388170F3s() { // from class: X.0F3b
            };
            InterfaceC387190Ezy interfaceC387190EzyLJFF = PaddingKt.LJFF(C0F1W.LIZIZ(modifier, C0FB9.LIZJ(0, 0, 0, 51), C388840F6h.LIZ(30)), 8, 0.0f, 2);
            C0F24.LIZ.getClass();
            KlayModuleKt.LIZ(c388000F3b, interfaceC387190EzyLJFF, C0F1O.LJFF, null, ComposableSingletons$MediaTopAreaElementKt.LIZLLL, composerImplLJIJJLI, 24966, 8);
        }
        C1IOV c1iovLJJJJJL = composerImplLJIJJLI.LJJJJJL();
        if (c1iovLJJJJJL != null) {
            c1iovLJJJJJL.LIZLLL = new ALambdaS198S0101000_8(modifier, i, 21);
        }
    }

    public static final void LJ(final boolean z, final boolean z2, boolean z3, C0F5S c0f5s, final int i, final int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        final boolean z4 = z3;
        ComposerImpl composerImplLJIJJLI = c0f5s.LJIJJLI(-1151266711);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            if (composerImplLJIJJLI.LJJII(z)) {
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
            if (composerImplLJIJJLI.LJJII(z2)) {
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
            if (composerImplLJIJJLI.LJJII(z4)) {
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
                z4 = false;
            }
            KlayModuleKt.LIZ(C388020F3d.LIZ, MediaTopAreaElementUtilKt.LIZ(InterfaceC387190Ezy.LIZ, composerImplLJIJJLI), null, null, C0FTM.LIZIZ(composerImplLJIJJLI, -514491990, new MediaTopAreaElementKt$rowOne$1(z, z2, z4)), composerImplLJIJJLI, 24582, 12);
        }
        C1IOV c1iovLJJJJJL = composerImplLJIJJLI.LJJJJJL();
        if (c1iovLJJJJJL != null) {
            c1iovLJJJJJL.LIZLLL = new Function2<C0F5S, Integer, Unit>() { // from class: com.bytedance.kmp.live.room.media.MediaTopAreaElementKt$rowOne$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(C0F5S c0f5s2, Integer num) {
                    num.intValue();
                    MediaTopAreaElementKt.LJ(z, z2, z4, c0f5s2, C385010EwS.LIZ(i | 1), i2);
                    return Unit.INSTANCE;
                }
            };
        }
    }

    public static final void LJFF(final boolean z, final UrlModel urlModel, final String str, final UrlModel urlModel2, C0F5S c0f5s, final int i) {
        int i2;
        boolean zLIZLLL;
        int i3;
        int i4;
        boolean zLIZLLL2;
        int i5;
        int i6;
        ComposerImpl composerImplLJIJJLI = c0f5s.LJIJJLI(248292044);
        if ((i & 6) == 0) {
            if (composerImplLJIJJLI.LJJII(z)) {
                i6 = 4;
            } else {
                i6 = 2;
            }
            i2 = i6 | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            if ((i & 64) == 0) {
                zLIZLLL2 = composerImplLJIJJLI.LJIIJJI(urlModel);
            } else {
                zLIZLLL2 = composerImplLJIJJLI.LIZLLL(urlModel);
            }
            if (zLIZLLL2) {
                i5 = 32;
            } else {
                i5 = 16;
            }
            i2 |= i5;
        }
        if ((i & 384) == 0) {
            if (composerImplLJIJJLI.LJIIJJI(str)) {
                i4 = 256;
            } else {
                i4 = 128;
            }
            i2 |= i4;
        }
        if ((i & 3072) == 0) {
            if ((i & 4096) == 0) {
                zLIZLLL = composerImplLJIJJLI.LJIIJJI(urlModel2);
            } else {
                zLIZLLL = composerImplLJIJJLI.LIZLLL(urlModel2);
            }
            if (zLIZLLL) {
                i3 = 2048;
            } else {
                i3 = 1024;
            }
            i2 |= i3;
        }
        if ((i2 & 1171) == 1170 && composerImplLJIJJLI.LJIIZILJ()) {
            composerImplLJIJJLI.LJIJ();
        } else {
            MediaTopAreaElementUtilKt.LIZIZ(composerImplLJIJJLI, 0);
            KlayModuleKt.LIZ(C388020F3d.LIZ, C0F3W.LIZLLL(C0F3W.LJ(InterfaceC387190Ezy.LIZ, 22)), null, null, C0FTM.LIZIZ(composerImplLJIJJLI, -2124148053, new ALambdaS27S1210000_8(z, urlModel, str, urlModel2, 1)), composerImplLJIJJLI, 24630, 12);
        }
        C1IOV c1iovLJJJJJL = composerImplLJIJJLI.LJJJJJL();
        if (c1iovLJJJJJL != null) {
            c1iovLJJJJJL.LIZLLL = new Function2<C0F5S, Integer, Unit>() { // from class: com.bytedance.kmp.live.room.media.MediaTopAreaElementKt$rowTwo$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(C0F5S c0f5s2, Integer num) {
                    num.intValue();
                    MediaTopAreaElementKt.LJFF(z, urlModel, str, urlModel2, c0f5s2, C385010EwS.LIZ(i | 1));
                    return Unit.INSTANCE;
                }
            };
        }
    }
}
