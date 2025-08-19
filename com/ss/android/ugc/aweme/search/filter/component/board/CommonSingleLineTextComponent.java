package com.ss.android.ugc.aweme.search.filter.component.board;

import X.AbstractC1186690gsS;
import X.C1187100gt7;
import X.C14HI;
import X.InterfaceC1186810gse;
import X.InterfaceC1188230guw;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.util.TypedValue;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.commodity.select.RenderItem;
import com.ss.android.ugc.aweme.discover.model.commodity.select.StyleItem;
import com.ss.android.ugc.aweme.search.components.filter.FilterViewModel;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes20.dex */
public class CommonSingleLineTextComponent extends AbstractC1186690gsS {
    public boolean f;
    public final Lazy g;

    @Override // X.AbstractViewOnClickListenerC1187620gtx, com.ss.android.ugc.aweme.discover.model.commodity.select.BaseSelectItemView
    public final void onPutCachedPool() {
        super.onPutCachedPool();
        this.f = false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonSingleLineTextComponent(BaseBoardTextView itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.g = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(751));
    }

    @Override // X.AbstractC1186690gsS, X.AbstractViewOnClickListenerC1187620gtx, android.view.View.OnClickListener
    public final void onClick(View view) {
        SearchResultParam searchResultParamI0;
        String keyword;
        InterfaceC1186810gse interfaceC1186810gse;
        InterfaceC1186810gse interfaceC1186810gse2;
        InterfaceC1188230guw mob;
        InterfaceC1186810gse interfaceC1186810gse3;
        ViewEventTracker.onViewClick(view);
        FilterViewModel filterViewModel = this.b;
        if (filterViewModel != null && (interfaceC1186810gse3 = filterViewModel.p) != null && interfaceC1186810gse3.onRefreshLoading()) {
            return;
        }
        RenderItem renderItemLIZ = LIZ();
        String dataId = null;
        if ((renderItemLIZ == null || renderItemLIZ.getBusinessItem() == null) && ((Boolean) this.g.getValue()).booleanValue()) {
            Context context = this.a.getContext();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("businessItem 为空【");
            RenderItem renderItemLIZ2 = LIZ();
            if (renderItemLIZ2 != null) {
                dataId = renderItemLIZ2.getDataId();
            }
            sb.append(dataId);
            sb.append((char) 12305);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(context, StringBuilderCache.release(sb), 0));
            return;
        }
        if (LIZIZ()) {
            RenderItem renderItemLIZ3 = LIZ();
            if (renderItemLIZ3 != null) {
                renderItemLIZ3.setManualSelected(false);
            }
            LJIILLIIL();
        } else {
            RenderItem renderItemLIZ4 = LIZ();
            if (renderItemLIZ4 != null) {
                renderItemLIZ4.setManualSelected(true);
            }
            LJIIJJI();
        }
        LJI();
        FilterViewModel filterViewModel2 = this.b;
        if (filterViewModel2 != null && (interfaceC1186810gse2 = filterViewModel2.p) != null && (mob = interfaceC1186810gse2.getMob()) != null) {
            searchResultParamI0 = mob.i0();
        } else {
            searchResultParamI0 = null;
        }
        SearchResultParam searchResultParam = new SearchResultParam();
        if (searchResultParamI0 != null) {
            keyword = searchResultParamI0.getKeyword();
        } else {
            keyword = null;
        }
        searchResultParam.setKeyword(keyword);
        RenderItem renderItemLIZ5 = LIZ();
        if (renderItemLIZ5 != null) {
            dataId = renderItemLIZ5.getDataId();
        }
        searchResultParam.setCurrentRenderItemDataId(dataId);
        searchResultParam.setHidden(true);
        searchResultParam.setDisableForecast(1);
        FilterViewModel filterViewModel3 = this.b;
        if (filterViewModel3 != null && (interfaceC1186810gse = filterViewModel3.p) != null) {
            Intrinsics.checkNotNull(searchResultParam);
            interfaceC1186810gse.search(false, true, searchResultParam, false);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.model.commodity.select.BaseSelectItemView
    public final void LJIIJ(RenderItem renderItem) {
        BaseBoardTextView baseBoardTextView;
        Intrinsics.checkNotNullParameter(renderItem, "renderItem");
        super.LJIIJ(renderItem);
        StyleItem styleItem = renderItem.getStyleItem();
        GradientDrawable gradientDrawable = new GradientDrawable();
        View view = this.a;
        if ((view instanceof BaseBoardTextView) && (baseBoardTextView = (BaseBoardTextView) view) != null) {
            gradientDrawable.setCornerRadius(DuxUnitExtensionKt.dp2px(6));
            baseBoardTextView.setMainTitleText(renderItem.getText());
            baseBoardTextView.setMainTitleTextSize(Double.valueOf(13.0d));
            baseBoardTextView.LIZ(Boolean.TRUE, LIZIZ());
            if (LIZIZ()) {
                if (styleItem != null) {
                    int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 0.5f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    Context context = this.a.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    gradientDrawable.setStroke(iRoundToInt, C1187100gt7.LIZ(R.color.__res_0x7f060156, context, null, styleItem.getSelectedBorderColor()));
                    Context context2 = this.a.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    gradientDrawable.setColor(C1187100gt7.LIZ(R.color.__res_0x7f060018, context2, null, styleItem.getSelectedBgColor()));
                    Context context3 = this.a.getContext();
                    Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                    baseBoardTextView.setMainTitleTextColor(Integer.valueOf(C1187100gt7.LIZ(R.color.__res_0x7f060156, context3, null, styleItem.getSelectedTextColor())));
                }
            } else if (styleItem != null) {
                int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 0.5f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                Context context4 = this.a.getContext();
                Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                gradientDrawable.setStroke(iRoundToInt2, C1187100gt7.LIZ(R.color.__res_0x7f0600f2, context4, null, styleItem.getDefaultBorderColor()));
                Context context5 = this.a.getContext();
                Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
                gradientDrawable.setColor(C1187100gt7.LIZ(R.color.transparent, context5, null, styleItem.getDefaultBgColor()));
                Context context6 = this.a.getContext();
                Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
                baseBoardTextView.setMainTitleTextColor(Integer.valueOf(C1187100gt7.LIZ(R.color.TextPrimary, context6, null, styleItem.getDefaultTextColor())));
            }
            baseBoardTextView.setBackground(gradientDrawable);
        }
    }

    @Override // X.AbstractViewOnClickListenerC1187620gtx
    public final void LJIJI(FilterViewModel viewModel, RenderItem renderItem) {
        int iIntValue;
        Integer columnCount;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(renderItem, "renderItem");
        super.LJIJI(viewModel, renderItem);
        View view = this.a;
        if ((view instanceof BaseBoardTextView) && view != null) {
            view.setPadding(DuxUnitExtensionKt.dp2px(4), 0, DuxUnitExtensionKt.dp2px(4), 0);
            RenderItem parentRenderItem = renderItem.getParentRenderItem();
            if (parentRenderItem != null && (columnCount = parentRenderItem.getColumnCount()) != null) {
                iIntValue = columnCount.intValue();
            } else {
                iIntValue = 3;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new LinearLayout.LayoutParams((C14HI.LIZIZ(this.a.getContext(), null, null) - DuxUnitExtensionKt.dp2px(((iIntValue - 1) * 8) + 32)) / iIntValue, DuxUnitExtensionKt.dp2px(36)));
        }
    }
}
