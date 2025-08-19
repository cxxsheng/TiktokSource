package com.bytedance.kmp.live.ug.livetab.capsule;

import X.AnonymousClass0974;
import X.C0EV9;
import X.C0F1O;
import X.C0F1P;
import X.C0F1U;
import X.C0F24;
import X.C0F3B;
import X.C0F3J;
import X.C0F3W;
import X.C0F4V;
import X.C0F4W;
import X.C0F4Y;
import X.C0F5S;
import X.C0F5V;
import X.C0F5X;
import X.C0F5Y;
import X.C0F6I;
import X.C0FB9;
import X.C0FH2;
import X.C0FI8;
import X.C0FIE;
import X.C0FKW;
import X.C0FRQ;
import X.C0FTM;
import X.C1IOV;
import X.C1IP8;
import X.C369770EUy;
import X.C384150Ev4;
import X.C384450EvY;
import X.C385280Ewt;
import X.C385290Ewu;
import X.C385960Exz;
import X.C387080Ezn;
import X.C387120Ezr;
import X.C387180Ezx;
import X.C387800F2h;
import X.C388350F4k;
import X.C388640F5n;
import X.C388650F5o;
import X.C388710F5u;
import X.C388910F6o;
import X.C389280F7z;
import X.InterfaceC371120Ea3;
import X.InterfaceC387190Ezy;
import X.InterfaceC389250F7w;
import androidx.compose.animation.AnimatedContentKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.HorizontalAlignElement;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.material.DividerKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import com.bytedance.kmp.live.bean.Room;
import com.bytedance.kmp.live.bean.feed.FeedItem;
import com.bytedance.kmp.live.components.LiveBreathAvatarKt;
import com.bytedance.kmp.live.ug.livetab.capsule.feedup.FeedFollowUpVisitData;
import com.bytedance.kmp.live.ug.livetab.capsule.vm.CapsuleViewModel;
import com.bytedance.kmp.live.ug.livetab.skylight.tabs.SkylightTabsViewModel;
import com.bytedance.kmp.live.ug.livetab.util.ComposeGraphicsUtilsKt;
import com.ss.ttm.player.MediaPlayer;
import douyinkmp.douyin_business.business_modules.live.live_community.generated.resources.CommonMainDrawable0;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.ALambdaS198S0101000_8;
import kotlin.jvm.internal.ALambdaS1S0700000_8;
import kotlin.jvm.internal.ALambdaS481S0200000_8;
import kotlin.jvm.internal.ALambdaS77S0301000_8;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes54.dex */
public final class LiveTabCapsuleKt {
    public static final void LIZ(C384450EvY env, C0F5S c0f5s, int i) {
        int i2;
        int i3;
        Intrinsics.checkNotNullParameter(env, "env");
        ComposerImpl composerImplLJIJJLI = c0f5s.LJIJJLI(-2091196471);
        if ((i & 6) == 0) {
            if (composerImplLJIJJLI.LIZLLL(env)) {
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
            composerImplLJIJJLI.LJIILJJIL(556208054);
            Object objLJII = composerImplLJIJJLI.LJII();
            C0F5S.LIZ.getClass();
            C0F5Y c0f5y = C0F5X.LIZIZ;
            if (objLJII == c0f5y) {
                objLJII = new CapsuleViewModel(env);
                composerImplLJIJJLI.LJIILIIL(objLJII);
            }
            final CapsuleViewModel capsuleViewModel = (CapsuleViewModel) objLJII;
            composerImplLJIJJLI.LJJJJ(false);
            final AnonymousClass0974 anonymousClass0974LIZ = C388910F6o.LIZ(capsuleViewModel.LIZLLL, composerImplLJIJJLI);
            AnonymousClass0974 anonymousClass0974LIZ2 = C388910F6o.LIZ(capsuleViewModel.LJI, composerImplLJIJJLI);
            C369770EUy c369770EUy = new C369770EUy(0.65f, 0.0f, 0.35f, 1.0f);
            Boolean boolValueOf = Boolean.valueOf(((Boolean) anonymousClass0974LIZ2.getValue()).booleanValue());
            composerImplLJIJJLI.LJIILJJIL(556216417);
            boolean zLJIIJJI = composerImplLJIJJLI.LJIIJJI(anonymousClass0974LIZ2) | composerImplLJIJJLI.LIZLLL(capsuleViewModel);
            Object objLJII2 = composerImplLJIJJLI.LJII();
            if (zLJIIJJI || objLJII2 == c0f5y) {
                objLJII2 = new LiveTabCapsuleKt$LiveTabCapsule$1$1(capsuleViewModel, anonymousClass0974LIZ2, null);
                composerImplLJIJJLI.LJIILIIL(objLJII2);
            }
            composerImplLJIJJLI.LJJJJ(false);
            C385290Ewu.LIZLLL(boolValueOf, (Function2) objLJII2, composerImplLJIJJLI);
            Boolean boolValueOf2 = Boolean.valueOf(((Boolean) anonymousClass0974LIZ2.getValue()).booleanValue());
            composerImplLJIJJLI.LJIILJJIL(556223050);
            boolean zLJIIJJI2 = composerImplLJIJJLI.LJIIJJI(anonymousClass0974LIZ2);
            Object objLJII3 = composerImplLJIJJLI.LJII();
            if (zLJIIJJI2 || objLJII3 == c0f5y) {
                objLJII3 = new ALambdaS481S0200000_8(c369770EUy, (C369770EUy) anonymousClass0974LIZ2, (C0EV9<Boolean>) 45);
                composerImplLJIJJLI.LJIILIIL(objLJII3);
            }
            composerImplLJIJJLI.LJJJJ(false);
            AnimatedContentKt.LIZIZ(boolValueOf2, null, (Function1) objLJII3, null, null, null, C0FTM.LIZIZ(composerImplLJIJJLI, -311675290, new Function4<InterfaceC389250F7w, Boolean, C0F5S, Integer, Unit>() { // from class: com.bytedance.kmp.live.ug.livetab.capsule.LiveTabCapsuleKt$LiveTabCapsule$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(4);
                }

                @Override // kotlin.jvm.functions.Function4
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC389250F7w interfaceC389250F7w, Boolean bool, C0F5S c0f5s2, Integer num) {
                    InterfaceC389250F7w AnimatedContent = interfaceC389250F7w;
                    boolean zBooleanValue = bool.booleanValue();
                    C0F5S c0f5s3 = c0f5s2;
                    num.intValue();
                    Intrinsics.checkNotNullParameter(AnimatedContent, "$this$AnimatedContent");
                    if (zBooleanValue) {
                        c0f5s3.LJIILJJIL(-147067331);
                        SkylightTabsViewModel skylightTabsViewModel = capsuleViewModel.LIZIZ;
                        if (skylightTabsViewModel != null) {
                            CapsuleViewModel capsuleViewModel2 = capsuleViewModel;
                            C0EV9<C384150Ev4> c0ev9 = anonymousClass0974LIZ;
                            C0F24.LIZ.getClass();
                            C0F1P c0f1p = C0F1O.LJFF;
                            c0f5s3.LJIILJJIL(733328855);
                            C387180Ezx c387180Ezx = InterfaceC387190Ezy.LIZ;
                            C0FH2 c0fh2LIZJ = BoxKt.LIZJ(c0f1p, false, c0f5s3);
                            c0f5s3.LJIILJJIL(-1323940314);
                            int iLIZ = C0F5V.LIZ(c0f5s3);
                            C0FRQ c0frqLJIIIZ = c0f5s3.LJIIIZ();
                            ComposeUiNode.LJFF.getClass();
                            Function0<ComposeUiNode> function0 = ComposeUiNode.Companion.LIZIZ;
                            ComposableLambdaImpl composableLambdaImplLIZ = C0F4W.LIZ(c387180Ezx);
                            if (c0f5s3.LJIL() instanceof C1IP8) {
                                c0f5s3.LJIIJ();
                                if (c0f5s3.LJIIL()) {
                                    c0f5s3.LJIIIIZZ(function0);
                                } else {
                                    c0f5s3.LJFF();
                                }
                                C388350F4k.LIZ(c0f5s3, c0fh2LIZJ, ComposeUiNode.Companion.LJ);
                                C388350F4k.LIZ(c0f5s3, c0frqLJIIIZ, ComposeUiNode.Companion.LIZLLL);
                                Function2<ComposeUiNode, Integer, Unit> function2 = ComposeUiNode.Companion.LJFF;
                                if (c0f5s3.LJIIL() || !Intrinsics.areEqual(c0f5s3.LJII(), Integer.valueOf(iLIZ))) {
                                    c0f5s3.LJIILIIL(Integer.valueOf(iLIZ));
                                    c0f5s3.LJJI(Integer.valueOf(iLIZ), function2);
                                }
                                composableLambdaImplLIZ.invoke(new C0F4V(c0f5s3), c0f5s3, 0);
                                c0f5s3.LJIILJJIL(2058660585);
                                LiveTabCapsuleKt.LIZJ(skylightTabsViewModel, capsuleViewModel2, c0ev9.getValue(), c0f5s3, 0);
                                c0f5s3.LJJIJIIJI();
                                c0f5s3.LJIJJ();
                                c0f5s3.LJJIJIIJI();
                                c0f5s3.LJJIJIIJI();
                            } else {
                                C0F5V.LIZIZ();
                                throw null;
                            }
                        }
                        c0f5s3.LJJIJIIJI();
                    } else {
                        c0f5s3.LJIILJJIL(-146792950);
                        C0F24.LIZ.getClass();
                        C0F1P c0f1p2 = C0F1O.LJFF;
                        CapsuleViewModel capsuleViewModel3 = capsuleViewModel;
                        C0EV9<C384150Ev4> c0ev92 = anonymousClass0974LIZ;
                        c0f5s3.LJIILJJIL(733328855);
                        C387180Ezx c387180Ezx2 = InterfaceC387190Ezy.LIZ;
                        C0FH2 c0fh2LIZJ2 = BoxKt.LIZJ(c0f1p2, false, c0f5s3);
                        c0f5s3.LJIILJJIL(-1323940314);
                        int iLIZ2 = C0F5V.LIZ(c0f5s3);
                        C0FRQ c0frqLJIIIZ2 = c0f5s3.LJIIIZ();
                        ComposeUiNode.LJFF.getClass();
                        Function0<ComposeUiNode> function02 = ComposeUiNode.Companion.LIZIZ;
                        ComposableLambdaImpl composableLambdaImplLIZ2 = C0F4W.LIZ(c387180Ezx2);
                        if (c0f5s3.LJIL() instanceof C1IP8) {
                            c0f5s3.LJIIJ();
                            if (c0f5s3.LJIIL()) {
                                c0f5s3.LJIIIIZZ(function02);
                            } else {
                                c0f5s3.LJFF();
                            }
                            C388350F4k.LIZ(c0f5s3, c0fh2LIZJ2, ComposeUiNode.Companion.LJ);
                            C388350F4k.LIZ(c0f5s3, c0frqLJIIIZ2, ComposeUiNode.Companion.LIZLLL);
                            Function2<ComposeUiNode, Integer, Unit> function22 = ComposeUiNode.Companion.LJFF;
                            if (c0f5s3.LJIIL() || !Intrinsics.areEqual(c0f5s3.LJII(), Integer.valueOf(iLIZ2))) {
                                c0f5s3.LJIILIIL(Integer.valueOf(iLIZ2));
                                c0f5s3.LJJI(Integer.valueOf(iLIZ2), function22);
                            }
                            composableLambdaImplLIZ2.invoke(new C0F4V(c0f5s3), c0f5s3, 0);
                            c0f5s3.LJIILJJIL(2058660585);
                            LiveTabCapsuleKt.LIZIZ(capsuleViewModel3, c0ev92.getValue(), c0f5s3, 0);
                            c0f5s3.LJJIJIIJI();
                            c0f5s3.LJIJJ();
                            c0f5s3.LJJIJIIJI();
                            c0f5s3.LJJIJIIJI();
                            c0f5s3.LJJIJIIJI();
                        } else {
                            C0F5V.LIZIZ();
                            throw null;
                        }
                    }
                    return Unit.INSTANCE;
                }
            }), composerImplLJIJJLI, 1572864, 58);
        }
        C1IOV c1iovLJJJJJL = composerImplLJIJJLI.LJJJJJL();
        if (c1iovLJJJJJL != null) {
            c1iovLJJJJJL.LIZLLL = new ALambdaS198S0101000_8(env, i, 22);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01d0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZIZ(com.bytedance.kmp.live.ug.livetab.capsule.vm.CapsuleViewModel r39, X.C384150Ev4 r40, X.C0F5S r41, int r42) {
        /*
            Method dump skipped, instructions count: 662
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.kmp.live.ug.livetab.capsule.LiveTabCapsuleKt.LIZIZ(com.bytedance.kmp.live.ug.livetab.capsule.vm.CapsuleViewModel, X.0Ev4, X.0F5S, int):void");
    }

    public static final void LIZJ(SkylightTabsViewModel viewModel, CapsuleViewModel capsuleViewModel, C384150Ev4 uiState, C0F5S c0f5s, int i) {
        int i2;
        LazyListState lazyListState;
        int i3;
        int i4;
        Room room;
        boolean z;
        List<FeedItem> list;
        FeedItem feedItem;
        int i5;
        int i6;
        int i7;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(capsuleViewModel, "capsuleViewModel");
        Intrinsics.checkNotNullParameter(uiState, "uiState");
        ComposerImpl composerImplLJIJJLI = c0f5s.LJIJJLI(-533144165);
        if ((i & 6) == 0) {
            if (composerImplLJIJJLI.LIZLLL(viewModel)) {
                i7 = 4;
            } else {
                i7 = 2;
            }
            i2 = i7 | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            if (composerImplLJIJJLI.LIZLLL(capsuleViewModel)) {
                i6 = 32;
            } else {
                i6 = 16;
            }
            i2 |= i6;
        }
        if ((i & 384) == 0) {
            if (composerImplLJIJJLI.LIZLLL(uiState)) {
                i5 = 256;
            } else {
                i5 = 128;
            }
            i2 |= i5;
        }
        if ((i2 & MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO) == 146 && composerImplLJIJJLI.LJIIZILJ()) {
            composerImplLJIJJLI.LJIJ();
        } else {
            AnonymousClass0974 anonymousClass0974LIZ = C388910F6o.LIZ(viewModel.LJI.LIZ, composerImplLJIJJLI);
            composerImplLJIJJLI.LJIILJJIL(984525648);
            Object objLJII = composerImplLJIJJLI.LJII();
            C0F5S.LIZ.getClass();
            C0F5Y c0f5y = C0F5X.LIZIZ;
            if (objLJII == c0f5y) {
                objLJII = viewModel.LJI.LIZLLL;
                composerImplLJIJJLI.LJIILIIL(objLJII);
            }
            LazyListState lazyListState2 = (LazyListState) objLJII;
            composerImplLJIJJLI.LJJJJ(false);
            composerImplLJIJJLI.LJIILJJIL(773894976);
            composerImplLJIJJLI.LJIILJJIL(-492369756);
            Object objLJII2 = composerImplLJIJJLI.LJII();
            if (objLJII2 == c0f5y) {
                objLJII2 = new C385280Ewt(C385290Ewu.LJFF(EmptyCoroutineContext.INSTANCE, composerImplLJIJJLI));
                composerImplLJIJJLI.LJIILIIL(objLJII2);
            }
            composerImplLJIJJLI.LJJJJ(false);
            CoroutineScope coroutineScope = ((C385280Ewt) objLJII2).a;
            composerImplLJIJJLI.LJJJJ(false);
            composerImplLJIJJLI.LJIILJJIL(984529474);
            Object objLJII3 = composerImplLJIJJLI.LJII();
            if (objLJII3 == c0f5y) {
                Boolean bool = Boolean.TRUE;
                C388910F6o.LJIILIIL();
                objLJII3 = C388910F6o.LJ(bool, C385960Exz.LIZ);
                composerImplLJIJJLI.LJIILIIL(objLJII3);
            }
            AnonymousClass0974 anonymousClass0974 = (AnonymousClass0974) objLJII3;
            composerImplLJIJJLI.LJJJJ(false);
            composerImplLJIJJLI.LJIILJJIL(984531171);
            Object objLJII4 = composerImplLJIJJLI.LJII();
            if (objLJII4 == c0f5y) {
                Boolean bool2 = Boolean.FALSE;
                C388910F6o.LJIILIIL();
                objLJII4 = C388910F6o.LJ(bool2, C385960Exz.LIZ);
                composerImplLJIJJLI.LJIILIIL(objLJII4);
            }
            AnonymousClass0974 anonymousClass09742 = (AnonymousClass0974) objLJII4;
            composerImplLJIJJLI.LJJJJ(false);
            Ref.IntRef intRef = new Ref.IntRef();
            Ref.IntRef intRef2 = new Ref.IntRef();
            Ref.FloatRef floatRef = new Ref.FloatRef();
            float f = 8;
            floatRef.element = ((InterfaceC371120Ea3) composerImplLJIJJLI.LJIILLIIL(CompositionLocalsKt.LJ)).LJJLIIIJJIZ(f);
            composerImplLJIJJLI.LJIILJJIL(984539303);
            boolean zLIZLLL = composerImplLJIJJLI.LIZLLL(viewModel) | composerImplLJIJJLI.LJIIJJI(anonymousClass0974LIZ);
            Object objLJII5 = composerImplLJIJJLI.LJII();
            if (!zLIZLLL && objLJII5 != c0f5y) {
                lazyListState = lazyListState2;
            } else {
                lazyListState = lazyListState2;
                objLJII5 = new LiveTabCapsuleKt$LiveTabCapsuleTab$1$1(lazyListState2, viewModel, anonymousClass0974LIZ, anonymousClass0974, anonymousClass09742, null);
                composerImplLJIJJLI.LJIILIIL(objLJII5);
            }
            composerImplLJIJJLI.LJJJJ(false);
            C385290Ewu.LIZLLL(lazyListState, (Function2) objLJII5, composerImplLJIJJLI);
            Object value = anonymousClass0974LIZ.getValue();
            composerImplLJIJJLI.LJIILJJIL(984614187);
            boolean zLIZLLL2 = composerImplLJIJJLI.LIZLLL(viewModel);
            Object objLJII6 = composerImplLJIJJLI.LJII();
            if (zLIZLLL2 || objLJII6 == c0f5y) {
                objLJII6 = new LiveTabCapsuleKt$LiveTabCapsuleTab$2$1(viewModel, lazyListState, null);
                composerImplLJIJJLI.LJIILIIL(objLJII6);
            }
            composerImplLJIJJLI.LJJJJ(false);
            C385290Ewu.LIZLLL(value, (Function2) objLJII6, composerImplLJIJJLI);
            C387180Ezx c387180Ezx = InterfaceC387190Ezy.LIZ;
            float f2 = 12;
            InterfaceC387190Ezy interfaceC387190EzyLJII = PaddingKt.LJII(C0F3W.LJ(c387180Ezx, 60), f2, 0.0f, f2, 0.0f, 10);
            composerImplLJIJJLI.LJIILJJIL(693286680);
            C0F3J c0f3j = C0F3B.LIZ;
            C0F24.LIZ.getClass();
            C0FH2 c0fh2LIZ = C388640F5n.LIZ(c0f3j, C0F1O.LJIIIZ, composerImplLJIJJLI);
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
                Function2<ComposeUiNode, C0FH2, Unit> function2 = ComposeUiNode.Companion.LJ;
                C388350F4k.LIZ(composerImplLJIJJLI, c0fh2LIZ, function2);
                Function2<ComposeUiNode, C0FKW, Unit> function22 = ComposeUiNode.Companion.LIZLLL;
                C388350F4k.LIZ(composerImplLJIJJLI, c0frqLJJIZ, function22);
                Function2<ComposeUiNode, Integer, Unit> function23 = ComposeUiNode.Companion.LJFF;
                if (composerImplLJIJJLI.LJJJI || !Intrinsics.areEqual(composerImplLJIJJLI.LJII(), Integer.valueOf(iLIZ))) {
                    composerImplLJIJJLI.LJIILIIL(Integer.valueOf(iLIZ));
                    composerImplLJIJJLI.LJJI(Integer.valueOf(iLIZ), function23);
                }
                composableLambdaImplLIZ.invoke(new C0F4V(composerImplLJIJJLI), composerImplLJIJJLI, 0);
                composerImplLJIJJLI.LJIILJJIL(2058660585);
                FillElement fillElement = C0F3W.LIZIZ;
                InterfaceC387190Ezy interfaceC387190EzyLIZIZ = C388710F5u.LIZ.LIZIZ(PaddingKt.LJII(fillElement, 0.0f, 10, 0.0f, 0.0f, 13), true);
                composerImplLJIJJLI.LJIILJJIL(733328855);
                C0F1P c0f1p = C0F1O.LIZIZ;
                C0FH2 c0fh2LIZJ = BoxKt.LIZJ(c0f1p, false, composerImplLJIJJLI);
                composerImplLJIJJLI.LJIILJJIL(-1323940314);
                int iLIZ2 = C0F5V.LIZ(composerImplLJIJJLI);
                C0FRQ c0frqLJJIZ2 = composerImplLJIJJLI.LJJIZ();
                ComposableLambdaImpl composableLambdaImplLIZ2 = C0F4W.LIZ(interfaceC387190EzyLIZIZ);
                if (composerImplLJIJJLI.LIZIZ instanceof C1IP8) {
                    composerImplLJIJJLI.LJIIJ();
                    if (composerImplLJIJJLI.LJJJI) {
                        composerImplLJIJJLI.LJIIIIZZ(function0);
                    } else {
                        composerImplLJIJJLI.LJFF();
                    }
                    C388350F4k.LIZ(composerImplLJIJJLI, c0fh2LIZJ, function2);
                    C388350F4k.LIZ(composerImplLJIJJLI, c0frqLJJIZ2, function22);
                    if (composerImplLJIJJLI.LJJJI || !Intrinsics.areEqual(composerImplLJIJJLI.LJII(), Integer.valueOf(iLIZ2))) {
                        composerImplLJIJJLI.LJIILIIL(Integer.valueOf(iLIZ2));
                        composerImplLJIJJLI.LJJI(Integer.valueOf(iLIZ2), function23);
                    }
                    composableLambdaImplLIZ2.invoke(new C0F4V(composerImplLJIJJLI), composerImplLJIJJLI, 0);
                    composerImplLJIJJLI.LJIILJJIL(2058660585);
                    C0F1U c0f1u = C0F1U.LIZ;
                    FillElement fillElement2 = C0F3W.LIZ;
                    InterfaceC387190Ezy interfaceC387190EzyLIZ = C387120Ezr.LIZ(fillElement2, new ALambdaS892S0100000_8(intRef, 108));
                    if (((Boolean) anonymousClass0974.getValue()).booleanValue()) {
                        i3 = 0;
                    } else {
                        i3 = 13;
                    }
                    if (((Boolean) anonymousClass09742.getValue()).booleanValue()) {
                        i4 = 0;
                    } else {
                        i4 = 13;
                    }
                    LazyDslKt.LIZIZ(ComposeGraphicsUtilsKt.LIZ(interfaceC387190EzyLIZ, i3, i4), lazyListState, null, false, C0F3B.LJI(f), null, null, false, new ALambdaS1S0700000_8(anonymousClass0974LIZ, viewModel, intRef2, coroutineScope, lazyListState, floatRef, intRef, 0), composerImplLJIJJLI, 24624, 236);
                    composerImplLJIJJLI.LJJJJ(false);
                    composerImplLJIJJLI.LJJJJ(true);
                    composerImplLJIJJLI.LJJJJ(false);
                    composerImplLJIJJLI.LJJJJ(false);
                    C0F4Y.LIZ(C0F3W.LJIIIZ(c387180Ezx, f), composerImplLJIJJLI);
                    DividerKt.LIZ(PaddingKt.LJII(C0F3W.LJIIIZ(C0F3W.LJ(c387180Ezx, 26), 1), 0.0f, 16, 0.0f, 0.0f, 13), C0FB9.LIZIZ(872415231), 0.0f, 0.0f, composerImplLJIJJLI, 54, 12);
                    C0F4Y.LIZ(C0F3W.LJIIIZ(c387180Ezx, f), composerImplLJIJJLI);
                    InterfaceC387190Ezy interfaceC387190EzyLJII2 = PaddingKt.LJII(C0F3W.LJIIIZ(fillElement, 42), 0.0f, 3, 0.0f, 0.0f, 13);
                    composerImplLJIJJLI.LJIILJJIL(1307413207);
                    boolean zLIZLLL3 = composerImplLJIJJLI.LIZLLL(capsuleViewModel);
                    Object objLJII7 = composerImplLJIJJLI.LJII();
                    if (zLIZLLL3 || objLJII7 == c0f5y) {
                        objLJII7 = new ALambdaS839S0100000_8(capsuleViewModel, 104);
                        composerImplLJIJJLI.LJIILIIL(objLJII7);
                    }
                    composerImplLJIJJLI.LJJJJ(false);
                    InterfaceC387190Ezy interfaceC387190EzyLIZJ = C387080Ezn.LIZJ(interfaceC387190EzyLJII2, false, (Function0) objLJII7, 7);
                    composerImplLJIJJLI.LJIILJJIL(733328855);
                    C0FH2 c0fh2LIZJ2 = BoxKt.LIZJ(c0f1p, false, composerImplLJIJJLI);
                    composerImplLJIJJLI.LJIILJJIL(-1323940314);
                    int iLIZ3 = C0F5V.LIZ(composerImplLJIJJLI);
                    C0FRQ c0frqLJJIZ3 = composerImplLJIJJLI.LJJIZ();
                    ComposableLambdaImpl composableLambdaImplLIZ3 = C0F4W.LIZ(interfaceC387190EzyLIZJ);
                    if (composerImplLJIJJLI.LIZIZ instanceof C1IP8) {
                        composerImplLJIJJLI.LJIIJ();
                        if (composerImplLJIJJLI.LJJJI) {
                            composerImplLJIJJLI.LJIIIIZZ(function0);
                        } else {
                            composerImplLJIJJLI.LJFF();
                        }
                        C388350F4k.LIZ(composerImplLJIJJLI, c0fh2LIZJ2, function2);
                        C388350F4k.LIZ(composerImplLJIJJLI, c0frqLJJIZ3, function22);
                        if (composerImplLJIJJLI.LJJJI || !Intrinsics.areEqual(composerImplLJIJJLI.LJII(), Integer.valueOf(iLIZ3))) {
                            composerImplLJIJJLI.LJIILIIL(Integer.valueOf(iLIZ3));
                            composerImplLJIJJLI.LJJI(Integer.valueOf(iLIZ3), function23);
                        }
                        composableLambdaImplLIZ3.invoke(new C0F4V(composerImplLJIJJLI), composerImplLJIJJLI, 0);
                        composerImplLJIJJLI.LJIILJJIL(2058660585);
                        composerImplLJIJJLI.LJIILJJIL(-483455358);
                        C0FH2 c0fh2LIZ2 = C388650F5o.LIZ(C0F3B.LIZJ, C0F1O.LJIIL, composerImplLJIJJLI);
                        composerImplLJIJJLI.LJIILJJIL(-1323940314);
                        int iLIZ4 = C0F5V.LIZ(composerImplLJIJJLI);
                        C0FRQ c0frqLJJIZ4 = composerImplLJIJJLI.LJJIZ();
                        ComposableLambdaImpl composableLambdaImplLIZ4 = C0F4W.LIZ(c387180Ezx);
                        if (composerImplLJIJJLI.LIZIZ instanceof C1IP8) {
                            composerImplLJIJJLI.LJIIJ();
                            if (composerImplLJIJJLI.LJJJI) {
                                composerImplLJIJJLI.LJIIIIZZ(function0);
                            } else {
                                composerImplLJIJJLI.LJFF();
                            }
                            C388350F4k.LIZ(composerImplLJIJJLI, c0fh2LIZ2, function2);
                            C388350F4k.LIZ(composerImplLJIJJLI, c0frqLJJIZ4, function22);
                            if (composerImplLJIJJLI.LJJJI || !Intrinsics.areEqual(composerImplLJIJJLI.LJII(), Integer.valueOf(iLIZ4))) {
                                composerImplLJIJJLI.LJIILIIL(Integer.valueOf(iLIZ4));
                                composerImplLJIJJLI.LJJI(Integer.valueOf(iLIZ4), function23);
                            }
                            composableLambdaImplLIZ4.invoke(new C0F4V(composerImplLJIJJLI), composerImplLJIJJLI, 0);
                            composerImplLJIJJLI.LJIILJJIL(2058660585);
                            float f3 = 20;
                            InterfaceC387190Ezy interfaceC387190EzyLJIIIZ = PaddingKt.LJII(C0F3W.LJIIIZ(C0F3W.LJ(c387180Ezx, 24), f3), 0.0f, 4, 0.0f, 0.0f, 13).LJIIIZ(new HorizontalAlignElement());
                            composerImplLJIJJLI.LJIILJJIL(733328855);
                            C0FH2 c0fh2LIZJ3 = BoxKt.LIZJ(c0f1p, false, composerImplLJIJJLI);
                            composerImplLJIJJLI.LJIILJJIL(-1323940314);
                            int iLIZ5 = C0F5V.LIZ(composerImplLJIJJLI);
                            C0FRQ c0frqLJJIZ5 = composerImplLJIJJLI.LJJIZ();
                            ComposableLambdaImpl composableLambdaImplLIZ5 = C0F4W.LIZ(interfaceC387190EzyLJIIIZ);
                            if (composerImplLJIJJLI.LIZIZ instanceof C1IP8) {
                                composerImplLJIJJLI.LJIIJ();
                                if (composerImplLJIJJLI.LJJJI) {
                                    composerImplLJIJJLI.LJIIIIZZ(function0);
                                } else {
                                    composerImplLJIJJLI.LJFF();
                                }
                                C388350F4k.LIZ(composerImplLJIJJLI, c0fh2LIZJ3, function2);
                                C388350F4k.LIZ(composerImplLJIJJLI, c0frqLJJIZ5, function22);
                                if (composerImplLJIJJLI.LJJJI || !Intrinsics.areEqual(composerImplLJIJJLI.LJII(), Integer.valueOf(iLIZ5))) {
                                    composerImplLJIJJLI.LJIILIIL(Integer.valueOf(iLIZ5));
                                    composerImplLJIJJLI.LJJI(Integer.valueOf(iLIZ5), function23);
                                }
                                composableLambdaImplLIZ5.invoke(new C0F4V(composerImplLJIJJLI), composerImplLJIJJLI, 0);
                                composerImplLJIJJLI.LJIILJJIL(2058660585);
                                FeedFollowUpVisitData feedFollowUpVisitData = uiState.LIZIZ;
                                if (feedFollowUpVisitData != null && (list = feedFollowUpVisitData.LIZ) != null && (feedItem = (FeedItem) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null) {
                                    room = feedItem.LIZJ;
                                } else {
                                    room = null;
                                }
                                composerImplLJIJJLI.LJIILJJIL(-170728141);
                                if (room == null) {
                                    z = false;
                                } else {
                                    LiveBreathAvatarKt.LJ(room, composerImplLJIJJLI, 0);
                                    z = true;
                                }
                                composerImplLJIJJLI.LJJJJ(false);
                                composerImplLJIJJLI.LJIILJJIL(-170723470);
                                if (!z) {
                                    InterfaceC387190Ezy interfaceC387190EzyLJIILIIL = C0F3W.LJIILIIL(C0F3W.LJIIJJI(c387180Ezx, null, 3), null, 3);
                                    Intrinsics.checkNotNullParameter(C387800F2h.LIZ, "<this>");
                                    ImageKt.LIZ(C0F6I.LIZ((C389280F7z) CommonMainDrawable0.LLLLLLLLL.getValue(), composerImplLJIJJLI), null, interfaceC387190EzyLJIILIIL, null, null, 0.0f, null, composerImplLJIJJLI, 432, 120);
                                }
                                composerImplLJIJJLI.LJJJJ(false);
                                composerImplLJIJJLI.LJJJJ(false);
                                composerImplLJIJJLI.LJJJJ(true);
                                composerImplLJIJJLI.LJJJJ(false);
                                composerImplLJIJJLI.LJJJJ(false);
                                InterfaceC387190Ezy interfaceC387190EzyLJ = C0F3W.LJ(fillElement2, f3);
                                composerImplLJIJJLI.LJIILJJIL(733328855);
                                C0FH2 c0fh2LIZJ4 = BoxKt.LIZJ(c0f1p, false, composerImplLJIJJLI);
                                composerImplLJIJJLI.LJIILJJIL(-1323940314);
                                int iLIZ6 = C0F5V.LIZ(composerImplLJIJJLI);
                                C0FRQ c0frqLJJIZ6 = composerImplLJIJJLI.LJJIZ();
                                ComposableLambdaImpl composableLambdaImplLIZ6 = C0F4W.LIZ(interfaceC387190EzyLJ);
                                if (composerImplLJIJJLI.LIZIZ instanceof C1IP8) {
                                    composerImplLJIJJLI.LJIIJ();
                                    if (composerImplLJIJJLI.LJJJI) {
                                        composerImplLJIJJLI.LJIIIIZZ(function0);
                                    } else {
                                        composerImplLJIJJLI.LJFF();
                                    }
                                    C388350F4k.LIZ(composerImplLJIJJLI, c0fh2LIZJ4, function2);
                                    C388350F4k.LIZ(composerImplLJIJJLI, c0frqLJJIZ6, function22);
                                    if (composerImplLJIJJLI.LJJJI || !Intrinsics.areEqual(composerImplLJIJJLI.LJII(), Integer.valueOf(iLIZ6))) {
                                        composerImplLJIJJLI.LJIILIIL(Integer.valueOf(iLIZ6));
                                        composerImplLJIJJLI.LJJI(Integer.valueOf(iLIZ6), function23);
                                    }
                                    composableLambdaImplLIZ6.invoke(new C0F4V(composerImplLJIJJLI), composerImplLJIJJLI, 0);
                                    composerImplLJIJJLI.LJIILJJIL(2058660585);
                                    TextKt.LIZ("发现更多", c0f1u.LIZ(c387180Ezx, C0F1O.LJFF), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new C0FI8(C0FB9.LIZLLL(3221225471L), C0FIE.LIZJ(9), null, 0L, 16777212), composerImplLJIJJLI, 6, 1572864, 65532);
                                    composerImplLJIJJLI.LJJJJ(false);
                                    composerImplLJIJJLI.LJJJJ(true);
                                    composerImplLJIJJLI.LJJJJ(false);
                                    composerImplLJIJJLI.LJJJJ(false);
                                    composerImplLJIJJLI.LJJJJ(false);
                                    composerImplLJIJJLI.LJJJJ(true);
                                    composerImplLJIJJLI.LJJJJ(false);
                                    composerImplLJIJJLI.LJJJJ(false);
                                    composerImplLJIJJLI.LJJJJ(false);
                                    composerImplLJIJJLI.LJJJJ(true);
                                    composerImplLJIJJLI.LJJJJ(false);
                                    composerImplLJIJJLI.LJJJJ(false);
                                    composerImplLJIJJLI.LJJJJ(false);
                                    composerImplLJIJJLI.LJJJJ(true);
                                    composerImplLJIJJLI.LJJJJ(false);
                                    composerImplLJIJJLI.LJJJJ(false);
                                } else {
                                    C0F5V.LIZIZ();
                                    throw null;
                                }
                            } else {
                                C0F5V.LIZIZ();
                                throw null;
                            }
                        } else {
                            C0F5V.LIZIZ();
                            throw null;
                        }
                    } else {
                        C0F5V.LIZIZ();
                        throw null;
                    }
                } else {
                    C0F5V.LIZIZ();
                    throw null;
                }
            } else {
                C0F5V.LIZIZ();
                throw null;
            }
        }
        C1IOV c1iovLJJJJJL = composerImplLJIJJLI.LJJJJJL();
        if (c1iovLJJJJJL != null) {
            c1iovLJJJJJL.LIZLLL = new ALambdaS77S0301000_8(viewModel, capsuleViewModel, uiState, i, 5);
        }
    }
}
