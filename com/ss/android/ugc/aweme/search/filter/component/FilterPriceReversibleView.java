package com.ss.android.ugc.aweme.search.filter.component;

import X.C0XNL;
import X.C1187580gtt;
import X.C1187600gtv;
import X.C938603ev;
import X.InterfaceC1186810gse;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.commodity.holder.selects.filters.items.FilterCornerBg;
import com.ss.android.ugc.aweme.discover.model.commodity.select.BaseSelectItemView;
import com.ss.android.ugc.aweme.discover.model.commodity.select.BusinessItem;
import com.ss.android.ugc.aweme.discover.model.commodity.select.IconStruct;
import com.ss.android.ugc.aweme.discover.model.commodity.select.RenderItem;
import com.ss.android.ugc.aweme.discover.model.commodity.select.RenderLine;
import com.ss.android.ugc.aweme.discover.model.commodity.select.SelectItemStatus;
import com.ss.android.ugc.aweme.discover.model.commodity.select.SelectListStatus;
import com.ss.android.ugc.aweme.discover.model.commodity.select.SelectStatusHelper;
import com.ss.android.ugc.aweme.discover.model.commodity.select.StyleItem;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.search.components.filter.FilterViewModel;
import com.ss.android.ugc.aweme.search.mob.BaseFilterMobEvent;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.model.commodity.CommodityResultParam;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes20.dex */
public final class FilterPriceReversibleView extends C1187580gtt {
    public static final /* synthetic */ int v = 0;
    public final int s;

    /* renamed from: t, reason: collision with root package name */
    public final int f12123t;
    public int u;

    @Override // X.C1187580gtt
    public final void LJJIJIIJIL() {
    }

    public static final class Companion {

        public static final class EventOuterFilterClick extends BaseFilterMobEvent<EventOuterFilterClick> {
            public EventOuterFilterClick() {
                super("choose_search_filter");
            }
        }
    }

