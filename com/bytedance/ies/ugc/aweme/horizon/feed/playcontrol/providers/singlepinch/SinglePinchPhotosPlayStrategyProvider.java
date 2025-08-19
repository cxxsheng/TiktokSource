package com.bytedance.ies.ugc.aweme.horizon.feed.playcontrol.providers.singlepinch;

import X.C1657370t7c;
import X.C1657400t7f;
import X.C1657440t7j;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.horizon.base.IPlayController;
import com.bytedance.ies.ugc.aweme.horizon.feed.playcontrol.util.PlayControlLegacyUtils;
import com.bytedance.ies.ugc.aweme.photos.feed.playcontrol.states.FeedCardState;
import com.bytedance.ies.ugc.aweme.photos.feed.playcontrol.states.FeedVideoPlayState;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.photos.playcontrol.strategies.AbsFeedPhotosPlayStrategy;
import com.ss.android.ugc.aweme.horizon.api.ICommonHorizonView;
import com.ss.android.ugc.aweme.horizon.playcontrol.IPhotosPlayStrategyProvider;
import com.ss.android.ugc.aweme.horizon.playcontrol.PhotosPlayControlBiz;
import com.ss.android.ugc.aweme.horizon.playcontrol.StrategyResult;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes28.dex */
public final class SinglePinchPhotosPlayStrategyProvider implements IPhotosPlayStrategyProvider {
    public static volatile SinglePinchPhotosPlayStrategyProvider LIZIZ;
    public final PhotosPlayControlBiz LIZ;

