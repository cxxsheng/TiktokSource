package com.ss.android.ugc.aweme.hotspot;

import X.C0QWN;
import X.C1024360ced;
import X.C1077980e37;
import X.C1319610kKq;
import X.C1319870kLG;
import X.C1320070kLa;
import X.C1320190kLm;
import X.C1655106Ti;
import X.C2002107m4;
import X.C21629419e5;
import X.C21629519e6;
import X.C546120LNf;
import X.C871930Y2i;
import X.InterfaceC1320150kLi;
import Y.AObjectS144S0100000_4;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.model.HotSearchItem;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.hotspot.utils.HotSpotPageState;
import com.ss.android.ugc.aweme.hotspot.viewmodel.HotSpotMainViewModel;
import com.ss.android.ugc.aweme.hotspot.viewmodel.HotSpotUtils;
import com.ss.android.ugc.aweme.jingxuan.core.experiment.JxVideoHolderLeftAdapterExp;
import com.ss.android.ugc.aweme.search.model.HotSpotParam;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes22.dex */
public final class HotSpotDetailFragmentPanel extends C546120LNf implements InterfaceC1320150kLi {
    public AwemeNavigator C2;
    public boolean C3;
    public C1319610kKq G2;
    public final boolean G3;
    public final Lazy H2;
    public List<Object> P2;
    public final Map<String, Long> T2;
    public int V2;
    public boolean o3;

    @Override // X.C0LMC
    public final boolean LLLFF() {
        return true;
    }

    @Override // X.C0LMC
    public final void LLLZLZ(int i) {
    }

    @Override // X.C546120LNf, X.C0LMC, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel, X.InterfaceC20053613Rr
    public /* bridge */ /* synthetic */ void onLogInfoEvent(long j, long j2, String str) {
        C1024360ced.LIZ(this, j, j2, str);
    }

    @Override // X.C0LMC, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, X.AbstractC1979207iN
    public final void initPanel() {
        super.initPanel();
    }

