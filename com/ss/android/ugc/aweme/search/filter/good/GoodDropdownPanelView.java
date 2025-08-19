package com.ss.android.ugc.aweme.search.filter.good;

import X.C0BFW;
import X.C0XNL;
import X.C0YN2;
import X.C1187580gtt;
import X.C1187600gtv;
import X.C1214150hak;
import X.C938603ev;
import X.InterfaceC1186810gse;
import X.InterfaceC1188230guw;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.discover.commodity.holder.selects.filters.items.FilterCornerBg;
import com.ss.android.ugc.aweme.discover.model.commodity.select.RenderItem;
import com.ss.android.ugc.aweme.discover.model.commodity.select.RenderLine;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.search.components.filter.FilterContainerView;
import com.ss.android.ugc.aweme.search.components.filter.FilterViewModel;
import com.ss.android.ugc.aweme.search.components.filter.mob.TrendingShowMobEvent;
import com.ss.android.ugc.aweme.search.components.filter.mob.TrendingWordsClickMobEvent;
import com.ss.android.ugc.aweme.search.components.filter.mob.TrendingWordsShowMobEvent;
import com.ss.android.ugc.aweme.search.filter.component.FilterDropdownPanelView;
import com.ss.android.ugc.aweme.search.filter.good.GoodFilterTextView;
import com.ss.android.ugc.aweme.search.mob.BaseFilterMobEvent;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.SearchFilterClearShowMobEvent;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes20.dex */
public final class GoodDropdownPanelView extends FilterDropdownPanelView implements C0BFW {
    public static final /* synthetic */ int w = 0;
    public boolean v;

    public static final class Companion {

