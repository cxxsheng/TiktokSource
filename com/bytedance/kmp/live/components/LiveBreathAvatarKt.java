package com.bytedance.kmp.live.components;

import X.C0F1O;
import X.C0F1P;
import X.C0F24;
import X.C0F3T;
import X.C0F3W;
import X.C0F4V;
import X.C0F4W;
import X.C0F5S;
import X.C0F5V;
import X.C0F85;
import X.C0FH2;
import X.C0FRQ;
import X.C1IOV;
import X.C1IP8;
import X.C387180Ezx;
import X.C387800F2h;
import X.C387940F2v;
import X.C388350F4k;
import X.C388840F6h;
import X.C389210F7s;
import X.C389280F7z;
import X.InterfaceC387190Ezy;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.node.ComposeUiNode;
import com.bytedance.kmp.image.KImage_androidKt;
import com.bytedance.kmp.live.bean.Room;
import com.bytedance.kmp.live.bean.User;
import com.bytedance.kmp.live.bean.base.ImageModel;
import com.bytedance.kmp.live.ug.livetab.skylight.oftenwatchskylight.ui.SkyLightOftenWatchComponentKt;
import douyinkmp.douyin_business.business_modules.live.live_community.generated.resources.CommonMainDrawable0;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlin.jvm.internal.ALambdaS140S0201000_8;
import kotlin.jvm.internal.ALambdaS198S0101000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class LiveBreathAvatarKt {
    public static final void LIZLLL(Room room, C0F5S c0f5s, int i) {
        int i2;
        int i3;
        Intrinsics.checkNotNullParameter(room, "room");
        ComposerImpl composerImplLJIJJLI = c0f5s.LJIJJLI(-913051621);
        if ((i & 6) == 0) {
            if (composerImplLJIJJLI.LJIIJJI(room)) {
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
            InterfaceC387190Ezy interfaceC387190EzyLIZJ = SkyLightOftenWatchComponentKt.LIZJ(C0F3W.LJII(c387180Ezx, 60));
            C0F24.LIZ.getClass();
            C0F1P c0f1p = C0F1O.LJFF;
            composerImplLJIJJLI.LJIILJJIL(733328855);
            C0FH2 c0fh2LIZJ = BoxKt.LIZJ(c0f1p, false, composerImplLJIJJLI);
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
                CanvasKt.LIZ(C0F3W.LIZJ, AFLambdaS360S0000000_8.get$arr$(143), composerImplLJIJJLI, 54);
                LIZIZ(AFLambdaS304S0000000_8.get$arr$(106), C0F3T.LIZ(c387180Ezx, C388840F6h.LIZ), room, composerImplLJIJJLI, ((i2 << 6) & 896) | 6);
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
            c1iovLJJJJJL.LIZLLL = new ALambdaS198S0101000_8(room, i, 18);
        }
    }

    public static final void LJ(Room room, C0F5S c0f5s, int i) {
        int i2;
        int i3;
        Intrinsics.checkNotNullParameter(room, "room");
        ComposerImpl composerImplLJIJJLI = c0f5s.LJIJJLI(-1163495676);
        if ((i & 6) == 0) {
            if (composerImplLJIJJLI.LJIIJJI(room)) {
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
            InterfaceC387190Ezy interfaceC387190EzyLIZJ = SkyLightOftenWatchComponentKt.LIZJ(C0F3W.LJII(c387180Ezx, 20));
            C0F24.LIZ.getClass();
            C0F1P c0f1p = C0F1O.LJFF;
            composerImplLJIJJLI.LJIILJJIL(733328855);
            C0FH2 c0fh2LIZJ = BoxKt.LIZJ(c0f1p, false, composerImplLJIJJLI);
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
                CanvasKt.LIZ(C0F3W.LIZJ, AFLambdaS360S0000000_8.get$arr$(144), composerImplLJIJJLI, 54);
                LJFF((i2 << 3) & 112, composerImplLJIJJLI, C0F3T.LIZ(c387180Ezx, C388840F6h.LIZ), room);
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
            c1iovLJJJJJL.LIZLLL = new ALambdaS198S0101000_8(room, i, 19);
        }
    }

    public static final void LIZ(ImageModel imageModel, C0F5S c0f5s, int i) {
        int i2;
        String str;
        List<String> list;
        int i3;
        ComposerImpl composerImplLJIJJLI = c0f5s.LJIJJLI(476071279);
        if ((i & 6) == 0) {
            if (composerImplLJIJJLI.LJIIJJI(imageModel)) {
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
            float f = 60;
            InterfaceC387190Ezy interfaceC387190EzyLIZJ = SkyLightOftenWatchComponentKt.LIZJ(C0F3W.LJII(c387180Ezx, f));
            C0F24.LIZ.getClass();
            C0F1P c0f1p = C0F1O.LJFF;
            composerImplLJIJJLI.LJIILJJIL(733328855);
            C0FH2 c0fh2LIZJ = BoxKt.LIZJ(c0f1p, false, composerImplLJIJJLI);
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
                if (imageModel == null || (list = imageModel.LIZ) == null || (str = (String) CollectionsKt___CollectionsKt.first((List) list)) == null) {
                    str = "";
                }
                C0F85 c0f85 = new C0F85(str);
                C389210F7s c389210F7s = new C389210F7s();
                Intrinsics.checkNotNullParameter(C387800F2h.LIZ, "<this>");
                c389210F7s.LIZJ(C387940F2v.LIZ((C389280F7z) CommonMainDrawable0.LJJJJIZL.getValue()));
                c389210F7s.LIZ();
                KImage_androidKt.LIZ(c0f85, null, null, c389210F7s, C0F3W.LJII(c387180Ezx, f), composerImplLJIJJLI, 24576, 6);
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
            c1iovLJJJJJL.LIZLLL = new ALambdaS198S0101000_8(imageModel, i, 17);
        }
    }

    public static final void LJFF(int i, C0F5S c0f5s, InterfaceC387190Ezy modifier, Room room) {
        int i2;
        String str;
        ImageModel imageModel;
        List<String> list;
        int i3;
        int i4;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(room, "room");
        ComposerImpl composerImplLJIJJLI = c0f5s.LJIJJLI(-1336699639);
        if ((i & 6) == 0) {
            if (composerImplLJIJJLI.LJIIJJI(modifier)) {
                i4 = 4;
            } else {
                i4 = 2;
            }
            i2 = i4 | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            if (composerImplLJIJJLI.LJIIJJI(room)) {
                i3 = 32;
            } else {
                i3 = 16;
            }
            i2 |= i3;
        }
        if ((i2 & 19) == 18 && composerImplLJIJJLI.LJIIZILJ()) {
            composerImplLJIJJLI.LJIJ();
        } else {
            User user = room.LJII;
            if (user == null || (imageModel = user.LIZIZ) == null || (list = imageModel.LIZ) == null || (str = (String) CollectionsKt___CollectionsKt.first((List) list)) == null) {
                str = "";
            }
            C0F85 c0f85 = new C0F85(str);
            C389210F7s c389210F7s = new C389210F7s();
            Intrinsics.checkNotNullParameter(C387800F2h.LIZ, "<this>");
            c389210F7s.LIZJ(C387940F2v.LIZ((C389280F7z) CommonMainDrawable0.LJJJJIZL.getValue()));
            c389210F7s.LIZ();
            KImage_androidKt.LIZ(c0f85, null, null, c389210F7s, C0F3W.LJII(modifier, 16), composerImplLJIJJLI, 0, 6);
        }
        C1IOV c1iovLJJJJJL = composerImplLJIJJLI.LJJJJJL();
        if (c1iovLJJJJJL != null) {
            c1iovLJJJJJL.LIZLLL = new ALambdaS140S0201000_8(modifier, room, i, 10);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0086  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZIZ(kotlin.jvm.functions.Function0<java.lang.Float> r20, X.InterfaceC387190Ezy r21, com.bytedance.kmp.live.bean.Room r22, X.C0F5S r23, int r24) {
        /*
            Method dump skipped, instructions count: 449
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.kmp.live.components.LiveBreathAvatarKt.LIZIZ(kotlin.jvm.functions.Function0, X.0Ezy, com.bytedance.kmp.live.bean.Room, X.0F5S, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x013a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZJ(final com.bytedance.kmp.live.bean.Room r13, final androidx.compose.animation.core.Animatable<java.lang.Float, ?> r14, final float r15, X.C0F5S r16, final int r17) {
        /*
            Method dump skipped, instructions count: 387
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.kmp.live.components.LiveBreathAvatarKt.LIZJ(com.bytedance.kmp.live.bean.Room, androidx.compose.animation.core.Animatable, float, X.0F5S, int):void");
    }
}
