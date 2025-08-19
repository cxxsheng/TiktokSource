package com.ss.android.ugc.aweme.search.filter.component;

import X.C1187100gt7;
import X.C1187580gtt;
import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.commodity.holder.selects.filters.items.FilterCornerBg;
import com.ss.android.ugc.aweme.discover.model.commodity.select.BaseSelectItemView;
import com.ss.android.ugc.aweme.discover.model.commodity.select.RenderItem;
import com.ss.android.ugc.aweme.discover.model.commodity.select.SelectItemStatus;
import com.ss.android.ugc.aweme.discover.model.commodity.select.StyleItem;
import com.ss.android.ugc.aweme.search.filter.component.panel.FilterDropdownPanel;
import com.ss.android.ugc.aweme.search.filter.good.GoodFilterTextView;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS384S0000000_26;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public class FilterDropdownPanelView extends BaseFilterSubBoardView {

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f12122t;
    public final int u;

    @Override // X.AbstractViewOnClickListenerC1187620gtx
    public final SelectItemStatus LJIJJ() {
        CharSequence text;
        SelectItemStatus selectItemStatusLJIJJ = super.LJIJJ();
        String string = null;
        if (selectItemStatusLJIJJ == null) {
            return null;
        }
        TextView textView = this.k;
        if (textView != null && (text = textView.getText()) != null) {
            string = text.toString();
        }
        selectItemStatusLJIJJ.setText(string);
        return selectItemStatusLJIJJ;
    }

    @Override // com.ss.android.ugc.aweme.search.filter.component.BaseFilterSubBoardView
    public final View LJJJ() {
        RenderItem renderItemLIZ = LIZ();
        if (renderItemLIZ != null) {
            ((FilterDropdownPanel) this.f12122t.getValue()).LIZ(renderItemLIZ);
        }
        return ((FilterDropdownPanel) this.f12122t.getValue()).LJ;
    }

    @Override // com.ss.android.ugc.aweme.search.filter.component.BaseFilterSubBoardView
    public final void LJJJJIZL() {
        FilterDropdownPanel filterDropdownPanel = (FilterDropdownPanel) this.f12122t.getValue();
        filterDropdownPanel.LJIJ.notifyDataSetChanged();
        filterDropdownPanel.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.search.filter.component.BaseFilterSubBoardView
    public final void LJJJJI() {
        List<RenderItem> childrenComponent;
        GoodFilterTextView goodFilterTextView;
        FilterDropdownPanel filterDropdownPanel = (FilterDropdownPanel) this.f12122t.getValue();
        Set<Map.Entry<RenderItem, SelectItemStatus>> setEntrySet = filterDropdownPanel.LJIILLIIL.entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
        Iterator<T> it = setEntrySet.iterator();
        while (true) {
            boolean z = false;
            if (!it.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            BaseSelectItemView renderView = ((RenderItem) entry.getKey()).getRenderView();
            if (renderView != null) {
                if (entry.getValue() != null) {
                    z = true;
                }
                renderView.LJIILIIL(z);
            }
            BaseSelectItemView renderView2 = ((RenderItem) entry.getKey()).getRenderView();
            if (renderView2 != null) {
                Object key = entry.getKey();
                Intrinsics.checkNotNullExpressionValue(key, "<get-key>(...)");
                renderView2.LJIIJ((RenderItem) key);
            }
        }
        RenderItem renderItem = filterDropdownPanel.LJIILJJIL;
        if (renderItem != null && (childrenComponent = renderItem.getChildrenComponent()) != null) {
            Iterator<T> it2 = childrenComponent.iterator();
            while (it2.hasNext()) {
                BaseSelectItemView renderView3 = ((RenderItem) it2.next()).getRenderView();
                if ((renderView3 instanceof GoodFilterTextView) && (goodFilterTextView = (GoodFilterTextView) renderView3) != null) {
                    goodFilterTextView.s = false;
                }
            }
        }
        filterDropdownPanel.LJFF.getRecycledViewPool().clear();
        filterDropdownPanel.LJIILLIIL.clear();
        filterDropdownPanel.LJIILL.clear();
    }

    @Override // X.C1187580gtt, com.ss.android.ugc.aweme.discover.model.commodity.select.BaseSelectItemView
    public void LJIIJ(RenderItem renderItem) {
        StyleItem styleItem;
        String selectingBgColor;
        FilterCornerBg filterCornerBg;
        Intrinsics.checkNotNullParameter(renderItem, "renderItem");
        LJIILIIL(!renderItem.getSubSelectStatus().isEmpty());
        super.LJIIJ(renderItem);
        if (!renderItem.getSubSelectStatus().isEmpty()) {
            String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(renderItem.getSubSelectStatus(), "/", null, null, 0, null, AFLambdaS384S0000000_26.get$arr$(95), 30, null);
            TextView textView = this.k;
            if (textView != null) {
                LJJIII(textView, strJoinToString$default);
            }
        }
        ((FilterDropdownPanel) this.f12122t.getValue()).LIZ(renderItem);
        LJJJJJ(renderItem);
        if (renderItem.getNewStyleWithTab()) {
            FilterCornerBg filterCornerBg2 = this.l;
            if (filterCornerBg2 != null) {
                filterCornerBg2.setExpandHeight(0.0f);
            }
            if (this.s && (styleItem = renderItem.getStyleItem()) != null && (selectingBgColor = styleItem.getSelectingBgColor()) != null && (filterCornerBg = this.l) != null) {
                Context context = this.a.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                filterCornerBg.setPaintColor(C1187100gt7.LIZ(R.color.transparent, context, null, selectingBgColor));
                return;
            }
            return;
        }
        if (this.s) {
            View viewLJJIJIL = C1187580gtt.LJJIJIL(this.a);
            if (viewLJJIJIL == null) {
                viewLJJIJIL = this.a;
            }
            int[] iArr = {0, 0};
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewLJJIJIL, iArr);
            int height = iArr[1] + viewLJJIJIL.getHeight();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this.a, iArr);
            int height2 = iArr[1] + this.a.getHeight();
            FilterCornerBg filterCornerBg3 = this.l;
            if (filterCornerBg3 != null) {
                filterCornerBg3.setExpandHeight((height - height2) - 1);
            }
            FilterCornerBg filterCornerBg4 = this.l;
            if (filterCornerBg4 == null) {
                return;
            }
            FilterCornerBg.LIZLLL(filterCornerBg4, this.u);
            return;
        }
        FilterCornerBg filterCornerBg5 = this.l;
        if (filterCornerBg5 == null) {
            return;
        }
        filterCornerBg5.setExpandHeight(0.0f);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FilterDropdownPanelView(View root, LinearLayout contentRoot, SmartImageView smartImageView, SmartImageView smartImageView2, SmartImageView smartImageView3, TextView textView, FilterCornerBg filterCornerBg) {
        super(root, contentRoot, smartImageView, smartImageView2, smartImageView3, textView, filterCornerBg);
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(contentRoot, "contentRoot");
        this.f12122t = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 890));
        this.u = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(root.getContext(), R.color.__res_0x7f0600f2);
    }
}
