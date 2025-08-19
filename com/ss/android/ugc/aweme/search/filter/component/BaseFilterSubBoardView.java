package com.ss.android.ugc.aweme.search.filter.component;

import X.AbstractViewOnClickListenerC1187620gtx;
import X.C1187580gtt;
import X.InterfaceC1186810gse;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.discover.commodity.holder.selects.filters.items.FilterCornerBg;
import com.ss.android.ugc.aweme.discover.model.commodity.select.IconStruct;
import com.ss.android.ugc.aweme.discover.model.commodity.select.RenderItem;
import com.ss.android.ugc.aweme.discover.model.commodity.select.StyleItem;
import com.ss.android.ugc.aweme.search.components.filter.FilterBoard;
import com.ss.android.ugc.aweme.search.components.filter.FilterViewModel;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS551S0200000_26;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes20.dex */
public abstract class BaseFilterSubBoardView extends C1187580gtt {
    public boolean s;

    @Override // X.C1187580gtt
    public final void LJJIJIIJIL() {
    }

    public abstract View LJJJ();

    public void LJJJJ() {
    }

    public void LJJJJI() {
    }

    public void LJJJJIZL() {
    }

    public boolean LJJJJJL() {
        return false;
    }

    @Override // X.AbstractViewOnClickListenerC1187620gtx, com.ss.android.ugc.aweme.discover.model.commodity.select.BaseSelectItemView
    public void onPutCachedPool() {
        super.onPutCachedPool();
        this.s = false;
    }

    public float LJJJI() {
        InterfaceC1186810gse interfaceC1186810gse;
        View containerView;
        int iIntValue;
        int boardExtraHeight;
        InterfaceC1186810gse interfaceC1186810gse2;
        InterfaceC1186810gse interfaceC1186810gse3;
        Integer filterOffsetPanY;
        FilterViewModel filterViewModel = this.b;
        if (filterViewModel != null && (interfaceC1186810gse = filterViewModel.p) != null && (containerView = interfaceC1186810gse.getContainerView()) != null) {
            int[] iArr = {0, 0};
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(containerView, iArr);
            FilterViewModel filterViewModel2 = this.b;
            if (filterViewModel2 != null && (interfaceC1186810gse3 = filterViewModel2.p) != null && (filterOffsetPanY = interfaceC1186810gse3.getFilterOffsetPanY(containerView)) != null) {
                iIntValue = filterOffsetPanY.intValue();
            } else {
                iIntValue = iArr[1];
            }
            View viewLJJIJIL = C1187580gtt.LJJIJIL(this.a);
            if (viewLJJIJIL == null) {
                viewLJJIJIL = this.a;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewLJJIJIL, iArr);
            int i = iArr[1];
            FilterViewModel filterViewModel3 = this.b;
            if (filterViewModel3 != null && (interfaceC1186810gse2 = filterViewModel3.p) != null) {
                boardExtraHeight = interfaceC1186810gse2.getBoardExtraHeight();
            } else {
                boardExtraHeight = 0;
            }
            return ((i + viewLJJIJIL.getHeight()) - iIntValue) - boardExtraHeight;
        }
        return 0.0f;
    }

    @Override // X.C1187580gtt, X.AbstractC1186690gsS, X.AbstractViewOnClickListenerC1187620gtx, android.view.View.OnClickListener
    public void onClick(View view) {
        FilterBoard filterBoard;
        ViewEventTracker.onViewClick(view);
        FilterViewModel filterViewModel = this.b;
        if (filterViewModel != null && (filterBoard = filterViewModel.g) != null && filterBoard.getVisibility() == 0) {
            boolean z = this.s;
            FilterViewModel filterViewModel2 = this.b;
            if (filterViewModel2 != null) {
                filterViewModel2.Zk1(!z);
            }
            if (z) {
                this.s = false;
                LJIILIIL(false);
                return;
            }
        }
        boolean zLJJJJJL = LJJJJJL();
        this.s = true;
        RenderItem renderItemLIZ = LIZ();
        if (renderItemLIZ != null) {
            LJIIJ(renderItemLIZ);
        }
        LJJJJL(view, zLJJJJJL);
    }

