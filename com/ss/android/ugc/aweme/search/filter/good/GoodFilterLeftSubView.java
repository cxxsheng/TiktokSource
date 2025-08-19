package com.ss.android.ugc.aweme.search.filter.good;

import X.C0XNL;
import X.C1098090eZY;
import X.C1187600gtv;
import X.C877120YMh;
import X.C877210YMq;
import X.InterfaceC1186810gse;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import bytekn.foundation.logger.Log;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.commodity.holder.selects.filters.items.FilterCornerBg;
import com.ss.android.ugc.aweme.discover.model.commodity.select.BaseSelectItemView;
import com.ss.android.ugc.aweme.discover.model.commodity.select.BusinessItem;
import com.ss.android.ugc.aweme.discover.model.commodity.select.RenderItem;
import com.ss.android.ugc.aweme.discover.model.commodity.select.SelectItemStatus;
import com.ss.android.ugc.aweme.discover.model.commodity.select.StyleItem;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService;
import com.ss.android.ugc.aweme.search.components.filter.FilterViewModel;
import com.ss.android.ugc.aweme.search.mob.BaseSubFilterMobEvent;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes20.dex */
public final class GoodFilterLeftSubView extends GoodFilterTextView {
    public static final /* synthetic */ int u = 0;

    public static final class Companion {

        public static final class EventInnerWordFilterShow extends BaseSubFilterMobEvent<EventInnerWordFilterShow> {
            public EventInnerWordFilterShow() {
                super("search_filter_word_show");
            }
        }

        public static final class EventOuterWordFilterClick extends BaseSubFilterMobEvent<EventOuterWordFilterClick> {
            public EventOuterWordFilterClick() {
                super("choose_search_filter_word");
            }
        }

