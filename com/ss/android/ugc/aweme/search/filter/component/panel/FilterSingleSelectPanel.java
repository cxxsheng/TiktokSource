package com.ss.android.ugc.aweme.search.filter.component.panel;

import X.AbstractC880060YXp;
import X.AbstractViewOnClickListenerC1187620gtx;
import X.C1184560gp1;
import X.C1187020gsz;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.commodity.select.RenderItem;
import com.ss.android.ugc.aweme.search.components.filter.FilterViewModel;
import com.ss.android.ugc.aweme.search.filter.good.GoodFilterTextView;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes20.dex */
public final class FilterSingleSelectPanel {
    public final FilterViewModel LIZ;
    public final Context LIZIZ;
    public final FrameLayout LIZJ;
    public final View LIZLLL;
    public final RecyclerView LJ;
    public final FilterSingleSelectPanel$adapter$1 LJFF;

    public final void LIZ(RenderItem renderItems) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(renderItems, "renderItems");
        if (!Intrinsics.areEqual(this.LJFF.a, renderItems.getChildrenComponent())) {
            FilterSingleSelectPanel$adapter$1 filterSingleSelectPanel$adapter$1 = this.LJFF;
            List<RenderItem> childrenComponent = renderItems.getChildrenComponent();
            if (childrenComponent == null) {
                childrenComponent = new ArrayList<>();
            }
            filterSingleSelectPanel$adapter$1.setData(childrenComponent);
        }
        Integer columnCount = renderItems.getColumnCount();
        if (columnCount != null) {
            iIntValue = columnCount.intValue();
        } else {
            iIntValue = 1;
        }
        RecyclerView.LayoutManager layoutManager = this.LJ.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
            if (gridLayoutManager.getSpanCount() != iIntValue) {
                if (iIntValue < 1) {
                    gridLayoutManager.setSpanCount(1);
                } else {
                    gridLayoutManager.setSpanCount(iIntValue);
                }
            }
        } else {
            this.LJ.setLayoutManager(new GridLayoutManager(this.LIZIZ, iIntValue));
        }
        if (renderItems.getNewStyleWithTab()) {
            View view = this.LIZLLL;
            if (view != null) {
                view.setVisibility(8);
            }
            float f = 16;
            float f2 = 6;
            this.LJ.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            return;
        }
        View view2 = this.LIZLLL;
        if (view2 != null) {
            view2.setVisibility(0);
        }
        this.LJ.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 14, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0, types: [androidx.recyclerview.widget.RecyclerView$Adapter, com.ss.android.ugc.aweme.search.filter.component.panel.FilterSingleSelectPanel$adapter$1] */
    public FilterSingleSelectPanel(FilterViewModel viewModel, Context context, Integer num) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = viewModel;
        this.LIZIZ = context;
        FrameLayout frameLayout = new FrameLayout(context);
        this.LIZJ = frameLayout;
        View view = new View(context);
        this.LIZLLL = view;
        RecyclerView recyclerView = new RecyclerView(context);
        this.LJ = recyclerView;
        ?? r9 = new AbstractC880060YXp<RenderItem>() { // from class: com.ss.android.ugc.aweme.search.filter.component.panel.FilterSingleSelectPanel$adapter$1
            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
                FrameLayout.LayoutParams layoutParams;
                Intrinsics.checkNotNullParameter(parent, "parent");
                GoodFilterTextView goodFilterTextViewLIZ = GoodFilterTextView.Companion.LIZ(parent);
                float f = 10;
                goodFilterTextViewLIZ.a.setPadding(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                View view2 = goodFilterTextViewLIZ.a;
                ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
                layoutParams2.width = -1;
                layoutParams2.height = -2;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams2);
                LinearLayout linearLayout = goodFilterTextViewLIZ.g;
                if (linearLayout != null) {
                    linearLayout.setGravity(16);
                }
                LinearLayout linearLayout2 = goodFilterTextViewLIZ.g;
                if (linearLayout2 != null) {
                    ViewGroup.LayoutParams layoutParams3 = linearLayout2.getLayoutParams();
                    FrameLayout.LayoutParams layoutParams4 = null;
                    if ((layoutParams3 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams3) != null) {
                        layoutParams.gravity = 16;
                        layoutParams4 = layoutParams;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout2, layoutParams4);
                }
                LinearLayout linearLayout3 = goodFilterTextViewLIZ.g;
                if (linearLayout3 != null) {
                    linearLayout3.setPadding(0, 0, 0, 0);
                }
                goodFilterTextViewLIZ.c = true;
                goodFilterTextViewLIZ.o = new ALambdaS857S0100000_26(goodFilterTextViewLIZ, 896);
                return new C1187020gsz(goodFilterTextViewLIZ) { // from class: X.0gv8
                };
            }

            @Override // X.AbstractC880060YXp
            public final void LLLLIL(Object obj, RecyclerView.ViewHolder holder, int i) {
                C1187020gsz c1187020gsz;
                AbstractViewOnClickListenerC1187620gtx abstractViewOnClickListenerC1187620gtx;
                RenderItem renderItem = (RenderItem) obj;
                Intrinsics.checkNotNullParameter(holder, "holder");
                if (renderItem != null && (holder instanceof C1187020gsz) && (c1187020gsz = (C1187020gsz) holder) != null && (abstractViewOnClickListenerC1187620gtx = c1187020gsz.a) != null) {
                    FilterViewModel viewModel2 = this.b.LIZ;
                    Intrinsics.checkNotNullParameter(viewModel2, "viewModel");
                    abstractViewOnClickListenerC1187620gtx.LJIILJJIL(i);
                    abstractViewOnClickListenerC1187620gtx.LJIJI(viewModel2, renderItem);
                }
            }
        };
        this.LJFF = r9;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(recyclerView, new ViewGroup.LayoutParams(-1, -2));
        recyclerView.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 14, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        recyclerView.setAdapter(r9);
        recyclerView.setLayoutManager(new GridLayoutManager(context, 1));
        recyclerView.setItemAnimator(null);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new ViewGroup.LayoutParams(-1, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (float) 0.5d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
        if (num != null) {
            Context context2 = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            view.setBackgroundColor(C1184560gp1.LIZIZ(context2, R.color.__res_0x7f0600f2, num.intValue(), false));
        } else {
            view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(view.getContext().getResources(), R.color.__res_0x7f0600f2));
        }
        if (num != null) {
            frameLayout.setBackgroundColor(C1184560gp1.LIZIZ(context, R.color.BGPrimary, num.intValue(), false));
        } else {
            frameLayout.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.BGPrimary));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new ViewGroup.LayoutParams(-1, -2));
        frameLayout.addView(recyclerView);
        frameLayout.addView(view);
    }
}
