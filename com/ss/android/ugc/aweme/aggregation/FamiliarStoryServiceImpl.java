package com.ss.android.ugc.aweme.aggregation;

import X.AbstractC1979207iN;
import X.C1025120cfr;
import X.C1300340jpl;
import X.C1302720jtb;
import X.C1302730jtc;
import X.C1404800mYF;
import X.C1404820mYH;
import X.C1657850t8O;
import X.C1658250t92;
import X.C1669240tQl;
import X.C19315810an;
import X.C1D09;
import X.C1DCZ;
import X.C21629519e6;
import X.C411940Fyn;
import X.C818380Vwn;
import X.InterfaceC1657860t8P;
import X.InterfaceC1658440t9L;
import X.InterfaceC1658660t9h;
import X.InterfaceC1659530tB6;
import X.InterfaceC19380410lD;
import X.InterfaceC392101Xo;
import android.text.TextUtils;
import android.text.format.DateUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelStoreOwner;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aggregation.api.IFamiliarStoryApi;
import com.ss.android.ugc.aweme.aggregation.story.module.StoryTagRootModule;
import com.ss.android.ugc.aweme.aggregation.story.util.FamiliarStorySpUtils;
import com.ss.android.ugc.aweme.aggregation.viewholder.BaseAggregatedItemViewHolder;
import com.ss.android.ugc.aweme.aggregation.viewholder.extend.AggregatedListHolderExtend;
import com.ss.android.ugc.aweme.aggregation.vm.StoryFeedViewModel;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.control.progressbar.module.PinchViewStoryProgressModule;
import com.ss.android.ugc.aweme.control.progressbar.module.StoryProgressModule;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarStoryService;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchService;
import com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.interestselection.MonitorScrollFrameLayout;
import com.ss.android.ugc.aweme.feed.recommend.experiment.FamiliarStoryDouPlusPopoverHideExperiment;
import com.ss.android.ugc.aweme.feed.recommend.experiment.FamiliarStoryLPPHideItemExperiment;
import com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView;
import com.ss.android.ugc.aweme.homepage.quickshoot.FamiliarStoryTask$run$1$1;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import io.reactivex.Observable;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class FamiliarStoryServiceImpl implements IFamiliarStoryService {
    public static volatile FamiliarStoryServiceImpl LIZ;

    public static FamiliarStoryServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (FamiliarStoryServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new FamiliarStoryServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarStoryService
    public final int LJIJ() {
        return 4;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarStoryService
    public final InterfaceC1658660t9h LJIJJLI() {
        return C1658250t92.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarStoryService
    public final InterfaceC392101Xo LJJIFFI() {
        return new InterfaceC392101Xo() { // from class: X.01VZ
            public static final HashMap<String, Aweme> LIZIZ = new HashMap<>();

            @Override // X.InterfaceC392101Xo
            public final Aweme getAwemeById(String aid) {
                Intrinsics.checkNotNullParameter(aid, "aid");
                if (!TextUtils.isEmpty(aid) && !Intrinsics.areEqual("0", aid)) {
                    return LIZIZ.get(aid);
                }
                return null;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarStoryService
    public final QUIModule LJIIJ() {
        return new StoryTagRootModule();
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarStoryService
    public final boolean LJIIJJI() {
        return ABManager.getInstance().getBooleanValue(true, "aggregated_player_use_surface_view", 31744, false);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarStoryService
    public final boolean LJ() {
        if (FeedPinchService.INSTANCE.getSpeedService().LIZ()) {
            return false;
        }
        return C1404820mYH.LIZ.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarStoryService
    public final List<QIPresenter> LJIJI() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new C818380Vwn[]{new C818380Vwn() { // from class: X.0t1r
            @Override // X.C818380Vwn
            public final void unBind() {
                V();
            }

            public final void V() {
                Aweme awemeLJJJJI;
                Aweme aweme;
                View videoView;
                boolean z;
                BaseFeedPlayerView baseFeedPlayerView;
                VideoItemParams videoItemParams = this.videoItemParams;
                if (videoItemParams != null && videoItemParams.LJJJLIIL()) {
                    VideoItemParams videoItemParams2 = this.videoItemParams;
                    ViewGroup.LayoutParams layoutParams = null;
                    if (videoItemParams2 != null) {
                        awemeLJJJJI = videoItemParams2.LJJJJI();
                    } else {
                        awemeLJJJJI = null;
                    }
                    if (!C21629519e6.LJJLIIIJLJLI(awemeLJJJJI)) {
                        return;
                    }
                    C1670630tT0 c1670630tT0 = C1670630tT0.LIZ;
                    VideoItemParams videoItemParams3 = this.videoItemParams;
                    if (videoItemParams3 != null) {
                        aweme = videoItemParams3.getAweme();
                    } else {
                        aweme = null;
                    }
                    c1670630tT0.getClass();
                    if (C1670630tT0.LIZJ(aweme)) {
                        return;
                    }
                    VideoItemParams videoItemParams4 = this.videoItemParams;
                    if (videoItemParams4 != null && (baseFeedPlayerView = videoItemParams4.mBaseFeedPlayerView) != null) {
                        videoView = baseFeedPlayerView.getVideoView();
                        if (videoView != null) {
                            layoutParams = videoView.getLayoutParams();
                        }
                    } else {
                        videoView = null;
                    }
                    if (layoutParams instanceof FrameLayout.LayoutParams) {
                        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                        if (layoutParams2.gravity != 17) {
                            layoutParams2.gravity = 17;
                            z = true;
                        } else {
                            z = false;
                        }
                        if (layoutParams2.topMargin != 0) {
                            layoutParams2.topMargin = 0;
                            z = true;
                        }
                        if (layoutParams2.bottomMargin != 0) {
                            layoutParams2.bottomMargin = 0;
                        } else if (!z) {
                            return;
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(videoView, layoutParams);
                    }
                }
            }

            @Override // X.C818380Vwn
            public final void bind(VideoItemParams videoItemParams) {
                V();
            }
        }, new C818380Vwn() { // from class: X.0t22

            /* renamed from: m, reason: collision with root package name */
            public final C501080JeB f3546m = new InterfaceC1654050t2G() { // from class: X.0JeB
                @Override // X.InterfaceC1654050t2G
                public final boolean LJJIII() {
                    return true;
                }

                @Override // X.InterfaceC1654050t2G
                public final Pair<Boolean, String> LJJIJ() {
                    return TuplesKt.to(Boolean.FALSE, "");
                }
            };

            @Override // X.C818380Vwn
            public final void bind(VideoItemParams videoItemParams) {
                C1025120cfr c1025120cfr;
                if (videoItemParams != null && (c1025120cfr = videoItemParams.feedItemFragment) != null) {
                    C1328480kZ9.LIZ(c1025120cfr).LIZIZ(InterfaceC1654050t2G.class, this.f3546m);
                }
            }
        }});
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarStoryService
    public final void LJI() {
        int i;
        if (DateUtils.isToday(FamiliarStorySpUtils.LIZ().getLong("last_story_publish_time", 0L))) {
            i = FamiliarStorySpUtils.LIZ().getInt("today_story_publish_count", 0);
        } else {
            i = 0;
        }
        int i2 = i + 1;
        if (i2 > FamiliarStorySpUtils.LIZ().getInt("history_story_daily_max_publish_count", 0)) {
            FamiliarStorySpUtils.LIZ().storeInt("history_story_daily_max_publish_count", i2);
        }
        FamiliarStorySpUtils.LIZ().storeInt("today_story_publish_count", i2);
        FamiliarStorySpUtils.LIZ().storeLong("last_last_story_publish_time", FamiliarStorySpUtils.LIZ().getLong("last_story_publish_time", 0L));
        FamiliarStorySpUtils.LIZ().storeLong("last_story_publish_time", System.currentTimeMillis());
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarStoryService
    public final void LIZLLL(boolean z) {
        C1404820mYH.LIZ.LIZ = z;
        C1404820mYH.LIZIZ = false;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarStoryService
    public final boolean LJFF(String str) {
        return C1657850t8O.LIZLLL(str);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarStoryService
    public final boolean showStoryProgressStyleInPinchView(Aweme aweme) {
        return FeedPinchService.INSTANCE.showStoryProgressStyleInPinchView(aweme);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarStoryService
    public final boolean LJIIIIZZ(String str) {
        if (StoryFeedViewModel.R || Intrinsics.areEqual(str, "close_friends_moment")) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarStoryService
    public final InterfaceC1658440t9L LJIIIZ(AbstractC1979207iN feedContext) {
        final InterfaceC1659530tB6 interfaceC1659530tB6;
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        if (!(feedContext instanceof InterfaceC1659530tB6) || (interfaceC1659530tB6 = (InterfaceC1659530tB6) feedContext) == null) {
            return null;
        }
        return new InterfaceC1658440t9L(interfaceC1659530tB6) { // from class: X.0t3d
            public final InterfaceC1659530tB6 LIZ;
            public IFeedViewHolder LIZIZ;

            @Override // X.InterfaceC1658440t9L
            public final IFeedViewHolder LJI() {
                return this.LIZIZ;
            }

            @Override // X.InterfaceC1658440t9L
            public final boolean LJII() {
                return C21629519e6.LJJLIIIJLJLI(LJ());
            }

            @Override // X.InterfaceC1658440t9L
            public final Aweme LJ() {
                VerticalViewPager verticalViewPagerLJFF = this.LIZ.feedViewPagerContext().LJFF();
                if (verticalViewPagerLJFF == null) {
                    return null;
                }
                return this.LIZ.feedDataContext().LIZIZ(verticalViewPagerLJFF.getCurrentItem());
            }

            @Override // X.InterfaceC1658440t9L
            public final void LIZLLL(IFeedViewHolder iFeedViewHolder) {
                if (!(iFeedViewHolder instanceof IFeedViewHolder)) {
                    iFeedViewHolder = null;
                }
                this.LIZIZ = iFeedViewHolder;
            }

            {
                Intrinsics.checkNotNullParameter(interfaceC1659530tB6, "feedContext");
                this.LIZ = interfaceC1659530tB6;
            }

            @Override // X.InterfaceC1658440t9L
            public final boolean LIZJ(Aweme aweme) {
                int iVq;
                Aweme awemeLJ = LJ();
                InterfaceC1657860t8P interfaceC1657860t8PLJIIIIZZ = LJIIIIZZ(this.LIZ.getFragmentP());
                if (!C21629519e6.LJJLIIIJLJLI(awemeLJ)) {
                    return false;
                }
                IFamiliarStoryService familiarStoryService = FamiliarFeedService.INSTANCE.getFamiliarStoryService();
                if (interfaceC1657860t8PLJIIIIZZ != null) {
                    iVq = interfaceC1657860t8PLJIIIIZZ.Vq(awemeLJ);
                } else {
                    iVq = 0;
                }
                if (!familiarStoryService.LJIL(iVq, aweme)) {
                    return false;
                }
                return true;
            }

            public final InterfaceC1657860t8P LJIIIIZZ(Fragment fragment) {
                if (fragment != null && fragment.getActivity() != null) {
                    IFamiliarStoryService familiarStoryService = FamiliarFeedService.INSTANCE.getFamiliarStoryService();
                    String eventType = this.LIZ.getFeedParamP().getEventType();
                    Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
                    return familiarStoryService.LJIIL(fragment, fragment, eventType);
                }
                return null;
            }

            /* JADX WARN: Removed duplicated region for block: B:13:0x003b  */
            @Override // X.InterfaceC1658440t9L
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean LIZ(java.lang.String r6) {
                /*
                    r5 = this;
                    if (r6 == 0) goto L49
                    com.ss.android.ugc.aweme.feed.model.Aweme r4 = r5.LJ()
                    boolean r0 = X.C21629519e6.LJJLIIIJLJLI(r4)
                    if (r0 == 0) goto L44
                    X.0tB6 r0 = r5.LIZ
                    androidx.fragment.app.Fragment r3 = r0.getFragmentP()
                    if (r3 == 0) goto L3b
                    androidx.fragment.app.FragmentActivity r0 = r3.getActivity()
                    if (r0 == 0) goto L3b
                    com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService r0 = com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService.INSTANCE
                    com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarStoryService r2 = r0.getFamiliarStoryService()
                    X.0tB6 r0 = r5.LIZ
                    com.ss.android.ugc.aweme.feed.param.FeedParam r0 = r0.getFeedParamP()
                    java.lang.String r1 = r0.getEventType()
                    java.lang.String r0 = "getEventType(...)"
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                    X.0t8P r0 = r2.LJIIL(r3, r3, r1)
                    if (r0 == 0) goto L3b
                    java.util.List r0 = r0.Wb0(r4)
                    if (r0 != 0) goto L3f
                L3b:
                    java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
                L3f:
                    boolean r0 = r0.contains(r6)
                    return r0
                L44:
                    java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
                    goto L3f
                L49:
                    r0 = 0
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1654900t3d.LIZ(java.lang.String):boolean");
            }

            @Override // X.InterfaceC1658440t9L
            public final void LJFF(IFeedViewHolder iFeedViewHolder, int i) {
                AggregatedListHolderExtend aggregatedListHolderExtend;
                InterfaceC1654910t3e interfaceC1654910t3eLJIL;
                BaseFeedVideoViewHolder baseFeedVideoViewHolder;
                InterfaceC1652660t01 interfaceC1652660t01LJIIZILJ = null;
                if ((iFeedViewHolder instanceof BaseFeedVideoViewHolder) && (baseFeedVideoViewHolder = (BaseFeedVideoViewHolder) iFeedViewHolder) != null) {
                    interfaceC1652660t01LJIIZILJ = baseFeedVideoViewHolder.LJIIZILJ(AggregatedListHolderExtend.class);
                }
                if ((interfaceC1652660t01LJIIZILJ instanceof AggregatedListHolderExtend) && (aggregatedListHolderExtend = (AggregatedListHolderExtend) interfaceC1652660t01LJIIZILJ) != null && (interfaceC1654910t3eLJIL = aggregatedListHolderExtend.LJIL()) != null) {
                    interfaceC1654910t3eLJIL.LJFF(i, false, false);
                }
            }

            @Override // X.InterfaceC1658440t9L
            public final String LIZIZ(Aweme aweme, boolean z, InterfaceC8241033s interfaceC8241033s) {
                InterfaceC1652660t01 interfaceC1652660t01LJIIZILJ;
                IFeedViewHolder currentViewHolder;
                int iVq;
                BaseFeedViewHolder baseFeedViewHolder;
                String storyWrappedAwemeId;
                AggregatedListHolderExtend aggregatedListHolderExtend;
                InterfaceC1654910t3e interfaceC1654910t3eLJIL;
                BaseFeedVideoViewHolder baseFeedVideoViewHolder;
                boolean z2 = interfaceC8241033s instanceof BaseFeedVideoViewHolder;
                Aweme wrappedOriginalAweme = null;
                if (z2 && (baseFeedVideoViewHolder = (BaseFeedVideoViewHolder) interfaceC8241033s) != null) {
                    interfaceC1652660t01LJIIZILJ = baseFeedVideoViewHolder.LJIIZILJ(AggregatedListHolderExtend.class);
                } else {
                    interfaceC1652660t01LJIIZILJ = null;
                }
                if ((interfaceC1652660t01LJIIZILJ instanceof AggregatedListHolderExtend) && (aggregatedListHolderExtend = (AggregatedListHolderExtend) interfaceC1652660t01LJIIZILJ) != null && (interfaceC1654910t3eLJIL = aggregatedListHolderExtend.LJIL()) != null) {
                    currentViewHolder = interfaceC1654910t3eLJIL.getCurrentViewHolder();
                } else {
                    currentViewHolder = null;
                }
                if ((currentViewHolder instanceof IFeedViewHolder) && currentViewHolder != null) {
                    InterfaceC1657860t8P interfaceC1657860t8PLJIIIIZZ = LJIIIIZZ(this.LIZ.getFragmentP());
                    if (C21629519e6.LJIILJJIL(aweme) && interfaceC1657860t8PLJIIIIZZ != null) {
                        if (aweme != null) {
                            storyWrappedAwemeId = aweme.getStoryWrappedAwemeId();
                        } else {
                            storyWrappedAwemeId = null;
                        }
                        interfaceC1657860t8PLJIIIIZZ.y71(storyWrappedAwemeId);
                    }
                    IFamiliarStoryService familiarStoryService = FamiliarFeedService.INSTANCE.getFamiliarStoryService();
                    Aweme originalAweme = currentViewHolder.getOriginalAweme();
                    if (interfaceC1657860t8PLJIIIIZZ != null) {
                        if (z2 && (baseFeedViewHolder = (BaseFeedViewHolder) interfaceC8241033s) != null) {
                            wrappedOriginalAweme = baseFeedViewHolder.getWrappedOriginalAweme();
                        }
                        iVq = interfaceC1657860t8PLJIIIIZZ.Vq(wrappedOriginalAweme);
                    } else {
                        iVq = 0;
                    }
                    if (familiarStoryService.LJIL(iVq, originalAweme) && !C21629519e6.LJJLIIIJLJLI(aweme)) {
                        currentViewHolder.bind(aweme);
                    }
                    this.LIZIZ = currentViewHolder;
                    return this.LIZ.feedPlayerContext().LJJIJL(aweme, z, currentViewHolder);
                }
                return "12";
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarStoryService
    public final View LJIILJJIL(C1025120cfr c1025120cfr) {
        View viewLJJ;
        BaseAggregatedItemViewHolder baseAggregatedItemViewHolderInvoke;
        C1302730jtc c1302730jtcLIZ = C1302720jtb.LIZ(c1025120cfr);
        if (c1302730jtcLIZ != null) {
            Function0<? extends BaseAggregatedItemViewHolder> function0 = c1302730jtcLIZ.b;
            if (function0 != null && (baseAggregatedItemViewHolderInvoke = function0.invoke()) != null) {
                viewLJJ = baseAggregatedItemViewHolderInvoke.LJJ();
            } else {
                viewLJJ = null;
            }
            if (viewLJJ instanceof MonitorScrollFrameLayout) {
                return viewLJJ;
            }
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarStoryService
    public final boolean LJIILL(Aweme aweme) {
        String aid;
        if (!C21629519e6.LJIILJJIL(aweme) && (aid = aweme.getAid()) != null && aid.length() >= 4) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarStoryService
    public final void LJIJJ(boolean z) {
        C1404800mYF c1404800mYF = C1404820mYH.LIZ;
        if (z) {
            c1404800mYF.LIZ = z;
            C1404820mYH.LIZIZ = true;
        } else {
            if (!C1404820mYH.LIZIZ) {
                return;
            }
            c1404800mYF.LIZ = z;
        }
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarStoryService
    public final boolean LJJ(Aweme aweme) {
        if (C21629519e6.LJJJLZIJ(aweme)) {
            Lazy lazy = FamiliarStoryDouPlusPopoverHideExperiment.LIZ;
            if (((Boolean) FamiliarStoryDouPlusPopoverHideExperiment.LIZ.getValue()).booleanValue()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarStoryService
    public final boolean LJJI(Aweme aweme) {
        if (C21629519e6.LJJJLZIJ(aweme)) {
            Lazy lazy = FamiliarStoryLPPHideItemExperiment.LIZ;
            if (((Boolean) FamiliarStoryLPPHideItemExperiment.LIZ.getValue()).booleanValue()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarStoryService
    public final boolean LJJIII(String str) {
        if (C1657850t8O.LIZLLL(str) || StoryFeedViewModel.R || Intrinsics.areEqual(str, "close_friends_moment")) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarStoryService
    public final Observable LJJIIJ(FamiliarStoryTask$run$1$1 provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        IFamiliarStoryApi iFamiliarStoryApi = C411940Fyn.LIZ;
        IFamiliarStoryApi iFamiliarStoryApi2 = C411940Fyn.LIZ;
        Object second = BDNetworkTagManager.getInstance().buildBDNetworkTag(provider).second;
        Intrinsics.checkNotNullExpressionValue(second, "second");
        return iFamiliarStoryApi2.fetchStoryGuideInfoSettings((String) second, false);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarStoryService
    public final boolean LJIIZILJ(Aweme aweme) {
        String storyTtlLabel;
        if (FamiliarFeedService.INSTANCE.getFamiliar24StoryService().LJI(aweme)) {
            if (aweme != null) {
                if (aweme.isStory() && ((aweme.animatedImageInfo == null || C21629519e6.LJJJZ(aweme)) && !aweme.isDelete())) {
                    return false;
                }
                storyTtlLabel = aweme.getStoryTtlLabel();
                if (storyTtlLabel == null && storyTtlLabel.length() != 0 && !PrivacyPermissionService.LIZIZ.LIZ(aweme)) {
                    return false;
                }
            }
        } else if (aweme != null) {
            storyTtlLabel = aweme.getStoryTtlLabel();
            if (storyTtlLabel == null) {
            }
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarStoryService
    public final ImageView LJJII(Fragment fragment) {
        Function0<? extends BaseAggregatedItemViewHolder> function0;
        BaseAggregatedItemViewHolder baseAggregatedItemViewHolderInvoke;
        View viewLJJ;
        C1302730jtc c1302730jtcLIZ = C1302720jtb.LIZ(fragment);
        if (c1302730jtcLIZ != null && (function0 = c1302730jtcLIZ.b) != null && (baseAggregatedItemViewHolderInvoke = function0.invoke()) != null && (viewLJJ = baseAggregatedItemViewHolderInvoke.LJJ()) != null) {
            return (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJJ, R.id.s5u);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarStoryService
    public final boolean LJIL(int i, Aweme aweme) {
        return C1657850t8O.LJ(i, aweme);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarStoryService
    public final QUIModule LJIILIIL(int i, boolean z) {
        if (i == R.id.teh) {
            return new PinchViewStoryProgressModule(i, z);
        }
        return new StoryProgressModule(i, z);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarStoryService
    public final boolean LJII(Aweme aweme, FeedParam feedParam) {
        String uid;
        User author;
        InterfaceC19380410lD interfaceC19380410lDLIZ = C1DCZ.LIZIZ.LIZ();
        User author2 = null;
        if (aweme != null && (author = aweme.getAuthor()) != null) {
            uid = author.getUid();
        } else {
            uid = null;
        }
        if (!interfaceC19380410lDLIZ.LIZIZ("isStoryLongPressPanelExperimentEnable", uid)) {
            if (aweme != null) {
                author2 = aweme.getAuthor();
            }
            if (!C19315810an.LJIIIZ(author2)) {
                return false;
            }
        }
        if (!C1D09.LIZIZ.LIZ().LJFF(feedParam)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarStoryService
    public final InterfaceC1657860t8P LJIILLIIL(Fragment fragment, String enterFrom) {
        FragmentActivity activity;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        C1300340jpl c1300340jpl = new C1300340jpl(enterFrom);
        IPinchService pinchService = FeedPinchService.INSTANCE.getPinchService();
        if (fragment != null) {
            activity = fragment.getActivity();
        } else {
            activity = null;
        }
        StoryFeedViewModel.R = pinchService.isPinchDependentPage(activity);
        if (fragment == null || !fragment.isAdded() || fragment.getActivity() == null) {
            return null;
        }
        StoryFeedViewModel storyFeedViewModelLIZIZ = C1657850t8O.LIZIZ(fragment.getActivity(), c1300340jpl, enterFrom);
        if (storyFeedViewModelLIZIZ == null) {
            return (StoryFeedViewModel) C1669240tQl.LIZIZ(fragment, fragment, c1300340jpl).get(enterFrom, StoryFeedViewModel.class);
        }
        return storyFeedViewModelLIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarStoryService
    public final InterfaceC1657860t8P LJIIL(Fragment fragment, ViewModelStoreOwner viewModelStoreOwner, String enterFrom) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(viewModelStoreOwner, "viewModelStoreOwner");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        return C1657850t8O.LIZ(fragment, viewModelStoreOwner, enterFrom);
    }
}