    @Override // X.C0LMC, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final boolean checkIfShouldNotResumePlay() {
        if (!super.checkIfShouldNotResumePlay() && !this.o3) {
            return false;
        }
        return true;
    }

    @Override // X.C0LMC, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final void onPageSelected() {
        adaptation("onPageSelected");
        super.onPageSelected();
    }

    public final HotSpotParam u() {
        return (HotSpotParam) this.H2.getValue();
    }

    public final HotSpotDetailPageFragment w() {
        Fragment fragment = getFragment();
        if (fragment instanceof HotSpotDetailPageFragment) {
            return (HotSpotDetailPageFragment) fragment;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final boolean isTwoRefreshResult() {
        HotSpotDetailPageFragment hotSpotDetailPageFragmentW;
        C1320070kLa fopViewModel;
        if (!this.param.isHotSpotSyncPlayer() || !this.mFullFeedRefresh || (hotSpotDetailPageFragmentW = w()) == null || (fopViewModel = hotSpotDetailPageFragmentW.getFopViewModel()) == null || !fopViewModel.b) {
            return false;
        }
        return true;
    }

    @Override // X.C0LMC
    public final boolean LLLZIL() {
        boolean zAreEqual;
        MutableLiveData<HotSearchItem> mutableLiveData;
        HotSearchItem value;
        MutableLiveData<Boolean> mutableLiveData2;
        C1319610kKq c1319610kKq = this.G2;
        if (c1319610kKq != null && (mutableLiveData2 = c1319610kKq.h) != null) {
            zAreEqual = Intrinsics.areEqual(mutableLiveData2.getValue(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        if (zAreEqual) {
            return true;
        }
        C1319610kKq c1319610kKq2 = this.G2;
        if (c1319610kKq2 == null || (mutableLiveData = c1319610kKq2.w) == null || (value = mutableLiveData.getValue()) == null || value.getTimeLineItemType() != 0) {
            return false;
        }
        return true;
    }

    @Override // X.C546120LNf, X.C0LMC
    public final void g() {
        HotSpotDetailPageFragment hotSpotDetailPageFragmentW;
        HotSpotMainViewModel mainViewModel;
        MutableLiveData<Integer> mutableLiveData;
        Integer value;
        C1319610kKq c1319610kKq = this.G2;
        if ((c1319610kKq != null && (mutableLiveData = c1319610kKq.d) != null && (value = mutableLiveData.getValue()) != null && value.intValue() == 1) || ((hotSpotDetailPageFragmentW = w()) != null && (mainViewModel = hotSpotDetailPageFragmentW.getMainViewModel()) != null && mainViewModel.C)) {
            LLLZI(true);
        } else {
            LLLZI(false);
        }
    }

    public final HotSpotMainViewModel v() {
        FragmentActivity activity;
        HotSpotMainViewModel hotSpotMainViewModel;
        Object obj = this.mViewModel;
        if ((obj instanceof HotSpotMainViewModel) && (hotSpotMainViewModel = (HotSpotMainViewModel) obj) != null) {
            return hotSpotMainViewModel;
        }
        Fragment fragment = getFragment();
        if (fragment != null && (activity = fragment.getActivity()) != null) {
            return (HotSpotMainViewModel) ViewModelProviders.of(activity).get(HotSpotMainViewModel.class);
        }
        return new HotSpotMainViewModel();
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final boolean isLiveMixAdaptEnable() {
        MutableLiveData<Boolean> mutableLiveData;
        HotSpotMainViewModel mainViewModel;
        if (JxVideoHolderLeftAdapterExp.LIZ(8, this.param.getEventType(), this.param.getTabName(), this.param.getGdLabel())) {
            return false;
        }
        HotSpotDetailPageFragment hotSpotDetailPageFragmentW = w();
        if (hotSpotDetailPageFragmentW != null && (mainViewModel = hotSpotDetailPageFragmentW.getMainViewModel()) != null && mainViewModel.C) {
            return true;
        }
        C1319610kKq c1319610kKq = this.G2;
        if (c1319610kKq == null || (mutableLiveData = c1319610kKq.h) == null || !Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE)) {
            return false;
        }
        return true;
    }

    @Override // X.C0LMC
    public final void LLLLLJLJLL() {
        String hotSpot;
        String parentHotSpot;
        int iNextIndex;
        String hotSpot2;
        String parentHotSpot2;
        MutableLiveData<Boolean> mutableLiveData;
        C1319610kKq c1319610kKq = this.G2;
        int i = 0;
        if (c1319610kKq != null && (mutableLiveData = c1319610kKq.h) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE)) {
            return;
        }
        String str = HotSpotUtils.LIZ;
        int iLIZJ = HotSpotUtils.LIZJ(getAweme(), LLLJL());
        if (v().f10431t) {
            C1319870kLG c1319870kLG = v().y;
            Aweme aweme = getAweme();
            if (aweme != null) {
                hotSpot = aweme.getHotSpot();
            } else {
                hotSpot = null;
            }
            Aweme aweme2 = getAweme();
            if (aweme2 != null) {
                parentHotSpot = aweme2.getParentHotSpot();
            } else {
                parentHotSpot = null;
            }
            if (c1319870kLG.LIZ(hotSpot, parentHotSpot)) {
                int i2 = this.V2;
                List<Aweme> listLLLJL = LLLJL();
                Aweme aweme3 = getAweme();
                if (aweme3 != null && listLLLJL != null) {
                    int iLIZLLL = HotSpotUtils.LIZLLL(aweme3, listLLLJL);
                    ListIterator<Aweme> listIterator = listLLLJL.listIterator(listLLLJL.size());
                    while (true) {
                        if (listIterator.hasPrevious()) {
                            Aweme awemePrevious = listIterator.previous();
                            if (awemePrevious != null) {
                                hotSpot2 = awemePrevious.getHotSpot();
                            } else {
                                hotSpot2 = null;
                            }
                            if (TextUtils.equals(hotSpot2, aweme3.getHotSpot())) {
                                if (awemePrevious != null) {
                                    parentHotSpot2 = awemePrevious.getParentHotSpot();
                                } else {
                                    parentHotSpot2 = null;
                                }
                                if (TextUtils.equals(parentHotSpot2, aweme3.getParentHotSpot())) {
                                    iNextIndex = listIterator.nextIndex();
                                    break;
                                }
                            }
                        } else {
                            iNextIndex = -1;
                            break;
                        }
                    }
                    i = iNextIndex - iLIZLLL;
                }
                iLIZJ = (i2 - i) - 1;
            }
        }
        C1319610kKq c1319610kKq2 = this.G2;
        if (c1319610kKq2 != null) {
            C0QWN.LIZ(c1319610kKq2.u, new Pair(Integer.valueOf(this.V2), Integer.valueOf(iLIZJ)));
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final boolean canPlayOnVideoReady(Aweme aweme) {
        return !this.o3;
    }

    @Override // X.C0LMC
    public final void LLLZL(Aweme aweme) {
        C2002107m4.cl1((FragmentActivity) getActivity(), aweme);
    }

    @Override // X.C0LMC, X.C0XH9
    public final void showLoadError(Exception exc) {
        super.showLoadError(exc);
        EnsureManager.ensureNotReachHere(exc, "hot_spot_video_list_load_error");
    }

    @Override // X.C0LMC, X.C0XH9
    public final void showLoadMoreError(Exception exc) {
        super.showLoadMoreError(exc);
        EnsureManager.ensureNotReachHere(exc, "hot_spot_video_list_load_more_error");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HotSpotDetailFragmentPanel(FeedParam feedParam) {
        super(feedParam);
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        this.H2 = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 587));
        this.T2 = new LinkedHashMap();
        this.G3 = true;
    }

    @Override // X.C0LMC, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public void onVideoPlayerEvent(C871930Y2i c871930Y2i) {
        super.onVideoPlayerEvent(c871930Y2i);
        if (this.G3 && c871930Y2i != null) {
            if (c871930Y2i.LIZJ == 5 || c871930Y2i.LIZJ == 3) {
                C1077980e37.LIZ(HotSpotPageState.FIRST_FRAME, true);
            }
        }
    }

    @Override // X.C0LMC, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final void handleVideoEvent(C21629419e5 c21629419e5) throws JSONException {
        C1319610kKq c1319610kKq;
        super.handleVideoEvent(c21629419e5);
        int i = c21629419e5.LIZ;
        if (i != 50) {
            if (i == 59 && (c1319610kKq = this.G2) != null) {
                c1319610kKq.Yk1(c21629419e5.LJIJ);
                return;
            }
            return;
        }
        C1319610kKq c1319610kKq2 = this.G2;
        if (c1319610kKq2 == null) {
            return;
        }
        Object obj = c21629419e5.LIZIZ;
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Boolean");
        c1319610kKq2.g.setValue(Boolean.valueOf(((Boolean) obj).booleanValue()));
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel
    public final void preparePlay(String str) {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Map mapLJ = C1320190kLm.LJ(context, true);
        mapLJ.put("action_type", LiveAudienceAvatarConfig.DEFAULT);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("trending_video_request", (Map<String, String>) mapLJ, "com.ss.android.ugc.aweme.hotspot.HotSpotDetailFragmentPanel", "com.ss.android.ugc.aweme.hotspot.HotSpotDetailFragmentPanel", "preparePlay", "(Ljava/lang/String;)V", "0");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x007a  */
    @Override // X.C0LMC
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.ss.android.ugc.aweme.feed.model.Aweme> LLLLLIL(X.AbstractC1023460cdB<?, ?> r10) {
        /*
            r9 = this;
            java.util.List<com.ss.android.ugc.aweme.feed.model.Aweme> r2 = X.C1321460kNp.LIZJ
            com.ss.android.ugc.aweme.search.model.HotSpotParam r0 = r9.u()
            boolean r0 = X.C786970UnE.LIZ(r0)
            r5 = 0
            if (r0 == 0) goto L81
            java.util.List<com.ss.android.ugc.aweme.feed.model.Aweme> r2 = X.C1321460kNp.LIZJ
            com.ss.android.ugc.aweme.search.model.HotSpotParam r0 = r9.u()
            com.ss.android.ugc.aweme.search.model.HotSearchAwemeListModel r1 = r0.getHotSearchListModel()
            if (r1 == 0) goto L24
            com.ss.android.ugc.aweme.search.model.HotSpotParam r0 = r9.u()
            java.lang.String r0 = r0.getCardKey()
            r1.addHeadData(r0, r2)
        L24:
            java.util.List<com.ss.android.ugc.aweme.feed.model.Aweme> r0 = X.C1321460kNp.LIZJ
            if (r0 != r2) goto L2a
            X.C1321460kNp.LIZJ = r5
        L2a:
            com.ss.android.ugc.aweme.search.model.HotSpotParam r0 = r9.u()
            com.ss.android.ugc.aweme.search.model.HotSearchAwemeListModel r6 = r0.getHotSearchListModel()
            if (r6 == 0) goto Ld7
            com.ss.android.ugc.aweme.search.model.HotSpotParam r0 = r9.u()
            java.lang.String r2 = r0.getCardKey()
            com.ss.android.ugc.aweme.search.model.HotSpotParam r0 = r9.u()
            java.util.List r1 = r0.getDataSource()
            java.lang.String r0 = "getDataSource(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.util.List r2 = r6.getInitList(r2, r1)
        L4d:
            com.ss.android.ugc.aweme.search.model.HotSpotParam r0 = r9.u()
            boolean r0 = r0.isNeedResetSearchLynxCache()
            if (r0 == 0) goto L81
            X.1IUN r4 = X.C1IUN.LIZJ
            com.ss.android.ugc.aweme.search.model.HotSpotParam r0 = r9.u()
            java.lang.String r0 = r0.getSessionId()
            int r3 = X.C1320290kLw.LIZIZ(r0)
            if (r6 == 0) goto L7a
            com.ss.android.ugc.aweme.search.model.HotSpotParam r0 = r9.u()
            java.lang.String r1 = r0.getSessionId()
            java.lang.String r0 = "getSessionId(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.util.List r0 = r6.getSearchInitCacheList(r1)
            if (r0 != 0) goto L7e
        L7a:
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
        L7e:
            r4.LLLLII(r3, r0)
        L81:
            r4 = 1
            if (r2 == 0) goto Lfa
            boolean r0 = r2.isEmpty()
            if (r0 != 0) goto Lfa
            com.ss.android.ugc.aweme.feed.param.FeedParam r8 = r9.param
            java.lang.String r0 = "param"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r8, r0)
            android.app.Activity r1 = r9.getActivity()
            java.lang.String r0 = "getActivity(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.String r0 = "shareAwemes"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            com.ss.android.ugc.aweme.awemeservice.api.IAwemeService r7 = com.ss.android.ugc.aweme.awemeservice.AwemeService.LJIJI()
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r6 = r2.iterator()
        Lac:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto Lda
            java.lang.Object r2 = r6.next()
            com.ss.android.ugc.aweme.feed.model.Aweme r2 = (com.ss.android.ugc.aweme.feed.model.Aweme) r2
            java.lang.String r0 = r8.getHotSearch()
            r2.setHotSpot(r0)
            java.lang.String r1 = r2.getHotSpot()
            java.lang.String r0 = ""
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.LJIIIZ(r2, r1, r0)
            if (r0 == 0) goto Lce
            r3.add(r0)
        Lce:
            com.ss.android.ugc.aweme.hotspot.data.HotSpotRepo r0 = X.C1119650f8K.LIZ
            r0.getClass()
            com.ss.android.ugc.aweme.hotspot.data.HotSpotRepo.LJ(r2)
            goto Lac
        Ld7:
            r2 = r5
            goto L4d
        Lda:
            java.util.Iterator r2 = r3.iterator()
        Lde:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto Lf2
            java.lang.Object r1 = r2.next()
            r0 = r1
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = (com.ss.android.ugc.aweme.feed.model.Aweme) r0
            int r0 = r0.getAwemeType()
            if (r0 != 0) goto Lde
            r5 = r1
        Lf2:
            com.ss.android.ugc.aweme.feed.model.Aweme r5 = (com.ss.android.ugc.aweme.feed.model.Aweme) r5
            if (r5 == 0) goto Lf9
            r5.setFirstVideoInSpot(r4)
        Lf9:
            return r3
        Lfa:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.hotspot.HotSpotDetailFragmentPanel.LLLLLIL(X.0cdB):java.util.List");
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00ea  */
    @Override // X.C0LMC
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LLLLIILLL(java.util.List<com.ss.android.ugc.aweme.feed.model.Aweme> r9) {
        /*
            Method dump skipped, instructions count: 329
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.hotspot.HotSpotDetailFragmentPanel.LLLLIILLL(java.util.List):int");
    }

    @Override // X.C0LMC, X.C0XH9
    public final void onLoadMoreResult(List<Aweme> list, boolean z) {
        this.P2 = list;
        super.onLoadMoreResult(list, z);
        boolean z2 = v().F;
        if ((v().f10431t && !v().f10430m) || z2) {
            List<Aweme> items = this.mAdapter.getItems();
            int iLLLLIILLL = LLLLIILLL(items);
            if (iLLLLIILLL != -1 && iLLLLIILLL < this.mAdapter.getCount()) {
                this.mViewPager.LJJIL(iLLLLIILLL, false);
                LLLZL(items.get(iLLLLIILLL));
            }
            if (z2) {
                v().getClass();
            }
        }
        DmtStatusView statusViewSafely = getStatusViewSafely(false);
        Intrinsics.checkNotNullExpressionValue(statusViewSafely, "getStatusViewSafely(...)");
        statusViewSafely.reset();
        HotSpotDetailPageFragment hotSpotDetailPageFragmentW = w();
        if (hotSpotDetailPageFragmentW != null) {
            hotSpotDetailPageFragmentW.rW();
        }
    }

    @Override // X.C0LMC, X.C0XH9
    public final void onRefreshResult(List<Object> list, boolean z) throws NumberFormatException {
        Integer numValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRefreshResult() called with: list = [");
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append("], hasMore = [");
        sb.append(z);
        sb.append(']');
        StringBuilderCache.release(sb);
        this.P2 = list;
        if (!z) {
            this.mLoadMoreLayout.LJIIJJI();
        } else {
            this.mLoadMoreLayout.LJIIIZ();
        }
        super.onRefreshResult(list, z);
        LLZLI();
        this.mRefreshLayout.setRefreshing(false);
        HotSpotDetailPageFragment hotSpotDetailPageFragmentW = w();
        if (hotSpotDetailPageFragmentW != null) {
            hotSpotDetailPageFragmentW.rW();
        }
    }

    @Override // X.C0LMC, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, X.AbstractC1979207iN, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onViewCreated(View view, Bundle bundle) throws Throwable {
        MutableLiveData<Boolean> mutableLiveData;
        MutableLiveData mutableLiveData2;
        super.onViewCreated(view, bundle);
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.C2 = new AwemeNavigator(context);
        Context context2 = getContext();
        Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        this.G2 = (C1319610kKq) ViewModelProviders.of((FragmentActivity) context2).get(C1319610kKq.class);
        Context context3 = getContext();
        Intrinsics.checkNotNull(context3, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        C1655106Ti c1655106Ti = (C1655106Ti) ViewModelProviders.of((FragmentActivity) context3).get(C1655106Ti.class);
        if (c1655106Ti != null && (mutableLiveData2 = c1655106Ti.b) != null) {
            Context context4 = getContext();
            Intrinsics.checkNotNull(context4, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
            mutableLiveData2.observe((ComponentActivity) context4, new AObjectS144S0100000_4((Object) this, 80));
        }
        C1319610kKq c1319610kKq = this.G2;
        if (c1319610kKq != null && (mutableLiveData = c1319610kKq.f3162t) != null) {
            Context context5 = getContext();
            Intrinsics.checkNotNull(context5, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
            mutableLiveData.observe((ComponentActivity) context5, new AObjectS144S0100000_4((Object) this, 81));
        }
        this.mLoadMoreLayout.setCheckChildCanScroll(true);
    }

    @Override // X.InterfaceC1320150kLi
    public final void LJJJLL(String str, String str2, String str3) {
        AwemeNavigator awemeNavigator = this.C2;
        if (awemeNavigator != null) {
            awemeNavigator.LJ = str;
            awemeNavigator.LIZLLL = str2;
            awemeNavigator.LJFF = str3;
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final void mobScroll(boolean z, Aweme aweme, Aweme aweme2) {
        String str;
        String hotSpot;
        Object obj;
        Object obj2;
        long jLongValue;
        super.mobScroll(z, aweme, aweme2);
        if (aweme != null) {
            Long l = (Long) ((LinkedHashMap) this.T2).get(aweme.getAid());
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
            if (System.currentTimeMillis() - jLongValue < 1500) {
                return;
            }
        }
        if (TextUtils.equals(this.param.getEventType(), "homepage_fresh_topic")) {
            return;
        }
        Context context = getContext();
        Intrinsics.checkNotNull(context);
        Map mapLJ = C1320190kLm.LJ(context, false);
        if (z) {
            str = "down";
        } else {
            str = "up";
        }
        mapLJ.put("slide_way_up", str);
        String hotSpot2 = null;
        if (aweme != null) {
            hotSpot = aweme.getHotSpot();
        } else {
            hotSpot = null;
        }
        if (aweme2 != null) {
            hotSpot2 = aweme2.getHotSpot();
        }
        String str2 = "0";
        if (TextUtils.equals(hotSpot, hotSpot2)) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        mapLJ.put("is_new_topic", obj);
        if (aweme != null) {
            if (!C21629519e6.LJJJJLI(aweme)) {
                obj2 = "0";
            } else {
                obj2 = ProfileManager.VERSION;
            }
            mapLJ.put("is_rising_topic", obj2);
            if (aweme.isLive()) {
                str2 = ProfileManager.VERSION;
            }
            mapLJ.put("is_live", str2);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("trending_page_slide", (Map<String, String>) mapLJ, "com.ss.android.ugc.aweme.hotspot.HotSpotDetailFragmentPanel", "com.ss.android.ugc.aweme.hotspot.HotSpotDetailFragmentPanel", "mobScroll", "(ZLcom/ss/android/ugc/aweme/feed/model/Aweme;Lcom/ss/android/ugc/aweme/feed/model/Aweme;)V", "0");
    }
}
