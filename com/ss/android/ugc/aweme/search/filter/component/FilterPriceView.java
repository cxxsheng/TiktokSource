package com.ss.android.ugc.aweme.search.filter.component;

import X.C0XNL;
import X.C1187580gtt;
import X.C1187600gtv;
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
import com.ss.android.ugc.aweme.discover.model.commodity.select.BusinessItem;
import com.ss.android.ugc.aweme.discover.model.commodity.select.IconStruct;
import com.ss.android.ugc.aweme.discover.model.commodity.select.RenderItem;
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
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class FilterPriceView extends C1187580gtt {
    public static final /* synthetic */ int v = 0;
    public final int s;

    /* renamed from: t, reason: collision with root package name */
    public final int f12124t;
    public int u;

    @Override // X.C1187580gtt
    public final void LJJIJIIJIL() {
    }

    public static final class Companion {

        public static final class EventOuterSortClick extends BaseFilterMobEvent<EventOuterSortClick> {
            public EventOuterSortClick() {
                super("choose_search_sort");
            }
        }
    }

    @Override // X.C1187580gtt, X.AbstractC1186690gsS, X.AbstractViewOnClickListenerC1187620gtx, android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LJJJ(this, view);
        } else {
            OperateMonitor.onClick(view, FilterPriceView.class.getName());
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
                        i = this.f12124t;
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
            if (i2 != this.f12124t || (smartImageView = this.i) == null) {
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
        this.u = this.f12124t;
    }

    public static void LJJJ(FilterPriceView filterPriceView, View view) {
        String str;
        InterfaceC1186810gse interfaceC1186810gse;
        String logText;
        String dataId;
        BusinessItem businessItem;
        SelectStatusHelper selectStatusHelper;
        SelectListStatus selectListStatusLJIIIZ;
        List<SelectItemStatus> subSelectItemList;
        RenderItem renderItemLIZ;
        BusinessItem businessItem2;
        SelectStatusHelper selectStatusHelper2;
        Map<String, BusinessItem> mapLIZJ;
        SelectStatusHelper selectStatusHelper3;
        Map<String, BusinessItem> mapLIZJ2;
        super.onClick(view);
        if (filterPriceView.LIZIZ()) {
            int i = filterPriceView.u;
            int i2 = filterPriceView.s;
            if (i == i2) {
                i2 = filterPriceView.f12124t;
            }
            filterPriceView.u = i2;
        }
        Companion.EventOuterSortClick eventOuterSortClick = new Companion.EventOuterSortClick();
        ItemMobParam itemMobParamLJJJIL = filterPriceView.LJJJIL();
        RenderItem renderItemLIZ2 = filterPriceView.LIZ();
        filterPriceView.a.getContext();
        C1187600gtv.LIZ(eventOuterSortClick, itemMobParamLJJJIL, renderItemLIZ2, filterPriceView.b);
        String str2 = "价格降序";
        if (filterPriceView.u == filterPriceView.f12124t) {
            str = "价格降序";
        } else {
            str = "价格升序";
        }
        eventOuterSortClick.LJJI("sort_by", str);
        eventOuterSortClick.post();
        FilterViewModel filterViewModel = filterPriceView.b;
        String simpleName = null;
        if (filterViewModel != null && (selectStatusHelper = filterViewModel.l) != null && (selectListStatusLJIIIZ = selectStatusHelper.LJIIIZ()) != null && (subSelectItemList = selectListStatusLJIIIZ.getSubSelectItemList()) != null) {
            for (SelectItemStatus selectItemStatus : subSelectItemList) {
                if (Intrinsics.areEqual(selectItemStatus.getType(), "sort") && (renderItemLIZ = filterPriceView.LIZ()) != null) {
                    if (filterPriceView.LIZIZ()) {
                        if (filterPriceView.u == filterPriceView.s) {
                            FilterViewModel filterViewModel2 = filterPriceView.b;
                            if (filterViewModel2 != null && (selectStatusHelper2 = filterViewModel2.l) != null && (mapLIZJ = selectStatusHelper2.LIZJ()) != null) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(renderItemLIZ.getDataId());
                                sb.append("_asc");
                                businessItem2 = mapLIZJ.get(StringBuilderCache.release(sb));
                            }
                        } else {
                            FilterViewModel filterViewModel3 = filterPriceView.b;
                            if (filterViewModel3 != null && (selectStatusHelper3 = filterViewModel3.l) != null && (mapLIZJ2 = selectStatusHelper3.LIZJ()) != null) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append(renderItemLIZ.getDataId());
                                sb2.append("_desc");
                                businessItem2 = mapLIZJ2.get(StringBuilderCache.release(sb2));
                            }
                        }
                    } else {
                        businessItem2 = renderItemLIZ.getBusinessItem();
                    }
                    if (businessItem2 != null) {
                        selectItemStatus.setType(businessItem2.getType());
                        selectItemStatus.setLogText(businessItem2.getLogText());
                        selectItemStatus.setConditionField(businessItem2.getConditionField());
                        selectItemStatus.setConditionValue(businessItem2.getConditionValue());
                        selectItemStatus.setMinInterval(businessItem2.getMinInterval());
                        selectItemStatus.setMaxInterval(businessItem2.getMaxInterval());
                    }
                }
            }
        }
        RenderItem renderItemLIZ3 = filterPriceView.LIZ();
        if (renderItemLIZ3 != null) {
            filterPriceView.LJIIJ(renderItemLIZ3);
        }
        FilterViewModel filterViewModel4 = filterPriceView.b;
        if (filterViewModel4 != null && (interfaceC1186810gse = filterViewModel4.p) != null) {
            SearchResultParam searchResultParam = new SearchResultParam();
            searchResultParam.scrollTo = "to_sort";
            searchResultParam.setEnterMethod("by_sort");
            CommodityResultParam commodityResultParam = searchResultParam.getCommodityResultParam();
            if (filterPriceView.u != filterPriceView.f12124t) {
                str2 = "价格升序";
            }
            commodityResultParam.setSortBy(str2);
            CommodityResultParam commodityResultParam2 = searchResultParam.getCommodityResultParam();
            RenderItem renderItemLIZ4 = filterPriceView.LIZ();
            if (renderItemLIZ4 != null && (businessItem = renderItemLIZ4.getBusinessItem()) != null) {
                logText = businessItem.getLogText();
            } else {
                logText = null;
            }
            commodityResultParam2.setFilterOption(logText);
            CommodityResultParam commodityResultParam3 = searchResultParam.getCommodityResultParam();
            RenderItem renderItemLIZ5 = filterPriceView.LIZ();
            if (renderItemLIZ5 != null) {
                dataId = renderItemLIZ5.getDataId();
            } else {
                dataId = null;
            }
            commodityResultParam3.setFilterOptionId(dataId);
            interfaceC1186810gse.search(true, false, searchResultParam, false);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb3 = new StringBuilder();
                sb3.append(System.currentTimeMillis());
                sb3.append(",2,");
                sb3.append(filterPriceView.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.fi.com3.FilterPriceView", "com_ss_android_ugc_aweme_search_filter_component_FilterPriceView_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FilterPriceView(View root, LinearLayout linearLayout, SmartImageView smartImageView, SmartImageView smartImageView2, TextView textView, FilterCornerBg filterCornerBg) {
        super(root, linearLayout, smartImageView, smartImageView2, null, textView, filterCornerBg);
        Intrinsics.checkNotNullParameter(root, "root");
        this.s = 1;
        this.f12124t = 2;
        this.u = 2;
    }
}