        public static final class Event extends BaseFilterMobEvent<Event> {
            public Event() {
                super("search_filter_black_area_click");
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.search.filter.component.BaseFilterSubBoardView
    public final boolean LJJJJJL() {
        InterfaceC1186810gse interfaceC1186810gse;
        FilterViewModel filterViewModel = this.b;
        if (filterViewModel != null) {
            interfaceC1186810gse = filterViewModel.p;
        } else {
            interfaceC1186810gse = null;
        }
        if (interfaceC1186810gse == null || !interfaceC1186810gse.needStickFilter(C938603ev.LIZ(375))) {
            return false;
        }
        interfaceC1186810gse.scrollToFilterViewHolder(Float.MAX_VALUE);
        return true;
    }

    @Override // com.ss.android.ugc.aweme.search.filter.component.BaseFilterSubBoardView, X.AbstractViewOnClickListenerC1187620gtx, com.ss.android.ugc.aweme.discover.model.commodity.select.BaseSelectItemView
    public final void onPutCachedPool() {
        super.onPutCachedPool();
        this.v = false;
        C1214150hak.LJII(this.a, 0);
        C1214150hak.LJI(this.a, 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.a, new FrameLayout.LayoutParams(-2, -2));
    }

    @Override // com.ss.android.ugc.aweme.search.filter.component.BaseFilterSubBoardView
    public final void LJJJJ() {
        Companion.Event event = new Companion.Event();
        ItemMobParam itemMobParamLJJJIL = LJJJIL();
        RenderItem renderItemLIZ = LIZ();
        this.a.getContext();
        C1187600gtv.LIZ(event, itemMobParamLJJJIL, renderItemLIZ, this.b);
        event.LJLLI("0");
        event.LJLLILLLL(String.valueOf(LIZJ()));
        event.post();
    }

    @Override // com.ss.android.ugc.aweme.search.filter.component.BaseFilterSubBoardView
    public final float LJJJI() {
        RenderItem renderItemLIZ;
        RenderLine renderLine;
        String widthStrategy;
        RenderLine renderLine2;
        RenderItem renderItemLIZ2 = LIZ();
        int bottomPadding = 0;
        if (renderItemLIZ2 != null && renderItemLIZ2.getNewStyleWithTab() && (renderItemLIZ = LIZ()) != null && (renderLine = renderItemLIZ.getRenderLine()) != null && (widthStrategy = renderLine.getWidthStrategy()) != null && widthStrategy.equals("tabQuickFilterCombined")) {
            float fLJJJI = super.LJJJI();
            RenderItem renderItemLIZ3 = LIZ();
            if (renderItemLIZ3 != null && (renderLine2 = renderItemLIZ3.getRenderLine()) != null) {
                bottomPadding = renderLine2.getBottomPadding();
            }
            return (float) Math.floor(fLJJJI + DuxUnitExtensionKt.dp2px(bottomPadding));
        }
        return super.LJJJI();
    }

    @Override // com.ss.android.ugc.aweme.discover.model.commodity.select.BaseSelectItemView
    public final void LJII() {
        FilterContainerView filterContainerViewLJJIJIL;
        String componentType;
        String groupId;
        SearchResultParam searchResultParamI0;
        String imprId;
        String queryId;
        String groupId2;
        String text;
        String filterOptionRank;
        RenderItem parentRenderItem;
        InterfaceC1186810gse interfaceC1186810gse;
        InterfaceC1188230guw mob;
        if (this.v || LIZ() == null || (filterContainerViewLJJIJIL = C1187580gtt.LJJIJIL(this.a)) == null) {
            return;
        }
        int left = filterContainerViewLJJIJIL.getLeft();
        int right = filterContainerViewLJJIJIL.getRight();
        int i = C0YN2.LIZLLL(this.a)[0];
        if (left <= i && i <= right) {
            GoodFilterTextView.Companion.EventOuterFilterShow eventOuterFilterShow = new GoodFilterTextView.Companion.EventOuterFilterShow();
            ItemMobParam itemMobParamLJJJIL = LJJJIL();
            RenderItem renderItemLIZ = LIZ();
            this.a.getContext();
            C1187600gtv.LIZ(eventOuterFilterShow, itemMobParamLJJJIL, renderItemLIZ, this.b);
            eventOuterFilterShow.LJLLILLLL(String.valueOf(LIZJ()));
            eventOuterFilterShow.LJLLI("0");
            RenderItem renderItemLIZ2 = LIZ();
            String text2 = null;
            if (renderItemLIZ2 != null) {
                componentType = renderItemLIZ2.getComponentType();
            } else {
                componentType = null;
            }
            eventOuterFilterShow.LJLJLLL(componentType);
            eventOuterFilterShow.post();
            RenderItem renderItemLIZ3 = LIZ();
            if (renderItemLIZ3 != null && (groupId = renderItemLIZ3.getGroupId()) != null && StringExtKt.isNotNullOrEmpty(groupId)) {
                FilterViewModel filterViewModel = this.b;
                if (filterViewModel != null && (interfaceC1186810gse = filterViewModel.p) != null && (mob = interfaceC1186810gse.getMob()) != null) {
                    searchResultParamI0 = mob.i0();
                } else {
                    searchResultParamI0 = null;
                }
                TrendingWordsShowMobEvent trendingWordsShowMobEvent = new TrendingWordsShowMobEvent();
                trendingWordsShowMobEvent.LJJIIZ(LJJJIL().LJIIL);
                RenderItem renderItemLIZ4 = LIZ();
                if (renderItemLIZ4 != null) {
                    imprId = renderItemLIZ4.getImprId();
                } else {
                    imprId = null;
                }
                trendingWordsShowMobEvent.LJJIII(imprId);
                RenderItem renderItemLIZ5 = LIZ();
                if (renderItemLIZ5 != null) {
                    queryId = renderItemLIZ5.getQueryId();
                } else {
                    queryId = null;
                }
                trendingWordsShowMobEvent.LJJIJL(queryId);
                trendingWordsShowMobEvent.LJJJ("filter_search_words_bar");
                Context context = this.a.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                LJJIIZI(trendingWordsShowMobEvent, searchResultParamI0, context);
                trendingWordsShowMobEvent.LJJIJLIJ(LJJJIL().LJFF);
                trendingWordsShowMobEvent.LJJIJIIJI(LJJJIL().LJJLIIIJJI);
                RenderItem renderItemLIZ6 = LIZ();
                if (renderItemLIZ6 != null) {
                    groupId2 = renderItemLIZ6.getGroupId();
                } else {
                    groupId2 = null;
                }
                trendingWordsShowMobEvent.LJJIJIL(groupId2);
                RenderItem renderItemLIZ7 = LIZ();
                if (renderItemLIZ7 != null) {
                    text = renderItemLIZ7.getText();
                } else {
                    text = null;
                }
                trendingWordsShowMobEvent.LJJIL(text);
                RenderItem renderItemLIZ8 = LIZ();
                if (renderItemLIZ8 != null) {
                    filterOptionRank = renderItemLIZ8.getFilterOptionRank();
                } else {
                    filterOptionRank = null;
                }
                trendingWordsShowMobEvent.LJJIJ(filterOptionRank);
                RenderItem renderItemLIZ9 = LIZ();
                if (renderItemLIZ9 != null && (parentRenderItem = renderItemLIZ9.getParentRenderItem()) != null) {
                    text2 = parentRenderItem.getText();
                }
                trendingWordsShowMobEvent.LJJIJIIJIL(text2);
                trendingWordsShowMobEvent.post();
            }
            this.v = true;
        }
    }

    @Override // com.ss.android.ugc.aweme.search.filter.component.BaseFilterSubBoardView, X.C1187580gtt, X.AbstractC1186690gsS, X.AbstractViewOnClickListenerC1187620gtx, android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LJJJJLI(this, view);
        } else {
            OperateMonitor.onClick(view, GoodDropdownPanelView.class.getName());
            LJJJJLI(this, view);
        }
    }

