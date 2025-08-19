package com.bytedance.kmp.live.ug.livetab.skylight.oftenwatchskylight.ui;

import X.AnonymousClass0974;
import X.C0EV9;
import X.C0F1O;
import X.C0F1W;
import X.C0F24;
import X.C0F3W;
import X.C0F4V;
import X.C0F4W;
import X.C0F5S;
import X.C0F5V;
import X.C0F5X;
import X.C0FBA;
import X.C0FH2;
import X.C0FRQ;
import X.C1IOV;
import X.C1IP8;
import X.C384590Evm;
import X.C385280Ewt;
import X.C385290Ewu;
import X.C385960Exz;
import X.C387180Ezx;
import X.C387530F1g;
import X.C388350F4k;
import X.C388910F6o;
import X.C388950F6s;
import X.InterfaceC371120Ea3;
import X.InterfaceC387190Ezy;
import androidx.compose.animation.core.Animatable;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import com.bytedance.kmp.live.bean.feed.FeedItem;
import com.bytedance.kmp.live.ug.livetab.skylight.oftenwatchskylight.vm.SkyLightOftenWatchViewModel;
import com.ss.ttm.player.MediaPlayer;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS10S0211000_8;
import kotlin.jvm.internal.ALambdaS19S0310000_8;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes54.dex */
public final class SkyLightOftenWatchComponentKt {
    public static final C384590Evm LIZIZ(C0EV9<C384590Evm> c0ev9) {
        return c0ev9.getValue();
    }

