package com.ss.android.ugc.aweme.feed.detail_page_panel.quick.double_column.module;

import X.C1225190hsY;
import X.C1228740hyH;
import X.C1229360hzH;
import X.C1229770hzw;
import X.C1229800hzz;
import X.C1CUX;
import X.C979103lS;
import X.InterfaceC1229990i0I;
import Y.AObjectS164S0100000_26;
import android.content.Context;
import android.util.SparseBooleanArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.GlobalProxyLancet;
import com.bytedance.dux.tabs.DuxTabLayout;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.detail_page_panel.config.DetailPagePanelFeedPreloadCountConfig;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelParams;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelViewModel;
import com.ss.android.ugc.aweme.feed.detail_page_panel.quick.double_column.module.DPPC2FeedViewPagerPresenter;
import com.ss.android.ugc.aweme.feed.detail_page_panel.ui.DetailPagePanelLayout;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS602S0200000_26;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes20.dex */
public final class DPPC2FeedViewPagerPresenter extends C1225190hsY {
    /* JADX WARN: Type inference failed for: r2v1, types: [X.0i02] */
    @Override // X.C1225190hsY, com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJJL(QModel qModel) {
        Fragment fragmentLJJJJLL;
        final FragmentManager childFragmentManager;
        final DetailPagePanelParams detailPagePanelParams;
        boolean z;
        DetailPagePanelViewModel detailPagePanelViewModelLLIIJI;
        QArchLiveData<Boolean> qArchLiveData;
        final DetailPagePanelLayout detailPagePanelLayout;
        RecyclerView.Adapter adapter;
        List<String> list;
        List<String> list2;
        ViewGroup viewGroup;
        super.LJJJJJL(qModel);
        Fragment fragmentLJJJJLL2 = LJJJJLL();
        if (fragmentLJJJJLL2 == null || !fragmentLJJJJLL2.isAdded() || LJJJJLL() == null || (fragmentLJJJJLL = LJJJJLL()) == null || (childFragmentManager = fragmentLJJJJLL.getChildFragmentManager()) == null || (detailPagePanelParams = this.q) == null) {
            return;
        }
        final C1228740hyH c1228740hyH = new C1228740hyH(new ALambdaS910S0100000_26(detailPagePanelParams, 153));
        Fragment fragmentLJJJJLL3 = LJJJJLL();
        if (fragmentLJJJJLL3 != null && (viewGroup = (ViewGroup) LJJJJLI(R.id.gf9)) != null) {
            Lifecycle lifecycle = fragmentLJJJJLL3.getLifecycle();
            Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
            c1228740hyH.LIZ(viewGroup, childFragmentManager, lifecycle);
        }
        Aweme aweme = detailPagePanelParams.getAweme();
        if (aweme != null && (list2 = aweme.relatedSuggestWord) != null && list2.size() >= 1) {
            z = false;
        } else {
            z = true;
        }
        final List<? extends Map<String, ? extends Object>> pageInfo = CollectionsKt__CollectionsKt.mutableListOf(MapsKt__MapsKt.mapOf(TuplesKt.to("tab_title", "全部推荐"), TuplesKt.to("show_icon", Boolean.FALSE)));
        Aweme aweme2 = detailPagePanelParams.getAweme();
        if (aweme2 != null && (list = aweme2.relatedSuggestWord) != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                pageInfo.add(MapsKt__MapsKt.mapOf(TuplesKt.to("tab_title", it.next()), TuplesKt.to("show_icon", Boolean.TRUE)));
            }
        }
        Context context = getQContext().context();
        Intrinsics.checkNotNullParameter(context, "context");
        final DuxTabLayout duxTabLayout = new DuxTabLayout(context, null);
        C1229770hzw.LIZ(duxTabLayout, z, false, 2);
        ViewGroup viewGroup2 = (ViewGroup) LJJJJLI(R.id.y5y);
        if (viewGroup2 != null) {
            viewGroup2.addView(duxTabLayout);
        }
        duxTabLayout.setOnTabClickListener(new InterfaceC1229990i0I() { // from class: X.0hzi
            @Override // X.InterfaceC1229990i0I
            public final void LIZ(DuxTabLayout.Tab tab) {
                ViewPager2 viewPager2 = c1228740hyH.LIZJ;
                if (viewPager2 != null && tab.getPosition() == viewPager2.getCurrentItem()) {
                    return;
                }
                DPPC2FeedViewPagerPresenter dPPC2FeedViewPagerPresenter = this;
                String strValueOf = String.valueOf(tab.LIZJ);
                DetailPagePanelParams detailPagePanelParams2 = detailPagePanelParams;
                dPPC2FeedViewPagerPresenter.getClass();
                DPPC2FeedViewPagerPresenter.LJJJLL(strValueOf, detailPagePanelParams2, "click");
                ViewPager2 viewPager22 = c1228740hyH.LIZJ;
                if (viewPager22 != null) {
                    viewPager22.setCurrentItem(tab.getPosition(), false);
                }
            }
        });
        ViewPager2 viewPager2 = c1228740hyH.LIZJ;
        if (viewPager2 != null) {
            new C1CUX(duxTabLayout, viewPager2, new C1229800hzz(TiktokSkinHelper.isNightMode(), c1228740hyH)).LIZ();
        }
        LifecycleOwner lifecycleOwner = getQContext().lifecycleOwner();
        final ALambdaS602S0200000_26 aLambdaS602S0200000_26 = new ALambdaS602S0200000_26(this, detailPagePanelParams, 3);
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        final SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        final ?? r2 = new ViewTreeObserver.OnScrollChangedListener() { // from class: X.0i02
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public final void onScrollChanged() {
                ViewGroup viewGroup3;
                DuxTabLayout.Tab tabLJIIJ;
                boolean z2;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(duxTabLayout, 0);
                if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof ViewGroup) && (viewGroup3 = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt) != null) {
                    int scrollX = duxTabLayout.getScrollX();
                    int width = duxTabLayout.getWidth();
                    int childCount = viewGroup3.getChildCount();
                    for (int i = 0; i < childCount; i++) {
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup3, i);
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 != null && (tabLJIIJ = duxTabLayout.LJIIJ(i)) != null) {
                            int left = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.getLeft();
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.getRight() > scrollX && left < scrollX + width) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (z2 != sparseBooleanArray.get(i, false)) {
                                sparseBooleanArray.put(i, z2);
                                aLambdaS602S0200000_26.invoke(tabLJIIJ, Boolean.valueOf(z2));
                            }
                        }
                    }
                }
            }
        };
        lifecycleOwner.getLifecycle().addObserver(new LifecycleEventObserver() { // from class: X.0hXN
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                Intrinsics.checkNotNullParameter(lifecycleOwner2, "<unused var>");
                Intrinsics.checkNotNullParameter(event, "event");
                int i = C277380AnF.LIZ[event.ordinal()];
                if (i != 1) {
                    if (i == 2) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnScrollChangedListener(duxTabLayout.getViewTreeObserver(), r2);
                    }
                } else {
                    final DuxTabLayout duxTabLayout2 = duxTabLayout;
                    final ViewTreeObserver.OnScrollChangedListener onScrollChangedListener = r2;
                    TimonTransmit.android_view_View_post(duxTabLayout2, new Runnable() { // from class: X.0hXM
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            onScrollChangedListener.onScrollChanged();
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnScrollChangedListener(duxTabLayout2.getViewTreeObserver(), onScrollChangedListener);
                        }
                    });
                }
            }
        });
        Intrinsics.checkNotNullParameter(pageInfo, "pageInfo");
        c1228740hyH.LIZIZ = pageInfo;
        ViewPager2 viewPager22 = c1228740hyH.LIZJ;
        if (viewPager22 != null && (adapter = viewPager22.getAdapter()) != null) {
            adapter.notifyDataSetChanged();
        }
        final ViewPager2 viewPager23 = c1228740hyH.LIZJ;
        if (viewPager23 != null) {
            View view = detailPagePanelParams.a.getView();
            if ((view instanceof DetailPagePanelLayout) && (detailPagePanelLayout = (DetailPagePanelLayout) view) != null) {
                viewPager23.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: X.0hyG
                    public boolean a;
                    public int b;

                    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
                    public final void onPageScrollStateChanged(int i) {
                        int currentItem;
                        String str;
                        super.onPageScrollStateChanged(i);
                        if (i != 0) {
                            if (i == 1) {
                                this.a = true;
                                this.b = viewPager23.getCurrentItem();
                                return;
                            }
                            return;
                        }
                        if (this.a) {
                            if (this.b == viewPager23.getCurrentItem()) {
                                return;
                            }
                            List<? extends Map<String, Object>> list3 = pageInfo;
                            ViewPager2 viewPager24 = c1228740hyH.LIZJ;
                            if (viewPager24 != null) {
                                currentItem = viewPager24.getCurrentItem();
                            } else {
                                currentItem = 0;
                            }
                            Map map = (Map) CollectionsKt___CollectionsKt.getOrNull(list3, currentItem);
                            Object obj = null;
                            if (map != null) {
                                obj = map.get("tab_title");
                            }
                            if ((obj instanceof String) && (str = (String) obj) != null) {
                                DPPC2FeedViewPagerPresenter dPPC2FeedViewPagerPresenter = this;
                                DetailPagePanelParams detailPagePanelParams2 = detailPagePanelParams;
                                dPPC2FeedViewPagerPresenter.getClass();
                                DPPC2FeedViewPagerPresenter.LJJJLL(str, detailPagePanelParams2, "slide");
                            }
                        }
                        this.a = false;
                    }

                    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
                    public final void onPageSelected(int i) {
                        RecyclerView recyclerView;
                        View view2;
                        RecyclerView.Adapter adapter2 = viewPager23.getAdapter();
                        Intrinsics.checkNotNull(adapter2);
                        long itemId = adapter2.getItemId(viewPager23.getCurrentItem());
                        FragmentManager fragmentManager = childFragmentManager;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append('f');
                        sb.append(itemId);
                        Fragment fragmentFindFragmentByTag = fragmentManager.findFragmentByTag(StringBuilderCache.release(sb));
                        if (fragmentFindFragmentByTag != null && (view2 = fragmentFindFragmentByTag.getView()) != null) {
                            recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.cyz);
                        } else {
                            recyclerView = null;
                        }
                        detailPagePanelLayout.setRecyclerView(recyclerView);
                    }
                });
            }
        }
        C1229360hzH.LIZIZ(LJJJJLL());
        if (DetailPagePanelFeedPreloadCountConfig.LIZ() == 0 && (detailPagePanelViewModelLLIIJI = detailPagePanelParams.LLIIJI()) != null && (qArchLiveData = detailPagePanelViewModelLLIIJI.o) != null) {
            C979103lS.LIZ(qArchLiveData, getQContext().lifecycleOwner(), new AObjectS164S0100000_26(detailPagePanelParams, 59));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJJJLL(java.lang.String r9, com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelParams r10, java.lang.String r11) {
        /*
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r10.getAweme()
            if (r0 == 0) goto L71
            java.util.List<java.lang.String> r0 = r0.relatedSuggestWord
            if (r0 == 0) goto L71
            int r1 = r0.indexOf(r9)
            r0 = -1
            if (r1 != r0) goto L72
            r4 = 1
        L12:
            java.lang.String r5 = "dual_scene_ai_search_keyword_click"
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r3 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            java.lang.String r1 = "enter_from"
            java.lang.String r0 = "recommend_page"
            r3.appendParam(r1, r0)
            java.lang.String r1 = "previous_page"
            java.lang.String r0 = r10.LJJII()
            r3.appendParam(r1, r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r10.getAweme()
            r2 = 0
            if (r0 == 0) goto L6f
            java.lang.String r1 = r0.getAid()
        L33:
            java.lang.String r0 = "group_id"
            r3.appendParam(r0, r1)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r10.getAweme()
            if (r0 == 0) goto L42
            java.lang.String r2 = r0.getAuthorUid()
        L42:
            java.lang.String r0 = "author_id"
            r3.appendParam(r0, r2)
            java.lang.String r0 = "click_method"
            r3.appendParam(r0, r11)
            java.lang.String r0 = "key_word"
            r3.appendParam(r0, r9)
            java.lang.String r0 = "key_word_num"
            r3.appendParam(r0, r4)
            java.lang.String r1 = r10.d
            java.lang.String r0 = "enter_method"
            r3.appendParam(r0, r1)
            java.util.Map r6 = r3.builder()
            java.lang.String r7 = "com.ss.android.ugc.aweme.feed.detail_page_panel.quick.double_column.module.DPPC2FeedViewPagerPresenter"
            java.lang.String r8 = "com.ss.android.ugc.aweme.feed.detail_page_panel.quick.double_column.module.DPPC2FeedViewPagerPresenter"
            java.lang.String r9 = "emitKeywordClickEvent"
            java.lang.String r10 = "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/detail_page_panel/model/DetailPagePanelParams;Ljava/lang/String;)V"
            java.lang.String r11 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r5, r6, r7, r8, r9, r10, r11)
            return
        L6f:
            r1 = r2
            goto L33
        L71:
            r1 = 0
        L72:
            int r4 = r1 + 2
            goto L12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.detail_page_panel.quick.double_column.module.DPPC2FeedViewPagerPresenter.LJJJLL(java.lang.String, com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelParams, java.lang.String):void");
    }
}