    public void LJJJJJ(RenderItem renderItem) {
        String selectingTextColor;
        IconStruct selectingTailIcon;
        IconStruct selectingHeadIcon;
        TextView textView;
        ColorStateList textColors;
        StyleItem styleItem;
        String selectingTextColor2;
        Integer numValueOf;
        String selectingTextColor3;
        Intrinsics.checkNotNullParameter(renderItem, "renderItem");
        if (this.s) {
            TextView textView2 = this.k;
            if (textView2 != null) {
                textView2.setTypeface(Typeface.DEFAULT_BOLD);
            }
            IconStruct selectingComponentImage = null;
            if (Intrinsics.areEqual(renderItem.getGradualChangeEnable(), Boolean.TRUE) && (textView = this.k) != null && (textColors = textView.getTextColors()) != null && Integer.valueOf(textColors.getDefaultColor()) != null && (styleItem = renderItem.getStyleItem()) != null && (selectingTextColor2 = styleItem.getSelectingTextColor()) != null && StringExtKt.isNotNullOrEmpty(selectingTextColor2)) {
                ColorStateList textColors2 = this.k.getTextColors();
                if (textColors2 != null) {
                    numValueOf = Integer.valueOf(textColors2.getDefaultColor());
                } else {
                    numValueOf = null;
                }
                StyleItem styleItem2 = renderItem.getStyleItem();
                if (styleItem2 != null) {
                    selectingTextColor3 = styleItem2.getSelectingTextColor();
                } else {
                    selectingTextColor3 = null;
                }
                LJJIL(numValueOf, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(selectingTextColor3)));
            } else {
                TextView textView3 = this.k;
                if (textView3 != null) {
                    StyleItem styleItem3 = renderItem.getStyleItem();
                    if (styleItem3 != null) {
                        selectingTextColor = styleItem3.getSelectingTextColor();
                    } else {
                        selectingTextColor = null;
                    }
                    AbstractViewOnClickListenerC1187620gtx.LJJIIJ(this, textView3, selectingTextColor);
                }
            }
            SmartImageView smartImageView = this.h;
            if (smartImageView != null) {
                StyleItem styleItem4 = renderItem.getStyleItem();
                if (styleItem4 != null) {
                    selectingHeadIcon = styleItem4.getSelectingHeadIcon();
                } else {
                    selectingHeadIcon = null;
                }
                LJJI(smartImageView, selectingHeadIcon);
            }
            SmartImageView smartImageView2 = this.i;
            if (smartImageView2 != null) {
                StyleItem styleItem5 = renderItem.getStyleItem();
                if (styleItem5 != null) {
                    selectingTailIcon = styleItem5.getSelectingTailIcon();
                } else {
                    selectingTailIcon = null;
                }
                LJJI(smartImageView2, selectingTailIcon);
            }
            SmartImageView smartImageView3 = this.j;
            if (smartImageView3 != null) {
                StyleItem styleItem6 = renderItem.getStyleItem();
                if (styleItem6 != null) {
                    selectingComponentImage = styleItem6.getSelectingComponentImage();
                }
                LJJI(smartImageView3, selectingComponentImage);
            }
        }
    }

    public void LJJJJL(final View view, boolean z) {
        FilterBoard filterBoard;
        final ALambdaS551S0200000_26 aLambdaS551S0200000_26 = new ALambdaS551S0200000_26(this, view, 55);
        FilterViewModel filterViewModel = this.b;
        if (filterViewModel != null && (filterBoard = filterViewModel.g) != null) {
            filterBoard.setContentType("default");
        }
        if (z) {
            if (view != null) {
                TimonTransmit.android_view_View_postOnAnimation(view, new Runnable() { // from class: X.0Jc4
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        View view2 = view;
                        final Function0<Unit> function0 = aLambdaS551S0200000_26;
                        TimonTransmit.android_view_View_postOnAnimation(view2, new Runnable() { // from class: X.0Jc3
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                function0.invoke();
                            }
                        });
                    }
                });
                return;
            }
            return;
        }
        aLambdaS551S0200000_26.invoke();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public BaseFilterSubBoardView(View root, SmartImageView smartImageView, SmartImageView smartImageView2, SmartImageView smartImageView3, TextView textView, int i) {
        TextView textView2 = textView;
        SmartImageView smartImageView4 = smartImageView3;
        SmartImageView smartImageView5 = smartImageView2;
        SmartImageView smartImageView6 = (i & 4) != 0 ? null : smartImageView;
        smartImageView5 = (i & 8) != 0 ? null : smartImageView5;
        smartImageView4 = (i & 16) != 0 ? null : smartImageView4;
        textView2 = (i & 32) != 0 ? null : textView2;
        Intrinsics.checkNotNullParameter(root, "root");
        super(root, null, smartImageView6, smartImageView5, smartImageView4, textView2, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseFilterSubBoardView(View root, LinearLayout linearLayout, SmartImageView smartImageView, SmartImageView smartImageView2, SmartImageView smartImageView3, TextView textView, FilterCornerBg filterCornerBg) {
        super(root, linearLayout, smartImageView, smartImageView2, smartImageView3, textView, filterCornerBg);
        Intrinsics.checkNotNullParameter(root, "root");
    }
}
