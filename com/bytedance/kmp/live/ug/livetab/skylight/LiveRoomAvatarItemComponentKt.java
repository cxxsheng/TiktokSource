package com.bytedance.kmp.live.ug.livetab.skylight;

import X.AnonymousClass0974;
import X.C0F1O;
import X.C0F1U;
import X.C0F24;
import X.C0F3T;
import X.C0F3W;
import X.C0F4K;
import X.C0F4V;
import X.C0F4W;
import X.C0F5S;
import X.C0F5V;
import X.C0F5X;
import X.C0F5Y;
import X.C0F85;
import X.C0FB9;
import X.C0FBA;
import X.C0FH2;
import X.C0FI8;
import X.C0FIE;
import X.C0FRQ;
import X.C1IOV;
import X.C1IP8;
import X.C385010EwS;
import X.C385960Exz;
import X.C386410Eyi;
import X.C387000Ezf;
import X.C387180Ezx;
import X.C387540F1h;
import X.C388350F4k;
import X.C388840F6h;
import X.C388910F6o;
import X.C389210F7s;
import X.InterfaceC1883870z0w;
import X.InterfaceC387190Ezy;
import androidx.compose.animation.core.Animatable;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.node.ComposeUiNode;
import com.bytedance.kmp.image.KImage_androidKt;
import com.bytedance.kmp.live.bean.LabelInfo;
import com.bytedance.kmp.live.bean.Room;
import com.bytedance.kmp.live.bean.User;
import com.bytedance.kmp.live.bean.base.ImageModel;
import com.bytedance.kmp.live.components.LiveBreathAvatarKt;
import com.bytedance.kmp.live.ug.livetab.skylight.oftenwatchskylight.ui.SkyLightOftenWatchComponentKt;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS140S0201000_8;
import kotlin.jvm.internal.ALambdaS198S0101000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class LiveRoomAvatarItemComponentKt {
    public static final void LIZJ(ImageModel imageModel, C0F5S c0f5s, int i) {
        int i2;
        int i3;
        ComposerImpl composerImplLJIJJLI = c0f5s.LJIJJLI(464822827);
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
            float f = 5;
            InterfaceC387190Ezy interfaceC387190EzyLJII = PaddingKt.LJII(SkyLightOftenWatchComponentKt.LIZJ(C0F3W.LJII(InterfaceC387190Ezy.LIZ, 70)), f, f, f, 0.0f, 8);
            composerImplLJIJJLI.LJIILJJIL(733328855);
            C0F24.LIZ.getClass();
            C0FH2 c0fh2LIZJ = BoxKt.LIZJ(C0F1O.LIZIZ, false, composerImplLJIJJLI);
            composerImplLJIJJLI.LJIILJJIL(-1323940314);
            int iLIZ = C0F5V.LIZ(composerImplLJIJJLI);
            C0FRQ c0frqLJJIZ = composerImplLJIJJLI.LJJIZ();
            ComposeUiNode.LJFF.getClass();
            Function0<ComposeUiNode> function0 = ComposeUiNode.Companion.LIZIZ;
            ComposableLambdaImpl composableLambdaImplLIZ = C0F4W.LIZ(interfaceC387190EzyLJII);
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
                LiveBreathAvatarKt.LIZ(imageModel, composerImplLJIJJLI, i2 & 14);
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
            c1iovLJJJJJL.LIZLLL = new ALambdaS198S0101000_8(imageModel, i, 24);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00d6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZ(com.bytedance.kmp.live.ug.livetab.skylight.appointment.vm.SkyLightAppointmentViewModel r23, X.C0F5S r24, int r25) {
        /*
            Method dump skipped, instructions count: 1301
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.kmp.live.ug.livetab.skylight.LiveRoomAvatarItemComponentKt.LIZ(com.bytedance.kmp.live.ug.livetab.skylight.appointment.vm.SkyLightAppointmentViewModel, X.0F5S, int):void");
    }

    public static final void LIZLLL(final String text, final InterfaceC387190Ezy modifier, C0F5S c0f5s, final int i) {
        int i2;
        int i3;
        int i4;
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        ComposerImpl composerImplLJIJJLI = c0f5s.LJIJJLI(-1306826665);
        if ((i & 6) == 0) {
            if (composerImplLJIJJLI.LJIIJJI(text)) {
                i4 = 4;
            } else {
                i4 = 2;
            }
            i2 = i4 | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            if (composerImplLJIJJLI.LJIIJJI(modifier)) {
                i3 = 32;
            } else {
                i3 = 16;
            }
            i2 |= i3;
        }
        if ((i2 & 19) == 18 && composerImplLJIJJLI.LJIIZILJ()) {
            composerImplLJIJJLI.LJIJ();
        } else {
            TextKt.LIZ(text, modifier, 0L, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, new C0FI8(C0FB9.LIZLLL(3875536895L), C0FIE.LIZJ(11), new C387540F1h(450), 0L, 16777208), composerImplLJIJJLI, (i2 & 14) | (i2 & 112), 1575984, 55292);
        }
        C1IOV c1iovLJJJJJL = composerImplLJIJJLI.LJJJJJL();
        if (c1iovLJJJJJL != null) {
            c1iovLJJJJJL.LIZLLL = new Function2<C0F5S, Integer, Unit>() { // from class: com.bytedance.kmp.live.ug.livetab.skylight.LiveRoomAvatarItemComponentKt$CommonTextComponent$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(C0F5S c0f5s2, Integer num) {
                    num.intValue();
                    LiveRoomAvatarItemComponentKt.LIZLLL(text, modifier, c0f5s2, C385010EwS.LIZ(i | 1));
                    return Unit.INSTANCE;
                }
            };
        }
    }

    public static final void LJI(int i, C0F5S c0f5s, InterfaceC387190Ezy modifier, Room room) {
        int i2;
        String str;
        int i3;
        int i4;
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        ComposerImpl composerImplLJIJJLI = c0f5s.LJIJJLI(1120591735);
        if ((i & 6) == 0) {
            if (composerImplLJIJJLI.LJIIJJI(room)) {
                i4 = 4;
            } else {
                i4 = 2;
            }
            i2 = i4 | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            if (composerImplLJIJJLI.LJIIJJI(modifier)) {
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
            if (user == null || (str = user.LIZJ) == null) {
                str = "";
            }
            TextKt.LIZ(str, modifier, 0L, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, new C0FI8(C0FB9.LIZLLL(3875536895L), C0FIE.LIZJ(11), new C387540F1h(450), 0L, 16777208), composerImplLJIJJLI, i2 & 112, 1575984, 55292);
        }
        C1IOV c1iovLJJJJJL = composerImplLJIJJLI.LJJJJJL();
        if (c1iovLJJJJJL != null) {
            c1iovLJJJJJL.LIZLLL = new ALambdaS140S0201000_8(room, modifier, i, 15);
        }
    }

    public static final void LIZIZ(Room room, Animatable<Float, ?> scale, C0F5S c0f5s, int i) {
        int i2;
        float fAbs;
        boolean zLIZLLL;
        int i3;
        int i4;
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(scale, "scale");
        ComposerImpl composerImplLJIJJLI = c0f5s.LJIJJLI(-1596780763);
        if ((i & 6) == 0) {
            if (composerImplLJIJJLI.LJIIJJI(room)) {
                i4 = 4;
            } else {
                i4 = 2;
            }
            i2 = i4 | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            if ((i & 64) == 0) {
                zLIZLLL = composerImplLJIJJLI.LJIIJJI(scale);
            } else {
                zLIZLLL = composerImplLJIJJLI.LIZLLL(scale);
            }
            if (zLIZLLL) {
                i3 = 32;
            } else {
                i3 = 16;
            }
            i2 |= i3;
        }
        if ((i2 & 19) == 18 && composerImplLJIJJLI.LJIIZILJ()) {
            composerImplLJIJJLI.LJIJ();
        } else {
            C387180Ezx c387180Ezx = InterfaceC387190Ezy.LIZ;
            float f = 5;
            InterfaceC387190Ezy interfaceC387190EzyLJII = PaddingKt.LJII(SkyLightOftenWatchComponentKt.LIZJ(C0F3W.LJII(c387180Ezx, 70)), f, f, f, 0.0f, 8);
            composerImplLJIJJLI.LJIILJJIL(733328855);
            C0F24.LIZ.getClass();
            C0FH2 c0fh2LIZJ = BoxKt.LIZJ(C0F1O.LIZIZ, false, composerImplLJIJJLI);
            composerImplLJIJJLI.LJIILJJIL(-1323940314);
            int iLIZ = C0F5V.LIZ(composerImplLJIJJLI);
            C0FRQ c0frqLJJIZ = composerImplLJIJJLI.LJJIZ();
            ComposeUiNode.LJFF.getClass();
            Function0<ComposeUiNode> function0 = ComposeUiNode.Companion.LIZIZ;
            ComposableLambdaImpl composableLambdaImplLIZ = C0F4W.LIZ(interfaceC387190EzyLJII);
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
                C0F1U c0f1u = C0F1U.LIZ;
                if (scale.LIZLLL().floatValue() < 0.5d) {
                    fAbs = scale.LIZLLL().floatValue();
                } else {
                    fAbs = Math.abs(scale.LIZLLL().floatValue() - 1);
                }
                int i5 = i2 & 14;
                LiveBreathAvatarKt.LIZJ(room, scale, (float) ((fAbs * (-0.1d)) + 1), composerImplLJIJJLI, (i2 & 112) | i5 | 64);
                LJ(i5, composerImplLJIJJLI, c0f1u.LIZ(c387180Ezx, C0F1O.LJIIIIZZ), room);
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
            c1iovLJJJJJL.LIZLLL = new ALambdaS140S0201000_8(room, (Room) scale, (Animatable<Float, ?>) i, 13);
        }
    }

    public static final void LJ(int i, C0F5S c0f5s, InterfaceC387190Ezy modifier, Room room) {
        int i2;
        String str;
        ImageModel imageModel;
        List<String> list;
        int i3;
        int i4;
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        ComposerImpl composerImplLJIJJLI = c0f5s.LJIJJLI(35766905);
        if ((i & 6) == 0) {
            if (composerImplLJIJJLI.LJIIJJI(room)) {
                i4 = 4;
            } else {
                i4 = 2;
            }
            i2 = i4 | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            if (composerImplLJIJJLI.LJIIJJI(modifier)) {
                i3 = 32;
            } else {
                i3 = 16;
            }
            i2 |= i3;
        }
        if ((i2 & 19) == 18 && composerImplLJIJJLI.LJIIZILJ()) {
            composerImplLJIJJLI.LJIJ();
        } else {
            composerImplLJIJJLI.LJIILJJIL(-1647825334);
            Object objLJII = composerImplLJIJJLI.LJII();
            C0F5S.LIZ.getClass();
            C0F5Y c0f5y = C0F5X.LIZIZ;
            if (objLJII == c0f5y) {
                C387000Ezf c387000Ezf = new C387000Ezf(C386410Eyi.LIZ(38.0f, 16.0f));
                C388910F6o.LJIILIIL();
                objLJII = C388910F6o.LJ(c387000Ezf, C385960Exz.LIZ);
                composerImplLJIJJLI.LJIILIIL(objLJII);
            }
            final AnonymousClass0974 anonymousClass0974 = (AnonymousClass0974) objLJII;
            composerImplLJIJJLI.LJJJJ(false);
            composerImplLJIJJLI.LJIILJJIL(-1647823059);
            Object objLJII2 = composerImplLJIJJLI.LJII();
            if (objLJII2 == c0f5y) {
                Boolean bool = Boolean.FALSE;
                C388910F6o.LJIILIIL();
                objLJII2 = C388910F6o.LJ(bool, C385960Exz.LIZ);
                composerImplLJIJJLI.LJIILIIL(objLJII2);
            }
            composerImplLJIJJLI.LJJJJ(false);
            if (!((Boolean) ((AnonymousClass0974) objLJII2).getValue()).booleanValue()) {
                composerImplLJIJJLI.LJIILJJIL(457194281);
                LabelInfo labelInfo = room.LJIIIIZZ;
                if (labelInfo == null || (imageModel = labelInfo.LIZ) == null || (list = imageModel.LIZ) == null || (str = (String) CollectionsKt___CollectionsKt.first((List) list)) == null) {
                    str = "";
                }
                C0F85 c0f85 = new C0F85(str);
                C389210F7s c389210F7s = new C389210F7s();
                c389210F7s.LIZLLL(C0F4K.LIZIZ);
                c389210F7s.LIZIZ(new InterfaceC1883870z0w() { // from class: X.0F1Y
                    @Override // X.InterfaceC1883870z0w
                    public final void onLoadStart() {
                    }

                    @Override // X.InterfaceC1883870z0w
                    public final void LIZ(Throwable error) {
                        Intrinsics.checkNotNullParameter(error, "error");
                    }

                    @Override // X.InterfaceC1883870z0w
                    public final void LIZIZ(C0F2Z successResult) {
                        Intrinsics.checkNotNullParameter(successResult, "successResult");
                        anonymousClass0974.setValue(new C387000Ezf(C386410Eyi.LIZ((successResult.LIZ / successResult.LIZIZ) * 16, 16.0f)));
                    }
                });
                KImage_androidKt.LIZ(c0f85, "", null, c389210F7s, C0F3W.LJIIIZ(C0F3W.LJ(modifier, C387000Ezf.LIZIZ(((C387000Ezf) anonymousClass0974.getValue()).LIZ)), C387000Ezf.LIZLLL(((C387000Ezf) anonymousClass0974.getValue()).LIZ)), composerImplLJIJJLI, 48, 4);
                composerImplLJIJJLI.LJJJJ(false);
            } else {
                composerImplLJIJJLI.LJIILJJIL(458193845);
                TextKt.LIZ("直播中", C0F3T.LIZ(PaddingKt.LJ(C0F3W.LJIIJJI(C0F3W.LJ(modifier, 16), null, 3), 4, 2), C388840F6h.LIZ(3)), 0L, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, new C0FI8(C0FBA.LIZLLL, C0FIE.LIZJ(8), C387540F1h.b, C0FB9.LIZIZ(15545493), 16775160), composerImplLJIJJLI, 6, 1575984, 55292);
                composerImplLJIJJLI.LJJJJ(false);
            }
        }
        C1IOV c1iovLJJJJJL = composerImplLJIJJLI.LJJJJJL();
        if (c1iovLJJJJJL != null) {
            c1iovLJJJJJL.LIZLLL = new ALambdaS140S0201000_8(room, modifier, i, 14);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0078  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LJFF(final com.bytedance.kmp.live.ug.livetab.skylight.oftenwatchskylight.history.SkyLightHistoryViewModel r13, final boolean r14, final boolean r15, X.C0F5S r16, final int r17) {
        /*
            Method dump skipped, instructions count: 333
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.kmp.live.ug.livetab.skylight.LiveRoomAvatarItemComponentKt.LJFF(com.bytedance.kmp.live.ug.livetab.skylight.oftenwatchskylight.history.SkyLightHistoryViewModel, boolean, boolean, X.0F5S, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x013e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LJII(com.bytedance.kmp.live.bean.feed.FeedItem r12, int r13, com.bytedance.kmp.live.ug.livetab.skylight.oftenwatchskylight.vm.SkyLightOftenWatchViewModel r14, androidx.compose.animation.core.Animatable<java.lang.Float, ?> r15, X.C0F5S r16, int r17) {
        /*
            Method dump skipped, instructions count: 585
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.kmp.live.ug.livetab.skylight.LiveRoomAvatarItemComponentKt.LJII(com.bytedance.kmp.live.bean.feed.FeedItem, int, com.bytedance.kmp.live.ug.livetab.skylight.oftenwatchskylight.vm.SkyLightOftenWatchViewModel, androidx.compose.animation.core.Animatable, X.0F5S, int):void");
    }
}
