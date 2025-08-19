package com.ss.android.ugc.aweme.aggregation.ui;

import X.AbstractC2139608Jr;
import X.C01IM;
import X.C1025120cfr;
import X.C1075890dzk;
import X.C1302720jtb;
import X.C1302730jtc;
import X.C1387970m76;
import X.C1655110t3y;
import X.C1655360t4N;
import X.C1655620t4n;
import X.C1655730t4y;
import X.C1655740t4z;
import X.C1655810t56;
import X.C1657850t8O;
import X.C1658250t92;
import X.C1659560tB9;
import X.C1671290tU4;
import X.C1690660tzJ;
import X.C1ISK;
import X.C21629519e6;
import X.InterfaceC1384330m1E;
import X.InterfaceC1654910t3e;
import X.InterfaceC1655340t4L;
import X.InterfaceC1655640t4p;
import X.InterfaceC1655650t4q;
import X.InterfaceC1658650t9g;
import Y.AObjectS170S0100000_33;
import Y.AObjectS87S0200000_33;
import Y.AObserverS263S0100000_33;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.horizon.view.HandyViewPager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aggregation.event.MultiSectionSlideEvent;
import com.ss.android.ugc.aweme.aggregation.presenter.IAggregatedPresenterFactory;
import com.ss.android.ugc.aweme.aggregation.presenter.widget.AggregatedCoverPresenter;
import com.ss.android.ugc.aweme.aggregation.presenter.widget.AggregatedDataPresenter;
import com.ss.android.ugc.aweme.aggregation.presenter.widget.AggregatedGroupPresenter;
import com.ss.android.ugc.aweme.aggregation.presenter.widget.AggregatedSlidePresenter;
import com.ss.android.ugc.aweme.aggregation.presenter.widget.BaseAggregatedPresenter;
import com.ss.android.ugc.aweme.aggregation.ui.FeedAggregatedPlayerView;
import com.ss.android.ugc.aweme.aggregation.ui.adapter.FamiliarStoryListAdapter;
import com.ss.android.ugc.aweme.aggregation.viewholder.BaseAggregatedItemViewHolder;
import com.ss.android.ugc.aweme.aggregation.vm.StoryFeedViewModel;
import com.ss.android.ugc.aweme.back_ground_play.settings.BgPlayWithHaveCopyrightConfig;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.pinch.util.VideoPinchScaleServiceImpl;
import com.ss.android.ugc.aweme.player.base.BasicPlayerViewHolder;
import com.ss.android.ugc.aweme.utils.FpsMonitor;
import com.ss.android.ugc.aweme.utils.FpsMonitorFactory;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ttm.player.MediaPlayer;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.ALambdaS970S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class FeedAggregatedPlayerView implements InterfaceC1655340t4L, InterfaceC1654910t3e {
    public final ViewGroup LIZ;
    public final VideoViewHolderProducerParams LIZIZ;
    public final Function0<InterfaceC1384330m1E> LIZJ;
    public final Context LIZLLL;
    public final FragmentActivity LJ;
    public final View LJFF;
    public final InterfaceC1655640t4p LJI;
    public final C1655620t4n LJII;
    public final FamiliarStoryListAdapter LJIIIIZZ;
    public IFeedViewHolder LJIIIZ;
    public int LJIIJ;
    public final FpsMonitor LJIIJJI;
    public Aweme LJIIL;
    public boolean LJIILIIL;
    public boolean LJIILJJIL;
    public final StoryFeedViewModel LJIILL;
    public IPinchViewModel LJIILLIIL;
    public Fragment LJIIZILJ;
    public FeedItemFragmentVM LJIJ;
    public C1655810t56 LJIJI;
    public C1302730jtc LJIJJ;
    public boolean LJIJJLI;
    public boolean LJIL;
    public boolean LJJ;
    public boolean LJJI;
    public int LJJIFFI;
    public final AggregatedGroupPresenter LJJII;
    public final AObjectS170S0100000_33 LJJIII;
    public Disposable LJJIIJ;

    @Override // X.InterfaceC1655340t4L
    public final Aweme LLILIL() {
        return this.LJIIL;
    }

    @Override // X.InterfaceC1655340t4L
    public final void LLILLL() {
        notifyDataSetChanged();
    }

    @Override // X.InterfaceC1655340t4L
    public final FragmentActivity getActivity() {
        return this.LJ;
    }

    @Override // X.InterfaceC1655340t4L
    public final FamiliarStoryListAdapter getAdapter() {
        return this.LJIIIIZZ;
    }

    @Override // X.InterfaceC1655340t4L
    public final int getCurrentPosition() {
        return this.LJIIJ;
    }

    @Override // X.InterfaceC1655340t4L
    public final Fragment getFragment() {
        return this.LJIIZILJ;
    }

    @Override // X.InterfaceC1655340t4L
    public final IFeedViewHolder getLastSelectedViewHolder() {
        return this.LJIIIZ;
    }

    @Override // X.InterfaceC1655340t4L
    public final View getRootView() {
        return this.LJFF;
    }

    @Override // X.InterfaceC1655340t4L
    public final InterfaceC1655640t4p getViewPager() {
        return this.LJI;
    }

    @Override // X.InterfaceC1655340t4L
    public final Fragment LLILII() {
        return this.LIZIZ.LJ;
    }

    @Override // X.InterfaceC1655340t4L
    public final View LLILL() {
        return this.LIZIZ.LIZ;
    }

    @Override // X.InterfaceC1655340t4L
    public final IFeedViewHolder getCurrentViewHolderP() {
        return getCurrentViewHolder();
    }

    @Override // X.InterfaceC1655340t4L
    public final String getEventType() {
        return this.LIZIZ.LJIIIIZZ;
    }

    @Override // X.InterfaceC1654910t3e
    public final void notifyDataSetChanged() {
        this.LJJII.notifyDataSetChanged();
    }

    @Override // X.InterfaceC1655340t4L
    public final InterfaceC1384330m1E LLJ() {
        return this.LIZJ.invoke();
    }

    public final void LJI() {
        IPinchViewModel iPinchViewModel;
        IPinchViewModel iPinchViewModel2;
        if (VideoPinchScaleServiceImpl.LIZLLL().LIZJ() && (iPinchViewModel = this.LJIILLIIL) != null && iPinchViewModel.Sf0() && (iPinchViewModel2 = this.LJIILLIIL) != null) {
            iPinchViewModel2.vq(TuplesKt.to(Boolean.FALSE, "collection_finish"));
        }
    }

    @Override // X.InterfaceC1654910t3e
    public final void unBind() {
        IPinchViewModel iPinchViewModel;
        C1658250t92 c1658250t92 = C1658250t92.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this);
        sb.append(" unbind called ");
        c1658250t92.log("AggregatedPlayerView", StringBuilderCache.release(sb));
        if (VideoPinchScaleServiceImpl.LIZLLL().LIZJ() && (iPinchViewModel = this.LJIILLIIL) != null) {
            iPinchViewModel.oN0(this.LJJIII);
        }
        this.LJJII.unbind();
        this.LJIIIIZZ.reset();
        C1302730jtc c1302730jtc = this.LJIJJ;
        if (c1302730jtc != null) {
            c1302730jtc.b = null;
        }
    }

    @Override // X.InterfaceC1654910t3e
    /* renamed from: LIZJ, reason: merged with bridge method [inline-methods] */
    public final IFeedViewHolder getCurrentViewHolder() {
        ViewGroup viewGroup;
        Object tag;
        IFeedViewHolder iFeedViewHolder;
        VideoItemParams videoItemParams;
        if (LIZ(this.LJIIJ, this.LJIIIZ)) {
            return this.LJIIIZ;
        }
        Object obj = this.LJI;
        if (!(obj instanceof ViewGroup) || (viewGroup = (ViewGroup) obj) == null) {
            return null;
        }
        for (int childCount = viewGroup.getChildCount() - 1; -1 < childCount; childCount--) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, childCount);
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
            if (LIZ(this.LJIIJ, iFeedViewHolder)) {
                if (iFeedViewHolder != null && (videoItemParams = iFeedViewHolder.getVideoItemParams()) != null) {
                    videoItemParams.selectPosition = this.LJIIJ;
                }
                this.LJIIIZ = iFeedViewHolder;
                return iFeedViewHolder;
            }
        }
        return null;
    }

    @Override // X.InterfaceC1654910t3e
    public final void onDestroyView() {
        ViewGroup viewGroup;
        Object tag;
        IFeedViewHolder iFeedViewHolder;
        IPinchViewModel iPinchViewModel;
        if (VideoPinchScaleServiceImpl.LIZLLL().LIZJ() && (iPinchViewModel = this.LJIILLIIL) != null) {
            iPinchViewModel.oN0(this.LJJIII);
        }
        this.LJJII.onDestroyView();
        Object obj = this.LJI;
        if ((obj instanceof ViewGroup) && (viewGroup = (ViewGroup) obj) != null) {
            for (int childCount = viewGroup.getChildCount() - 1; -1 < childCount; childCount--) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, childCount);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
                    tag = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTag(R.id.iij);
                } else {
                    tag = null;
                }
                if ((tag instanceof IFeedViewHolder) && (iFeedViewHolder = (IFeedViewHolder) tag) != null) {
                    iFeedViewHolder.onDestroyView();
                }
            }
        }
    }

    @Override // X.InterfaceC1655340t4L
    public final void LLILZ(int i) {
        this.LJIIJ = i;
    }

    @Override // X.InterfaceC1655340t4L
    public final void LLILLJJLI(int i) {
        LJFF(i, false, false);
    }

    @Override // X.InterfaceC1655340t4L
    public final void LLIZLLLIL(List<? extends Aweme> list) {
        this.LJIILIIL = true;
        this.LJIIIZ = null;
        this.LJIIIIZZ.setData(list);
    }

    public final boolean LIZIZ(int i) {
        ViewGroup viewGroup;
        Object tag;
        IFeedViewHolder iFeedViewHolder;
        Object obj = this.LJI;
        Integer numValueOf = null;
        if (obj instanceof ViewGroup) {
            viewGroup = (ViewGroup) obj;
        } else {
            viewGroup = null;
        }
        if (viewGroup == null) {
            return true;
        }
        IFeedViewHolder iFeedViewHolder2 = null;
        for (int childCount = viewGroup.getChildCount() - 1; -1 < childCount; childCount--) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, childCount);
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
            if (LIZ(i, iFeedViewHolder)) {
                iFeedViewHolder2 = iFeedViewHolder;
            }
        }
        Aweme item = this.LJIIIIZZ.getItem(i);
        if (C1659560tB9.LIZIZ(item, true, iFeedViewHolder2)) {
            return true;
        }
        this.LJIILIIL = true;
        this.LJIIIZ = null;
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
        c1658250t92.log("AggregatedPlayerView", StringBuilderCache.release(sb));
        this.LJIIIIZZ.notifyDataSetChanged();
        return false;
    }

    @Override // X.InterfaceC1655340t4L
    public final void LLILZLL(int i) {
        int i2;
        try {
            if (BgPlayWithHaveCopyrightConfig.LIZ() && AppMonitor.INSTANCE.isAppBackground()) {
                int i3 = this.LJIIJ;
                if (i3 < 1) {
                    return;
                }
                int i4 = 1;
                while (true) {
                    i2 = i3 - i4;
                    if (!C1671290tU4.LJIIIIZZ(this.LJIILL.hk(i2, this.LJIIL))) {
                        if (i4 != i3) {
                            i4++;
                        } else {
                            i2 = i3;
                            break;
                        }
                    } else {
                        break;
                    }
                }
                if (i2 == i3) {
                    return;
                }
                LJI();
                LJFF(i2, true, true);
                return;
            }
            LJI();
            LJFF(i, true, true);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ag.ui.fee118", "sepre1posp", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.InterfaceC1654910t3e
    public final IFeedViewHolder getViewHolderByAwemeId(String str) {
        ViewGroup viewGroup;
        Object tag;
        IFeedViewHolder iFeedViewHolder;
        String aid;
        Aweme originalAweme;
        String aid2;
        Aweme originalAweme2;
        if (str != null) {
            IFeedViewHolder iFeedViewHolder2 = this.LJIIIZ;
            if (iFeedViewHolder2 != null && (originalAweme2 = iFeedViewHolder2.getOriginalAweme()) != null) {
                aid2 = originalAweme2.getAid();
            } else {
                aid2 = null;
            }
            if (TextUtils.equals(aid2, str)) {
                return this.LJIIIZ;
            }
        }
        Object obj = this.LJI;
        if (!(obj instanceof ViewGroup) || (viewGroup = (ViewGroup) obj) == null) {
            return null;
        }
        for (int childCount = viewGroup.getChildCount() - 1; -1 < childCount; childCount--) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, childCount);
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

    @Override // X.InterfaceC1654910t3e
    public final void LJ(C1025120cfr fragment) {
        QLiveData<Boolean> qLiveData;
        QLiveData<Pair<Integer, Integer>> qLiveData2;
        IPinchViewModel iPinchViewModel;
        QLiveData<C1690660tzJ> qLiveData3;
        QLiveData<Boolean> qLiveData4;
        QLiveData<Boolean> qLiveData5;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.LJIIZILJ = fragment;
        if (fragment.isAdded()) {
            this.LJIJ = (FeedItemFragmentVM) ViewModelProviders.of(fragment, fragment.getFactory()).get(FeedItemFragmentVM.class);
            this.LJIJI = (C1655810t56) ViewModelProviders.of(fragment, fragment.getFactory()).get(C1655810t56.class);
            this.LJIJJ = C1302720jtb.LIZ(fragment);
            if (!this.LJIJJLI) {
                this.LJIJJLI = true;
                this.LJIILLIIL = FeedPinchService.INSTANCE.getPinchViewModel(this.LJ, this.LIZIZ.LJIIIIZZ);
                C1655810t56 c1655810t56 = this.LJIJI;
                if (c1655810t56 != null && (qLiveData5 = c1655810t56.i) != null) {
                    qLiveData5.observe(fragment, new AObserverS263S0100000_33(this, 75));
                }
                C1655810t56 c1655810t562 = this.LJIJI;
                if (c1655810t562 != null && (qLiveData4 = c1655810t562.F) != null) {
                    qLiveData4.observe(fragment, new AObserverS263S0100000_33(this, 76));
                }
                FeedItemFragmentVM feedItemFragmentVM = this.LJIJ;
                if (feedItemFragmentVM != null && (qLiveData3 = feedItemFragmentVM.K4) != null) {
                    qLiveData3.observe(fragment, new AObserverS263S0100000_33(this, 77));
                }
                IPinchViewModel iPinchViewModel2 = this.LJIILLIIL;
                if (iPinchViewModel2 != null) {
                    iPinchViewModel2.TI0(fragment, new AObjectS170S0100000_33(this, 70));
                }
                if (VideoPinchScaleServiceImpl.LIZLLL().LIZJ() && (iPinchViewModel = this.LJIILLIIL) != null) {
                    iPinchViewModel.vv(this.LJJIII);
                }
                C1655810t56 c1655810t563 = this.LJIJI;
                if (c1655810t563 != null && (qLiveData2 = c1655810t563.P) != null) {
                    qLiveData2.observe(fragment, new AObserverS263S0100000_33(this, 78));
                }
                this.LJIILL.C = new ALambdaS970S0100000_33(this, 11);
                C1655810t56 c1655810t564 = this.LJIJI;
                if (c1655810t564 != null && (qLiveData = c1655810t564.E) != null) {
                    qLiveData.observe(fragment, new AObserverS263S0100000_33(this, 79));
                }
                C1302730jtc c1302730jtc = this.LJIJJ;
                if (c1302730jtc != null) {
                    c1302730jtc.a.observe(fragment, new AObjectS170S0100000_33(this, 71));
                }
                this.LJIILL.Qm0(fragment, new AObjectS87S0200000_33(fragment, this, 5));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x015a  */
    @Override // X.InterfaceC1655340t4L
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLILLIZIL(boolean r14) {
        /*
            Method dump skipped, instructions count: 500
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.aggregation.ui.FeedAggregatedPlayerView.LLILLIZIL(boolean):void");
    }

    public final void LIZLLL(int i) {
        boolean z;
        String aid;
        String aid2;
        IFeedViewHolder iFeedViewHolder;
        Aweme originalAweme;
        long jLIZ;
        QArchLiveData<C1075890dzk> qArchLiveData;
        int i2;
        Integer numValueOf;
        BasicPlayerViewHolder basicPlayerViewHolder;
        FeedItemFragmentVM feedItemFragmentVM;
        QLiveData<Integer> qLiveData;
        boolean zLJI;
        boolean z2;
        int i3;
        String str;
        int i4;
        String str2;
        String authorUid;
        int awemeType;
        String aid3;
        String previousPage;
        String aid4;
        int i5;
        IPinchViewModel iPinchViewModel;
        String aid5;
        QArchLiveData<C1075890dzk> qArchLiveData2;
        VideoItemParams videoItemParams;
        FeedParam feedParamLJJ;
        String aid6;
        String authorUid2;
        this.LJJII.onPageSelected(i);
        int i6 = this.LJIIJ;
        if (!this.LJIL && !this.LJJ && !this.LJJI) {
            z = false;
        } else {
            z = true;
        }
        String aid7 = null;
        if (this.LJIIIZ != null) {
            Aweme awemeHk = this.LJIILL.hk(i, this.LJIIL);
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
            Aweme aweme = this.LJIIL;
            if (aweme != null && (authorUid2 = aweme.getAuthorUid()) != null) {
                c1655730t4y.LJ = authorUid2;
            }
            Aweme item = this.LJIIIIZZ.getItem(i);
            if (item != null && (aid6 = item.getAid()) != null) {
                c1655730t4y.LIZLLL = aid6;
            }
            String str3 = this.LIZIZ.LJIIIIZZ;
            if (str3 != null) {
                c1655730t4y.LIZIZ = str3;
            }
            String str4 = "manual_click";
            if (this.LJJI) {
                str = "press_slide";
            } else if (this.LJJ) {
                str = "tab_click";
            } else if (this.LJIL) {
                str = "manual_click";
            } else {
                str = "auto";
            }
            c1655730t4y.LIZJ = str;
            if (awemeHk != null && awemeHk.isStory()) {
                i4 = 1;
            } else {
                i4 = 0;
            }
            c1655730t4y.LJFF = i4;
            C1655740t4z c1655740t4zLIZ = c1655730t4y.LIZ();
            FamiliarFeedService familiarFeedService = FamiliarFeedService.INSTANCE;
            familiarFeedService.getFamiliarFeedStaticsService().LJIIJ(c1655740t4zLIZ);
            Aweme item2 = this.LJIIIIZZ.getItem(i6);
            if (familiarFeedService.isMixWrappedAweme(this.LJIIL)) {
                str2 = "multi_video_slide";
            } else if (i < i6) {
                str2 = "diary_folder_slide_right";
            } else {
                str2 = "diary_folder_slide_left";
            }
            MultiSectionSlideEvent multiSectionSlideEvent = new MultiSectionSlideEvent(str2);
            multiSectionSlideEvent.LJJJJZ = this.LIZIZ.LJIIIIZZ;
            if (this.LJJI) {
                str4 = "press_slide";
            } else if (this.LJJ) {
                str4 = "tab_click";
            } else if (!this.LJIL) {
                str4 = "auto";
            }
            multiSectionSlideEvent.LJJJJZI = str4;
            Aweme aweme2 = this.LJIIL;
            if (aweme2 != null) {
                authorUid = aweme2.getAuthorUid();
            } else {
                authorUid = null;
            }
            multiSectionSlideEvent.LJJJLIIL = authorUid;
            if (item2 != null) {
                awemeType = item2.getAwemeType();
            } else {
                awemeType = 0;
            }
            multiSectionSlideEvent.LJJLI = awemeType;
            multiSectionSlideEvent.LJJL = i;
            multiSectionSlideEvent.LJJJZ = i6;
            if (item2 != null) {
                aid3 = item2.getAid();
            } else {
                aid3 = null;
            }
            multiSectionSlideEvent.LJJJLZIJ = aid3;
            IFeedViewHolder currentViewHolder = getCurrentViewHolder();
            if (currentViewHolder == null || (videoItemParams = currentViewHolder.getVideoItemParams()) == null || (feedParamLJJ = videoItemParams.LJJ()) == null || (previousPage = feedParamLJJ.getPreviousPage()) == null) {
                previousPage = "";
            }
            multiSectionSlideEvent.LJJLIIIJ = previousPage;
            Aweme item3 = this.LJIIIIZZ.getItem(i);
            if (item3 != null) {
                aid4 = item3.getAid();
            } else {
                aid4 = null;
            }
            multiSectionSlideEvent.LJJJLL = aid4;
            IPinchViewModel iPinchViewModel2 = this.LJIILLIIL;
            if (iPinchViewModel2 != null && iPinchViewModel2.Eg1()) {
                i5 = 1;
            } else {
                i5 = 0;
            }
            multiSectionSlideEvent.LJJLIIIIJ = i5;
            multiSectionSlideEvent.post();
            if ((this.LJIL || this.LJJ) && (iPinchViewModel = this.LJIILLIIL) != null) {
                iPinchViewModel.setIsSelectedByGallery(false);
            }
            this.LJJ = false;
            Aweme item4 = this.LJIIIIZZ.getItem(this.LJIIJ);
            int i7 = this.LJIIJ;
            Aweme aweme3 = this.LJIIL;
            if (aweme3 != null) {
                aid5 = aweme3.getAid();
            } else {
                aid5 = null;
            }
            C1075890dzk c1075890dzk = new C1075890dzk("on_page_unselected", new C1655110t3y(aid5, item4, i7));
            C1655810t56 c1655810t56 = this.LJIJI;
            if (c1655810t56 != null && (qArchLiveData2 = c1655810t56.s) != null) {
                qArchLiveData2.postValue(c1075890dzk);
            }
        }
        this.LJIIJ = i;
        IFeedViewHolder currentViewHolder2 = getCurrentViewHolder();
        this.LJIIIZ = currentViewHolder2;
        if ((currentViewHolder2 instanceof BaseAggregatedItemViewHolder) && (basicPlayerViewHolder = (BasicPlayerViewHolder) currentViewHolder2) != null && (feedItemFragmentVM = basicPlayerViewHolder.s) != null && (qLiveData = feedItemFragmentVM.A5) != null) {
            qLiveData.postValue(1);
        }
        this.LJIILL.XV0(this.LJIIJ, this.LJIIL);
        Aweme item5 = this.LJIIIIZZ.getItem(i);
        C1658250t92 c1658250t92 = C1658250t92.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPageSelected:position ");
        sb.append(i);
        sb.append(" wrappedAwemeId ");
        Aweme aweme4 = this.LJIIL;
        if (aweme4 != null) {
            aid = aweme4.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        c1658250t92.log("AggregatedPlayerView", StringBuilderCache.release(sb));
        Aweme item6 = this.LJIIIIZZ.getItem(i);
        if (!C1659560tB9.LIZIZ(item6, true, this.LJIIIZ) && (i2 = this.LJJIFFI) > 0) {
            this.LJIILIIL = true;
            this.LJJIFFI = i2 - 1;
            this.LJIIIZ = null;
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
            c1658250t92.log("AggregatedPlayerView", StringBuilderCache.release(sb2));
            this.LJIIIIZZ.notifyDataSetChanged();
        } else {
            IFeedViewHolder iFeedViewHolder2 = this.LJIIIZ;
            if (iFeedViewHolder2 != null && (originalAweme = iFeedViewHolder2.getOriginalAweme()) != null) {
                aid2 = originalAweme.getAid();
            } else {
                aid2 = null;
            }
            if (TextUtils.equals(aid2, String.valueOf(i)) && (iFeedViewHolder = this.LJIIIZ) != null) {
                iFeedViewHolder.bind(item5);
            }
        }
        this.LJIILL.ll1(this.LIZIZ.LJ, this.LJIIL, i);
        LLILZIL(i, false);
        if (!C21629519e6.LJIILJJIL(item5)) {
            Aweme aweme5 = this.LJIIL;
            if (aweme5 != null) {
                aid7 = aweme5.getAid();
            }
            C1655110t3y c1655110t3y = new C1655110t3y(aid7, item5, i);
            c1655110t3y.LIZLLL = i6;
            c1655110t3y.LJ = z;
            if (this.LJJI) {
                jLIZ = C01IM.LIZ();
            } else {
                jLIZ = 0;
            }
            c1655110t3y.LJI = jLIZ;
            C1075890dzk c1075890dzk2 = new C1075890dzk("on_page_selected", c1655110t3y);
            C1655810t56 c1655810t562 = this.LJIJI;
            if (c1655810t562 != null && (qArchLiveData = c1655810t562.s) != null) {
                qArchLiveData.postValue(c1075890dzk2);
            }
            if (i6 != i) {
                this.LJIILL.Dv0(c1655110t3y);
            }
        }
    }

    public final boolean LIZ(int i, final IFeedViewHolder iFeedViewHolder) {
        final Aweme item;
        String aid;
        if (iFeedViewHolder == null || (item = this.LJIIIIZZ.getItem(i)) == null) {
            return false;
        }
        String aid2 = item.getAid();
        if (aid2 != null && aid2.length() > 4) {
            String aid3 = item.getAid();
            Aweme originalAweme = iFeedViewHolder.getOriginalAweme();
            if (originalAweme != null) {
                aid = originalAweme.getAid();
            } else {
                aid = null;
            }
            if (TextUtils.equals(aid3, aid) && item != iFeedViewHolder.getOriginalAweme()) {
                ThreadUtils.LIZIZ(new Runnable() { // from class: X.07lP
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        iFeedViewHolder.bind(item);
                    }
                });
            }
        }
        if (!Intrinsics.areEqual(item, iFeedViewHolder.getOriginalAweme()) && !C1657850t8O.LJ(i, iFeedViewHolder.getOriginalAweme())) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1654910t3e
    public final void bind(Aweme aweme, int i) {
        if (aweme == null) {
            return;
        }
        this.LJIIL = aweme;
        IPinchViewModel iPinchViewModel = this.LJIILLIIL;
        if (iPinchViewModel != null) {
            iPinchViewModel.ft0();
        }
        this.LJIILL.px(this.LJIIL, false, null);
        this.LJIIIIZZ.Q = this.LJIIL;
        FamiliarFeedService.INSTANCE.getFamiliarStoryService().LIZLLL(false);
        this.LJIIIZ = null;
        this.LJJII.bind();
        if (i == 0) {
            this.LJIILL.AD0(this.LIZIZ.LJ, new AObjectS170S0100000_33(this, 65));
        }
        this.LJIILIIL = true;
        this.LJJIFFI = 3;
        C1302730jtc c1302730jtc = this.LJIJJ;
        if (c1302730jtc != null) {
            c1302730jtc.b = new ALambdaS864S0100000_33(this, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x010b A[PHI: r2
      0x010b: PHI (r2v5 boolean) = (r2v4 boolean), (r2v4 boolean), (r2v8 boolean) binds: [B:56:0x01d7, B:29:0x00e9, B:31:0x00ed] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x010f  */
    @Override // X.InterfaceC1655340t4L
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LLILZIL(int r11, boolean r12) {
        /*
            Method dump skipped, instructions count: 475
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.aggregation.ui.FeedAggregatedPlayerView.LLILZIL(int, boolean):boolean");
    }

    @Override // X.InterfaceC1655340t4L
    public final void LLIZ(int i, int i2, boolean z) {
        QLiveData<C1075890dzk> qLiveData;
        if (i <= i2) {
            return;
        }
        C1075890dzk c1075890dzk = new C1075890dzk("on_total_count_change", new C1387970m76(i, i2, z));
        C1655810t56 c1655810t56 = this.LJIJI;
        if (c1655810t56 != null && (qLiveData = c1655810t56.b) != null) {
            qLiveData.setValue(c1075890dzk);
        }
    }

    @Override // X.InterfaceC1654910t3e
    public final void LJFF(int i, boolean z, boolean z2) {
        int iO90 = this.LJIILL.o90(this.LJIIL);
        if (i >= iO90) {
            this.LJIILL.XV0(iO90 - 1, this.LJIIL);
        } else {
            this.LJIILL.XV0(i, this.LJIIL);
        }
        if (!LIZIZ(i)) {
            this.LJI.LIZ(i, false);
            return;
        }
        C1655620t4n c1655620t4n = this.LJII;
        c1655620t4n.LIZLLL = z2;
        c1655620t4n.LIZ.LIZLLL = z2;
        this.LJI.LIZ(i, z);
        C1658250t92 c1658250t92 = C1658250t92.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("position: ");
        sb.append(i);
        sb.append(' ');
        c1658250t92.log("StoryFeedViewModel", StringBuilderCache.release(sb));
        if (i == 0) {
            this.LJIILL.ll1(this.LIZIZ.LJ, this.LJIIL, i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v29, types: [X.0t4m] */
    public FeedAggregatedPlayerView(ViewGroup container, VideoViewHolderProducerParams params, Function0<? extends InterfaceC1384330m1E> ability) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(ability, "ability");
        this.LIZ = container;
        this.LIZIZ = params;
        this.LIZJ = ability;
        Context context = container.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.LIZLLL = context;
        this.LJ = ObjectExtKt.tryAsFragmentActivity(context);
        C1655620t4n c1655620t4n = new C1655620t4n(context);
        c1655620t4n.LIZIZ = 700;
        this.LJII = c1655620t4n;
        Context context2 = this.LIZLLL;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context2);
        Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
        this.LJIIIIZZ = new FamiliarStoryListAdapter(context2, layoutInflaterFrom, params.LIZJ, params.LIZLLL, params.LJ, params.LJFF, params.LJI, params.LJII, true);
        this.LJIIJJI = FpsMonitorFactory.Companion.create("stories");
        this.LJIILIIL = true;
        Fragment fragment = params.LJ;
        this.LJIILL = C1657850t8O.LIZ(fragment, fragment, params.LJIIIIZZ);
        this.LJJIFFI = 3;
        AggregatedGroupPresenter aggregatedGroupPresenter = new AggregatedGroupPresenter();
        this.LJJII = aggregatedGroupPresenter;
        aggregatedGroupPresenter.LIZJ(new BaseAggregatedPresenter(this) { // from class: X.0t4Z
            public final ViewGroup LJIIIZ;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this);
                Intrinsics.checkNotNullParameter(this, "aggregationContext");
                this.LJIIIZ = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LLILL(), R.id.bh4);
            }

            @Override // com.ss.android.ugc.aweme.aggregation.presenter.widget.BaseAggregatedPresenter, X.InterfaceC1655650t4q
            public final void onPageScrolled(int i, float f, int i2) {
                if (C1655490t4a.LIZIZ(LJIIIIZZ())) {
                    this.LJIIIZ.setAlpha(Math.abs(f - 0.5f) / 0.5f);
                }
            }
        });
        aggregatedGroupPresenter.LIZJ(new AggregatedCoverPresenter(this));
        aggregatedGroupPresenter.LIZJ(new BaseAggregatedPresenter(this) { // from class: X.0t4X
            public final AObjectS87S0200000_33 LJIIIZ;

            @Override // com.ss.android.ugc.aweme.aggregation.presenter.widget.BaseAggregatedPresenter
            public final void LJIIJ() {
                FeedPinchService feedPinchService = FeedPinchService.INSTANCE;
                feedPinchService.getPIPService().obsStoryEvent(LIZJ(), this.LJIIIZ);
                IPinchViewModel pinchViewModel = feedPinchService.getPinchViewModel(LIZJ(), LJI());
                if (pinchViewModel != null) {
                    pinchViewModel.Md0(this.LJIIIZ);
                }
            }

            @Override // com.ss.android.ugc.aweme.aggregation.presenter.widget.BaseAggregatedPresenter, X.InterfaceC1655650t4q
            public final void onDestroyView() {
                FeedPinchService feedPinchService = FeedPinchService.INSTANCE;
                feedPinchService.getPIPService().unObsStoryEvent(LIZJ(), this.LJIIIZ);
                IPinchViewModel pinchViewModel = feedPinchService.getPinchViewModel(LIZJ(), LJI());
                if (pinchViewModel != null) {
                    pinchViewModel.PT0(this.LJIIIZ);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this);
                Intrinsics.checkNotNullParameter(this, "aggregationContext");
                this.LJIIIZ = new AObjectS87S0200000_33(this, this, 4);
            }
        });
        aggregatedGroupPresenter.LIZJ(new AggregatedSlidePresenter(this));
        aggregatedGroupPresenter.LIZJ(new AggregatedDataPresenter(this));
        aggregatedGroupPresenter.LIZJ(new BaseAggregatedPresenter(this) { // from class: X.0t4G
            @Override // com.ss.android.ugc.aweme.aggregation.presenter.widget.BaseAggregatedPresenter, X.InterfaceC1655650t4q
            public final boolean needShow() {
                Aweme awemeLJIIIIZZ = LJIIIIZZ();
                if (C21629519e6.LJIJI(awemeLJIIIIZZ) && C21629519e6.LJIL(LJII().sw(awemeLJIIIIZZ))) {
                    return true;
                }
                return false;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this);
                Intrinsics.checkNotNullParameter(this, "aggregationContext");
            }

            @Override // com.ss.android.ugc.aweme.aggregation.presenter.widget.BaseAggregatedPresenter
            public final void LJIIIZ(Fragment wrappedHolderFragment) {
                QLiveData<C1075890dzk> qLiveData;
                Intrinsics.checkNotNullParameter(wrappedHolderFragment, "wrappedHolderFragment");
                super.LJIIIZ(wrappedHolderFragment);
                C1655810t56 c1655810t56 = this.LJII;
                if (c1655810t56 != null && (qLiveData = c1655810t56.b) != null) {
                    qLiveData.observe(wrappedHolderFragment, new AObserverS263S0100000_33(this, 65));
                }
            }
        });
        aggregatedGroupPresenter.LIZJ(new C1655360t4N(this));
        Set<IAggregatedPresenterFactory> services = ServiceManager.get().getServices(IAggregatedPresenterFactory.class);
        if (services != null) {
            for (IAggregatedPresenterFactory iAggregatedPresenterFactory : services) {
                if (iAggregatedPresenterFactory.meetCondition(this.LIZIZ.LJIIIIZZ)) {
                    aggregatedGroupPresenter.LIZJ(iAggregatedPresenterFactory.createAggregatedPresenter(this));
                }
            }
        }
        Iterator it = ((ArrayList) this.LJJII.LIZ).iterator();
        while (it.hasNext()) {
            InterfaceC1655650t4q interfaceC1655650t4q = (InterfaceC1655650t4q) it.next();
            if (interfaceC1655650t4q.needShow()) {
                interfaceC1655650t4q.LIZIZ();
            }
        }
        View viewInflate = View.inflate(this.LIZLLL, R.layout.__res_0x7f0d10c2, this.LIZ);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.LJFF = viewInflate;
        InterfaceC1655640t4p interfaceC1655640t4p = (InterfaceC1655640t4p) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.y_a_res_0x7f0aa483);
        this.LJI = interfaceC1655640t4p;
        interfaceC1655640t4p.setAdapterM(this.LJIIIIZZ);
        interfaceC1655640t4p.LJFF(new ViewPager.OnPageChangeListener() { // from class: X.0t4m
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i) {
                this.a.LIZLLL(i);
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrollStateChanged(int i) {
                FeedAggregatedPlayerView feedAggregatedPlayerView = this.a;
                feedAggregatedPlayerView.LJJII.onPageScrollStateChanged(i);
                feedAggregatedPlayerView.LJIILL.G.setValue(Integer.valueOf(i));
                IFeedViewHolder currentViewHolder = feedAggregatedPlayerView.getCurrentViewHolder();
                if (i != 0) {
                    if (i != 1 && i != 2) {
                        feedAggregatedPlayerView.LJIIJJI.start();
                        return;
                    }
                    if (currentViewHolder != null) {
                        currentViewHolder.tryStopAnimationWhenScrollStart();
                    }
                    if (i != 1) {
                        return;
                    }
                    feedAggregatedPlayerView.LJIL = true;
                    feedAggregatedPlayerView.LJIIJJI.start();
                    return;
                }
                if (currentViewHolder != null) {
                    currentViewHolder.tryStartAnimationWhenScrolledIdle(i);
                }
                feedAggregatedPlayerView.LJII.LIZ.LIZ = 0;
                feedAggregatedPlayerView.LJIL = false;
                feedAggregatedPlayerView.LJIIJJI.stop();
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrolled(int i, float f, int i2) {
                FeedAggregatedPlayerView feedAggregatedPlayerView = this.a;
                feedAggregatedPlayerView.LJJII.onPageScrolled(i, f, i2);
                if (feedAggregatedPlayerView.LJIILIIL && feedAggregatedPlayerView.LJIIJ == i && f == 0.0f && i2 == 0) {
                    feedAggregatedPlayerView.LIZLLL(i);
                    feedAggregatedPlayerView.LJIILIIL = false;
                }
            }
        });
        FamiliarStoryListAdapter familiarStoryListAdapter = this.LJIIIIZZ;
        ALambdaS917S0100000_33 aLambdaS917S0100000_33 = new ALambdaS917S0100000_33(this, 153);
        familiarStoryListAdapter.getClass();
        familiarStoryListAdapter.S = aLambdaS917S0100000_33;
        interfaceC1655640t4p.setScrollerM(this.LJII);
        if (interfaceC1655640t4p instanceof HandyViewPager) {
            FpsMonitorFactory.Companion.create("story_viewpager").LJ((HandyViewPager) interfaceC1655640t4p);
        } else if (interfaceC1655640t4p instanceof VerticalViewPager) {
            FpsMonitorFactory.Companion.create("story_viewpager").LIZIZ((AbstractC2139608Jr) interfaceC1655640t4p);
        }
        this.LJJII.init();
        this.LJJIII = new AObjectS170S0100000_33(this, 66);
    }
}