    @Override // com.ss.android.ugc.aweme.search.filter.component.FilterDropdownPanelView, X.C1187580gtt, com.ss.android.ugc.aweme.discover.model.commodity.select.BaseSelectItemView
    public final void LJIIJ(RenderItem renderItem) {
        Intrinsics.checkNotNullParameter(renderItem, "renderItem");
        if (renderItem.getNewStyleWithTab()) {
            SmartImageView smartImageView = this.i;
            if (smartImageView != null) {
                C1214150hak.LJI(smartImageView, DuxUnitExtensionKt.dp2px(3));
            }
            SmartImageView smartImageView2 = this.i;
            if (smartImageView2 != null) {
                IMExtKt.LJIILIIL(smartImageView2, DuxUnitExtensionKt.dp2px(3));
            }
        }
        super.LJIIJ(renderItem);
    }

    @Override // X.C1187580gtt, X.AbstractViewOnClickListenerC1187620gtx
    public final void LJIJJLI(FilterViewModel viewModel, RenderItem renderItem) {
        CopyOnWriteArraySet<C0BFW> scrollChangeListeners;
        CopyOnWriteArraySet<C0BFW> scrollChangeListeners2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(renderItem, "renderItem");
        super.LJIJJLI(viewModel, renderItem);
        if (this.v) {
            return;
        }
        TimonTransmit.android_view_View_post(this.a, new Runnable() { // from class: X.0gv6
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.onScrollChanged(0, 0, 0, 0);
            }
        });
        FilterContainerView filterContainerViewLJJIJIL = C1187580gtt.LJJIJIL(this.a);
        if (filterContainerViewLJJIJIL != null && (scrollChangeListeners2 = filterContainerViewLJJIJIL.getScrollChangeListeners()) != null) {
            scrollChangeListeners2.remove(this);
        }
        FilterContainerView filterContainerViewLJJIJIL2 = C1187580gtt.LJJIJIL(this.a);
        if (filterContainerViewLJJIJIL2 != null && (scrollChangeListeners = filterContainerViewLJJIJIL2.getScrollChangeListeners()) != null) {
            scrollChangeListeners.add(this);
        }
    }

    @Override // com.ss.android.ugc.aweme.search.filter.component.BaseFilterSubBoardView
    public final void LJJJJL(View view, boolean z) {
        super.LJJJJL(view, z);
        SearchFilterClearShowMobEvent searchFilterClearShowMobEvent = new SearchFilterClearShowMobEvent();
        ItemMobParam itemMobParamLJJJIL = LJJJIL();
        RenderItem renderItemLIZ = LIZ();
        this.a.getContext();
        C1187600gtv.LIZ(searchFilterClearShowMobEvent, itemMobParamLJJJIL, renderItemLIZ, this.b);
        searchFilterClearShowMobEvent.LJJI("clickable", ProfileManager.VERSION);
        searchFilterClearShowMobEvent.LJLLI("0");
        searchFilterClearShowMobEvent.post();
    }