    public static final InterfaceC387190Ezy LIZJ(InterfaceC387190Ezy interfaceC387190Ezy) {
        Intrinsics.checkNotNullParameter(interfaceC387190Ezy, "<this>");
        return C388950F6s.LIZIZ(interfaceC387190Ezy, 0.0f, 0.0f, 0.0f, 0.0f, null, false, 0, 126975);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9, types: [boolean, int] */
    public static final void LIZ(SkyLightOftenWatchViewModel oftenWatchVm, Animatable<Float, ?> scale, boolean z, C0F5S c0f5s, int i) {
        int i2;
        boolean z2;
        LazyListState lazyListState;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        int i3;
        boolean zLIZLLL;
        int i4;
        int i5;
        Intrinsics.checkNotNullParameter(oftenWatchVm, "oftenWatchVm");
        Intrinsics.checkNotNullParameter(scale, "scale");
        ComposerImpl composerImplLJIJJLI = c0f5s.LJIJJLI(373024238);
        if ((i & 6) == 0) {
            if (composerImplLJIJJLI.LJIIJJI(oftenWatchVm)) {
                i5 = 4;
            } else {
                i5 = 2;
            }
            i2 = i5 | i;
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
                i4 = 32;
            } else {
                i4 = 16;
            }
            i2 |= i4;
        }
        if ((i & 384) == 0) {
            if (composerImplLJIJJLI.LJJII(z)) {
                i3 = 256;
            } else {
                i3 = 128;
            }
            i2 |= i3;
        }
        if ((i2 & MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO) == 146 && composerImplLJIJJLI.LJIIZILJ()) {
            composerImplLJIJJLI.LJIJ();
        } else {
            composerImplLJIJJLI.LJIILJJIL(-1729640275);
            Object objLJII = composerImplLJIJJLI.LJII();
            C0F5S.LIZ.getClass();
            Object obj = C0F5X.LIZIZ;
            if (objLJII == obj) {
                Boolean bool = Boolean.FALSE;
                C388910F6o.LJIILIIL();
                objLJII = C388910F6o.LJ(bool, C385960Exz.LIZ);
                composerImplLJIJJLI.LJIILIIL(objLJII);
            }
            AnonymousClass0974 anonymousClass0974 = (AnonymousClass0974) objLJII;
            composerImplLJIJJLI.LJJJJ(false);
            AnonymousClass0974 anonymousClass0974LIZ = C388910F6o.LIZ(oftenWatchVm.LJIIIIZZ, composerImplLJIJJLI);
            composerImplLJIJJLI.LJIILJJIL(-1729636699);
            Object objLJII2 = composerImplLJIJJLI.LJII();
            if (objLJII2 == obj) {
                objLJII2 = new LazyListState(0, 0);
                composerImplLJIJJLI.LJIILIIL(objLJII2);
            }
            LazyListState lazyListState2 = (LazyListState) objLJII2;
            composerImplLJIJJLI.LJJJJ(false);
            composerImplLJIJJLI.LJIILJJIL(773894976);
            composerImplLJIJJLI.LJIILJJIL(-492369756);
            Object objLJII3 = composerImplLJIJJLI.LJII();
            if (objLJII3 == obj) {
                objLJII3 = new C385280Ewt(C385290Ewu.LJFF(EmptyCoroutineContext.INSTANCE, composerImplLJIJJLI));
                composerImplLJIJJLI.LJIILIIL(objLJII3);
            }
            composerImplLJIJJLI.LJJJJ(false);
            CoroutineScope coroutineScope = ((C385280Ewt) objLJII3).a;
            composerImplLJIJJLI.LJJJJ(false);
            InterfaceC371120Ea3 interfaceC371120Ea3 = (InterfaceC371120Ea3) composerImplLJIJJLI.LJIILLIIL(CompositionLocalsKt.LJ);
            LIZIZ(anonymousClass0974LIZ).LIZLLL = lazyListState2;
            oftenWatchVm.LIZLLL = interfaceC371120Ea3;
            composerImplLJIJJLI.LJIILJJIL(-1729629657);
            Object objLJII4 = composerImplLJIJJLI.LJII();
            if (objLJII4 == obj) {
                objLJII4 = C388910F6o.LIZJ(new ALambdaS839S0100000_8(lazyListState2, 108));
                composerImplLJIJJLI.LJIILIIL(objLJII4);
            }
            C0EV9 c0ev9 = (C0EV9) objLJII4;
            composerImplLJIJJLI.LJJJJ(false);
            composerImplLJIJJLI.LJIILJJIL(-1729621276);
            int i6 = i2 & 14;
            if (i6 == 4) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean zLJIIJJI = z2 | composerImplLJIJJLI.LJIIJJI(interfaceC371120Ea3) | composerImplLJIJJLI.LJIIJJI(anonymousClass0974LIZ);
            Object objLJII5 = composerImplLJIJJLI.LJII();
            if (!zLJIIJJI && objLJII5 != obj) {
                lazyListState = lazyListState2;
            } else {
                lazyListState = lazyListState2;
                objLJII5 = new SkyLightOftenWatchComponentKt$SkyLightOftenWatchComponent$1$1(lazyListState2, oftenWatchVm, interfaceC371120Ea3, anonymousClass0974, anonymousClass0974LIZ, null);
                composerImplLJIJJLI.LJIILIIL(objLJII5);
            }
            composerImplLJIJJLI.LJJJJ(false);
            C385290Ewu.LIZLLL(lazyListState, (Function2) objLJII5, composerImplLJIJJLI);
            List<FeedItem> list = ((C384590Evm) anonymousClass0974LIZ.getValue()).LIZ;
            composerImplLJIJJLI.LJIILJJIL(-1729541323);
            boolean zLJIIJJI2 = composerImplLJIJJLI.LJIIJJI(anonymousClass0974LIZ) | composerImplLJIJJLI.LIZLLL(coroutineScope);
            if (i6 == 4) {
                z3 = true;
            } else {
                z3 = false;
            }
            boolean z8 = zLJIIJJI2 | z3;
            Object objLJII6 = composerImplLJIJJLI.LJII();
            if (!z8 && objLJII6 != obj) {
                z4 = 0;
            } else {
                z4 = 0;
                objLJII6 = new SkyLightOftenWatchComponentKt$SkyLightOftenWatchComponent$2$1(anonymousClass0974LIZ, oftenWatchVm, lazyListState, coroutineScope, c0ev9, null);
                composerImplLJIJJLI.LJIILIIL(objLJII6);
            }
            composerImplLJIJJLI.LJJJJ(z4);
            C385290Ewu.LIZLLL(list, (Function2) objLJII6, composerImplLJIJJLI);
            C387180Ezx c387180Ezx = InterfaceC387190Ezy.LIZ;
            InterfaceC387190Ezy interfaceC387190EzyLIZIZ = C0F3W.LIZIZ(C0F3W.LIZLLL(c387180Ezx));
            composerImplLJIJJLI.LJIILJJIL(733328855);
            C0F24.LIZ.getClass();
            C0FH2 c0fh2LIZJ = BoxKt.LIZJ(C0F1O.LIZIZ, z4, composerImplLJIJJLI);
            composerImplLJIJJLI.LJIILJJIL(-1323940314);
            int iLIZ = C0F5V.LIZ(composerImplLJIJJLI);
            C0FRQ c0frqLJJIZ = composerImplLJIJJLI.LJJIZ();
            ComposeUiNode.LJFF.getClass();
            Function0<ComposeUiNode> function0 = ComposeUiNode.Companion.LIZIZ;
            ComposableLambdaImpl composableLambdaImplLIZ = C0F4W.LIZ(interfaceC387190EzyLIZIZ);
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
                composableLambdaImplLIZ.invoke(new C0F4V(composerImplLJIJJLI), composerImplLJIJJLI, Integer.valueOf((int) z4));
                composerImplLJIJJLI.LJIILJJIL(2058660585);
                InterfaceC387190Ezy interfaceC387190EzyLIZJ = LIZJ(C0F3W.LIZJ);
                composerImplLJIJJLI.LJIILJJIL(809245562);
                boolean zLJIIJJI3 = composerImplLJIJJLI.LJIIJJI(anonymousClass0974LIZ);
                if (i6 == 4) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                boolean z9 = z5 | zLJIIJJI3;
                if ((i2 & 112) == 32 || ((i2 & 64) != 0 && composerImplLJIJJLI.LIZLLL(scale))) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                boolean z10 = z9 | z6;
                if ((i2 & 896) == 256) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                boolean z11 = z10 | z7;
                Object objLJII7 = composerImplLJIJJLI.LJII();
                if (z11 || objLJII7 == obj) {
                    objLJII7 = new ALambdaS19S0310000_8(oftenWatchVm, (SkyLightOftenWatchViewModel) anonymousClass0974LIZ, (C0EV9<C384590Evm>) scale, (Animatable<Float, ?>) z, true);
                    composerImplLJIJJLI.LJIILIIL(objLJII7);
                }
                composerImplLJIJJLI.LJJJJ(z4);
                LazyListState lazyListState3 = lazyListState;
                LazyDslKt.LIZIZ(interfaceC387190EzyLIZJ, lazyListState3, null, z4, null, null, null, z4, (Function1) objLJII7, composerImplLJIJJLI, 48, 252);
                composerImplLJIJJLI.LJIILJJIL(809274542);
                if (z && ((Boolean) anonymousClass0974.getValue()).booleanValue()) {
                    InterfaceC387190Ezy interfaceC387190EzyLJ = C0F3W.LJ(C0F3W.LJIIIZ(c387180Ezx, 13), 71);
                    C0FBA[] c0fbaArr = new C0FBA[2];
                    c0fbaArr[z4] = new C0FBA(C0FBA.LIZIZ(C0FBA.LIZIZ, 1.0f));
                    c0fbaArr[1] = new C0FBA(C0FBA.LJI);
                    BoxKt.LIZ(C0F1W.LIZ(interfaceC387190EzyLJ, C387530F1g.LIZ(CollectionsKt__CollectionsKt.listOf((Object[]) c0fbaArr), 0.0f, 0.0f, 14)), composerImplLJIJJLI, 6);
                }
                composerImplLJIJJLI.LJJJJ(z4);
                composerImplLJIJJLI.LJJJJ(z4);
                composerImplLJIJJLI.LJJJJ(true);
                composerImplLJIJJLI.LJJJJ(z4);
                composerImplLJIJJLI.LJJJJ(z4);
            } else {
                C0F5V.LIZIZ();
                throw null;
            }
        }
        C1IOV c1iovLJJJJJL = composerImplLJIJJLI.LJJJJJL();
        if (c1iovLJJJJJL != null) {
            c1iovLJJJJJL.LIZLLL = new ALambdaS10S0211000_8(oftenWatchVm, (SkyLightOftenWatchViewModel) scale, (Animatable<Float, ?>) z, (boolean) i, 0);
        }
    }
}
