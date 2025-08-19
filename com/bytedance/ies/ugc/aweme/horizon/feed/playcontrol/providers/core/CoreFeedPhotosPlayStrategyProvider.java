package com.bytedance.ies.ugc.aweme.horizon.feed.playcontrol.providers.core;

import X.C1657370t7c;
import X.C1657400t7f;
import X.C1657440t7j;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.horizon.base.IPlayController;
import com.bytedance.ies.ugc.aweme.horizon.feed.playcontrol.util.PlayControlLegacyUtils;
import com.bytedance.ies.ugc.aweme.photos.feed.playcontrol.states.FeedCardLifecycleState;
import com.bytedance.ies.ugc.aweme.photos.feed.playcontrol.states.FeedCardState;
import com.bytedance.ies.ugc.aweme.photos.feed.playcontrol.states.FeedFastSpeedState;
import com.bytedance.ies.ugc.aweme.photos.feed.playcontrol.states.FeedPhotosPageResumeState;
import com.bytedance.ies.ugc.aweme.photos.feed.playcontrol.states.FeedPhotosPlayControlState;
import com.bytedance.ies.ugc.aweme.photos.feed.playcontrol.states.FeedPinchPlayState;
import com.bytedance.ies.ugc.aweme.photos.feed.playcontrol.states.FeedVideoPlayState;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosScaleService;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.ies.ugc.aweme.photos.ui.scale.assemble.AssembleScaleView;
import com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.photos.playcontrol.strategies.AbsFeedPhotosPlayStrategy;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.horizon.api.ICommonHorizonView;
import com.ss.android.ugc.aweme.horizon.playcontrol.IPhotosPlayStrategyProvider;
import com.ss.android.ugc.aweme.horizon.playcontrol.PhotosPlayControlBiz;
import com.ss.android.ugc.aweme.horizon.playcontrol.StrategyResult;
import com.ss.android.ugc.aweme.horizon.playcontrol.states.ProcessLifecycleState;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes28.dex */
public final class CoreFeedPhotosPlayStrategyProvider implements IPhotosPlayStrategyProvider {
    public static volatile CoreFeedPhotosPlayStrategyProvider LIZIZ;
    public final PhotosPlayControlBiz LIZ;

