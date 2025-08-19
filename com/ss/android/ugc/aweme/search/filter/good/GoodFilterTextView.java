package com.ss.android.ugc.aweme.search.filter.good;

import X.C0BFW;
import X.C0YN2;
import X.C1186590gsI;
import X.C1187580gtt;
import X.C1187600gtv;
import X.C877120YMh;
import X.C877210YMq;
import X.C895310Yxa;
import X.InterfaceC1186810gse;
import X.InterfaceC1188230guw;
import android.content.Context;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.commodity.holder.selects.filters.items.FilterCornerBg;
import com.ss.android.ugc.aweme.discover.model.commodity.select.BaseSelectItemView;
import com.ss.android.ugc.aweme.discover.model.commodity.select.BusinessItem;
import com.ss.android.ugc.aweme.discover.model.commodity.select.RenderItem;
import com.ss.android.ugc.aweme.discover.model.commodity.select.RenderLine;
import com.ss.android.ugc.aweme.discover.model.commodity.select.SelectItemStatus;
import com.ss.android.ugc.aweme.discover.model.commodity.select.SelectStatusHelper;
import com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService;
import com.ss.android.ugc.aweme.search.components.filter.FilterContainerView;
import com.ss.android.ugc.aweme.search.components.filter.FilterViewModel;
import com.ss.android.ugc.aweme.search.components.filter.mob.TrendingWordsClickMobEvent;
import com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService;
import com.ss.android.ugc.aweme.search.mob.BaseFilterMobEvent;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.model.commodity.CommodityResultParam;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS551S0200000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public class GoodFilterTextView extends C1187580gtt implements View.OnLayoutChangeListener, C0BFW {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ int f12128t = 0;
    public boolean s;

    public static final class Companion {

        public static final class EventOuterFilterClick extends BaseFilterMobEvent<EventOuterFilterClick> {
            public EventOuterFilterClick() {
                super("choose_search_filter");
            }
        }

        public static final class EventOuterFilterShow extends BaseFilterMobEvent<EventOuterFilterShow> {
            public EventOuterFilterShow() {
                super("search_filter_show");
            }
        }

        public static final class EventOuterSortClick extends BaseFilterMobEvent<EventOuterSortClick> {
            public EventOuterSortClick() {
                super("choose_search_sort");
            }
        }

        public static GoodFilterTextView LIZ(ViewGroup parent) throws Throwable {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            Intrinsics.checkNotNullParameter(parent, "parent");
            if (C877120YMh.LIZ) {
                ISearchBusinessService.LIZ.getClass();
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = C877210YMq.LIZ().LJJJJJ(R.layout.__res_0x7f0d2fe1, parent);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2fe1, parent, false);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.in1);
            LinearLayout linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.inx);
            SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.iny);
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.in2);
            SmartImageView smartImageView2 = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.in0);
            FilterCornerBg filterCornerBg = (FilterCornerBg) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.inw);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            return new GoodFilterTextView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, linearLayout, smartImageView, smartImageView2, textView, filterCornerBg);
        }
    }

    public void LJJJ() {
        CopyOnWriteArraySet<C0BFW> scrollChangeListeners;
        CopyOnWriteArraySet<C0BFW> scrollChangeListeners2;
        if (this.s) {
            return;
        }
        this.a.removeOnLayoutChangeListener(this);
        this.a.addOnLayoutChangeListener(this);
        FilterContainerView filterContainerViewLJJIJIL = C1187580gtt.LJJIJIL(this.a);
        if (filterContainerViewLJJIJIL != null && (scrollChangeListeners2 = filterContainerViewLJJIJIL.getScrollChangeListeners()) != null) {
            scrollChangeListeners2.remove(this);
        }
        FilterContainerView filterContainerViewLJJIJIL2 = C1187580gtt.LJJIJIL(this.a);
        if (filterContainerViewLJJIJIL2 != null && (scrollChangeListeners = filterContainerViewLJJIJIL2.getScrollChangeListeners()) != null) {
            scrollChangeListeners.add(this);
        }
    }

    @Override // X.AbstractViewOnClickListenerC1187620gtx, com.ss.android.ugc.aweme.discover.model.commodity.select.BaseSelectItemView
    public void onPutCachedPool() {
        super.onPutCachedPool();
        IMExtKt.LJIILJJIL(this.a, 0);
        IMExtKt.setLeftMargin(this.a, 0);
        this.a.setAlpha(1.0f);
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        LinearLayout linearLayout = this.g;
        if (linearLayout != null) {
            linearLayout.setPadding(iRoundToInt, 0, iRoundToInt, 0);
        }
        this.a.setPadding(0, 0, 0, 0);
        this.p = null;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.a, new FrameLayout.LayoutParams(-2, -2));
        this.s = false;
    }

    @Override // com.ss.android.ugc.aweme.discover.model.commodity.select.BaseSelectItemView
    public void LJII() {
        RenderItem renderItemLIZ;
        String type;
        if (this.s || (renderItemLIZ = LIZ()) == null) {
            return;
        }
        FilterContainerView filterContainerViewLJJIJIL = C1187580gtt.LJJIJIL(this.a);
        if (filterContainerViewLJJIJIL != null) {
            if (this.a.getWidth() != 0 && filterContainerViewLJJIJIL.getWidth() != 0) {
                int left = filterContainerViewLJJIJIL.getLeft();
                int right = filterContainerViewLJJIJIL.getRight();
                int i = C0YN2.LIZLLL(this.a)[0];
                if ((left <= i && i <= right) || renderItemLIZ.isFromUpdateSelect()) {
                    if (ABManager.getInstance().getIntValue(true, "ecom_search_mob_async", 31744, 0) == 1) {
                        SearchTool.LJIILIIL(new ALambdaS551S0200000_26(this, renderItemLIZ, 57));
                    } else {
                        LJJJJI(renderItemLIZ);
                    }
                    this.s = true;
                    return;
                }
                return;
            }
            return;
        }
        BusinessItem businessItem = renderItemLIZ.getBusinessItem();
        if (businessItem != null) {
            type = businessItem.getType();
        } else {
            type = null;
        }
        if (!Intrinsics.areEqual(type, "sort")) {
            return;
        }
        if (ABManager.getInstance().getIntValue(true, "ecom_search_mob_async", 31744, 0) == 1) {
            SearchTool.LJIILIIL(new ALambdaS551S0200000_26(this, renderItemLIZ, 58));
        } else {
            LJJJJIZL(renderItemLIZ);
        }
        this.s = true;
    }

    public final RenderItem LJJJI() {
        boolean z;
        RenderItem renderItemLIZ;
        RenderLine renderLine;
        List<RenderItem> renderItemList;
        String needMutex;
        SelectItemStatus selectItemStatusLIZ;
        SelectStatusHelper selectStatusHelper;
        SelectStatusHelper selectStatusHelper2;
        SelectStatusHelper selectStatusHelper3;
        SelectStatusHelper selectStatusHelper4;
        String needMutex2;
        RenderItem renderItemLIZ2 = LIZ();
        if (renderItemLIZ2 != null && (needMutex2 = renderItemLIZ2.getNeedMutex()) != null && StringExtKt.isNotNullOrEmpty(needMutex2)) {
            z = true;
        } else {
            z = false;
        }
        SelectItemStatus selectItemStatusLIZ2 = null;
        if (z && (renderItemLIZ = LIZ()) != null && (renderLine = renderItemLIZ.getRenderLine()) != null && (renderItemList = renderLine.getRenderItemList()) != null) {
            for (RenderItem renderItem : renderItemList) {
                String needMutex3 = renderItem.getNeedMutex();
                RenderItem renderItemLIZ3 = LIZ();
                if (renderItemLIZ3 != null) {
                    needMutex = renderItemLIZ3.getNeedMutex();
                } else {
                    needMutex = null;
                }
                if (Intrinsics.areEqual(needMutex3, needMutex)) {
                    if (Intrinsics.areEqual(renderItem.isDefaultSelect(), Boolean.TRUE)) {
                        BaseSelectItemView renderView = renderItem.getRenderView();
                        if (renderView != null) {
                            renderView.LJIILIIL(true);
                        }
                        List<RenderItem> childrenComponent = renderItem.getChildrenComponent();
                        if (childrenComponent == null) {
                            String statusPath = renderItem.getStatusPath();
                            FilterViewModel filterViewModel = this.b;
                            if (filterViewModel != null && (selectStatusHelper4 = filterViewModel.l) != null) {
                                selectItemStatusLIZ2 = selectStatusHelper4.LIZ(renderItem);
                            }
                            FilterViewModel filterViewModel2 = this.b;
                            if (filterViewModel2 != null && (selectStatusHelper3 = filterViewModel2.l) != null) {
                                selectStatusHelper3.LJIL(statusPath, selectItemStatusLIZ2, false);
                            }
                        } else {
                            Iterator<T> it = childrenComponent.iterator();
                            while (it.hasNext()) {
                                BaseSelectItemView renderView2 = ((RenderItem) it.next()).getRenderView();
                                if (renderView2 != null) {
                                    renderView2.LJIJ();
                                }
                            }
                        }
                    } else {
                        List<RenderItem> childrenComponent2 = renderItem.getChildrenComponent();
                        if (childrenComponent2 != null) {
                            for (RenderItem renderItem2 : childrenComponent2) {
                                if (Intrinsics.areEqual(renderItem2.isDefaultSelect(), Boolean.TRUE)) {
                                    BaseSelectItemView renderView3 = renderItem.getRenderView();
                                    if (renderView3 != null) {
                                        renderView3.LJIILIIL(true);
                                    }
                                    BaseSelectItemView renderView4 = renderItem2.getRenderView();
                                    if (renderView4 != null) {
                                        renderView4.LJIILIIL(true);
                                    }
                                    String statusPath2 = renderItem2.getStatusPath();
                                    FilterViewModel filterViewModel3 = this.b;
                                    if (filterViewModel3 != null && (selectStatusHelper2 = filterViewModel3.l) != null) {
                                        selectItemStatusLIZ = selectStatusHelper2.LIZ(renderItem2);
                                    } else {
                                        selectItemStatusLIZ = null;
                                    }
                                    FilterViewModel filterViewModel4 = this.b;
                                    if (filterViewModel4 != null && (selectStatusHelper = filterViewModel4.l) != null) {
                                        selectStatusHelper.LJIL(statusPath2, selectItemStatusLIZ, false);
                                    }
                                }
                            }
                        }
                    }
                    return renderItem;
                }
            }
        }
        return null;
    }

    @Override // X.C1187580gtt
    public void LJJIJIIJIL() {
        String type;
        String type2;
        String logText;
        int iLIZJ;
        InterfaceC1186810gse interfaceC1186810gse;
        String logText2;
        Map<String, Object> logInfo;
        SearchResultParam searchResultParamI0;
        InterfaceC1186810gse interfaceC1186810gse2;
        Unit unit;
        InterfaceC1186810gse interfaceC1186810gse3;
        InterfaceC1188230guw mob;
        String logText3;
        int iLIZJ2;
        Map<String, Object> logInfo2;
        SearchResultParam searchResultParamI02;
        SearchResultParam searchResultParamI03;
        String text;
        InterfaceC1186810gse interfaceC1186810gse4;
        InterfaceC1188230guw mob2;
        InterfaceC1186810gse interfaceC1186810gse5;
        Map<String, Object> logInfo3;
        Object objCreateFailure;
        InterfaceC1186810gse interfaceC1186810gse6;
        InterfaceC1188230guw mob3;
        String componentId;
        String type3;
        String logText4;
        int iLIZJ3;
        Map<String, Object> logInfo4;
        InterfaceC1186810gse interfaceC1186810gse7;
        RenderItem renderItemLIZ = LIZ();
        if (renderItemLIZ == null) {
            return;
        }
        String str = "selected";
        if (renderItemLIZ.getParentRenderItem() != null) {
            RenderItem parentRenderItem = renderItemLIZ.getParentRenderItem();
            if (parentRenderItem != null) {
                componentId = parentRenderItem.getComponentId();
            } else {
                componentId = null;
            }
            if (!Intrinsics.areEqual(componentId, "c_select_sideslip")) {
                BusinessItem businessItem = renderItemLIZ.getBusinessItem();
                if (businessItem != null) {
                    type3 = businessItem.getType();
                } else {
                    type3 = null;
                }
                if (!Intrinsics.areEqual(type3, "filter")) {
                    Companion.EventOuterSortClick eventOuterSortClick = new Companion.EventOuterSortClick();
                    ItemMobParam itemMobParamLJJJIL = LJJJIL();
                    this.a.getContext();
                    C1187600gtv.LIZ(eventOuterSortClick, itemMobParamLJJJIL, renderItemLIZ, this.b);
                    eventOuterSortClick.LJJI("sort_by", renderItemLIZ.getText());
                    eventOuterSortClick.post();
                    BusinessItem businessItem2 = renderItemLIZ.getBusinessItem();
                    if (businessItem2 != null) {
                        logText4 = businessItem2.getLogText();
                    } else {
                        logText4 = null;
                    }
                    if (Intrinsics.areEqual(renderItemLIZ.getDataId(), "filter_by_living")) {
                        iLIZJ3 = 0;
                    } else {
                        iLIZJ3 = LIZJ();
                    }
                    if (!LIZIZ()) {
                        str = "unchecked";
                    }
                    String componentType = renderItemLIZ.getComponentType();
                    Companion.EventOuterFilterClick eventOuterFilterClick = new Companion.EventOuterFilterClick();
                    ItemMobParam itemMobParamLJJJIL2 = LJJJIL();
                    this.a.getContext();
                    C1187600gtv.LIZ(eventOuterFilterClick, itemMobParamLJJJIL2, renderItemLIZ, this.b);
                    BusinessItem businessItem3 = renderItemLIZ.getBusinessItem();
                    if (businessItem3 != null) {
                        logInfo4 = businessItem3.getLogInfo();
                    } else {
                        logInfo4 = null;
                    }
                    eventOuterFilterClick.LJJ(logInfo4, false);
                    eventOuterFilterClick.LJLLILLLL(String.valueOf(iLIZJ3));
                    eventOuterFilterClick.LJLLI(ProfileManager.VERSION);
                    eventOuterFilterClick.LJLJL(logText4);
                    eventOuterFilterClick.LJLJLLL(componentType);
                    eventOuterFilterClick.LJLLL(str);
                    eventOuterFilterClick.post();
                    FilterViewModel filterViewModel = this.b;
                    if (filterViewModel != null && (interfaceC1186810gse7 = filterViewModel.p) != null) {
                        SearchResultParam searchResultParam = new SearchResultParam();
                        searchResultParam.setEnterMethod("by_sort");
                        searchResultParam.getCommodityResultParam().setIsHidden(ProfileManager.VERSION);
                        searchResultParam.getCommodityResultParam().setFilterOptionType(renderItemLIZ.getComponentType());
                        searchResultParam.getCommodityResultParam().setFilterOption(logText4);
                        searchResultParam.getCommodityResultParam().setFilterOptionId(renderItemLIZ.getDataId());
                        searchResultParam.getCommodityResultParam().setSortBy(renderItemLIZ.getText());
                        interfaceC1186810gse7.search(true, false, searchResultParam, false);
                        return;
                    }
                    return;
                }
                return;
            }
        }
        BusinessItem businessItem4 = renderItemLIZ.getBusinessItem();
        if (businessItem4 != null) {
            type = businessItem4.getType();
        } else {
            type = null;
        }
        String str2 = "to_sort";
        if (Intrinsics.areEqual(type, "filter")) {
            BusinessItem businessItem5 = renderItemLIZ.getBusinessItem();
            if (businessItem5 != null) {
                logText3 = businessItem5.getLogText();
            } else {
                logText3 = null;
            }
            if (Intrinsics.areEqual(renderItemLIZ.getDataId(), "filter_by_living")) {
                iLIZJ2 = 0;
            } else {
                iLIZJ2 = LIZJ();
            }
            if (!LIZIZ()) {
                str = "unchecked";
            }
            String componentType2 = renderItemLIZ.getComponentType();
            RenderItem renderItemLIZ2 = LIZ();
            if (renderItemLIZ2 != null && Intrinsics.areEqual(renderItemLIZ2.getCounterElection(), Boolean.TRUE) && !LIZIZ()) {
                LJJJI();
            }
            Companion.EventOuterFilterClick eventOuterFilterClick2 = new Companion.EventOuterFilterClick();
            ItemMobParam itemMobParamLJJJIL3 = LJJJIL();
            this.a.getContext();
            C1187600gtv.LIZ(eventOuterFilterClick2, itemMobParamLJJJIL3, renderItemLIZ, this.b);
            BusinessItem businessItem6 = renderItemLIZ.getBusinessItem();
            if (businessItem6 != null) {
                logInfo2 = businessItem6.getLogInfo();
            } else {
                logInfo2 = null;
            }
            eventOuterFilterClick2.LJJ(logInfo2, false);
            eventOuterFilterClick2.LJLLILLLL(String.valueOf(iLIZJ2));
            eventOuterFilterClick2.LJLLI("0");
            eventOuterFilterClick2.LJLJL(logText3);
            eventOuterFilterClick2.LJLJLLL(componentType2);
            eventOuterFilterClick2.LJLLL(str);
            FilterViewModel filterViewModel2 = this.b;
            if (filterViewModel2 != null && (interfaceC1186810gse6 = filterViewModel2.p) != null && (mob3 = interfaceC1186810gse6.getMob()) != null) {
                searchResultParamI02 = mob3.i0();
            } else {
                searchResultParamI02 = null;
            }
            eventOuterFilterClick2.LJJI("filter_source", LJJJJ(searchResultParamI02));
            Intrinsics.checkNotNull(eventOuterFilterClick2, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseFilterMobEvent");
            eventOuterFilterClick2.post();
            FilterViewModel filterViewModel3 = this.b;
            if (filterViewModel3 != null && (interfaceC1186810gse5 = filterViewModel3.p) != null) {
                SearchResultParam searchResultParam2 = new SearchResultParam();
                if (!Intrinsics.areEqual(renderItemLIZ.getDataId(), "filter_by_living")) {
                    str2 = "to_filter";
                }
                searchResultParam2.scrollTo = str2;
                searchResultParam2.getCommodityResultParam().setFilterOption(logText3);
                searchResultParam2.getCommodityResultParam().setFilterOptionId(renderItemLIZ.getDataId());
                CommodityResultParam commodityResultParam = searchResultParam2.getCommodityResultParam();
                BusinessItem businessItem7 = renderItemLIZ.getBusinessItem();
                if (businessItem7 != null) {
                    logInfo3 = businessItem7.getLogInfo();
                } else {
                    logInfo3 = null;
                }
                commodityResultParam.setFilterLogInfo(logInfo3);
                searchResultParam2.getCommodityResultParam().setIsHidden("0");
                searchResultParam2.getCommodityResultParam().setTabSearchType(str);
                searchResultParam2.getCommodityResultParam().setFilterOptionType(renderItemLIZ.getComponentType());
                String str3 = this.p;
                if (str3 != null) {
                    searchResultParam2.getCommodityResultParam().setSearchForceInsertInfo(str3);
                    searchResultParam2.setEnterMethod("box_banner_allowance");
                    try {
                        objCreateFailure = new JSONObject().put("search_force_insert_info", str3);
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.fi.goo3.goo20", "doact", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    if (Result.m1872isFailureimpl(objCreateFailure)) {
                        objCreateFailure = null;
                    }
                    searchResultParam2.setClientEngineExtra(String.valueOf(objCreateFailure));
                    this.p = null;
                }
                interfaceC1186810gse5.search(false, false, searchResultParam2, false);
            }
            String groupId = renderItemLIZ.getGroupId();
            if (groupId == null || !StringExtKt.isNotNullOrEmpty(groupId)) {
                return;
            }
            FilterViewModel filterViewModel4 = this.b;
            if (filterViewModel4 != null && (interfaceC1186810gse4 = filterViewModel4.p) != null && (mob2 = interfaceC1186810gse4.getMob()) != null) {
                searchResultParamI03 = mob2.i0();
            } else {
                searchResultParamI03 = null;
            }
            TrendingWordsClickMobEvent trendingWordsClickMobEvent = new TrendingWordsClickMobEvent();
            trendingWordsClickMobEvent.LJJIIZ(LJJJIL().LJIIL);
            trendingWordsClickMobEvent.LJJIII(renderItemLIZ.getImprId());
            trendingWordsClickMobEvent.LJJIJL(renderItemLIZ.getQueryId());
            trendingWordsClickMobEvent.LJJJ("filter_search_words_bar");
            Context context = this.a.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            LJJIIZI(trendingWordsClickMobEvent, searchResultParamI03, context);
            trendingWordsClickMobEvent.LJJIJLIJ(LJJJIL().LJFF);
            trendingWordsClickMobEvent.LJJIJIIJI(LJJJIL().LJJLIIIJJI);
            trendingWordsClickMobEvent.LJJIJIL(renderItemLIZ.getGroupId());
            trendingWordsClickMobEvent.LJJIL(renderItemLIZ.getText());
            trendingWordsClickMobEvent.LJJIJ(renderItemLIZ.getFilterOptionRank());
            RenderItem parentRenderItem2 = renderItemLIZ.getParentRenderItem();
            if (parentRenderItem2 != null) {
                text = parentRenderItem2.getText();
            } else {
                text = null;
            }
            trendingWordsClickMobEvent.LJJIJIIJIL(text);
            trendingWordsClickMobEvent.post();
            return;
        }
        BusinessItem businessItem8 = renderItemLIZ.getBusinessItem();
        if (businessItem8 != null) {
            type2 = businessItem8.getType();
        } else {
            type2 = null;
        }
        if (Intrinsics.areEqual(type2, "tab")) {
            BusinessItem businessItem9 = renderItemLIZ.getBusinessItem();
            if (businessItem9 != null) {
                logText2 = businessItem9.getLogText();
            } else {
                logText2 = null;
            }
            if (!LIZIZ()) {
                str = "unchecked";
            }
            String componentType3 = renderItemLIZ.getComponentType();
            Companion.EventOuterFilterClick eventOuterFilterClick3 = new Companion.EventOuterFilterClick();
            ItemMobParam itemMobParamLJJJIL4 = LJJJIL();
            this.a.getContext();
            C1187600gtv.LIZ(eventOuterFilterClick3, itemMobParamLJJJIL4, renderItemLIZ, this.b);
            BusinessItem businessItem10 = renderItemLIZ.getBusinessItem();
            if (businessItem10 != null) {
                logInfo = businessItem10.getLogInfo();
            } else {
                logInfo = null;
            }
            eventOuterFilterClick3.LJJ(logInfo, false);
            eventOuterFilterClick3.LJLLILLLL(String.valueOf(LIZJ()));
            eventOuterFilterClick3.LJLLI("0");
            eventOuterFilterClick3.LJLJL(logText2);
            eventOuterFilterClick3.LJLJLLL(componentType3);
            eventOuterFilterClick3.LJLLL(str);
            FilterViewModel filterViewModel5 = this.b;
            if (filterViewModel5 != null && (interfaceC1186810gse3 = filterViewModel5.p) != null && (mob = interfaceC1186810gse3.getMob()) != null) {
                searchResultParamI0 = mob.i0();
            } else {
                searchResultParamI0 = null;
            }
            eventOuterFilterClick3.LJJI("filter_source", LJJJJ(searchResultParamI0));
            Intrinsics.checkNotNull(eventOuterFilterClick3, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseFilterMobEvent");
            eventOuterFilterClick3.post();
            EcommerceService.LIZ.getClass();
            EcommerceService ecommerceServiceLIZIZ = C895310Yxa.LIZIZ();
            if (ecommerceServiceLIZIZ != null && ecommerceServiceLIZIZ.LJJIIZ(this.a.getContext())) {
                String str4 = "";
                if (LIZIZ()) {
                    ISearchBusinessService.LIZ.getClass();
                    ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
                    if (iSearchBusinessServiceLIZIZ != null) {
                        iSearchBusinessServiceLIZIZ.LJJJJ(null, renderItemLIZ.getTabType(), null, null);
                        unit = Unit.INSTANCE;
                    } else {
                        unit = null;
                    }
                    EventBusWrapper.post(unit);
                    EcommerceService ecommerceServiceLIZIZ2 = C895310Yxa.LIZIZ();
                    if (ecommerceServiceLIZIZ2 == null) {
                        return;
                    }
                    String tabType = renderItemLIZ.getTabType();
                    if (tabType != null) {
                        str4 = tabType;
                    }
                    ecommerceServiceLIZIZ2.switchEcomTab(str4, "switch_tab", null, "click_commodity_tab_filter");
                    return;
                }
                Unit unit2 = null;
                ISearchBusinessService.LIZ.getClass();
                ISearchBusinessService iSearchBusinessServiceLIZIZ2 = C877210YMq.LIZIZ();
                if (iSearchBusinessServiceLIZIZ2 != null) {
                    iSearchBusinessServiceLIZIZ2.LJJJJ(null, renderItemLIZ.getCountTabType(), null, null);
                    unit2 = Unit.INSTANCE;
                }
                EventBusWrapper.post(unit2);
                EcommerceService ecommerceServiceLIZIZ3 = C895310Yxa.LIZIZ();
                if (ecommerceServiceLIZIZ3 != null) {
                    String countTabType = renderItemLIZ.getCountTabType();
                    if (countTabType != null) {
                        str4 = countTabType;
                    }
                    ecommerceServiceLIZIZ3.switchEcomTab(str4, "switch_tab", null, "click_commodity_tab_filter");
                }
                C1186590gsI.LIZ.storeBoolean("filter_tab_reverse_guide_key", true);
                return;
            }
            Map<String, Object> logInfo5 = null;
            FilterViewModel filterViewModel6 = this.b;
            if (filterViewModel6 == null || (interfaceC1186810gse2 = filterViewModel6.p) == null) {
                return;
            }
            SearchResultParam searchResultParam3 = new SearchResultParam();
            searchResultParam3.scrollTo = "to_sort";
            searchResultParam3.getCommodityResultParam().setIsHidden("0");
            searchResultParam3.getCommodityResultParam().setFilterOptionType(renderItemLIZ.getComponentType());
            searchResultParam3.getCommodityResultParam().setFilterOption(logText2);
            searchResultParam3.getCommodityResultParam().setFilterOptionId(renderItemLIZ.getDataId());
            CommodityResultParam commodityResultParam2 = searchResultParam3.getCommodityResultParam();
            BusinessItem businessItem11 = renderItemLIZ.getBusinessItem();
            if (businessItem11 != null) {
                logInfo5 = businessItem11.getLogInfo();
            }
            commodityResultParam2.setFilterLogInfo(logInfo5);
            searchResultParam3.getCommodityResultParam().setTabSearchType(str);
            searchResultParam3.getCommodityResultParam().setClearLastFormat(!LIZIZ());
            interfaceC1186810gse2.search(false, false, searchResultParam3, false);
            return;
        }
        Map<String, Object> logInfo6 = null;
        Companion.EventOuterSortClick eventOuterSortClick2 = new Companion.EventOuterSortClick();
        ItemMobParam itemMobParamLJJJIL5 = LJJJIL();
        this.a.getContext();
        C1187600gtv.LIZ(eventOuterSortClick2, itemMobParamLJJJIL5, renderItemLIZ, this.b);
        eventOuterSortClick2.LJJI("sort_by", renderItemLIZ.getText());
        eventOuterSortClick2.post();
        BusinessItem businessItem12 = renderItemLIZ.getBusinessItem();
        if (businessItem12 != null) {
            logText = businessItem12.getLogText();
        } else {
            logText = null;
        }
        if (Intrinsics.areEqual(renderItemLIZ.getDataId(), "filter_by_living")) {
            iLIZJ = 0;
        } else {
            iLIZJ = LIZJ();
        }
        if (!LIZIZ()) {
            str = "unchecked";
        }
        String componentType4 = renderItemLIZ.getComponentType();
        RenderItem renderItemLIZ3 = LIZ();
        if (renderItemLIZ3 != null && Intrinsics.areEqual(renderItemLIZ3.getCounterElection(), Boolean.TRUE) && !LIZIZ()) {
            LJJJI();
        }
        Companion.EventOuterFilterClick eventOuterFilterClick4 = new Companion.EventOuterFilterClick();
        ItemMobParam itemMobParamLJJJIL6 = LJJJIL();
        this.a.getContext();
        C1187600gtv.LIZ(eventOuterFilterClick4, itemMobParamLJJJIL6, renderItemLIZ, this.b);
        BusinessItem businessItem13 = renderItemLIZ.getBusinessItem();
        if (businessItem13 != null) {
            logInfo6 = businessItem13.getLogInfo();
        }
        eventOuterFilterClick4.LJJ(logInfo6, false);
        eventOuterFilterClick4.LJLLILLLL(String.valueOf(iLIZJ));
        eventOuterFilterClick4.LJLLI("0");
        eventOuterFilterClick4.LJLJL(logText);
        eventOuterFilterClick4.LJLJLLL(componentType4);
        eventOuterFilterClick4.LJLLL(str);
        eventOuterFilterClick4.post();
        FilterViewModel filterViewModel7 = this.b;
        if (filterViewModel7 == null || (interfaceC1186810gse = filterViewModel7.p) == null) {
            return;
        }
        SearchResultParam searchResultParam4 = new SearchResultParam();
        searchResultParam4.setEnterMethod("by_sort");
        searchResultParam4.getCommodityResultParam().setIsHidden("0");
        searchResultParam4.getCommodityResultParam().setFilterOption(logText);
        searchResultParam4.getCommodityResultParam().setFilterOptionId(renderItemLIZ.getDataId());
        searchResultParam4.getCommodityResultParam().setFilterOptionType(componentType4);
        searchResultParam4.getCommodityResultParam().setSortBy(renderItemLIZ.getText());
        interfaceC1186810gse.search(true, false, searchResultParam4, false);
    }

    public static String LJJJJ(SearchResultParam searchResultParam) {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        String string = null;
        if (searchResultParam == null) {
            return null;
        }
        if (StringExtKt.isNotNullOrEmpty(searchResultParam.getClientEngineExtra())) {
            try {
                String clientEngineExtra = searchResultParam.getClientEngineExtra();
                if (clientEngineExtra != null) {
                    jSONObject = new JSONObject(clientEngineExtra);
                } else {
                    jSONObject = null;
                }
                if (jSONObject == null || (jSONObject2 = JSONObjectProtectorUtils.getJSONObject(jSONObject, "select_status")) == null) {
                    return null;
                }
                string = JSONObjectProtectorUtils.getString(jSONObject2, "filter_source");
                return string;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.fi.goo3.goo20", "gfilso", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        return string;
    }

    @Override // X.C1187580gtt, com.ss.android.ugc.aweme.discover.model.commodity.select.BaseSelectItemView
    public void LJIIJ(RenderItem renderItem) {
        String widthStrategy;
        LinearLayout linearLayout;
        Intrinsics.checkNotNullParameter(renderItem, "renderItem");
        super.LJIIJ(renderItem);
        RenderLine renderLine = renderItem.getRenderLine();
        if (renderLine != null && (widthStrategy = renderLine.getWidthStrategy()) != null && widthStrategy.equals("tabQuickFilterCombined") && Intrinsics.areEqual(renderItem.getComponentType(), "sort") && (linearLayout = this.g) != null) {
            linearLayout.setPadding(0, 0, 0, 0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0019  */
    @Override // X.C1187580gtt, X.AbstractC1186690gsS, X.AbstractViewOnClickListenerC1187620gtx, android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onClick(android.view.View r4) {
        /*
            r3 = this;
            com.ss.android.ugc.route_monitor.impl.ViewEventTracker.onViewClick(r4)
            com.ss.android.ugc.aweme.discover.model.commodity.select.RenderItem r0 = r3.LIZ()
            r2 = 0
            if (r0 == 0) goto L1f
            java.lang.String r1 = r0.getComponentType()
            if (r1 == 0) goto L1f
            java.lang.String r0 = "tab"
            boolean r1 = r1.equals(r0)
            r0 = 1
            if (r1 != r0) goto L1f
        L19:
            r3.e = r2
        L1b:
            super.onClick(r4)
            return
        L1f:
            boolean r0 = X.C21052086l.LIZ
            boolean r0 = X.C21052086l.LIZ
            if (r0 == 0) goto L1b
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.filter.good.GoodFilterTextView.onClick(android.view.View):void");
    }

    public final void LJJJJIZL(RenderItem renderItem) {
        String type;
        int iLIZJ;
        if (Intrinsics.areEqual(renderItem.getDisableSelected(), Boolean.TRUE)) {
            return;
        }
        BusinessItem businessItem = renderItem.getBusinessItem();
        Map<String, Object> logInfo = null;
        if (businessItem != null) {
            type = businessItem.getType();
        } else {
            type = null;
        }
        if (Intrinsics.areEqual(type, "sort")) {
            ItemMobParam itemMobParamLJJJIL = LJJJIL();
            if (Intrinsics.areEqual(renderItem.getDataId(), "filter_by_living")) {
                iLIZJ = 0;
            } else {
                iLIZJ = LIZJ();
            }
            Companion.EventOuterFilterShow eventOuterFilterShow = new Companion.EventOuterFilterShow();
            this.a.getContext();
            C1187600gtv.LIZ(eventOuterFilterShow, itemMobParamLJJJIL, renderItem, this.b);
            BusinessItem businessItem2 = renderItem.getBusinessItem();
            if (businessItem2 != null) {
                logInfo = businessItem2.getLogInfo();
            }
            eventOuterFilterShow.LJJ(logInfo, false);
            eventOuterFilterShow.LJLLILLLL(String.valueOf(iLIZJ));
            eventOuterFilterShow.LJLLI(ProfileManager.VERSION);
            eventOuterFilterShow.LJJI("filter_option_rank", String.valueOf(iLIZJ));
            Intrinsics.checkNotNull(eventOuterFilterShow, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseFilterMobEvent");
            eventOuterFilterShow.LJLJLLL(renderItem.getComponentType());
            eventOuterFilterShow.post();
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.model.commodity.select.BaseSelectItemView
    public final void LJIIIIZZ(SelectItemStatus selectItemStatus) {
        Object obj;
        Object obj2;
        Boolean bool;
        String text;
        String componentType;
        BusinessItem businessItem;
        BusinessItem businessItem2;
        Map<String, Object> extraInfo;
        Map<String, Object> extraInfo2;
        Map<String, Object> logInfo = null;
        if (selectItemStatus != null && (extraInfo2 = selectItemStatus.getExtraInfo()) != null) {
            obj = extraInfo2.get("search_filter_source");
        } else {
            obj = null;
        }
        if (!(obj instanceof String)) {
            obj = null;
        }
        if (selectItemStatus != null && (extraInfo = selectItemStatus.getExtraInfo()) != null) {
            obj2 = extraInfo.get("search_from_js");
        } else {
            obj2 = null;
        }
        if (obj2 instanceof Boolean) {
            bool = (Boolean) obj2;
        } else {
            bool = null;
        }
        if ("coupon_popup".equals(obj) && bool != null && bool.booleanValue()) {
            Companion.EventOuterFilterClick eventOuterFilterClick = new Companion.EventOuterFilterClick();
            ItemMobParam itemMobParamLJJJIL = LJJJIL();
            RenderItem renderItemLIZ = LIZ();
            this.a.getContext();
            C1187600gtv.LIZ(eventOuterFilterClick, itemMobParamLJJJIL, renderItemLIZ, this.b);
            RenderItem renderItemLIZ2 = LIZ();
            if (renderItemLIZ2 != null && (businessItem2 = renderItemLIZ2.getBusinessItem()) != null) {
                logInfo = businessItem2.getLogInfo();
            }
            eventOuterFilterClick.LJJ(logInfo, false);
            eventOuterFilterClick.LJLLILLLL(String.valueOf(LIZJ()));
            eventOuterFilterClick.LJLLI("0");
            RenderItem renderItemLIZ3 = LIZ();
            String str = "";
            if (renderItemLIZ3 == null || (businessItem = renderItemLIZ3.getBusinessItem()) == null || (text = businessItem.getText()) == null) {
                text = "";
            }
            eventOuterFilterClick.LJLJL(text);
            RenderItem renderItemLIZ4 = LIZ();
            if (renderItemLIZ4 != null && (componentType = renderItemLIZ4.getComponentType()) != null) {
                str = componentType;
            }
            eventOuterFilterClick.LJLJLLL(str);
            eventOuterFilterClick.LJLLL("select");
            eventOuterFilterClick.post();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0104  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJI(com.ss.android.ugc.aweme.discover.model.commodity.select.RenderItem r11) {
        /*
            Method dump skipped, instructions count: 591
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.filter.good.GoodFilterTextView.LJJJJI(com.ss.android.ugc.aweme.discover.model.commodity.select.RenderItem):void");
    }

    @Override // X.C1187580gtt, X.AbstractViewOnClickListenerC1187620gtx
    public void LJIJJLI(FilterViewModel viewModel, RenderItem renderItem) {
        String type;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(renderItem, "renderItem");
        super.LJIJJLI(viewModel, renderItem);
        BusinessItem businessItem = renderItem.getBusinessItem();
        if (businessItem != null) {
            type = businessItem.getType();
        } else {
            type = null;
        }
        if (!Intrinsics.areEqual(type, "sort")) {
            this.c = false;
        }
        LJJJ();
    }

    @Override // X.C0BFW
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        LJII();
        if (this.s) {
            this.a.removeOnLayoutChangeListener(this);
        }
    }

    @Override // X.C1187580gtt
    public final int LJJIJLIJ(int i, int i2, int i3, int i4) {
        RenderLine renderLine;
        String widthStrategy;
        RenderItem renderItemLIZ = LIZ();
        if (renderItemLIZ != null && (renderLine = renderItemLIZ.getRenderLine()) != null && (widthStrategy = renderLine.getWidthStrategy()) != null && widthStrategy.equals("tabQuickFilterCombined")) {
            return ((i - i4) + (i2 / 2)) - (i3 / 2);
        }
        return super.LJJIJLIJ(i, i2, i3, i4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GoodFilterTextView(View root, LinearLayout linearLayout, SmartImageView smartImageView, SmartImageView smartImageView2, TextView textView, FilterCornerBg filterCornerBg) {
        super(root, linearLayout, smartImageView, smartImageView2, null, textView, filterCornerBg);
        Intrinsics.checkNotNullParameter(root, "root");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GoodFilterTextView(View root, LinearLayout linearLayout, SmartImageView smartImageView, SmartImageView smartImageView2, SmartImageView smartImageView3, TextView textView, FilterCornerBg filterCornerBg) {
        super(root, linearLayout, smartImageView, smartImageView2, smartImageView3, textView, filterCornerBg);
        Intrinsics.checkNotNullParameter(root, "root");
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        LJII();
        if (this.s) {
            this.a.removeOnLayoutChangeListener(this);
        }
    }
}