    public static void LJJJJLI(GoodDropdownPanelView goodDropdownPanelView, View view) {
        boolean z;
        String queryId;
        String imprId;
        String queryId2;
        String groupId;
        String text;
        String filterOptionRank;
        String text2;
        RenderItem parentRenderItem;
        SearchResultParam searchResultParamI0;
        String imprId2;
        String queryId3;
        String groupId2;
        String text3;
        String filterOptionRank2;
        String text4;
        RenderItem parentRenderItem2;
        InterfaceC1186810gse interfaceC1186810gse;
        InterfaceC1188230guw mob;
        String groupId3;
        RenderItem renderItemLIZ = goodDropdownPanelView.LIZ();
        if (renderItemLIZ != null && (groupId3 = renderItemLIZ.getGroupId()) != null && StringExtKt.isNotNullOrEmpty(groupId3)) {
            z = true;
        } else {
            z = false;
        }
        String simpleName = null;
        if (z) {
            FilterViewModel filterViewModel = goodDropdownPanelView.b;
            if (filterViewModel != null && (interfaceC1186810gse = filterViewModel.p) != null && (mob = interfaceC1186810gse.getMob()) != null) {
                searchResultParamI0 = mob.i0();
            } else {
                searchResultParamI0 = null;
            }
            TrendingWordsClickMobEvent trendingWordsClickMobEvent = new TrendingWordsClickMobEvent();
            trendingWordsClickMobEvent.LJJIIZ(goodDropdownPanelView.LJJJIL().LJIIL);
            RenderItem renderItemLIZ2 = goodDropdownPanelView.LIZ();
            if (renderItemLIZ2 != null) {
                imprId2 = renderItemLIZ2.getImprId();
            } else {
                imprId2 = null;
            }
            trendingWordsClickMobEvent.LJJIII(imprId2);
            RenderItem renderItemLIZ3 = goodDropdownPanelView.LIZ();
            if (renderItemLIZ3 != null) {
                queryId3 = renderItemLIZ3.getQueryId();
            } else {
                queryId3 = null;
            }
            trendingWordsClickMobEvent.LJJIJL(queryId3);
            trendingWordsClickMobEvent.LJJJ("filter_search_words_bar");
            Context context = goodDropdownPanelView.a.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            goodDropdownPanelView.LJJIIZI(trendingWordsClickMobEvent, searchResultParamI0, context);
            trendingWordsClickMobEvent.LJJIJLIJ(goodDropdownPanelView.LJJJIL().LJFF);
            trendingWordsClickMobEvent.LJJIJIIJI(goodDropdownPanelView.LJJJIL().LJJLIIIJJI);
            RenderItem renderItemLIZ4 = goodDropdownPanelView.LIZ();
            if (renderItemLIZ4 != null) {
                groupId2 = renderItemLIZ4.getGroupId();
            } else {
                groupId2 = null;
            }
            trendingWordsClickMobEvent.LJJIJIL(groupId2);
            RenderItem renderItemLIZ5 = goodDropdownPanelView.LIZ();
            if (renderItemLIZ5 != null) {
                text3 = renderItemLIZ5.getText();
            } else {
                text3 = null;
            }
            trendingWordsClickMobEvent.LJJIL(text3);
            RenderItem renderItemLIZ6 = goodDropdownPanelView.LIZ();
            if (renderItemLIZ6 != null) {
                filterOptionRank2 = renderItemLIZ6.getFilterOptionRank();
            } else {
                filterOptionRank2 = null;
            }
            trendingWordsClickMobEvent.LJJIJ(filterOptionRank2);
            RenderItem renderItemLIZ7 = goodDropdownPanelView.LIZ();
            if (renderItemLIZ7 != null && (parentRenderItem2 = renderItemLIZ7.getParentRenderItem()) != null) {
                text4 = parentRenderItem2.getText();
            } else {
                text4 = null;
            }
            trendingWordsClickMobEvent.LJJIJIIJIL(text4);
            trendingWordsClickMobEvent.post();
        }
        RenderItem renderItemLIZ8 = goodDropdownPanelView.LIZ();
        if (renderItemLIZ8 != null && (queryId = renderItemLIZ8.getQueryId()) != null && StringExtKt.isNotNullOrEmpty(queryId)) {
            TrendingShowMobEvent trendingShowMobEvent = new TrendingShowMobEvent();
            trendingShowMobEvent.LJJIIZ(goodDropdownPanelView.LJJJIL().LJIIL);
            RenderItem renderItemLIZ9 = goodDropdownPanelView.LIZ();
            if (renderItemLIZ9 != null) {
                imprId = renderItemLIZ9.getImprId();
            } else {
                imprId = null;
            }
            trendingShowMobEvent.LJJIII(imprId);
            RenderItem renderItemLIZ10 = goodDropdownPanelView.LIZ();
            if (renderItemLIZ10 != null) {
                queryId2 = renderItemLIZ10.getQueryId();
            } else {
                queryId2 = null;
            }
            trendingShowMobEvent.LJJIJL(queryId2);
            trendingShowMobEvent.LJJJ("filter_search_words_bar");
            trendingShowMobEvent.LJJ(goodDropdownPanelView.LJJJIL().LJII);
            trendingShowMobEvent.LJJIIZI(goodDropdownPanelView.LJJJIL().LJFF);
            trendingShowMobEvent.LJJIJLIJ(goodDropdownPanelView.LJJJIL().LJFF);
            trendingShowMobEvent.LJJIJIIJI(goodDropdownPanelView.LJJJIL().LJJLIIIJJI);
            RenderItem renderItemLIZ11 = goodDropdownPanelView.LIZ();
            if (renderItemLIZ11 != null) {
                groupId = renderItemLIZ11.getGroupId();
            } else {
                groupId = null;
            }
            trendingShowMobEvent.LJJIJIL(groupId);
            RenderItem renderItemLIZ12 = goodDropdownPanelView.LIZ();
            if (renderItemLIZ12 != null) {
                text = renderItemLIZ12.getText();
            } else {
                text = null;
            }
            trendingShowMobEvent.LJJIL(text);
            RenderItem renderItemLIZ13 = goodDropdownPanelView.LIZ();
            if (renderItemLIZ13 != null) {
                filterOptionRank = renderItemLIZ13.getFilterOptionRank();
            } else {
                filterOptionRank = null;
            }
            trendingShowMobEvent.LJJIJ(filterOptionRank);
            RenderItem renderItemLIZ14 = goodDropdownPanelView.LIZ();
            if (renderItemLIZ14 != null && (parentRenderItem = renderItemLIZ14.getParentRenderItem()) != null) {
                text2 = parentRenderItem.getText();
            } else {
                text2 = null;
            }
            trendingShowMobEvent.LJJIJIIJIL(text2);
            trendingShowMobEvent.post();
        }
        super.onClick(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(goodDropdownPanelView.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.fi.goo3.GoodDropdownPanelView", "com_ss_android_ugc_aweme_search_filter_good_GoodDropdownPanelView_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // X.C0BFW
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        FilterContainerView filterContainerViewLJJIJIL;
        CopyOnWriteArraySet<C0BFW> scrollChangeListeners;
        LJII();
        if (this.v && (filterContainerViewLJJIJIL = C1187580gtt.LJJIJIL(this.a)) != null && (scrollChangeListeners = filterContainerViewLJJIJIL.getScrollChangeListeners()) != null) {
            scrollChangeListeners.remove(this);
        }
    }

    @Override // X.C1187580gtt
    public final int LJJIJLIJ(int i, int i2, int i3, int i4) {
        RenderItem renderItemLIZ;
        RenderLine renderLine;
        String widthStrategy;
        RenderItem renderItemLIZ2 = LIZ();
        if (renderItemLIZ2 != null && renderItemLIZ2.getNewStyleWithTab() && (renderItemLIZ = LIZ()) != null && (renderLine = renderItemLIZ.getRenderLine()) != null && (widthStrategy = renderLine.getWidthStrategy()) != null && widthStrategy.equals("tabQuickFilterCombined")) {
            return ((i - i4) + (i2 / 2)) - (i3 / 2);
        }
        return super.LJJIJLIJ(i, i2, i3, i4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GoodDropdownPanelView(View root, LinearLayout contentRoot, SmartImageView smartImageView, SmartImageView smartImageView2, TextView textView, FilterCornerBg filterCornerBg) {
        super(root, contentRoot, smartImageView, smartImageView2, null, textView, filterCornerBg);
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(contentRoot, "contentRoot");
    }
}