    public static CoreFeedPhotosPlayStrategyProvider LIZJ() {
        if (LIZIZ == null) {
            synchronized (CoreFeedPhotosPlayStrategyProvider.class) {
                if (LIZIZ == null) {
                    LIZIZ = new CoreFeedPhotosPlayStrategyProvider();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.horizon.playcontrol.IPhotosPlayStrategyProvider
    public final void LIZ(C1657440t7j contextSetter) {
        Intrinsics.checkNotNullParameter(contextSetter, "contextSetter");
    }

    @Override // com.ss.android.ugc.aweme.horizon.playcontrol.IPhotosPlayStrategyProvider
    public final void enable() {
    }

    @Override // com.ss.android.ugc.aweme.horizon.playcontrol.IPhotosPlayStrategyProvider
    public final PhotosPlayControlBiz getBizType() {
        return this.LIZ;
    }

    public CoreFeedPhotosPlayStrategyProvider() {
        PhotosPlayControlBiz photosPlayControlBiz = C1657400t7f.LIZ;
        this.LIZ = C1657400t7f.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.horizon.playcontrol.IPhotosPlayStrategyProvider
    public final void LIZIZ(C1657370t7c register, final C1657440t7j contextGetter) {
        Intrinsics.checkNotNullParameter(register, "register");
        Intrinsics.checkNotNullParameter(contextGetter, "contextGetter");
        register.LIZ(FeedPhotosPageResumeState.class, new AbsFeedPhotosPlayStrategy<FeedPhotosPageResumeState>(contextGetter) { // from class: X.0t7r
            public final Lazy LJIILIIL;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(contextGetter);
                Intrinsics.checkNotNullParameter(contextGetter, "contextGetter");
                this.LJIILIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(contextGetter, 46));
            }

            @Override // X.InterfaceC1657330t7Y
            public final StrategyResult LIZJ(C04T2 state) {
                Boolean boolValueOf;
                Boolean boolValueOf2;
                Intrinsics.checkNotNullParameter(state, "state");
                C1657220t7N c1657220t7N = (C1657220t7N) this.LJIILIIL.getValue();
                String aid = null;
                if (c1657220t7N != null) {
                    boolValueOf = Boolean.valueOf(c1657220t7N.LIZ);
                } else {
                    boolValueOf = null;
                }
                if (C0G0D.LIZLLL(boolValueOf)) {
                    Aweme awemeLIZLLL = LIZLLL();
                    if (awemeLIZLLL != null) {
                        boolValueOf2 = Boolean.valueOf(awemeLIZLLL.isFamiliarGroup());
                    } else {
                        boolValueOf2 = null;
                    }
                    if (C0G0D.LIZLLL(boolValueOf2)) {
                        return StrategyResult.Finish;
                    }
                }
                C1657220t7N c1657220t7N2 = (C1657220t7N) this.LJIILIIL.getValue();
                if (c1657220t7N2 != null) {
                    c1657220t7N2.LIZ = false;
                }
                IFeedSlidesPhotosVM iFeedSlidesPhotosVMLJFF = LJFF();
                if (iFeedSlidesPhotosVMLJFF != null) {
                    Aweme awemeLIZLLL2 = LIZLLL();
                    if (awemeLIZLLL2 != null) {
                        aid = awemeLIZLLL2.getAid();
                    }
                    iFeedSlidesPhotosVMLJFF.sj1(new Pair<>(aid, Boolean.TRUE));
                }
                C1657200t7L c1657200t7L = this.LJII;
                if (c1657200t7L != null) {
                    c1657200t7L.LIZ = true;
                }
                ICommonHorizonView iCommonHorizonViewLJ = LJ();
                if (iCommonHorizonViewLJ != null) {
                    C1657730t8C.LIZIZ(iCommonHorizonViewLJ);
                }
                return StrategyResult.Finish;
            }
        });
        register.LIZ(FeedVideoPlayState.class, new AbsFeedPhotosPlayStrategy<FeedVideoPlayState>(contextGetter) { // from class: X.0t7w
            public final C1657220t7N LJIILIIL;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(contextGetter);
                Intrinsics.checkNotNullParameter(contextGetter, "contextGetter");
                this.LJIILIIL = (C1657220t7N) contextGetter.get(C1657220t7N.class);
            }

            @Override // com.ss.android.ugc.aweme.feed.photos.playcontrol.strategies.AbsFeedPhotosPlayStrategy, X.InterfaceC1657320t7X
            public final void LIZIZ(C04T2 c04t2) {
                VideoItemParams videoItemParamsLJIIIZ;
                Fragment fragment;
                FeedVideoPlayState state = (FeedVideoPlayState) c04t2;
                Intrinsics.checkNotNullParameter(state, "state");
                if (C1657680t87.LIZ[state.LIZ.ordinal()] == 2 && (videoItemParamsLJIIIZ = LJIIIZ()) != null && (fragment = videoItemParamsLJIIIZ.fragment) != null && fragment.isResumed()) {
                    C1657230t7O c1657230t7O = this.LJIIJ;
                    if (c1657230t7O != null) {
                        c1657230t7O.LIZ = false;
                    }
                    C1657150t7G c1657150t7G = this.LJIIIZ;
                    if (c1657150t7G != null) {
                        c1657150t7G.LIZ = false;
                    }
                }
            }

            @Override // com.ss.android.ugc.aweme.feed.photos.playcontrol.strategies.AbsFeedPhotosPlayStrategy, X.InterfaceC1657320t7X
            public final void LIZ(C04T2 c04t2) {
                String aid;
                Aweme aweme;
                Boolean boolValueOf;
                Fragment fragment;
                String aid2;
                Aweme aweme2;
                FeedVideoPlayState state = (FeedVideoPlayState) c04t2;
                Intrinsics.checkNotNullParameter(state, "state");
                int i = C1657680t87.LIZ[state.LIZ.ordinal()];
                String aid3 = null;
                if (i != 1) {
                    if (i != 2) {
                        if (i == 3) {
                            String str = state.LIZIZ;
                            VideoItemParams videoItemParamsLJIIIZ = LJIIIZ();
                            if (videoItemParamsLJIIIZ != null && (aweme2 = videoItemParamsLJIIIZ.forwardOriginAweme) != null) {
                                aid2 = aweme2.getAid();
                            } else {
                                aid2 = null;
                            }
                            if (TextUtils.equals(str, aid2)) {
                                C1657220t7N c1657220t7N = this.LJIILIIL;
                                if (c1657220t7N != null) {
                                    c1657220t7N.LIZ = true;
                                }
                                IFeedSlidesPhotosVM iFeedSlidesPhotosVMLJFF = LJFF();
                                if (iFeedSlidesPhotosVMLJFF != null) {
                                    Aweme awemeLIZLLL = LIZLLL();
                                    if (awemeLIZLLL != null) {
                                        aid3 = awemeLIZLLL.getAid();
                                    }
                                    iFeedSlidesPhotosVMLJFF.sj1(new Pair<>(aid3, Boolean.FALSE));
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    VideoItemParams videoItemParamsLJIIIZ2 = LJIIIZ();
                    if (videoItemParamsLJIIIZ2 != null && (fragment = videoItemParamsLJIIIZ2.fragment) != null) {
                        boolValueOf = Boolean.valueOf(fragment.isResumed());
                    } else {
                        boolValueOf = null;
                    }
                    if (!C0G0D.LIZLLL(boolValueOf)) {
                        return;
                    }
                    C1657220t7N c1657220t7N2 = this.LJIILIIL;
                    if (c1657220t7N2 != null) {
                        c1657220t7N2.LIZ = false;
                    }
                    IFeedSlidesPhotosVM iFeedSlidesPhotosVMLJFF2 = LJFF();
                    if (iFeedSlidesPhotosVMLJFF2 == null) {
                        return;
                    }
                    Aweme awemeLIZLLL2 = LIZLLL();
                    if (awemeLIZLLL2 != null) {
                        aid3 = awemeLIZLLL2.getAid();
                    }
                    iFeedSlidesPhotosVMLJFF2.sj1(new Pair<>(aid3, Boolean.TRUE));
                    return;
                }
                String str2 = state.LIZIZ;
                VideoItemParams videoItemParamsLJIIIZ3 = LJIIIZ();
                if (videoItemParamsLJIIIZ3 != null && (aweme = videoItemParamsLJIIIZ3.forwardOriginAweme) != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                if (!TextUtils.equals(str2, aid) || !this.LIZ) {
                    return;
                }
                C1657220t7N c1657220t7N3 = this.LJIILIIL;
                if (c1657220t7N3 != null) {
                    c1657220t7N3.LIZ = false;
                }
                IFeedSlidesPhotosVM iFeedSlidesPhotosVMLJFF3 = LJFF();
                if (iFeedSlidesPhotosVMLJFF3 == null) {
                    return;
                }
                Aweme awemeLIZLLL3 = LIZLLL();
                if (awemeLIZLLL3 != null) {
                    aid3 = awemeLIZLLL3.getAid();
                }
                iFeedSlidesPhotosVMLJFF3.sj1(new Pair<>(aid3, Boolean.TRUE));
            }

            /* JADX WARN: Removed duplicated region for block: B:35:0x006d  */
            /* JADX WARN: Removed duplicated region for block: B:53:0x00a2  */
            @Override // X.InterfaceC1657330t7Y
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final com.ss.android.ugc.aweme.horizon.playcontrol.StrategyResult LIZJ(X.C04T2 r14) {
                /*
                    Method dump skipped, instructions count: 365
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1657570t7w.LIZJ(X.04T2):com.ss.android.ugc.aweme.horizon.playcontrol.StrategyResult");
            }
        });
        register.LIZ(FeedCardState.class, new AbsFeedPhotosPlayStrategy<FeedCardState>(contextGetter) { // from class: X.0t7v
            public final C1657220t7N LJIILIIL;

            @Override // com.ss.android.ugc.aweme.feed.photos.playcontrol.strategies.AbsFeedPhotosPlayStrategy
            public final void LJIIL() {
                LJIILIIL();
                C1657110t7C c1657110t7C = this.LJIIIIZZ;
                if (c1657110t7C != null) {
                    c1657110t7C.LJ = false;
                }
                ICommonHorizonView iCommonHorizonViewLJ = LJ();
                if (iCommonHorizonViewLJ != null) {
                    iCommonHorizonViewLJ.unbind();
                }
            }

            public final void LJIILIIL() {
                C1657110t7C c1657110t7C;
                IPlayController iPlayControllerLJII = LJII();
                if (iPlayControllerLJII != null) {
                    iPlayControllerLJII.stopLoop();
                }
                if (C21629519e6.LJJJLIIL(LIZLLL()) && (c1657110t7C = this.LJIIIIZZ) != null) {
                    QmiHandler.removeCallbacks2(c1657110t7C.LIZLLL, c1657110t7C.LIZJ);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(contextGetter);
                Intrinsics.checkNotNullParameter(contextGetter, "contextGetter");
                this.LJIILIIL = (C1657220t7N) contextGetter.get(C1657220t7N.class);
            }

            @Override // com.ss.android.ugc.aweme.feed.photos.playcontrol.strategies.AbsFeedPhotosPlayStrategy, X.InterfaceC1657320t7X
            public final void LIZ(C04T2 c04t2) {
                FragmentActivity activity;
                C1657200t7L c1657200t7L;
                Fragment fragment;
                FeedCardState state = (FeedCardState) c04t2;
                Intrinsics.checkNotNullParameter(state, "state");
                int i = C1657650t84.LIZ[state.LIZ.ordinal()];
                if (i != 1) {
                    if (i == 3) {
                        C1657200t7L c1657200t7L2 = this.LJII;
                        if (c1657200t7L2 != null) {
                            c1657200t7L2.LIZ = true;
                        }
                        IFeedSlidesPhotosVM iFeedSlidesPhotosVMLJFF = LJFF();
                        if (iFeedSlidesPhotosVMLJFF != null) {
                            iFeedSlidesPhotosVMLJFF.b81(false, false);
                            iFeedSlidesPhotosVMLJFF.yB(false, false);
                        }
                        ICommonHorizonView iCommonHorizonViewLJ = LJ();
                        if (iCommonHorizonViewLJ != null) {
                            iCommonHorizonViewLJ.setIsSelected(true);
                        }
                        C1657110t7C c1657110t7C = this.LJIIIIZZ;
                        if (c1657110t7C != null) {
                            c1657110t7C.LJ = false;
                        }
                        C1657150t7G c1657150t7G = this.LJIIIZ;
                        if (c1657150t7G != null) {
                            c1657150t7G.LIZ = c1657150t7G.LIZIZ;
                            return;
                        }
                        return;
                    }
                    return;
                }
                int i2 = state.LIZIZ;
                VideoItemParams videoItemParamsLJIIIZ = LJIIIZ();
                if (videoItemParamsLJIIIZ != null && (fragment = videoItemParamsLJIIIZ.fragment) != null) {
                    activity = fragment.getActivity();
                } else {
                    activity = null;
                }
                if (!(activity instanceof IMainActivity)) {
                    return;
                }
                if ((i2 != 1 && i2 != 4 && i2 != 5) || (c1657200t7L = this.LJII) == null) {
                    return;
                }
                c1657200t7L.LIZ = true;
            }

            @Override // com.ss.android.ugc.aweme.feed.photos.playcontrol.strategies.AbsFeedPhotosPlayStrategy, X.InterfaceC1657320t7X
            public final void LIZIZ(C04T2 c04t2) {
                int size;
                QLiveData<Integer> qLiveData;
                List<ImageUrlStruct> list;
                FeedCardState state = (FeedCardState) c04t2;
                Intrinsics.checkNotNullParameter(state, "state");
                int i = C1657650t84.LIZ[state.LIZ.ordinal()];
                if (i != 3) {
                    if (i == 4) {
                        LJIILIIL();
                        Aweme awemeLIZLLL = LIZLLL();
                        Aweme awemeLIZLLL2 = LIZLLL();
                        if (awemeLIZLLL2 != null && (list = awemeLIZLLL2.images) != null) {
                            size = list.size();
                        } else {
                            size = 0;
                        }
                        int iLIZ = C860060Xhp.LIZ(size, awemeLIZLLL);
                        IPlayController iPlayControllerLJII = LJII();
                        if (iPlayControllerLJII != null) {
                            iPlayControllerLJII.reset(iLIZ, 300L);
                        }
                        C1657110t7C c1657110t7C = this.LJIIIIZZ;
                        if (c1657110t7C != null) {
                            c1657110t7C.LJ = false;
                        }
                        C1657220t7N c1657220t7N = this.LJIILIIL;
                        if (c1657220t7N != null) {
                            c1657220t7N.LIZ = false;
                        }
                        FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) C1074800dxz.LIZJ(this.LIZJ, AbsFeedPhotosPlayStrategy.LJIIL[0]);
                        if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.H3) != null) {
                            qLiveData.setValue(Integer.valueOf(iLIZ));
                        }
                        C1657110t7C c1657110t7C2 = this.LJIIIIZZ;
                        if (c1657110t7C2 != null) {
                            c1657110t7C2.LIZ = Long.MAX_VALUE;
                        }
                        C1657230t7O c1657230t7O = this.LJIIJ;
                        if (c1657230t7O != null) {
                            c1657230t7O.LIZ = false;
                            return;
                        }
                        return;
                    }
                    return;
                }
                PhotosScaleService.INSTANCE.resetState();
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC1657330t7Y
            public final StrategyResult LIZJ(C04T2 c04t2) {
                Boolean boolValueOf;
                InterfaceC1657860t8P interfaceC1657860t8PLJIIIIZZ;
                FragmentActivity activity;
                C1657200t7L c1657200t7L;
                Fragment fragment;
                Boolean boolValueOf2;
                boolean z;
                FeedParam feedParamLJJ;
                String photosDisableAutoPlayAid;
                C1657820t8L c1657820t8LWC;
                FeedCardState state = (FeedCardState) c04t2;
                Intrinsics.checkNotNullParameter(state, "state");
                int i = C1657650t84.LIZ[state.LIZ.ordinal()];
                String aid = null;
                num = null;
                Integer num = null;
                String aid2 = null;
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                if (i == 5) {
                                    ICommonHorizonView iCommonHorizonViewLJ = LJ();
                                    if (iCommonHorizonViewLJ != null) {
                                        iCommonHorizonViewLJ.setCurrentPosition(0, false, 300L);
                                    }
                                    if (!CommonAdDataBaseUtils.LJL(LIZLLL())) {
                                        PlayControlLegacyUtils.LIZJ(PlayControlLegacyUtils.LIZ, LJ(), LJII(), LJIIIZ(), this.LJIIIIZZ, false, false, 48);
                                    }
                                    return StrategyResult.Finish;
                                }
                                throw new NoWhenBranchMatchedException();
                            }
                            C1657110t7C c1657110t7C = this.LJIIIIZZ;
                            if (c1657110t7C != null) {
                                c1657110t7C.LJ = false;
                            }
                            ICommonHorizonView iCommonHorizonViewLJ2 = LJ();
                            if (iCommonHorizonViewLJ2 != null) {
                                iCommonHorizonViewLJ2.setIsSelected(false);
                            }
                            return StrategyResult.Finish;
                        }
                        C1657150t7G c1657150t7G = this.LJIIIZ;
                        if (c1657150t7G != null) {
                            boolValueOf2 = Boolean.valueOf(c1657150t7G.LIZ);
                        } else {
                            boolValueOf2 = null;
                        }
                        if (C0G0D.LIZLLL(boolValueOf2) && !C21629519e6.LJJJLIIL(LIZLLL()) && !LJIIJ()) {
                            ICommonHorizonView iCommonHorizonViewLJ3 = LJ();
                            if (iCommonHorizonViewLJ3 != null) {
                                IFeedSlidesPhotosVM iFeedSlidesPhotosVMLJFF = LJFF();
                                if (iFeedSlidesPhotosVMLJFF != null && (c1657820t8LWC = iFeedSlidesPhotosVMLJFF.wC()) != null) {
                                    num = (Integer) c1657820t8LWC.getValue();
                                }
                                iCommonHorizonViewLJ3.setCurrentPosition(C0G0D.LJI(num), false, 0L);
                            }
                        } else {
                            VideoItemParams videoItemParamsLJIIIZ = LJIIIZ();
                            if (videoItemParamsLJIIIZ != null && (feedParamLJJ = videoItemParamsLJIIIZ.LJJ()) != null && (photosDisableAutoPlayAid = feedParamLJJ.getPhotosDisableAutoPlayAid()) != null && !StringsKt__StringsKt.isBlank(photosDisableAutoPlayAid)) {
                                z = false;
                            } else {
                                z = true;
                            }
                            PlayControlLegacyUtils.LIZJ(PlayControlLegacyUtils.LIZ, LJ(), LJII(), LJIIIZ(), this.LJIIIIZZ, false, z, 16);
                        }
                        return StrategyResult.Finish;
                    }
                    int i2 = state.LIZIZ;
                    if (C1079290e5E.LIZIZ.LIZJ().LJJLIIJ()) {
                        return StrategyResult.Finish;
                    }
                    VideoItemParams videoItemParamsLJIIIZ2 = LJIIIZ();
                    if (videoItemParamsLJIIIZ2 != null && (fragment = videoItemParamsLJIIIZ2.fragment) != null) {
                        activity = fragment.getActivity();
                    } else {
                        activity = null;
                    }
                    if ((activity instanceof IMainActivity) && ((i2 == 1 || i2 == 4 || i2 == 5) && (c1657200t7L = this.LJII) != null)) {
                        c1657200t7L.LIZ = false;
                    }
                    C1657220t7N c1657220t7N = this.LJIILIIL;
                    if (c1657220t7N != null) {
                        c1657220t7N.LIZ = true;
                    }
                    IFeedSlidesPhotosVM iFeedSlidesPhotosVMLJFF2 = LJFF();
                    if (iFeedSlidesPhotosVMLJFF2 != null) {
                        Aweme awemeLIZLLL = LIZLLL();
                        if (awemeLIZLLL != null) {
                            aid2 = awemeLIZLLL.getAid();
                        }
                        iFeedSlidesPhotosVMLJFF2.sj1(new Pair<>(aid2, Boolean.FALSE));
                    }
                    IPlayController iPlayControllerLJII = LJII();
                    if (iPlayControllerLJII != null) {
                        iPlayControllerLJII.pauseLoop();
                    }
                    return StrategyResult.Finish;
                }
                if (state.LIZIZ == 2) {
                    C1657200t7L c1657200t7L2 = this.LJII;
                    if (c1657200t7L2 != null) {
                        boolValueOf = Boolean.valueOf(c1657200t7L2.LIZ);
                    } else {
                        boolValueOf = null;
                    }
                    if (!C0G0D.LIZLLL(boolValueOf) || ((interfaceC1657860t8PLJIIIIZZ = LJIIIIZZ()) != null && Intrinsics.areEqual(interfaceC1657860t8PLJIIIIZZ.tY(), Boolean.TRUE))) {
                        InterfaceC1657860t8P interfaceC1657860t8PLJIIIIZZ2 = LJIIIIZZ();
                        if (interfaceC1657860t8PLJIIIIZZ2 != null) {
                            interfaceC1657860t8PLJIIIIZZ2.UJ0(false);
                        }
                        return StrategyResult.Finish;
                    }
                }
                C1657220t7N c1657220t7N2 = this.LJIILIIL;
                if (c1657220t7N2 != null) {
                    c1657220t7N2.LIZ = false;
                }
                IFeedSlidesPhotosVM iFeedSlidesPhotosVMLJFF3 = LJFF();
                if (iFeedSlidesPhotosVMLJFF3 != null) {
                    Aweme awemeLIZLLL2 = LIZLLL();
                    if (awemeLIZLLL2 != null) {
                        aid = awemeLIZLLL2.getAid();
                    }
                    iFeedSlidesPhotosVMLJFF3.sj1(new Pair<>(aid, Boolean.TRUE));
                }
                if (LJIIJ()) {
                    PlayControlLegacyUtils.LIZ.LIZLLL(LJ(), LJII(), LJIIIZ(), this.LJIIIIZZ, LJIIJJI());
                } else {
                    ICommonHorizonView iCommonHorizonViewLJ4 = LJ();
                    if (iCommonHorizonViewLJ4 != null) {
                        C1657730t8C.LIZ(iCommonHorizonViewLJ4, new ALambdaS864S0100000_33(this, 44));
                    }
                }
                return StrategyResult.Finish;
            }
        });
        register.LIZ(FeedCardLifecycleState.class, new AbsFeedPhotosPlayStrategy<FeedCardLifecycleState>(contextGetter) { // from class: X.0t7t
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(contextGetter);
                Intrinsics.checkNotNullParameter(contextGetter, "contextGetter");
            }

            @Override // X.InterfaceC1657330t7Y
            public final StrategyResult LIZJ(C04T2 c04t2) {
                C1657200t7L c1657200t7L;
                FeedCardLifecycleState state = (FeedCardLifecycleState) c04t2;
                Intrinsics.checkNotNullParameter(state, "state");
                int i = C1657710t8A.LIZ[state.LIZ.ordinal()];
                if (i != 1) {
                    if (i == 2) {
                        int i2 = state.LIZIZ.LIZ;
                        if ((i2 == 2 || i2 == 3 || i2 == 4 || i2 == 6) && (c1657200t7L = this.LJII) != null) {
                            c1657200t7L.LIZ = false;
                        }
                        return StrategyResult.Finish;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                C1657200t7L c1657200t7L2 = this.LJII;
                if (c1657200t7L2 != null) {
                    c1657200t7L2.LIZ = true;
                }
                return StrategyResult.Finish;
            }
        });
        register.LIZ(FeedPhotosPlayControlState.class, new AbsFeedPhotosPlayStrategy<FeedPhotosPlayControlState>(contextGetter) { // from class: X.0t82
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(contextGetter);
                Intrinsics.checkNotNullParameter(contextGetter, "contextGetter");
            }

            @Override // X.InterfaceC1657330t7Y
            public final StrategyResult LIZJ(C04T2 c04t2) {
                Boolean boolValueOf;
                FeedPhotosPlayControlState state = (FeedPhotosPlayControlState) c04t2;
                Intrinsics.checkNotNullParameter(state, "state");
                int i = C776530URk.LIZ[state.LIZ.ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i == 3) {
                            IPlayController iPlayControllerLJII = LJII();
                            if (iPlayControllerLJII != null) {
                                iPlayControllerLJII.pauseLoop();
                            }
                            return StrategyResult.Finish;
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                    PlayControlLegacyUtils.LIZ.LIZLLL(LJ(), LJII(), LJIIIZ(), this.LJIIIIZZ, LJIIJJI());
                    return StrategyResult.Finish;
                }
                ICommonHorizonView iCommonHorizonViewLJ = LJ();
                if (iCommonHorizonViewLJ != null) {
                    boolValueOf = Boolean.valueOf(iCommonHorizonViewLJ.isStoppedByDrag());
                } else {
                    boolValueOf = null;
                }
                if (C0G0D.LIZLLL(boolValueOf)) {
                    ICommonHorizonView iCommonHorizonViewLJ2 = LJ();
                    if (iCommonHorizonViewLJ2 != null) {
                        C1657730t8C.LIZJ(iCommonHorizonViewLJ2);
                    }
                } else {
                    PlayControlLegacyUtils.LIZ.LIZLLL(LJ(), LJII(), LJIIIZ(), this.LJIIIIZZ, LJIIJJI());
                }
                return StrategyResult.Finish;
            }
        });
        register.LIZ(FeedPinchPlayState.class, new AbsFeedPhotosPlayStrategy<FeedPinchPlayState>(contextGetter) { // from class: X.0t7z
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(contextGetter);
                Intrinsics.checkNotNullParameter(contextGetter, "contextGetter");
            }

            @Override // X.InterfaceC1657330t7Y
            public final StrategyResult LIZJ(C04T2 c04t2) {
                InterfaceC1659530tB6 interfaceC1659530tB6;
                FeedPlayerContext feedPlayerContext;
                FeedPinchPlayState state = (FeedPinchPlayState) c04t2;
                Intrinsics.checkNotNullParameter(state, "state");
                VideoItemParams videoItemParamsLJIIIZ = LJIIIZ();
                if (videoItemParamsLJIIIZ != null && (interfaceC1659530tB6 = videoItemParamsLJIIIZ.mFeedContext) != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null) {
                    feedPlayerContext.LJIILLIIL(LIZLLL(), false, true);
                }
                int i = C775660UOb.LIZ[state.LIZ.ordinal()];
                if (i != 1) {
                    if (i == 2) {
                        IPlayController iPlayControllerLJII = LJII();
                        if (iPlayControllerLJII != null) {
                            iPlayControllerLJII.pauseLoop();
                        }
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    PlayControlLegacyUtils.LIZ.LIZLLL(LJ(), LJII(), LJIIIZ(), this.LJIIIIZZ, LJIIJJI());
                }
                return StrategyResult.Finish;
            }
        });
        register.LIZ(FeedFastSpeedState.class, new AbsFeedPhotosPlayStrategy<FeedFastSpeedState>(contextGetter) { // from class: X.0t7s
            public final C1657210t7M LJIILIIL;

            @Override // com.ss.android.ugc.aweme.feed.photos.playcontrol.strategies.AbsFeedPhotosPlayStrategy
            public final void LJIIL() {
                C1657210t7M c1657210t7M = this.LJIILIIL;
                if (c1657210t7M != null) {
                    c1657210t7M.LIZ = false;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(contextGetter);
                Intrinsics.checkNotNullParameter(contextGetter, "contextGetter");
                this.LJIILIIL = (C1657210t7M) contextGetter.get(C1657210t7M.class);
            }

            @Override // X.InterfaceC1657330t7Y
            public final StrategyResult LIZJ(C04T2 c04t2) {
                View pinchOriginView;
                ICommonHorizonView iCommonHorizonViewLJ;
                FeedFastSpeedState state = (FeedFastSpeedState) c04t2;
                Intrinsics.checkNotNullParameter(state, "state");
                if (!PhotosService.LIZIZ.LJJIJIIJIL(LIZLLL())) {
                    return StrategyResult.Finish;
                }
                ICommonHorizonView iCommonHorizonViewLJ2 = LJ();
                if (iCommonHorizonViewLJ2 != null && (pinchOriginView = iCommonHorizonViewLJ2.getPinchOriginView()) != null) {
                    if ((pinchOriginView instanceof AssembleScaleView) && ((AssembleScaleView) pinchOriginView).LJIILIIL()) {
                        return StrategyResult.Finish;
                    }
                    int i = C775040ULr.LIZ[state.LIZ.ordinal()];
                    Boolean boolValueOf = null;
                    if (i != 1) {
                        if (i == 2) {
                            C1657210t7M c1657210t7M = this.LJIILIIL;
                            if (c1657210t7M != null) {
                                c1657210t7M.LIZ = false;
                            }
                            ICommonHorizonView iCommonHorizonViewLJ3 = LJ();
                            if (iCommonHorizonViewLJ3 != null) {
                                iCommonHorizonViewLJ3.updateSpeed(1.0f);
                            }
                            C1657210t7M c1657210t7M2 = this.LJIILIIL;
                            if (c1657210t7M2 != null) {
                                boolValueOf = Boolean.valueOf(c1657210t7M2.LIZIZ);
                            }
                            if (C0G0D.LIZLLL(boolValueOf) && (iCommonHorizonViewLJ = LJ()) != null) {
                                iCommonHorizonViewLJ.setEnableAutoPlay(false);
                            }
                            return StrategyResult.Finish;
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                    C1657210t7M c1657210t7M3 = this.LJIILIIL;
                    if (c1657210t7M3 != null) {
                        c1657210t7M3.LIZ = true;
                    }
                    ICommonHorizonView iCommonHorizonViewLJ4 = LJ();
                    if (iCommonHorizonViewLJ4 != null) {
                        iCommonHorizonViewLJ4.updateSpeed(C1656680t6V.LIZ.LIZIZ());
                    }
                    ICommonHorizonView iCommonHorizonViewLJ5 = LJ();
                    if (iCommonHorizonViewLJ5 != null) {
                        boolValueOf = Boolean.valueOf(iCommonHorizonViewLJ5.enableAutoPlay());
                    }
                    if (!C0G0D.LIZLLL(boolValueOf)) {
                        ICommonHorizonView iCommonHorizonViewLJ6 = LJ();
                        if (iCommonHorizonViewLJ6 != null) {
                            iCommonHorizonViewLJ6.setEnableAutoPlay(true);
                        }
                        C1657210t7M c1657210t7M4 = this.LJIILIIL;
                        if (c1657210t7M4 != null) {
                            c1657210t7M4.LIZIZ = true;
                        }
                    }
                    ICommonHorizonView iCommonHorizonViewLJ7 = LJ();
                    if (iCommonHorizonViewLJ7 != null) {
                        C1657730t8C.LIZ(iCommonHorizonViewLJ7, new ALambdaS864S0100000_33(this, 45));
                    }
                    return StrategyResult.Finish;
                }
                return StrategyResult.Finish;
            }
        });
        register.LIZ(ProcessLifecycleState.class, new AbsFeedPhotosPlayStrategy<ProcessLifecycleState>(contextGetter) { // from class: X.0t7u
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(contextGetter);
                Intrinsics.checkNotNullParameter(contextGetter, "contextGetter");
            }

            @Override // X.InterfaceC1657330t7Y
            public final StrategyResult LIZJ(C04T2 c04t2) {
                IPlayController iPlayControllerLJII;
                ICommonHorizonView iCommonHorizonViewLJ;
                ProcessLifecycleState state = (ProcessLifecycleState) c04t2;
                Intrinsics.checkNotNullParameter(state, "state");
                int i = C787600UoF.LIZ[state.LIZ.ordinal()];
                if (i != 1) {
                    if (i == 2 && (iCommonHorizonViewLJ = LJ()) != null) {
                        iCommonHorizonViewLJ.onDestroy();
                    }
                } else if (!C1079290e5E.LIZIZ.LIZJ().LJJLIIJ() && (iPlayControllerLJII = LJII()) != null) {
                    iPlayControllerLJII.pauseLoop();
                }
                return StrategyResult.Finish;
            }
        });
    }
}