    public static SinglePinchPhotosPlayStrategyProvider LIZJ() {
        if (LIZIZ == null) {
            synchronized (SinglePinchPhotosPlayStrategyProvider.class) {
                if (LIZIZ == null) {
                    LIZIZ = new SinglePinchPhotosPlayStrategyProvider();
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

    public SinglePinchPhotosPlayStrategyProvider() {
        PhotosPlayControlBiz photosPlayControlBiz = C1657400t7f.LIZ;
        this.LIZ = C1657400t7f.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.horizon.playcontrol.IPhotosPlayStrategyProvider
    public final void LIZIZ(C1657370t7c register, final C1657440t7j contextGetter) {
        Intrinsics.checkNotNullParameter(register, "register");
        Intrinsics.checkNotNullParameter(contextGetter, "contextGetter");
        register.LIZ(FeedCardState.class, new AbsFeedPhotosPlayStrategy<FeedCardState>(contextGetter) { // from class: X.0t7x
            public final C1657740t8D LJIILIIL;
            public final TransmitHandler LJIILJJIL;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(contextGetter);
                Intrinsics.checkNotNullParameter(contextGetter, "contextGetter");
                this.LJIILIIL = (C1657740t8D) contextGetter.get(C1657740t8D.class);
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "SinglePinchCardStrategy_<init>_handler");
                this.LJIILJJIL = transmitHandler;
            }

            @Override // X.InterfaceC1657330t7Y
            public final StrategyResult LIZJ(C04T2 c04t2) {
                Boolean boolValueOf;
                Boolean boolValueOf2;
                boolean z;
                FeedParam feedParamLJJ;
                String photosDisableAutoPlayAid;
                InterfaceC1657860t8P interfaceC1657860t8PLJIIIIZZ;
                FeedCardState state = (FeedCardState) c04t2;
                Intrinsics.checkNotNullParameter(state, "state");
                int i = C1657670t86.LIZ[state.LIZ.ordinal()];
                Boolean boolValueOf3 = null;
                if (i != 1) {
                    if (i != 2) {
                        return StrategyResult.Continue;
                    }
                    if (state.LIZIZ == 2) {
                        C1657200t7L c1657200t7L = this.LJII;
                        if (c1657200t7L != null) {
                            boolValueOf3 = Boolean.valueOf(c1657200t7L.LIZ);
                        }
                        if (!C0G0D.LIZLLL(boolValueOf3) || ((interfaceC1657860t8PLJIIIIZZ = LJIIIIZZ()) != null && Intrinsics.areEqual(interfaceC1657860t8PLJIIIIZZ.tY(), Boolean.TRUE))) {
                            InterfaceC1657860t8P interfaceC1657860t8PLJIIIIZZ2 = LJIIIIZZ();
                            if (interfaceC1657860t8PLJIIIIZZ2 != null) {
                                interfaceC1657860t8PLJIIIIZZ2.UJ0(false);
                            }
                            return StrategyResult.Finish;
                        }
                    }
                    IPinchViewModel iPinchViewModelLJI = LJI();
                    if (iPinchViewModelLJI != null && iPinchViewModelLJI.OX() && !FeedPinchService.INSTANCE.isPinchDetailInterceptResumePlay()) {
                        IPlayController iPlayControllerLJII = LJII();
                        if (iPlayControllerLJII != null) {
                            iPlayControllerLJII.stopLoop();
                        }
                        PlayControlLegacyUtils.LIZ.LIZLLL(LJ(), LJII(), LJIIIZ(), this.LJIIIIZZ, LJIIJJI());
                        return StrategyResult.Finish;
                    }
                    return StrategyResult.Continue;
                }
                IPinchViewModel iPinchViewModelLJI2 = LJI();
                if (iPinchViewModelLJI2 != null) {
                    boolValueOf = Boolean.valueOf(iPinchViewModelLJI2.Zj());
                } else {
                    boolValueOf = null;
                }
                if (!C0G0D.LIZLLL(boolValueOf)) {
                    return StrategyResult.Continue;
                }
                C1657150t7G c1657150t7G = this.LJIIIZ;
                if (c1657150t7G != null) {
                    boolValueOf2 = Boolean.valueOf(c1657150t7G.LIZ);
                } else {
                    boolValueOf2 = null;
                }
                if (!C0G0D.LIZLLL(boolValueOf2) || C21629519e6.LJJJLIIL(LIZLLL()) || LJIIJ()) {
                    FeedPinchService feedPinchService = FeedPinchService.INSTANCE;
                    if (!feedPinchService.isSlidesLoopingBeforePinchPage()) {
                        PlayControlLegacyUtils.LIZJ(PlayControlLegacyUtils.LIZ, LJ(), LJII(), LJIIIZ(), this.LJIIIIZZ, false, false, 48);
                        feedPinchService.setSlidesLoopingBeforePinchPage(true);
                        this.LJIILJJIL.postDelayed(new Runnable() { // from class: X.0t8B
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                ICommonHorizonView iCommonHorizonViewLJ = LJ();
                                if (iCommonHorizonViewLJ != null) {
                                    iCommonHorizonViewLJ.pauseLoop();
                                }
                            }
                        }, 500L);
                    } else {
                        C1657740t8D c1657740t8D = this.LJIILIIL;
                        if (c1657740t8D != null) {
                            boolValueOf3 = Boolean.valueOf(c1657740t8D.LIZ);
                        }
                        if (C0G0D.LIZLLL(boolValueOf3) && LJIIJ() && feedPinchService.isSlidesLoopingBeforePinchPage()) {
                            C1657740t8D c1657740t8D2 = this.LJIILIIL;
                            if (c1657740t8D2 != null) {
                                c1657740t8D2.LIZ = false;
                            }
                            this.LJIILJJIL.postDelayed(new Runnable() { // from class: X.0t83
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    PlayControlLegacyUtils.LIZJ(PlayControlLegacyUtils.LIZ, LJ(), LJII(), LJIIIZ(), this.a.LJIIIIZZ, false, false, 48);
                                }
                            }, 200L);
                        } else {
                            VideoItemParams videoItemParamsLJIIIZ = LJIIIZ();
                            if (videoItemParamsLJIIIZ != null && (feedParamLJJ = videoItemParamsLJIIIZ.LJJ()) != null && (photosDisableAutoPlayAid = feedParamLJJ.getPhotosDisableAutoPlayAid()) != null && !StringsKt__StringsKt.isBlank(photosDisableAutoPlayAid)) {
                                z = false;
                            } else {
                                z = true;
                            }
                            PlayControlLegacyUtils.LIZJ(PlayControlLegacyUtils.LIZ, LJ(), LJII(), LJIIIZ(), this.LJIIIIZZ, false, z, 16);
                        }
                    }
                }
                return StrategyResult.Finish;
            }
        });
        register.LIZ(FeedVideoPlayState.class, new AbsFeedPhotosPlayStrategy<FeedVideoPlayState>(contextGetter) { // from class: X.0t81
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(contextGetter);
                Intrinsics.checkNotNullParameter(contextGetter, "contextGetter");
            }

            @Override // X.InterfaceC1657330t7Y
            public final StrategyResult LIZJ(C04T2 c04t2) {
                Boolean boolValueOf;
                String aid;
                IPlayController iPlayControllerLJII;
                Aweme aweme;
                FeedVideoPlayState state = (FeedVideoPlayState) c04t2;
                Intrinsics.checkNotNullParameter(state, "state");
                if (C1657700t89.LIZ[state.LIZ.ordinal()] == 1) {
                    String str = state.LIZIZ;
                    IPinchViewModel iPinchViewModelLJI = LJI();
                    String strRu = null;
                    if (iPinchViewModelLJI != null) {
                        boolValueOf = Boolean.valueOf(iPinchViewModelLJI.Eg1());
                    } else {
                        boolValueOf = null;
                    }
                    if (!C0G0D.LIZLLL(boolValueOf)) {
                        return StrategyResult.Continue;
                    }
                    VideoItemParams videoItemParamsLJIIIZ = LJIIIZ();
                    if (videoItemParamsLJIIIZ != null && (aweme = videoItemParamsLJIIIZ.forwardOriginAweme) != null) {
                        aid = aweme.getAid();
                    } else {
                        aid = null;
                    }
                    if (TextUtils.equals(str, aid)) {
                        IPinchViewModel iPinchViewModelLJI2 = LJI();
                        if (iPinchViewModelLJI2 != null) {
                            strRu = iPinchViewModelLJI2.Ru();
                        }
                        if (!TextUtils.equals(strRu, "click_button") && (iPlayControllerLJII = LJII()) != null) {
                            iPlayControllerLJII.pauseLoop();
                        }
                    }
                    return StrategyResult.Finish;
                }
                return StrategyResult.Continue;
            }
        });
    }
}
