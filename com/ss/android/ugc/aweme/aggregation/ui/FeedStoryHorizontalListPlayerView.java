package com.ss.android.ugc.aweme.aggregation.ui;

import X.AbstractC1659010tAG;
import X.C1655620t4n;
import X.C1655810t56;
import X.C1658250t92;
import X.C1659560tB9;
import X.InterfaceC1661100tDd;
import Y.AObjectS170S0100000_33;
import Y.AObserverS235S0100000_1;
import Y.AObserverS263S0100000_33;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aggregation.event.MultiSectionSlideEvent;
import com.ss.android.ugc.aweme.aggregation.mix.model.CompilationNextVideoClickEvent;
import com.ss.android.ugc.aweme.aggregation.ui.FeedStoryHorizontalListPlayerView;
import com.ss.android.ugc.aweme.aggregation.vm.StoryFeedViewModel;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.familiar.feed.api.model.MixGroupStruct;
import com.ss.android.ugc.aweme.familiar.feed.api.ui.ScrollInterceptor;
import com.ss.android.ugc.aweme.familiar.feed.pinch.experiment.PinchPodcastToastSettings;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.feed.model.StoryGroupStruct;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.utils.FpsMonitor;
import com.ss.android.ugc.aweme.utils.FpsMonitorFactory;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS970S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class FeedStoryHorizontalListPlayerView extends BaseFeedStoryListPlayerView {
    public final AbstractC1659010tAG A;
    public final C1655620t4n B;
    public boolean C;
    public final ViewGroup D;
    public boolean E;
    public final FpsMonitor F;
    public int G;
    public final View z;

    @Override // com.ss.android.ugc.aweme.aggregation.ui.BaseFeedStoryListPlayerView
    public final void LJJJ() {
        this.C = true;
    }

    @Override // com.ss.android.ugc.aweme.aggregation.ui.BaseFeedStoryListPlayerView
    public final void LJJIJL() {
        this.j.P = false;
        this.g = false;
    }

    @Override // com.ss.android.ugc.aweme.aggregation.ui.BaseFeedStoryListPlayerView
    public final SmartImageView LJJIJIIJI() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.z, R.id.nl__res_0x7f0a5b67);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        return (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView
    public final void LJIILJJIL() {
        IFeedViewHolder iFeedViewHolder;
        for (int childCount = this.A.getChildCount() - 1; -1 < childCount; childCount--) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.A, childCount);
            Object tag = null;
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
                tag = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTag(R.id.iij);
            }
            if ((tag instanceof IFeedViewHolder) && (iFeedViewHolder = (IFeedViewHolder) tag) != null) {
                iFeedViewHolder.onDestroyView();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView
    public final IFeedViewHolder LIZJ() {
        Object tag;
        IFeedViewHolder iFeedViewHolder;
        VideoItemParams videoItemParams;
        if (LJJIIZ(this.n, this.o)) {
            return this.o;
        }
        for (int childCount = this.A.getChildCount() - 1; -1 < childCount; childCount--) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.A, childCount);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
                tag = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTag(R.id.iij);
            } else {
                tag = null;
            }
            if (tag instanceof IFeedViewHolder) {
                iFeedViewHolder = (IFeedViewHolder) tag;
            } else {
                iFeedViewHolder = null;
            }
            if (LJJIIZ(this.n, iFeedViewHolder)) {
                if (iFeedViewHolder != null && (videoItemParams = iFeedViewHolder.getVideoItemParams()) != null) {
                    videoItemParams.selectPosition = this.n;
                }
                this.o = iFeedViewHolder;
                return iFeedViewHolder;
            }
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView
    public final IFeedViewHolder LJIIJJI(String str) {
        Object tag;
        IFeedViewHolder iFeedViewHolder;
        String aid;
        Aweme originalAweme;
        String aid2;
        Aweme originalAweme2;
        if (str != null) {
            IFeedViewHolder iFeedViewHolder2 = this.o;
            if (iFeedViewHolder2 != null && (originalAweme2 = iFeedViewHolder2.getOriginalAweme()) != null) {
                aid2 = originalAweme2.getAid();
            } else {
                aid2 = null;
            }
            if (TextUtils.equals(aid2, str)) {
                return this.o;
            }
        }
        for (int childCount = this.A.getChildCount() - 1; -1 < childCount; childCount--) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.A, childCount);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
                tag = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTag(R.id.iij);
            } else {
                tag = null;
            }
            if (tag instanceof IFeedViewHolder) {
                iFeedViewHolder = (IFeedViewHolder) tag;
            } else {
                iFeedViewHolder = null;
            }
            if (str != null) {
                if (iFeedViewHolder != null && (originalAweme = iFeedViewHolder.getOriginalAweme()) != null) {
                    aid = originalAweme.getAid();
                } else {
                    aid = null;
                }
                if (TextUtils.equals(aid, str)) {
                    return iFeedViewHolder;
                }
            }
        }
        return null;
    }

    public final boolean LJJJJ(int i) {
        Object tag;
        IFeedViewHolder iFeedViewHolder;
        Integer numValueOf = null;
        IFeedViewHolder iFeedViewHolder2 = null;
        for (int childCount = this.A.getChildCount() - 1; -1 < childCount; childCount--) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.A, childCount);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
                tag = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTag(R.id.iij);
            } else {
                tag = null;
            }
            if (tag instanceof IFeedViewHolder) {
                iFeedViewHolder = (IFeedViewHolder) tag;
            } else {
                iFeedViewHolder = null;
            }
            if (LJJIIZ(i, iFeedViewHolder)) {
                iFeedViewHolder2 = iFeedViewHolder;
            }
        }
        Aweme item = this.i.getItem(i);
        if (C1659560tB9.LIZIZ(item, false, iFeedViewHolder2)) {
            return true;
        }
        this.C = true;
        this.o = null;
        C1658250t92 c1658250t92 = C1658250t92.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" checkValidViewHolder position: ");
        sb.append(i);
        sb.append(" awemeType:");
        if (item != null) {
            numValueOf = Integer.valueOf(item.getAwemeType());
        }
        sb.append(numValueOf);
        sb.append(" false");
        c1658250t92.log(" StoryListPlayerView", StringBuilderCache.release(sb));
        this.i.notifyDataSetChanged();
        return false;
    }

    public final String LJJJJI(int i) {
        String str;
        String aid;
        if (FamiliarFeedService.INSTANCE.isMixWrappedAweme(this.l)) {
            if (this.f) {
                str = "click";
            } else if (!this.e) {
                str = "auto";
            } else {
                str = "slide";
            }
            StoryFeedViewModel storyFeedViewModel = this.j;
            Aweme aweme = this.l;
            String aid2 = null;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            Aweme item = this.i.getItem(i);
            if (item != null) {
                aid2 = item.getAid();
            }
            storyFeedViewModel.ml1(aid, aid2, str);
        }
        if (this.v) {
            return "press_slide";
        }
        if (this.f) {
            return "tab_click";
        }
        if (!this.e) {
            return "auto";
        }
        return "manual_click";
    }

    @Override // com.ss.android.ugc.aweme.aggregation.ui.BaseFeedStoryListPlayerView
    public final void LJJIL(Fragment fragment) {
        QLiveData<Boolean> qLiveData;
        QLiveData<Pair<Integer, Integer>> qLiveData2;
        QLiveData<String> qLiveData3;
        QLiveData<Boolean> qLiveData4;
        QLiveData<String> qLiveData5;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.LJJIL(fragment);
        FeedItemFragmentVM feedItemFragmentVM = this.r;
        if (feedItemFragmentVM != null && (qLiveData5 = feedItemFragmentVM.h) != null) {
            qLiveData5.observe(fragment, new AObserverS263S0100000_33(this, 71));
        }
        FeedItemFragmentVM feedItemFragmentVM2 = this.r;
        if (feedItemFragmentVM2 != null && (qLiveData4 = feedItemFragmentVM2.b) != null) {
            qLiveData4.observe(fragment, new AObserverS235S0100000_1(this, 4));
        }
        FeedItemFragmentVM feedItemFragmentVM3 = this.r;
        if (feedItemFragmentVM3 != null && (qLiveData3 = feedItemFragmentVM3.k) != null) {
            qLiveData3.observe(fragment, new AObserverS263S0100000_33(this, 72));
        }
        IPinchViewModel iPinchViewModel = this.k;
        if (iPinchViewModel != null) {
            iPinchViewModel.TI0(fragment, new AObjectS170S0100000_33(this, 68));
        }
        C1655810t56 c1655810t56 = this.s;
        if (c1655810t56 != null && (qLiveData2 = c1655810t56.P) != null) {
            qLiveData2.observe(fragment, new AObserverS263S0100000_33(this, 73));
        }
        StoryFeedViewModel storyFeedViewModel = this.j;
        AObjectS170S0100000_33 aObjectS170S0100000_33 = new AObjectS170S0100000_33(this, 69);
        storyFeedViewModel.getClass();
        storyFeedViewModel.B.observe(fragment, aObjectS170S0100000_33);
        this.j.C = new ALambdaS970S0100000_33(this, 12);
        C1655810t56 c1655810t562 = this.s;
        if (c1655810t562 != null && (qLiveData = c1655810t562.E) != null) {
            qLiveData.observe(fragment, new AObserverS263S0100000_33(this, 74));
        }
    }

    @Override // com.ss.android.ugc.aweme.aggregation.ui.BaseFeedStoryListPlayerView, com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView
    public final void LIZIZ(Aweme aweme, int i) {
        super.LIZIZ(aweme, i);
        if (i == 0) {
            this.j.AD0(this.b.LJ, new AObjectS170S0100000_33(this, 67));
        }
        this.C = true;
        this.G = 3;
        this.j.P = false;
        this.E = FamiliarFeedService.INSTANCE.isMixWrappedAweme(this.l);
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView
    public final void LJJII(int i, boolean z, boolean z2) {
        int iO90 = this.j.o90(this.l);
        if (i >= iO90) {
            this.j.XV0(iO90 - 1, this.l);
        } else {
            this.j.XV0(i, this.l);
        }
        if (!LJJJJ(i)) {
            this.A.LJJIIJZLJL(i, false);
            return;
        }
        C1655620t4n c1655620t4n = this.B;
        c1655620t4n.LIZLLL = z2;
        c1655620t4n.LIZ.LIZLLL = z2;
        this.A.LJJIIJZLJL(i, z);
        C1658250t92 c1658250t92 = C1658250t92.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("position: ");
        sb.append(i);
        sb.append(' ');
        c1658250t92.log("StoryFeedViewModel", StringBuilderCache.release(sb));
        if (i == 0) {
            this.j.ll1(this.b.LJ, this.l, i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedStoryHorizontalListPlayerView(ViewGroup rootView, VideoViewHolderProducerParams params, VideoViewHolder wrapViewHolder) {
        super(rootView, params, wrapViewHolder);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(wrapViewHolder, "wrapViewHolder");
        View viewInflate = View.inflate(this.d, R.layout.__res_0x7f0d10c2, rootView);
        this.z = viewInflate;
        AbstractC1659010tAG abstractC1659010tAG = (AbstractC1659010tAG) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.y_a_res_0x7f0aa483);
        this.A = abstractC1659010tAG;
        Context context = this.d;
        Intrinsics.checkNotNullExpressionValue(context, "<get-mContext>(...)");
        C1655620t4n c1655620t4n = new C1655620t4n(context);
        c1655620t4n.LIZIZ = 700;
        this.B = c1655620t4n;
        this.C = true;
        this.D = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(params.LIZ, R.id.bh4);
        FpsMonitorFactory.Companion companion = FpsMonitorFactory.Companion;
        this.F = companion.create("stories");
        this.G = 3;
        abstractC1659010tAG.setAdapter(this.i);
        abstractC1659010tAG.LJII(new ViewPager.OnPageChangeListener() { // from class: X.0t4l
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrollStateChanged(int i) {
                this.a.j.G.setValue(Integer.valueOf(i));
                IFeedViewHolder iFeedViewHolderLIZJ = this.a.LIZJ();
                if (i != 0) {
                    if (i != 1 && i != 2) {
                        this.a.F.start();
                        return;
                    }
                    if (iFeedViewHolderLIZJ != null) {
                        InterfaceC2195308c8 feedUGView = iFeedViewHolderLIZJ.getFeedUGView();
                        if (feedUGView != null) {
                            feedUGView.LIZLLL();
                        }
                        InterfaceC2195308c8 feedUGView2 = iFeedViewHolderLIZJ.getFeedUGView();
                        if (feedUGView2 != null) {
                            feedUGView2.LIZ();
                        }
                        iFeedViewHolderLIZJ.tryStopAnimationWhenScrollStart();
                    }
                    if (i != 1) {
                        return;
                    }
                    FeedStoryHorizontalListPlayerView feedStoryHorizontalListPlayerView = this.a;
                    feedStoryHorizontalListPlayerView.e = true;
                    feedStoryHorizontalListPlayerView.g = true;
                    feedStoryHorizontalListPlayerView.F.start();
                    return;
                }
                if (iFeedViewHolderLIZJ != null) {
                    iFeedViewHolderLIZJ.tryStartAnimationWhenScrolledIdle(i);
                    InterfaceC2195308c8 feedUGView3 = iFeedViewHolderLIZJ.getFeedUGView();
                    if (feedUGView3 != null) {
                        feedUGView3.LJ();
                    }
                }
                FeedStoryHorizontalListPlayerView feedStoryHorizontalListPlayerView2 = this.a;
                feedStoryHorizontalListPlayerView2.B.LIZ.LIZ = 0;
                feedStoryHorizontalListPlayerView2.e = false;
                feedStoryHorizontalListPlayerView2.F.stop();
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i) {
                boolean z;
                String aid;
                String aid2;
                IFeedViewHolder iFeedViewHolder;
                Aweme originalAweme;
                long jLIZ;
                int i2;
                Integer numValueOf;
                InterfaceC2195308c8 feedUGView;
                String str;
                boolean zLJI;
                boolean z2;
                int i3;
                int i4;
                String authorUid;
                int awemeType;
                String aid3;
                FeedParam feedParamLJJ;
                String previousPage;
                String aid4;
                int i5;
                IPinchViewModel iPinchViewModel;
                String aid5;
                StoryGroupStruct storyGroup;
                String authorUid2;
                String aid6;
                String str2;
                String aid7;
                String authorUid3;
                MixStruct mixInfo;
                VideoItemParams videoItemParams;
                String aid8;
                String authorUid4;
                FeedStoryHorizontalListPlayerView feedStoryHorizontalListPlayerView = this.a;
                int i6 = feedStoryHorizontalListPlayerView.n;
                if (!feedStoryHorizontalListPlayerView.e && !feedStoryHorizontalListPlayerView.f && !feedStoryHorizontalListPlayerView.v) {
                    z = false;
                } else {
                    z = true;
                }
                String aid9 = null;
                if (feedStoryHorizontalListPlayerView.o != null) {
                    FamiliarFeedService familiarFeedService = FamiliarFeedService.INSTANCE;
                    if (familiarFeedService.isMixWrappedAweme(feedStoryHorizontalListPlayerView.l)) {
                        str = "multi_video_slide";
                    } else if (i < this.a.n) {
                        str = "diary_folder_slide_right";
                    } else {
                        str = "diary_folder_slide_left";
                    }
                    FeedStoryHorizontalListPlayerView feedStoryHorizontalListPlayerView2 = this.a;
                    Aweme item = feedStoryHorizontalListPlayerView2.i.getItem(feedStoryHorizontalListPlayerView2.n);
                    FeedStoryHorizontalListPlayerView feedStoryHorizontalListPlayerView3 = this.a;
                    Aweme awemeHk = feedStoryHorizontalListPlayerView3.j.hk(i, feedStoryHorizontalListPlayerView3.l);
                    InterfaceC1658650t9g interfaceC1658650t9gLJIILIIL = C1ISK.LIZIZ.LJIILIIL();
                    if (interfaceC1658650t9gLJIILIIL != null) {
                        zLJI = interfaceC1658650t9gLJIILIIL.LJI(awemeHk);
                    } else {
                        zLJI = false;
                    }
                    if (awemeHk != null && awemeHk.getAwemeType() == 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    C1655730t4y c1655730t4y = new C1655730t4y();
                    if (!zLJI && !z2) {
                        i3 = 0;
                    } else {
                        i3 = 1;
                    }
                    c1655730t4y.LIZ = i3;
                    Aweme aweme = feedStoryHorizontalListPlayerView3.l;
                    if (aweme != null && (authorUid4 = aweme.getAuthorUid()) != null) {
                        c1655730t4y.LJ = authorUid4;
                    }
                    Aweme item2 = feedStoryHorizontalListPlayerView3.i.getItem(i);
                    if (item2 != null && (aid8 = item2.getAid()) != null) {
                        c1655730t4y.LIZLLL = aid8;
                    }
                    String str3 = feedStoryHorizontalListPlayerView3.b.LJIIIIZZ;
                    if (str3 != null) {
                        c1655730t4y.LIZIZ = str3;
                    }
                    c1655730t4y.LIZJ = feedStoryHorizontalListPlayerView3.LJJJJI(i);
                    if (awemeHk != null && awemeHk.isStory()) {
                        i4 = 1;
                    } else {
                        i4 = 0;
                    }
                    c1655730t4y.LJFF = i4;
                    familiarFeedService.getFamiliarFeedStaticsService().LJIIJ(c1655730t4y.LIZ());
                    MultiSectionSlideEvent multiSectionSlideEvent = new MultiSectionSlideEvent(str);
                    FeedStoryHorizontalListPlayerView feedStoryHorizontalListPlayerView4 = this.a;
                    multiSectionSlideEvent.LJJJJZ = feedStoryHorizontalListPlayerView4.b.LJIIIIZZ;
                    multiSectionSlideEvent.LJJJJZI = feedStoryHorizontalListPlayerView4.LJJJJI(i);
                    Aweme aweme2 = this.a.l;
                    if (aweme2 != null) {
                        authorUid = aweme2.getAuthorUid();
                    } else {
                        authorUid = null;
                    }
                    multiSectionSlideEvent.LJJJLIIL = authorUid;
                    if (item != null) {
                        awemeType = item.getAwemeType();
                    } else {
                        awemeType = 0;
                    }
                    multiSectionSlideEvent.LJJLI = awemeType;
                    multiSectionSlideEvent.LJJL = i;
                    multiSectionSlideEvent.LJJJZ = i6;
                    if (item != null) {
                        aid3 = item.getAid();
                    } else {
                        aid3 = null;
                    }
                    multiSectionSlideEvent.LJJJLZIJ = aid3;
                    IFeedViewHolder iFeedViewHolderLIZJ = this.a.LIZJ();
                    if (iFeedViewHolderLIZJ != null && (videoItemParams = iFeedViewHolderLIZJ.getVideoItemParams()) != null) {
                        feedParamLJJ = videoItemParams.LJJ();
                    } else {
                        feedParamLJJ = null;
                    }
                    String str4 = "";
                    if (feedParamLJJ == null || (previousPage = feedParamLJJ.getPreviousPage()) == null) {
                        previousPage = "";
                    }
                    multiSectionSlideEvent.LJJLIIIJ = previousPage;
                    Aweme item3 = this.a.i.getItem(i);
                    if (item3 != null) {
                        aid4 = item3.getAid();
                    } else {
                        aid4 = null;
                    }
                    multiSectionSlideEvent.LJJJLL = aid4;
                    IPinchViewModel iPinchViewModel2 = this.a.k;
                    if (iPinchViewModel2 != null && iPinchViewModel2.Eg1()) {
                        i5 = 1;
                    } else {
                        i5 = 0;
                    }
                    multiSectionSlideEvent.LJJLIIIIJ = i5;
                    multiSectionSlideEvent.post();
                    if (familiarFeedService.isMixWrappedAweme(this.a.l)) {
                        Aweme aweme3 = this.a.l;
                        if (aweme3 != null) {
                            storyGroup = aweme3.getStoryGroup();
                        } else {
                            storyGroup = null;
                        }
                        MixGroupStruct mixGroupStruct = (MixGroupStruct) storyGroup;
                        if (mixGroupStruct == null) {
                            return;
                        }
                        FeedStoryHorizontalListPlayerView feedStoryHorizontalListPlayerView5 = this.a;
                        feedStoryHorizontalListPlayerView5.getClass();
                        if (familiarFeedService.isMixWrappedAweme(feedStoryHorizontalListPlayerView5.l)) {
                            if (feedStoryHorizontalListPlayerView5.f) {
                                str4 = "click";
                            } else if (feedStoryHorizontalListPlayerView5.e) {
                                str4 = "slide";
                            } else {
                                str4 = "auto";
                            }
                        }
                        CompilationNextVideoClickEvent compilationNextVideoClickEvent = new CompilationNextVideoClickEvent();
                        compilationNextVideoClickEvent.LJJJJZ = this.a.b.LJIIIIZZ;
                        compilationNextVideoClickEvent.LJJJJZI = str4;
                        if (item != null) {
                            authorUid2 = item.getAuthorUid();
                        } else {
                            authorUid2 = null;
                        }
                        compilationNextVideoClickEvent.LJJJLIIL = authorUid2;
                        if (item != null) {
                            aid6 = item.getAid();
                        } else {
                            aid6 = null;
                        }
                        compilationNextVideoClickEvent.LJJJLL = aid6;
                        Aweme aweme4 = this.a.l;
                        if (aweme4 != null && (mixInfo = aweme4.getMixInfo()) != null) {
                            str2 = mixInfo.mixId;
                        } else {
                            str2 = null;
                        }
                        compilationNextVideoClickEvent.LJJJLZIJ = str2;
                        compilationNextVideoClickEvent.LJJLIIIIJ = str4;
                        if (item != null) {
                            aid7 = item.getAid();
                        } else {
                            aid7 = null;
                        }
                        if (!TextUtils.equals(aid7, mixGroupStruct.getRecommendAwemeId())) {
                            Aweme aweme5 = this.a.l;
                            if (aweme5 != null) {
                                authorUid3 = aweme5.getAuthorUid();
                            } else {
                                authorUid3 = null;
                            }
                            compilationNextVideoClickEvent.LJJJZ = authorUid3;
                            compilationNextVideoClickEvent.LJJL = mixGroupStruct.getRecommendAwemeId();
                            compilationNextVideoClickEvent.LJJLI = "compilation_play_out";
                        }
                        compilationNextVideoClickEvent.post();
                    }
                    FeedStoryHorizontalListPlayerView feedStoryHorizontalListPlayerView6 = this.a;
                    if ((feedStoryHorizontalListPlayerView6.e || feedStoryHorizontalListPlayerView6.f) && (iPinchViewModel = feedStoryHorizontalListPlayerView6.k) != null) {
                        iPinchViewModel.setIsSelectedByGallery(false);
                    }
                    C1655630t4o c1655630t4o = new C1655630t4o();
                    FeedStoryHorizontalListPlayerView feedStoryHorizontalListPlayerView7 = this.a;
                    c1655630t4o.LIZ = feedStoryHorizontalListPlayerView7.l;
                    c1655630t4o.LIZIZ = item;
                    c1655630t4o.LIZJ = i;
                    c1655630t4o.LIZLLL = feedStoryHorizontalListPlayerView7.n;
                    String str5 = feedStoryHorizontalListPlayerView7.b.LJIIIIZZ;
                    Intrinsics.checkNotNullParameter(str5, "<set-?>");
                    c1655630t4o.LJ = str5;
                    String strLJJJJI = feedStoryHorizontalListPlayerView7.LJJJJI(i);
                    Intrinsics.checkNotNullParameter(strLJJJJI, "<set-?>");
                    c1655630t4o.LJFF = strLJJJJI;
                    FamiliarTabService.INSTANCE.getFamiliarGroupAwemeService().LIZ(c1655630t4o);
                    FeedStoryHorizontalListPlayerView feedStoryHorizontalListPlayerView8 = this.a;
                    feedStoryHorizontalListPlayerView8.f = false;
                    Aweme item4 = feedStoryHorizontalListPlayerView8.i.getItem(feedStoryHorizontalListPlayerView8.n);
                    FeedStoryHorizontalListPlayerView feedStoryHorizontalListPlayerView9 = this.a;
                    int i7 = feedStoryHorizontalListPlayerView9.n;
                    Aweme aweme6 = feedStoryHorizontalListPlayerView9.l;
                    if (aweme6 != null) {
                        aid5 = aweme6.getAid();
                    } else {
                        aid5 = null;
                    }
                    feedStoryHorizontalListPlayerView8.LJJIZ(new C1075890dzk("on_page_unselected", new C1655110t3y(aid5, item4, i7)), "key_story_event");
                }
                FeedStoryHorizontalListPlayerView feedStoryHorizontalListPlayerView10 = this.a;
                feedStoryHorizontalListPlayerView10.n = i;
                feedStoryHorizontalListPlayerView10.getClass();
                feedStoryHorizontalListPlayerView10.o = feedStoryHorizontalListPlayerView10.LIZJ();
                IFeedViewHolder iFeedViewHolder2 = this.a.o;
                if (iFeedViewHolder2 != null && (feedUGView = iFeedViewHolder2.getFeedUGView()) != null) {
                    feedUGView.LJ();
                }
                FeedStoryHorizontalListPlayerView feedStoryHorizontalListPlayerView11 = this.a;
                feedStoryHorizontalListPlayerView11.j.XV0(feedStoryHorizontalListPlayerView11.n, feedStoryHorizontalListPlayerView11.l);
                Aweme item5 = this.a.i.getItem(i);
                C1658250t92 c1658250t92 = C1658250t92.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onPageSelected:position ");
                sb.append(i);
                sb.append(" wrappedAwemeId ");
                Aweme aweme7 = this.a.l;
                if (aweme7 != null) {
                    aid = aweme7.getAid();
                } else {
                    aid = null;
                }
                sb.append(aid);
                c1658250t92.log(" StoryListPlayerView", StringBuilderCache.release(sb));
                FeedStoryHorizontalListPlayerView feedStoryHorizontalListPlayerView12 = this.a;
                Aweme item6 = feedStoryHorizontalListPlayerView12.i.getItem(i);
                if (!C1659560tB9.LIZIZ(item6, false, feedStoryHorizontalListPlayerView12.o) && (i2 = feedStoryHorizontalListPlayerView12.G) > 0) {
                    feedStoryHorizontalListPlayerView12.C = true;
                    feedStoryHorizontalListPlayerView12.G = i2 - 1;
                    feedStoryHorizontalListPlayerView12.o = null;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(" checkValidViewHolder position: ");
                    sb2.append(i);
                    sb2.append(" awemeType:");
                    if (item6 != null) {
                        numValueOf = Integer.valueOf(item6.getAwemeType());
                    } else {
                        numValueOf = null;
                    }
                    sb2.append(numValueOf);
                    sb2.append(" false");
                    c1658250t92.log(" StoryListPlayerView", StringBuilderCache.release(sb2));
                    feedStoryHorizontalListPlayerView12.i.notifyDataSetChanged();
                } else {
                    IFeedViewHolder iFeedViewHolder3 = this.a.o;
                    if (iFeedViewHolder3 != null && (originalAweme = iFeedViewHolder3.getOriginalAweme()) != null) {
                        aid2 = originalAweme.getAid();
                    } else {
                        aid2 = null;
                    }
                    if (TextUtils.equals(aid2, String.valueOf(i)) && (iFeedViewHolder = this.a.o) != null) {
                        iFeedViewHolder.bind(item5);
                    }
                }
                FeedStoryHorizontalListPlayerView feedStoryHorizontalListPlayerView13 = this.a;
                feedStoryHorizontalListPlayerView13.j.ll1(feedStoryHorizontalListPlayerView13.b.LJ, feedStoryHorizontalListPlayerView13.l, i);
                this.a.LJJIIZI(i, false);
                if (!C21629519e6.LJIILJJIL(item5)) {
                    Aweme aweme8 = this.a.l;
                    if (aweme8 != null) {
                        aid9 = aweme8.getAid();
                    }
                    C1655110t3y c1655110t3y = new C1655110t3y(aid9, item5, i);
                    FeedStoryHorizontalListPlayerView feedStoryHorizontalListPlayerView14 = this.a;
                    c1655110t3y.LIZLLL = i6;
                    c1655110t3y.LJ = z;
                    if (feedStoryHorizontalListPlayerView14.v) {
                        jLIZ = C01IM.LIZ();
                    } else {
                        jLIZ = 0;
                    }
                    c1655110t3y.LJI = jLIZ;
                    this.a.LJJIZ(new C1075890dzk("on_page_selected", c1655110t3y), "key_story_event");
                    if (i6 != i) {
                        this.a.j.Dv0(c1655110t3y);
                    }
                }
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrolled(int i, float f, int i2) {
                FeedStoryHorizontalListPlayerView feedStoryHorizontalListPlayerView = this.a;
                if (feedStoryHorizontalListPlayerView.C && feedStoryHorizontalListPlayerView.n == i && f == 0.0f && i2 == 0) {
                    onPageSelected(i);
                    this.a.C = false;
                } else {
                    if (!feedStoryHorizontalListPlayerView.E) {
                        return;
                    }
                    feedStoryHorizontalListPlayerView.D.setAlpha(Math.abs(f - 0.5f) / 0.5f);
                }
            }
        });
        String str = this.b.LJIIIIZZ;
        if (TextUtils.equals(str, "personal_homepage") || TextUtils.equals(str, "personal_diary")) {
            abstractC1659010tAG.setSwipeOutListener(new InterfaceC1661100tDd() { // from class: X.0t4Q
                @Override // X.InterfaceC1661100tDd
                public final void LIZ() {
                    IPinchViewModel iPinchViewModel = this.LIZ.k;
                    if (iPinchViewModel != null && iPinchViewModel.Eg1()) {
                        return;
                    }
                    Context context2 = this.LIZ.d;
                    if (context2 instanceof Activity) {
                        ((Activity) context2).finish();
                    }
                }

                @Override // X.InterfaceC1661100tDd
                public final void LIZJ() {
                    IPinchViewModel iPinchViewModel = this.LIZ.k;
                    if (iPinchViewModel != null && iPinchViewModel.Eg1()) {
                        return;
                    }
                    Context context2 = this.LIZ.d;
                    if (context2 instanceof Activity) {
                        ((Activity) context2).finish();
                        ((Activity) this.LIZ.d).overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                    }
                }

                @Override // X.InterfaceC1661100tDd
                public final boolean LIZIZ() {
                    IFeedViewHolder iFeedViewHolderLIZJ;
                    C1655810t56 feedFamiliarVM;
                    QLiveData<Integer> qLiveData;
                    Integer value;
                    IPinchViewModel iPinchViewModel = this.LIZ.k;
                    if (iPinchViewModel != null && iPinchViewModel.Eg1()) {
                        return false;
                    }
                    FeedStoryHorizontalListPlayerView feedStoryHorizontalListPlayerView = this.LIZ;
                    if (!C21629519e6.LJJJJI(feedStoryHorizontalListPlayerView.i.getItem(feedStoryHorizontalListPlayerView.n)) || (iFeedViewHolderLIZJ = this.LIZ.LIZJ()) == null || (feedFamiliarVM = iFeedViewHolderLIZJ.getFeedFamiliarVM()) == null || (((qLiveData = feedFamiliarVM.z) == null || (value = qLiveData.getValue()) == null || value.intValue() == 0) && this.LIZ.n == 0)) {
                        return true;
                    }
                    return false;
                }

                @Override // X.InterfaceC1661100tDd
                public final boolean LIZLLL() {
                    IFeedViewHolder iFeedViewHolderLIZJ;
                    C1655810t56 feedFamiliarVM;
                    int iIntValue;
                    int size;
                    List<ImageUrlStruct> list;
                    Integer value;
                    IPinchViewModel iPinchViewModel = this.LIZ.k;
                    if (iPinchViewModel != null && iPinchViewModel.Eg1()) {
                        return false;
                    }
                    FeedStoryHorizontalListPlayerView feedStoryHorizontalListPlayerView = this.LIZ;
                    Aweme item = feedStoryHorizontalListPlayerView.i.getItem(feedStoryHorizontalListPlayerView.n);
                    if (C21629519e6.LJJJJI(item) && (iFeedViewHolderLIZJ = this.LIZ.LIZJ()) != null && (feedFamiliarVM = iFeedViewHolderLIZJ.getFeedFamiliarVM()) != null) {
                        QLiveData<Integer> qLiveData = feedFamiliarVM.z;
                        if (qLiveData != null && (value = qLiveData.getValue()) != null) {
                            iIntValue = value.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        if (item != null && (list = item.images) != null) {
                            size = list.size();
                        } else {
                            size = 0;
                        }
                        if (iIntValue == size - 1) {
                            FeedStoryHorizontalListPlayerView feedStoryHorizontalListPlayerView2 = this.LIZ;
                            if (feedStoryHorizontalListPlayerView2.n != feedStoryHorizontalListPlayerView2.j.o90(feedStoryHorizontalListPlayerView2.l) - 1) {
                                return false;
                            }
                        } else {
                            return false;
                        }
                    }
                    return true;
                }
            });
        }
        abstractC1659010tAG.setScrollInterceptor(new ScrollInterceptor() { // from class: X.0t4S
            @Override // com.ss.android.ugc.aweme.familiar.feed.api.ui.ScrollInterceptor
            public final boolean forbidScrollHorizontally() {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.familiar.feed.api.ui.ScrollInterceptor
            public final boolean interceptLastSlideLeft() {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.familiar.feed.api.ui.ScrollInterceptor
            public final void onInterceptLastSlideLeft() {
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.ss.android.ugc.aweme.familiar.feed.api.ui.ScrollInterceptor, com.bytedance.android.horizon.ui.ScrollInterceptor
            public final boolean interceptSlideLeft() {
                IFeedSlidesPhotosVM feedSlidesPhotosVM;
                C1657820t8L c1657820t8LXZ;
                int size;
                List<ImageUrlStruct> list;
                IPinchViewModel iPinchViewModel = this.LIZ.k;
                if (iPinchViewModel == null || !iPinchViewModel.Eg1()) {
                    return false;
                }
                FeedStoryHorizontalListPlayerView feedStoryHorizontalListPlayerView = this.LIZ;
                Aweme item = feedStoryHorizontalListPlayerView.i.getItem(feedStoryHorizontalListPlayerView.n);
                if (C21629519e6.LJJJJI(item)) {
                    IFeedViewHolder iFeedViewHolderLIZJ = this.LIZ.LIZJ();
                    Integer num = null;
                    if (iFeedViewHolderLIZJ != null && (feedSlidesPhotosVM = iFeedViewHolderLIZJ.getFeedSlidesPhotosVM()) != null && (c1657820t8LXZ = feedSlidesPhotosVM.xZ()) != null && Intrinsics.areEqual(c1657820t8LXZ.getValue(), Boolean.TRUE)) {
                        C1657820t8L c1657820t8LWC = feedSlidesPhotosVM.wC();
                        if (c1657820t8LWC != null) {
                            num = (Integer) c1657820t8LWC.getValue();
                        }
                        if (item != null && (list = item.images) != null) {
                            size = list.size();
                        } else {
                            size = 0;
                        }
                        int i = size - 1;
                        if (num != null && num.intValue() == i) {
                            FeedStoryHorizontalListPlayerView feedStoryHorizontalListPlayerView2 = this.LIZ;
                            if (feedStoryHorizontalListPlayerView2.n == feedStoryHorizontalListPlayerView2.i.R - 1) {
                                return true;
                            }
                            return false;
                        }
                        return false;
                    }
                }
                FeedStoryHorizontalListPlayerView feedStoryHorizontalListPlayerView3 = this.LIZ;
                if (feedStoryHorizontalListPlayerView3.n == feedStoryHorizontalListPlayerView3.i.R - 1) {
                    return true;
                }
                return false;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.ss.android.ugc.aweme.familiar.feed.api.ui.ScrollInterceptor, com.bytedance.android.horizon.ui.ScrollInterceptor
            public final boolean interceptSlideRight() {
                IFeedViewHolder iFeedViewHolderLIZJ;
                IFeedSlidesPhotosVM feedSlidesPhotosVM;
                C1657820t8L c1657820t8LXZ;
                IPinchViewModel iPinchViewModel = this.LIZ.k;
                if (iPinchViewModel == null || !iPinchViewModel.Eg1()) {
                    return false;
                }
                FeedStoryHorizontalListPlayerView feedStoryHorizontalListPlayerView = this.LIZ;
                if (C21629519e6.LJJJJI(feedStoryHorizontalListPlayerView.i.getItem(feedStoryHorizontalListPlayerView.n)) && (iFeedViewHolderLIZJ = this.LIZ.LIZJ()) != null && (feedSlidesPhotosVM = iFeedViewHolderLIZJ.getFeedSlidesPhotosVM()) != null && (c1657820t8LXZ = feedSlidesPhotosVM.xZ()) != null && Intrinsics.areEqual(c1657820t8LXZ.getValue(), Boolean.TRUE)) {
                    Integer num = (Integer) feedSlidesPhotosVM.wC().getValue();
                    if (num != null && num.intValue() == 0 && this.LIZ.n == 0) {
                        return true;
                    }
                    return false;
                }
                if (this.LIZ.n == 0) {
                    return true;
                }
                return false;
            }

            @Override // com.ss.android.ugc.aweme.familiar.feed.api.ui.ScrollInterceptor, com.bytedance.android.horizon.ui.ScrollInterceptor
            public final boolean notInterceptFromActionDown() {
                IFeedViewHolder iFeedViewHolderLIZJ;
                C1655810t56 feedFamiliarVM;
                Integer value;
                int iIntValue;
                int size;
                List<ImageUrlStruct> list;
                FeedStoryHorizontalListPlayerView feedStoryHorizontalListPlayerView = this.LIZ;
                Aweme item = feedStoryHorizontalListPlayerView.i.getItem(feedStoryHorizontalListPlayerView.n);
                if (!PhotosService.LIZIZ.LIZ() || !C21629519e6.LJJJJI(item) || (iFeedViewHolderLIZJ = this.LIZ.LIZJ()) == null || (feedFamiliarVM = iFeedViewHolderLIZJ.getFeedFamiliarVM()) == null) {
                    return false;
                }
                QLiveData<Integer> qLiveData = feedFamiliarVM.z;
                if (qLiveData != null && (value = qLiveData.getValue()) != null && (iIntValue = value.intValue()) != 0) {
                    if (item != null && (list = item.images) != null) {
                        size = list.size();
                    } else {
                        size = 0;
                    }
                    if (iIntValue != size - 1) {
                        return false;
                    }
                }
                return true;
            }

            @Override // com.ss.android.ugc.aweme.familiar.feed.api.ui.ScrollInterceptor, com.bytedance.android.horizon.ui.ScrollInterceptor
            public final void onInterceptSlideLeft() {
                String strLIZIZ;
                IPinchViewModel iPinchViewModel;
                IPinchViewModel iPinchViewModel2;
                C1655420t4T c1655420t4T = (C1655420t4T) PinchPodcastToastSettings.LIZIZ.getValue();
                if (c1655420t4T == null || (strLIZIZ = c1655420t4T.LIZIZ()) == null) {
                    strLIZIZ = PinchPodcastToastSettings.LIZ.LIZIZ();
                }
                if (!TextUtils.isEmpty(strLIZIZ) && (iPinchViewModel2 = this.LIZ.k) != null) {
                    iPinchViewModel2.ft0();
                }
                IPinchViewModel iPinchViewModel3 = this.LIZ.k;
                if (iPinchViewModel3 != null && iPinchViewModel3.Eg1() && (iPinchViewModel = this.LIZ.k) != null) {
                    iPinchViewModel.iH0(new C854520XXj(Boolean.TRUE, "slide"));
                }
            }

            @Override // com.ss.android.ugc.aweme.familiar.feed.api.ui.ScrollInterceptor, com.bytedance.android.horizon.ui.ScrollInterceptor
            public final void onInterceptSlideRight() {
                String strLIZ;
                IPinchViewModel iPinchViewModel;
                IPinchViewModel iPinchViewModel2;
                C1655420t4T c1655420t4T = (C1655420t4T) PinchPodcastToastSettings.LIZIZ.getValue();
                if (c1655420t4T == null || (strLIZ = c1655420t4T.LIZ()) == null) {
                    strLIZ = PinchPodcastToastSettings.LIZ.LIZ();
                }
                if (!TextUtils.isEmpty(strLIZ) && (iPinchViewModel2 = this.LIZ.k) != null) {
                    iPinchViewModel2.ft0();
                }
                IPinchViewModel iPinchViewModel3 = this.LIZ.k;
                if (iPinchViewModel3 != null && iPinchViewModel3.Eg1() && (iPinchViewModel = this.LIZ.k) != null) {
                    iPinchViewModel.iH0(new C854520XXj(Boolean.TRUE, "slide"));
                }
            }
        });
        abstractC1659010tAG.setScroller(c1655620t4n);
        companion.create("story_viewpager").LJ(abstractC1659010tAG);
    }
}