    @Override // X.C1187580gtt, X.AbstractC1186690gsS, X.AbstractViewOnClickListenerC1187620gtx, android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LJJJ(this, view);
        } else {
            OperateMonitor.onClick(view, FilterPriceReversibleView.class.getName());
            LJJJ(this, view);
        }
    }

    @Override // X.C1187580gtt, com.ss.android.ugc.aweme.discover.model.commodity.select.BaseSelectItemView
    public final void LJIIJ(RenderItem renderItem) {
        SmartImageView smartImageView;
        SelectStatusHelper selectStatusHelper;
        SelectListStatus selectListStatusLJIIIZ;
        List<SelectItemStatus> subSelectItemList;
        int i;
        Intrinsics.checkNotNullParameter(renderItem, "renderItem");
        super.LJIIJ(renderItem);
        FilterViewModel filterViewModel = this.b;
        if (filterViewModel != null && (selectStatusHelper = filterViewModel.l) != null && (selectListStatusLJIIIZ = selectStatusHelper.LJIIIZ()) != null && (subSelectItemList = selectListStatusLJIIIZ.getSubSelectItemList()) != null) {
            for (SelectItemStatus selectItemStatus : subSelectItemList) {
                if (Intrinsics.areEqual(selectItemStatus.getType(), "sort")) {
                    if (Intrinsics.areEqual(selectItemStatus.getConditionValue(), "asc")) {
                        i = this.s;
                    } else {
                        i = this.f12123t;
                    }
                    this.u = i;
                }
            }
        }
        IconStruct defaultTailIcon = null;
        if (LIZIZ()) {
            int i2 = this.u;
            if (i2 == this.s) {
                SmartImageView smartImageView2 = this.i;
                if (smartImageView2 != null) {
                    StyleItem styleItem = renderItem.getStyleItem();
                    if (styleItem != null) {
                        defaultTailIcon = styleItem.getAscendingTailIcon();
                    }
                    LJJI(smartImageView2, defaultTailIcon);
                    return;
                }
                return;
            }
            if (i2 != this.f12123t || (smartImageView = this.i) == null) {
                return;
            }
            StyleItem styleItem2 = renderItem.getStyleItem();
            if (styleItem2 != null) {
                defaultTailIcon = styleItem2.getDescendingTailIcon();
            }
            LJJI(smartImageView, defaultTailIcon);
            return;
        }
        SmartImageView smartImageView3 = this.i;
        if (smartImageView3 != null) {
            StyleItem styleItem3 = renderItem.getStyleItem();
            if (styleItem3 != null) {
                defaultTailIcon = styleItem3.getDefaultTailIcon();
            }
            LJJI(smartImageView3, defaultTailIcon);
        }
        this.u = this.f12123t;
    }

    public static void LJJJ(final FilterPriceReversibleView filterPriceReversibleView, View view) {
        String str;
        String str2;
        boolean zAreEqual;
        InterfaceC1186810gse interfaceC1186810gse;
        String logText;
        String dataId;
        BusinessItem businessItem;
        InterfaceC1186810gse interfaceC1186810gse2;
        String logText2;
        String dataId2;
        BusinessItem businessItem2;
        SelectStatusHelper selectStatusHelper;
        SelectListStatus selectListStatusLJIIIZ;
        List<SelectItemStatus> subSelectItemList;
        RenderItem renderItemLIZ;
        BusinessItem businessItem3;
        SelectStatusHelper selectStatusHelper2;
        Map<String, BusinessItem> mapLIZJ;
        SelectStatusHelper selectStatusHelper3;
        Map<String, BusinessItem> mapLIZJ2;
        RenderItem renderItemLIZ2;
        String needMutex;
        RenderItem renderItemLIZ3;
        RenderLine renderLine;
        List<RenderItem> renderItemList;
        String needMutex2;
        SelectItemStatus selectItemStatusLIZ;
        SelectStatusHelper selectStatusHelper4;
        SelectStatusHelper selectStatusHelper5;
        FilterViewModel filterViewModel;
        InterfaceC1186810gse interfaceC1186810gse3;
        if (filterPriceReversibleView.LIZIZ() && filterPriceReversibleView.u == filterPriceReversibleView.f12123t) {
            filterPriceReversibleView.LJIILLIIL();
        } else {
            filterPriceReversibleView.LJIIJJI();
        }
        if (filterPriceReversibleView.e && (filterViewModel = filterPriceReversibleView.b) != null && (interfaceC1186810gse3 = filterViewModel.p) != null) {
            interfaceC1186810gse3.scrollToSortsViewHolder(C938603ev.LIZ(375));
        }
        if (filterPriceReversibleView.LIZIZ()) {
            int i = filterPriceReversibleView.u;
            int i2 = filterPriceReversibleView.s;
            if (i == i2) {
                i2 = filterPriceReversibleView.f12123t;
            }
            filterPriceReversibleView.u = i2;
        } else {
            filterPriceReversibleView.u = 0;
        }
        if (filterPriceReversibleView.LIZIZ()) {
            str = "selected";
        } else {
            str = "unchecked";
        }
        int i3 = filterPriceReversibleView.u;
        String str3 = "价格升序";
        if (i3 == filterPriceReversibleView.f12123t) {
            str2 = "价格降序";
        } else if (i3 == filterPriceReversibleView.s) {
            str2 = "价格升序";
        } else {
            str2 = "";
        }
        RenderItem renderItemLIZ4 = filterPriceReversibleView.LIZ();
        if (renderItemLIZ4 != null) {
            zAreEqual = Intrinsics.areEqual(renderItemLIZ4.getCounterElection(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        String simpleName = null;
        if (zAreEqual && !filterPriceReversibleView.LIZIZ() && (renderItemLIZ2 = filterPriceReversibleView.LIZ()) != null && (needMutex = renderItemLIZ2.getNeedMutex()) != null && StringExtKt.isNotNullOrEmpty(needMutex) && (renderItemLIZ3 = filterPriceReversibleView.LIZ()) != null && (renderLine = renderItemLIZ3.getRenderLine()) != null && (renderItemList = renderLine.getRenderItemList()) != null) {
            Iterator<T> it = renderItemList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                RenderItem renderItem = (RenderItem) it.next();
                String needMutex3 = renderItem.getNeedMutex();
                RenderItem renderItemLIZ5 = filterPriceReversibleView.LIZ();
                if (renderItemLIZ5 != null) {
                    needMutex2 = renderItemLIZ5.getNeedMutex();
                } else {
                    needMutex2 = null;
                }
                if (Intrinsics.areEqual(needMutex3, needMutex2) && Intrinsics.areEqual(renderItem.isDefaultSelect(), Boolean.TRUE)) {
                    BaseSelectItemView renderView = renderItem.getRenderView();
                    if (renderView != null) {
                        renderView.LJIILIIL(true);
                    }
                    List<RenderItem> childrenComponent = renderItem.getChildrenComponent();
                    if (childrenComponent == null) {
                        String statusPath = renderItem.getStatusPath();
                        FilterViewModel filterViewModel2 = filterPriceReversibleView.b;
                        if (filterViewModel2 != null && (selectStatusHelper5 = filterViewModel2.l) != null) {
                            selectItemStatusLIZ = selectStatusHelper5.LIZ(renderItem);
                        } else {
                            selectItemStatusLIZ = null;
                        }
                        FilterViewModel filterViewModel3 = filterPriceReversibleView.b;
                        if (filterViewModel3 != null && (selectStatusHelper4 = filterViewModel3.l) != null) {
                            selectStatusHelper4.LJIL(statusPath, selectItemStatusLIZ, false);
                        }
                    } else {
                        Iterator<T> it2 = childrenComponent.iterator();
                        while (it2.hasNext()) {
                            BaseSelectItemView renderView2 = ((RenderItem) it2.next()).getRenderView();
                            if (renderView2 != null) {
                                renderView2.LJIJ();
                            }
                        }
                    }
                }
            }
        }
        Companion.EventOuterFilterClick eventOuterFilterClick = new Companion.EventOuterFilterClick();
        ItemMobParam itemMobParamLJJJIL = filterPriceReversibleView.LJJJIL();
        RenderItem renderItemLIZ6 = filterPriceReversibleView.LIZ();
        filterPriceReversibleView.a.getContext();
        C1187600gtv.LIZ(eventOuterFilterClick, itemMobParamLJJJIL, renderItemLIZ6, filterPriceReversibleView.b);
        eventOuterFilterClick.LJJI("sort_by", str2);
        eventOuterFilterClick.LJLLL(str);
        eventOuterFilterClick.post();
        if (filterPriceReversibleView.LIZIZ()) {
            FilterViewModel filterViewModel4 = filterPriceReversibleView.b;
            if (filterViewModel4 != null && (selectStatusHelper = filterViewModel4.l) != null && (selectListStatusLJIIIZ = selectStatusHelper.LJIIIZ()) != null && (subSelectItemList = selectListStatusLJIIIZ.getSubSelectItemList()) != null) {
                for (SelectItemStatus selectItemStatus : subSelectItemList) {
                    if (Intrinsics.areEqual(selectItemStatus.getType(), "sort") && (renderItemLIZ = filterPriceReversibleView.LIZ()) != null) {
                        if (filterPriceReversibleView.LIZIZ()) {
                            if (filterPriceReversibleView.u == filterPriceReversibleView.s) {
                                FilterViewModel filterViewModel5 = filterPriceReversibleView.b;
                                if (filterViewModel5 != null && (selectStatusHelper2 = filterViewModel5.l) != null && (mapLIZJ = selectStatusHelper2.LIZJ()) != null) {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append(renderItemLIZ.getDataId());
                                    sb.append("_asc");
                                    businessItem3 = mapLIZJ.get(StringBuilderCache.release(sb));
                                }
                            } else {
                                FilterViewModel filterViewModel6 = filterPriceReversibleView.b;
                                if (filterViewModel6 != null && (selectStatusHelper3 = filterViewModel6.l) != null && (mapLIZJ2 = selectStatusHelper3.LIZJ()) != null) {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append(renderItemLIZ.getDataId());
                                    sb2.append("_desc");
                                    businessItem3 = mapLIZJ2.get(StringBuilderCache.release(sb2));
                                }
                            }
                        } else {
                            businessItem3 = renderItemLIZ.getBusinessItem();
                        }
                        if (businessItem3 != null) {
                            selectItemStatus.setType(businessItem3.getType());
                            selectItemStatus.setLogText(businessItem3.getLogText());
                            selectItemStatus.setConditionField(businessItem3.getConditionField());
                            selectItemStatus.setConditionValue(businessItem3.getConditionValue());
                            selectItemStatus.setMinInterval(businessItem3.getMinInterval());
                            selectItemStatus.setMaxInterval(businessItem3.getMaxInterval());
                        }
                    }
                }
            }
            FilterViewModel filterViewModel7 = filterPriceReversibleView.b;
            if (filterViewModel7 != null && (interfaceC1186810gse2 = filterViewModel7.p) != null) {
                SearchResultParam searchResultParam = new SearchResultParam();
                searchResultParam.scrollTo = "to_sort";
                searchResultParam.setEnterMethod("by_sort");
                CommodityResultParam commodityResultParam = searchResultParam.getCommodityResultParam();
                if (filterPriceReversibleView.u == filterPriceReversibleView.f12123t) {
                    str3 = "价格降序";
                }
                commodityResultParam.setSortBy(str3);
                CommodityResultParam commodityResultParam2 = searchResultParam.getCommodityResultParam();
                RenderItem renderItemLIZ7 = filterPriceReversibleView.LIZ();
                if (renderItemLIZ7 != null && (businessItem2 = renderItemLIZ7.getBusinessItem()) != null) {
                    logText2 = businessItem2.getLogText();
                } else {
                    logText2 = null;
                }
                commodityResultParam2.setFilterOption(logText2);
                CommodityResultParam commodityResultParam3 = searchResultParam.getCommodityResultParam();
                RenderItem renderItemLIZ8 = filterPriceReversibleView.LIZ();
                if (renderItemLIZ8 != null) {
                    dataId2 = renderItemLIZ8.getDataId();
                } else {
                    dataId2 = null;
                }
                commodityResultParam3.setFilterOptionId(dataId2);
                interfaceC1186810gse2.search(true, false, searchResultParam, false);
            }
        } else {
            FilterViewModel filterViewModel8 = filterPriceReversibleView.b;
            if (filterViewModel8 != null && (interfaceC1186810gse = filterViewModel8.p) != null) {
                SearchResultParam searchResultParam2 = new SearchResultParam();
                searchResultParam2.scrollTo = "to_sort";
                searchResultParam2.setEnterMethod("by_sort");
                searchResultParam2.getCommodityResultParam().setSortBy("");
                CommodityResultParam commodityResultParam4 = searchResultParam2.getCommodityResultParam();
                RenderItem renderItemLIZ9 = filterPriceReversibleView.LIZ();
                if (renderItemLIZ9 != null && (businessItem = renderItemLIZ9.getBusinessItem()) != null) {
                    logText = businessItem.getLogText();
                } else {
                    logText = null;
                }
                commodityResultParam4.setFilterOption(logText);
                CommodityResultParam commodityResultParam5 = searchResultParam2.getCommodityResultParam();
                RenderItem renderItemLIZ10 = filterPriceReversibleView.LIZ();
                if (renderItemLIZ10 != null) {
                    dataId = renderItemLIZ10.getDataId();
                } else {
                    dataId = null;
                }
                commodityResultParam5.setFilterOptionId(dataId);
                interfaceC1186810gse.search(true, false, searchResultParam2, false);
            }
            Function0<Unit> function0 = filterPriceReversibleView.o;
            if (function0 != null) {
                function0.invoke();
            }
            if (view != null) {
                TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0gv1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.LJJIZ();
                    }
                });
            }
        }
        RenderItem renderItemLIZ11 = filterPriceReversibleView.LIZ();
        if (renderItemLIZ11 != null) {
            filterPriceReversibleView.LJIIJ(renderItemLIZ11);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb3 = new StringBuilder();
                sb3.append(System.currentTimeMillis());
                sb3.append(",2,");
                sb3.append(filterPriceReversibleView.toString());
                sb3.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb3.append(simpleName);
                sb3.append(',');
                sb3.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb3.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.fi.com3.FilterPriceReversibleView", "com_ss_android_ugc_aweme_search_filter_component_FilterPriceReversibleView_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FilterPriceReversibleView(View root, LinearLayout linearLayout, SmartImageView smartImageView, SmartImageView smartImageView2, TextView textView, FilterCornerBg filterCornerBg) {
        super(root, linearLayout, smartImageView, smartImageView2, null, textView, filterCornerBg);
        Intrinsics.checkNotNullParameter(root, "root");
        this.s = 1;
        this.f12123t = 2;
        this.u = 0;
    }
}
