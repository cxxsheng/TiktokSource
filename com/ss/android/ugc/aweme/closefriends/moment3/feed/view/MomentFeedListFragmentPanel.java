package com.ss.android.ugc.aweme.closefriends.moment3.feed.view;

import X.AbstractC1023460cdB;
import X.C1024360ced;
import X.C1050920dLT;
import X.C1231970i3U;
import X.C1232420i4D;
import X.C1402540mUb;
import X.C1402880mV9;
import X.C1405310mZ4;
import X.C1654410t2q;
import X.C21629419e5;
import X.InterfaceC1313910kBe;
import X.InterfaceC1400690mRc;
import X.InterfaceC1403330mVs;
import X.InterfaceC1403350mVu;
import X.InterfaceC1403940mWr;
import X.InterfaceC1404590mXu;
import X.InterfaceC1659530tB6;
import X.InterfaceC1659850tBc;
import X.InterfaceC1674350tZ0;
import X.InterfaceC1971307h6;
import X.InterfaceC2238708j8;
import X.InterfaceC928600aAB;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.closefriends.moment3.container.route.MomentFeedPageParam;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter;
import com.ss.android.ugc.aweme.feed.adapter.FeedRecallHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.BaseFeedPageParams;
import com.ss.android.ugc.aweme.feed.plato.core.FeedComponentsRoot;
import com.ss.android.ugc.aweme.feed.widget.FeedSwipeRefreshLayout;
import com.ss.android.ugc.aweme.feed.widget.LoadMoreFrameLayout;
import com.ss.android.ugc.aweme.gateway.TabRouteConfig;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class MomentFeedListFragmentPanel extends C1231970i3U implements InterfaceC1403940mWr {
    public final Function0<InterfaceC1404590mXu> b2;
    public final C1405310mZ4 g2;
    public final List<InterfaceC1403350mVu> p2;
    public final Lazy u2;

    @Override // X.C1231970i3U
    public final void LLLILZ(String str) {
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final boolean isAllowFeedRecall() {
        return false;
    }

    @Override // X.C1231970i3U, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final boolean isUnderMainTab() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final boolean needDoAdaptation() {
        return false;
    }

    @Override // X.C1231970i3U
    public void onBlockUserBaseEvent(C1232420i4D c1232420i4D) {
    }

    @Override // X.C1231970i3U, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final void onBlockUserEvent(C1050920dLT c1050920dLT) {
    }

    @Override // X.C1231970i3U, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel, X.InterfaceC20053613Rr
    public /* bridge */ /* synthetic */ void onLogInfoEvent(long j, long j2, String str) {
        C1024360ced.LIZ(this, j, j2, str);
    }

    @Override // X.C1231970i3U, X.C0XH9
    public final void showLoading() {
    }

    @Override // X.C1231970i3U, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final void onPageSelected() {
        super.onPageSelected();
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final void handleTopAndBottomSpace() {
        this.mTopSpace.setVisibility(8);
        this.mBottomSpace.setVisibility(8);
    }

    @Override // X.C1231970i3U, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onDestroy() {
        FeedRecallHelper feedRecallHelper = FeedRecallHelper.LIZ;
        C1405310mZ4 c1405310mZ4 = this.g2;
        feedRecallHelper.getClass();
        FeedRecallHelper.LJIIIZ(c1405310mZ4);
        super.onDestroy();
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final void onCurrentPageDataChanged() {
        super.onCurrentPageDataChanged();
        Iterator it = LLLZLZ(InterfaceC1403330mVs.class).iterator();
        while (it.hasNext()) {
            ((InterfaceC1403330mVs) it.next()).LJLI(this.mCurrentPosition);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onDetach() {
        super.onDetach();
        feedMobContext().LJIILIIL((InterfaceC1659850tBc) this.u2.getValue());
    }

    @Override // X.C1231970i3U, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final boolean checkIfShouldNotResumePlay() {
        if (!super.checkIfShouldNotResumePlay()) {
            List listLLLZLZ = LLLZLZ(InterfaceC1674350tZ0.class);
            if (!listLLLZLZ.isEmpty()) {
                Iterator it = listLLLZLZ.iterator();
                while (it.hasNext()) {
                    if (((InterfaceC1674350tZ0) it.next()).checkIfShouldNotResumePlay()) {
                    }
                }
                return false;
            }
            return false;
        }
        return true;
    }

    @Override // X.C1231970i3U, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final void checkLoadMore() {
        List<InterfaceC1400690mRc> value;
        InterfaceC1400690mRc interfaceC1400690mRc;
        super.checkLoadMore();
        C1402880mV9 c1402880mV9LJJLI = this.b2.invoke().LJJLI();
        if (c1402880mV9LJJLI != null) {
            List<InterfaceC1400690mRc> value2 = c1402880mV9LJJLI.k.getValue();
            if ((value2 == null || value2.size() <= 5) && (value = c1402880mV9LJJLI.k.getValue()) != null && (interfaceC1400690mRc = (InterfaceC1400690mRc) CollectionsKt___CollectionsKt.lastOrNull((List) value)) != null && C1402540mUb.LIZJ(interfaceC1400690mRc)) {
                this.mCheckLoadMoreListener.VE();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final FeedComponentsRoot creatFeedComponentsRoot(boolean z) {
        FeedComponentsRoot feedComponentsRootCreatFeedComponentsRoot = super.creatFeedComponentsRoot(z);
        feedComponentsRootCreatFeedComponentsRoot.p = AFLambdaS353S0000000_1.get$arr$(101);
        return feedComponentsRootCreatFeedComponentsRoot;
    }

    @Override // X.C1231970i3U, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final void handleVideoEvent(C21629419e5 c21629419e5) {
        super.handleVideoEvent(c21629419e5);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleVideoEvent ");
        sb.append(Integer.valueOf(c21629419e5.LIZ));
        StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC1403940mWr
    public final <T extends InterfaceC1403350mVu> T LJLLLL(Class<T> clazz) {
        Object next;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Iterator it = ((ArrayList) this.p2).iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (clazz.isAssignableFrom(next.getClass())) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof InterfaceC1403350mVu)) {
            return null;
        }
        return (T) next;
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, X.InterfaceC1023630cdS
    public final void onItemChanged(int i) {
        AbstractC1023460cdB abstractC1023460cdB;
        List items;
        Aweme aweme;
        if (isViewValid() && this.mViewPager != null) {
            Object obj = this.mViewModel;
            if ((obj instanceof AbstractC1023460cdB) && (abstractC1023460cdB = (AbstractC1023460cdB) obj) != null && (items = abstractC1023460cdB.getItems()) != null && (aweme = (Aweme) items.get(i)) != null) {
                this.mAdapter.LJJJJI(i);
                AbstractFeedAdapter abstractFeedAdapter = this.mAdapter;
                abstractFeedAdapter.LJJLIIIIJ(i, aweme);
                abstractFeedAdapter.notifyDataSetChanged();
            }
        }
    }

    public final <T extends InterfaceC1403350mVu> List<T> LLLZLZ(Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        List<InterfaceC1403350mVu> list = this.p2;
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (clazz.isAssignableFrom(next.getClass())) {
                arrayList.add(next);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Object next2 = it2.next();
            Intrinsics.checkNotNull(next2, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.closefriends.moment3.feed.view.MomentFeedListFragmentPanel.findComponentAbilityList");
            arrayList2.add(next2);
        }
        return arrayList2;
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onAttach(Activity activity, Fragment fragment) throws Exception {
        super.onAttach(activity, fragment);
        feedMobContext().LJIILJJIL((InterfaceC1659850tBc) this.u2.getValue());
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final boolean replaceItemForce(Aweme aweme, int i) {
        this.b2.invoke().LIZ().LJII(i, aweme);
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0mZ4] */
    public MomentFeedListFragmentPanel(MomentFeedPageParam param, Function0 momentFeedUnionContextProvider) {
        super(param);
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(momentFeedUnionContextProvider, "momentFeedUnionContextProvider");
        this.b2 = momentFeedUnionContextProvider;
        this.g2 = new InterfaceC1971307h6() { // from class: X.0mZ4
            @Override // X.InterfaceC1971307h6
            public final void LLLLLJLJLL(Set<String> aidSet) {
                Intrinsics.checkNotNullParameter(aidSet, "aidSet");
                InterfaceC1405270mZ0 interfaceC1405270mZ0 = (InterfaceC1405270mZ0) this.a.LJLLLL(InterfaceC1405270mZ0.class);
                if (interfaceC1405270mZ0 != null) {
                    interfaceC1405270mZ0.LJJIJIL(aidSet);
                }
            }
        };
        this.p2 = new ArrayList();
        this.u2 = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(90));
    }

    @Override // X.C1231970i3U, X.C0XH9
    public final void onLoadMoreResult(List<Aweme> list, boolean z) {
        int curIndex = getCurIndex();
        if (list != null && !Intrinsics.areEqual(CollectionsKt___CollectionsKt.getOrNull(list, getCurrentIndex()), getCurrentAweme())) {
            this.isFirst = true;
        }
        super.onLoadMoreResult(list, z);
        getViewPager().LJJIL(curIndex, false);
    }

    @Override // X.C1231970i3U, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, X.AbstractC1979207iN, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onViewCreated(View view, Bundle bundle) {
        FragmentActivity fragmentActivity;
        Activity activity = getActivity();
        if ((activity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activity) != null) {
            getScrollSwitchStateManager(fragmentActivity).Il1("page_feed", new TabRouteConfig("moment_feed_list_panel", "auto", "MomentFeedListFragmentPanel_onViewCreated", 0));
        }
        super.onViewCreated(view, bundle);
        LoadMoreFrameLayout loadMoreFrameLayout = this.mLoadMoreLayout;
        if (loadMoreFrameLayout != null) {
            VerticalViewPager verticalViewPager = this.mViewPager;
            FeedSwipeRefreshLayout feedSwipeRefreshLayout = this.mRefreshLayout;
            loadMoreFrameLayout.c = verticalViewPager;
            loadMoreFrameLayout.d = feedSwipeRefreshLayout;
            loadMoreFrameLayout.setInterceptPredicate(new InterfaceC1313910kBe() { // from class: X.0tZ1
                @Override // X.InterfaceC1313910kBe
                public final boolean enableIntercept() {
                    return false;
                }
            });
        }
        FeedRecallHelper feedRecallHelper = FeedRecallHelper.LIZ;
        C1405310mZ4 c1405310mZ4 = this.g2;
        feedRecallHelper.getClass();
        FeedRecallHelper.LJII(c1405310mZ4);
    }

    /* JADX WARN: Code restructure failed: missing block: B:136:0x01e4, code lost:
    
        continue;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0193  */
    @Override // X.C1231970i3U, X.C0XH9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onRefreshResult(java.util.List<com.ss.android.ugc.aweme.feed.model.Aweme> r13, boolean r14) {
        /*
            Method dump skipped, instructions count: 487
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.closefriends.moment3.feed.view.MomentFeedListFragmentPanel.onRefreshResult(java.util.List, boolean):void");
    }

    @Override // X.C1231970i3U, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final AbstractFeedAdapter createFeedPagerAdapter(Context context, LayoutInflater inflater, InterfaceC2238708j8<C21629419e5> listener, InterfaceC1659530tB6 feedContext, Fragment fragment, View.OnTouchListener tapTouchListener, BaseFeedPageParams baseFeedPageParams, InterfaceC928600aAB iHandlePlay) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(tapTouchListener, "tapTouchListener");
        Intrinsics.checkNotNullParameter(baseFeedPageParams, "baseFeedPageParams");
        Intrinsics.checkNotNullParameter(iHandlePlay, "iHandlePlay");
        MomentFeedPagerAdapter momentFeedPagerAdapter = new MomentFeedPagerAdapter(context, inflater, listener, feedContext, fragment, tapTouchListener, baseFeedPageParams, iHandlePlay, this.b2.invoke());
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "MomentFeedListFragmentPanel_createFeedPagerAdapter");
        LLLLLILLIL(momentFeedPagerAdapter, transmitHandler, C1654410t2q.LIZ());
        return momentFeedPagerAdapter;
    }
}
