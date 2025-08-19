package com.bytedance.ies.ugc.aweme.horizon.feed.playcontrol.providers.seetogether;

import X.C1657370t7c;
import X.C1657400t7f;
import X.C1657440t7j;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import com.bytedance.android.horizon.base.IPlayController;
import com.bytedance.ies.ugc.aweme.horizon.feed.playcontrol.util.PlayControlLegacyUtils;
import com.bytedance.ies.ugc.aweme.photos.feed.playcontrol.states.FeedCardState;
import com.bytedance.ies.ugc.aweme.photos.feed.playcontrol.states.FeedVideoPlayState;
import com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.photos.playcontrol.strategies.AbsFeedPhotosPlayStrategy;
import com.ss.android.ugc.aweme.horizon.api.ICommonHorizonView;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonConfig;
import com.ss.android.ugc.aweme.horizon.playcontrol.IPhotosPlayStrategyProvider;
import com.ss.android.ugc.aweme.horizon.playcontrol.PhotosPlayControlBiz;
import com.ss.android.ugc.aweme.horizon.playcontrol.StrategyResult;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class SeeTogetherPhotosPlayStrategyProvider implements IPhotosPlayStrategyProvider {
    public static volatile SeeTogetherPhotosPlayStrategyProvider LIZIZ;
    public final PhotosPlayControlBiz LIZ;

    public static SeeTogetherPhotosPlayStrategyProvider LIZJ() {
        if (LIZIZ == null) {
            synchronized (SeeTogetherPhotosPlayStrategyProvider.class) {
                if (LIZIZ == null) {
                    LIZIZ = new SeeTogetherPhotosPlayStrategyProvider();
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

    public SeeTogetherPhotosPlayStrategyProvider() {
        PhotosPlayControlBiz photosPlayControlBiz = C1657400t7f.LIZ;
        this.LIZ = C1657400t7f.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.horizon.playcontrol.IPhotosPlayStrategyProvider
    public final void LIZIZ(C1657370t7c register, final C1657440t7j contextGetter) {
        Intrinsics.checkNotNullParameter(register, "register");
        Intrinsics.checkNotNullParameter(contextGetter, "contextGetter");
        register.LIZ(FeedVideoPlayState.class, new AbsFeedPhotosPlayStrategy<FeedVideoPlayState>(contextGetter) { // from class: X.0t7y
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(contextGetter);
                Intrinsics.checkNotNullParameter(contextGetter, "contextGetter");
            }

            @Override // X.InterfaceC1657330t7Y
            public final StrategyResult LIZJ(C04T2 c04t2) {
                Fragment fragment;
                String aid;
                Aweme aweme;
                String eventType;
                Fragment fragment2;
                FeedVideoPlayState state = (FeedVideoPlayState) c04t2;
                Intrinsics.checkNotNullParameter(state, "state");
                int i = C1657690t88.LIZ[state.LIZ.ordinal()];
                Boolean boolValueOf = null;
                CommonHorizonConfig commonHorizonConfig = null;
                if (i != 1) {
                    if (i != 2) {
                        return StrategyResult.Continue;
                    }
                    FamiliarFeedService familiarFeedService = FamiliarFeedService.INSTANCE;
                    VideoItemParams videoItemParamsLJIIIZ = LJIIIZ();
                    if (videoItemParamsLJIIIZ != null) {
                        eventType = videoItemParamsLJIIIZ.getEventType();
                    } else {
                        eventType = null;
                    }
                    if (!familiarFeedService.isFromFeedShareEventType(eventType)) {
                        return StrategyResult.Continue;
                    }
                    VideoItemParams videoItemParamsLJIIIZ2 = LJIIIZ();
                    if (videoItemParamsLJIIIZ2 != null && (fragment2 = videoItemParamsLJIIIZ2.fragment) != null) {
                        if (fragment2.isResumed()) {
                            PlayControlLegacyUtils playControlLegacyUtils = PlayControlLegacyUtils.LIZ;
                            ICommonHorizonView iCommonHorizonViewLJ = LJ();
                            IPlayController iPlayControllerLJII = LJII();
                            C1657120t7D c1657120t7D = this.LJ;
                            if (c1657120t7D != null) {
                                commonHorizonConfig = c1657120t7D.LIZJ;
                            }
                            playControlLegacyUtils.LIZ(iCommonHorizonViewLJ, iPlayControllerLJII, commonHorizonConfig, LJFF(), LJIIIZ(), this.LJIIIIZZ, LJIIJJI());
                        }
                        return StrategyResult.Finish;
                    }
                    return StrategyResult.Error;
                }
                String str = state.LIZIZ;
                FamiliarFeedService familiarFeedService2 = FamiliarFeedService.INSTANCE;
                VideoItemParams videoItemParamsLJIIIZ3 = LJIIIZ();
                if (videoItemParamsLJIIIZ3 != null) {
                    fragment = videoItemParamsLJIIIZ3.fragment;
                } else {
                    fragment = null;
                }
                if (!familiarFeedService2.isFeedShareCurrentUserNotOperator(fragment)) {
                    return StrategyResult.Continue;
                }
                if (LJIIJ()) {
                    return StrategyResult.Continue;
                }
                VideoItemParams videoItemParamsLJIIIZ4 = LJIIIZ();
                if (videoItemParamsLJIIIZ4 != null && (aweme = videoItemParamsLJIIIZ4.forwardOriginAweme) != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                if (TextUtils.equals(str, aid) && this.LIZ) {
                    ICommonHorizonView iCommonHorizonViewLJ2 = LJ();
                    if (iCommonHorizonViewLJ2 != null) {
                        boolValueOf = Boolean.valueOf(iCommonHorizonViewLJ2.isPaused());
                    }
                    if (C0G0D.LIZLLL(boolValueOf)) {
                        PlayControlLegacyUtils.LIZ.LIZLLL(LJ(), LJII(), LJIIIZ(), this.LJIIIIZZ, LJIIJJI());
                    }
                }
                return StrategyResult.Finish;
            }
        });
        register.LIZ(FeedCardState.class, new AbsFeedPhotosPlayStrategy<FeedCardState>(contextGetter) { // from class: X.0t80
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(contextGetter);
                Intrinsics.checkNotNullParameter(contextGetter, "contextGetter");
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC1657330t7Y
            public final StrategyResult LIZJ(C04T2 c04t2) {
                Fragment fragment;
                C1657820t8L c1657820t8LWC;
                FeedCardState state = (FeedCardState) c04t2;
                Intrinsics.checkNotNullParameter(state, "state");
                int i = C1657660t85.LIZ[state.LIZ.ordinal()];
                Integer num = null;
                Fragment fragment2 = null;
                num = null;
                if (i != 1) {
                    if (i != 2) {
                        return StrategyResult.Continue;
                    }
                    FamiliarFeedService familiarFeedService = FamiliarFeedService.INSTANCE;
                    VideoItemParams videoItemParamsLJIIIZ = LJIIIZ();
                    if (videoItemParamsLJIIIZ != null) {
                        fragment2 = videoItemParamsLJIIIZ.fragment;
                    }
                    if (familiarFeedService.isFeedShareCurrentUserNotOperator(fragment2)) {
                        return StrategyResult.Finish;
                    }
                    return StrategyResult.Continue;
                }
                FamiliarFeedService familiarFeedService2 = FamiliarFeedService.INSTANCE;
                VideoItemParams videoItemParamsLJIIIZ2 = LJIIIZ();
                if (videoItemParamsLJIIIZ2 != null) {
                    fragment = videoItemParamsLJIIIZ2.fragment;
                } else {
                    fragment = null;
                }
                if (!familiarFeedService2.isFeedShareCurrentUserNotOperator(fragment)) {
                    return StrategyResult.Continue;
                }
                if (LJIIJ()) {
                    return StrategyResult.Continue;
                }
                ICommonHorizonView iCommonHorizonViewLJ = LJ();
                if (iCommonHorizonViewLJ != null) {
                    IFeedSlidesPhotosVM iFeedSlidesPhotosVMLJFF = LJFF();
                    if (iFeedSlidesPhotosVMLJFF != null && (c1657820t8LWC = iFeedSlidesPhotosVMLJFF.wC()) != null) {
                        num = (Integer) c1657820t8LWC.getValue();
                    }
                    iCommonHorizonViewLJ.setCurrentPosition(C0G0D.LJI(num), false, 0L);
                }
                return StrategyResult.Finish;
            }
        });
    }
}