        public static GoodFilterLeftSubView LIZ(ViewGroup parent) throws Throwable {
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
            return new GoodFilterLeftSubView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, linearLayout, smartImageView, smartImageView2, textView, filterCornerBg);
        }
    }

    @Override // com.ss.android.ugc.aweme.search.filter.good.GoodFilterTextView, X.C1187580gtt
    public final void LJJIJIIJIL() {
        String logText;
        String str;
        InterfaceC1186810gse interfaceC1186810gse;
        Log.INSTANCE.d("ec_slide_filter", "国家补贴子项发起搜索 doAction");
        RenderItem renderItemLIZ = LIZ();
        if (renderItemLIZ == null) {
            return;
        }
        BusinessItem businessItem = renderItemLIZ.getBusinessItem();
        if (businessItem != null) {
            logText = businessItem.getLogText();
        } else {
            logText = null;
        }
        int iLIZJ = LIZJ();
        Companion.EventOuterWordFilterClick eventOuterWordFilterClick = new Companion.EventOuterWordFilterClick();
        ItemMobParam itemMobParamLJJJIL = LJJJIL();
        RenderItem renderItemLIZ2 = LIZ();
        this.a.getContext();
        C1187600gtv.LIZ(eventOuterWordFilterClick, itemMobParamLJJJIL, renderItemLIZ2, this.b);
        eventOuterWordFilterClick.LJLLI(ProfileManager.VERSION);
        eventOuterWordFilterClick.LJLLLLLL(String.valueOf(iLIZJ));
        eventOuterWordFilterClick.LJLLLL(String.valueOf(iLIZJ));
        if (LIZIZ()) {
            str = "selected";
        } else {
            str = "unchecked";
        }
        eventOuterWordFilterClick.LJLLL(str);
        eventOuterWordFilterClick.post();
        FilterViewModel filterViewModel = this.b;
        if (filterViewModel != null && (interfaceC1186810gse = filterViewModel.p) != null) {
            SearchResultParam searchResultParam = new SearchResultParam();
            searchResultParam.setEnterMethod("by_sort");
            searchResultParam.getCommodityResultParam().setIsHidden(ProfileManager.VERSION);
            searchResultParam.getCommodityResultParam().setFilterOptionType(renderItemLIZ.getComponentType());
            searchResultParam.getCommodityResultParam().setFilterOption(logText);
            searchResultParam.getCommodityResultParam().setFilterOptionId(renderItemLIZ.getDataId());
            searchResultParam.getCommodityResultParam().setSortBy(renderItemLIZ.getText());
            interfaceC1186810gse.search(true, false, searchResultParam, false);
        }
    }

    @Override // com.ss.android.ugc.aweme.search.filter.good.GoodFilterTextView, X.C1187580gtt, X.AbstractC1186690gsS, X.AbstractViewOnClickListenerC1187620gtx, android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LJJJJJ(this, view);
        } else {
            OperateMonitor.onClick(view, GoodFilterLeftSubView.class.getName());
            LJJJJJ(this, view);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.model.commodity.select.BaseSelectItemView
    public final void LJFF(RenderItem renderItem) {
        Intrinsics.checkNotNullParameter(renderItem, "renderItem");
        Companion.EventInnerWordFilterShow eventInnerWordFilterShow = new Companion.EventInnerWordFilterShow();
        ItemMobParam itemMobParamLJJJIL = LJJJIL();
        this.a.getContext();
        C1187600gtv.LIZ(eventInnerWordFilterShow, itemMobParamLJJJIL, renderItem, this.b);
        eventInnerWordFilterShow.LJLLLLLL(String.valueOf(LIZJ()));
        eventInnerWordFilterShow.LJLLI(ProfileManager.VERSION);
        eventInnerWordFilterShow.LJLLLL(String.valueOf(LIZJ()));
        eventInnerWordFilterShow.post();
    }

    @Override // com.ss.android.ugc.aweme.search.filter.good.GoodFilterTextView, X.C1187580gtt, com.ss.android.ugc.aweme.discover.model.commodity.select.BaseSelectItemView
    public final void LJIIJ(RenderItem renderItem) {
        RenderItem parentRenderItem;
        List<RenderItem> childrenComponent;
        RenderItem parentRenderItem2;
        List<SelectItemStatus> subSelectStatus;
        Intrinsics.checkNotNullParameter(renderItem, "renderItem");
        super.LJIIJ(renderItem);
        TextView textView = this.k;
        if (textView != null) {
            textView.setTextSize(13.0f);
        }
        TextView textView2 = this.k;
        if (textView2 != null) {
            textView2.setSingleLine(false);
        }
        TextView textView3 = this.k;
        if (textView3 != null) {
            textView3.setMaxLines(3);
        }
        TextView textView4 = this.k;
        if (textView4 != null) {
            textView4.setEllipsize(TextUtils.TruncateAt.END);
        }
        TextView textView5 = this.k;
        if (textView5 != null) {
            textView5.setGravity(3);
        }
        RenderItem renderItemLIZ = LIZ();
        int iIntValue = Integer.MIN_VALUE;
        if (renderItemLIZ != null && (parentRenderItem2 = renderItemLIZ.getParentRenderItem()) != null && (subSelectStatus = parentRenderItem2.getSubSelectStatus()) != null) {
            Iterator<T> it = subSelectStatus.iterator();
            loop0: while (true) {
                iIntValue = Integer.MIN_VALUE;
                while (it.hasNext()) {
                    Integer position = ((SelectItemStatus) it.next()).getPosition();
                    if (position != null) {
                        iIntValue = position.intValue();
                    }
                }
            }
        }
        Log log = Log.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("国家补贴子项渲染 dataId ");
        sb.append(renderItem.getDataId());
        sb.append(" selectPosition ");
        sb.append(iIntValue);
        sb.append(" isSelected ");
        sb.append(LIZIZ());
        log.d("ec_slide_filter", StringBuilderCache.release(sb));
        RenderItem renderItemLIZ2 = LIZ();
        if (renderItemLIZ2 != null && (parentRenderItem = renderItemLIZ2.getParentRenderItem()) != null && (childrenComponent = parentRenderItem.getChildrenComponent()) != null) {
            for (RenderItem renderItem2 : childrenComponent) {
                BaseSelectItemView renderView = renderItem2.getRenderView();
                if (renderView != null) {
                    renderView.LJIIZILJ(iIntValue, renderItem2);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.search.filter.good.GoodFilterTextView, X.C1187580gtt, X.AbstractViewOnClickListenerC1187620gtx
    public final void LJIJJLI(FilterViewModel viewModel, RenderItem renderItem) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(renderItem, "renderItem");
        super.LJIJJLI(viewModel, renderItem);
        this.c = true;
        Log log = Log.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("国家补贴子项bind ");
        sb.append(Integer.valueOf(renderItem.hashCode()));
        sb.append(' ');
        log.d("ec_slide_filter", StringBuilderCache.release(sb));
        LJFF(renderItem);
    }

    public static void LJJJJJ(GoodFilterLeftSubView goodFilterLeftSubView, View view) {
        String dataId;
        Integer numValueOf;
        String statusPath;
        goodFilterLeftSubView.getClass();
        Log log = Log.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("国家补贴子项点击 onClick ");
        RenderItem renderItemLIZ = goodFilterLeftSubView.LIZ();
        String simpleName = null;
        if (renderItemLIZ != null) {
            dataId = renderItemLIZ.getDataId();
        } else {
            dataId = null;
        }
        sb.append(dataId);
        sb.append(" hashCode ");
        RenderItem renderItemLIZ2 = goodFilterLeftSubView.LIZ();
        if (renderItemLIZ2 != null) {
            numValueOf = Integer.valueOf(renderItemLIZ2.hashCode());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(" statusPath ");
        RenderItem renderItemLIZ3 = goodFilterLeftSubView.LIZ();
        if (renderItemLIZ3 != null) {
            statusPath = renderItemLIZ3.getStatusPath();
        } else {
            statusPath = null;
        }
        sb.append(statusPath);
        log.d("ec_slide_filter", StringBuilderCache.release(sb));
        super.onClick(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(goodFilterLeftSubView.toString());
                sb2.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb2.append(simpleName);
                sb2.append(',');
                sb2.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb2.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.fi.goo3.GoodFilterLeftSubView", "com_ss_android_ugc_aweme_search_filter_good_GoodFilterLeftSubView_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.model.commodity.select.BaseSelectItemView
    public final void LJIIZILJ(int i, RenderItem renderItem) {
        int size;
        FilterViewModel filterViewModel;
        String selectedBgColor;
        FilterCornerBg filterCornerBg;
        String selectedBgColor2;
        String selectedBgColor3;
        List<RenderItem> childrenComponent;
        Intrinsics.checkNotNullParameter(renderItem, "renderItem");
        RenderItem parentRenderItem = renderItem.getParentRenderItem();
        if (parentRenderItem != null && (childrenComponent = parentRenderItem.getChildrenComponent()) != null) {
            size = childrenComponent.size();
        } else {
            size = 0;
        }
        String defaultBgColor = null;
        if (i == LIZJ()) {
            FilterCornerBg filterCornerBg2 = this.l;
            if (filterCornerBg2 != null) {
                filterCornerBg2.LIZJ(0.0f, 0.0f);
            }
            TextView textView = this.k;
            if (textView != null) {
                textView.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, 0, 0);
            }
            if (LIZJ() == size - 1) {
                FilterViewModel filterViewModel2 = this.b;
                if (filterViewModel2 != null) {
                    StyleItem styleItem = renderItem.getStyleItem();
                    if (styleItem != null) {
                        selectedBgColor3 = styleItem.getSelectedBgColor();
                    } else {
                        selectedBgColor3 = null;
                    }
                    StyleItem styleItem2 = renderItem.getStyleItem();
                    if (styleItem2 != null) {
                        defaultBgColor = styleItem2.getDefaultBgColor();
                    }
                    filterViewModel2.bl1(new C1098090eZY(selectedBgColor3, defaultBgColor, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
                    return;
                }
                return;
            }
            FilterViewModel filterViewModel3 = this.b;
            if (filterViewModel3 == null) {
                return;
            }
            StyleItem styleItem3 = renderItem.getStyleItem();
            if (styleItem3 != null) {
                selectedBgColor2 = styleItem3.getSelectedBgColor();
            } else {
                selectedBgColor2 = null;
            }
            StyleItem styleItem4 = renderItem.getStyleItem();
            if (styleItem4 != null) {
                defaultBgColor = styleItem4.getDefaultBgColor();
            }
            filterViewModel3.bl1(new C1098090eZY(selectedBgColor2, defaultBgColor, 0.0f));
            return;
        }
        int i2 = i - 1;
        if (LIZJ() == i2) {
            if (LIZJ() == 0) {
                FilterCornerBg filterCornerBg3 = this.l;
                if (filterCornerBg3 != null) {
                    float f = 8;
                    filterCornerBg3.LIZJ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                }
            } else {
                FilterCornerBg filterCornerBg4 = this.l;
                if (filterCornerBg4 != null) {
                    filterCornerBg4.LIZJ(0.0f, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                }
            }
        }
        int i3 = i + 1;
        if (LIZJ() == i3 && (filterCornerBg = this.l) != null) {
            filterCornerBg.LIZJ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0.0f);
        }
        if (LIZJ() != i2 && LIZJ() != i3) {
            if (LIZJ() == 0) {
                FilterCornerBg filterCornerBg5 = this.l;
                if (filterCornerBg5 != null) {
                    filterCornerBg5.LIZJ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0.0f);
                }
            } else {
                FilterCornerBg filterCornerBg6 = this.l;
                if (filterCornerBg6 != null) {
                    filterCornerBg6.LIZJ(0.0f, 0.0f);
                }
            }
        }
        if (i == Integer.MIN_VALUE && (filterViewModel = this.b) != null) {
            StyleItem styleItem5 = renderItem.getStyleItem();
            if (styleItem5 != null) {
                selectedBgColor = styleItem5.getSelectedBgColor();
            } else {
                selectedBgColor = null;
            }
            StyleItem styleItem6 = renderItem.getStyleItem();
            if (styleItem6 != null) {
                defaultBgColor = styleItem6.getDefaultBgColor();
            }
            filterViewModel.bl1(new C1098090eZY(selectedBgColor, defaultBgColor, 0.0f));
        }
        TextView textView2 = this.k;
        if (textView2 == null) {
            return;
        }
        textView2.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, 0, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GoodFilterLeftSubView(View root, LinearLayout linearLayout, SmartImageView smartImageView, SmartImageView smartImageView2, TextView textView, FilterCornerBg filterCornerBg) {
        super(root, linearLayout, smartImageView, smartImageView2, null, textView, filterCornerBg);
        Intrinsics.checkNotNullParameter(root, "root");
    }
}
