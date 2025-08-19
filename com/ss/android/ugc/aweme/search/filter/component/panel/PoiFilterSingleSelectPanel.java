package com.ss.android.ugc.aweme.search.filter.component.panel;

import X.AbstractC880060YXp;
import X.AbstractViewOnClickListenerC1187620gtx;
import X.C1187020gsz;
import X.C1187040gt1;
import X.C1187100gt7;
import X.C877120YMh;
import X.C877210YMq;
import X.ViewOnLayoutChangeListenerC1187110gt8;
import android.content.Context;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.commodity.holder.selects.filters.items.FilterCornerBg;
import com.ss.android.ugc.aweme.discover.model.commodity.select.RenderItem;
import com.ss.android.ugc.aweme.discover.model.commodity.select.StyleItem;
import com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService;
import com.ss.android.ugc.aweme.search.components.filter.FilterViewModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes20.dex */
public final class PoiFilterSingleSelectPanel {
    public final FilterViewModel LIZ;
    public final Context LIZIZ;
    public final FrameLayout LIZJ;
    public final View LIZLLL;
    public final RecyclerView LJ;
    public final PoiFilterSingleSelectPanel$adapter$1 LJFF;
    public int LJI;

    public final void LIZ(RenderItem renderItems) {
        int iIntValue;
        List<String> listBgColor;
        String str;
        Intrinsics.checkNotNullParameter(renderItems, "renderItems");
        if (!Intrinsics.areEqual(this.LJFF.a, renderItems.getChildrenComponent())) {
            PoiFilterSingleSelectPanel$adapter$1 poiFilterSingleSelectPanel$adapter$1 = this.LJFF;
            List<RenderItem> childrenComponent = renderItems.getChildrenComponent();
            if (childrenComponent == null) {
                childrenComponent = new ArrayList<>();
            }
            poiFilterSingleSelectPanel$adapter$1.setData(childrenComponent);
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
        StyleItem styleItem = renderItems.getStyleItem();
        if (styleItem != null && (listBgColor = styleItem.getListBgColor()) != null && (str = (String) CollectionsKt___CollectionsKt.getOrNull(listBgColor, 0)) != null && str.length() != 0) {
            int iLIZ = C1187100gt7.LIZ(R.color.__res_0x7f06013d, this.LIZIZ, null, str);
            this.LJI = iLIZ;
            this.LIZJ.setBackgroundColor(iLIZ);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0, types: [androidx.recyclerview.widget.RecyclerView$Adapter, com.ss.android.ugc.aweme.search.filter.component.panel.PoiFilterSingleSelectPanel$adapter$1] */
    public PoiFilterSingleSelectPanel(FilterViewModel viewModel, Context context) {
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
        ?? r9 = new AbstractC880060YXp<RenderItem>() { // from class: com.ss.android.ugc.aweme.search.filter.component.panel.PoiFilterSingleSelectPanel$adapter$1
            /* JADX WARN: Type inference failed for: r7v0, types: [X.0gt1, X.0gtt, X.0gtx] */
            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                FrameLayout.LayoutParams layoutParams;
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
                ?? r7 = new ViewOnLayoutChangeListenerC1187110gt8(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, linearLayout, smartImageView, smartImageView2, textView, filterCornerBg) { // from class: X.0gt1
                    public static final /* synthetic */ int v = 0;

                    @Override // X.ViewOnLayoutChangeListenerC1187110gt8, X.C1187580gtt, X.AbstractViewOnClickListenerC1187620gtx
                    public final void LJIJJLI(FilterViewModel viewModel2, RenderItem renderItem) {
                        Intrinsics.checkNotNullParameter(viewModel2, "viewModel");
                        Intrinsics.checkNotNullParameter(renderItem, "renderItem");
                        super.LJIJJLI(viewModel2, renderItem);
                        if (renderItem.getNeedMutex() != null) {
                            this.c = true;
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, linearLayout, smartImageView, smartImageView2, null, textView, filterCornerBg);
                        Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "root");
                    }
                };
                float f = 14;
                r7.a.setPadding(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                View view2 = r7.a;
                ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
                layoutParams2.width = -1;
                layoutParams2.height = -2;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams2);
                LinearLayout linearLayout2 = r7.g;
                if (linearLayout2 != null) {
                    linearLayout2.setGravity(16);
                }
                LinearLayout linearLayout3 = r7.g;
                if (linearLayout3 != null) {
                    ViewGroup.LayoutParams layoutParams3 = linearLayout3.getLayoutParams();
                    FrameLayout.LayoutParams layoutParams4 = null;
                    if ((layoutParams3 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams3) != null) {
                        layoutParams.gravity = 16;
                        layoutParams4 = layoutParams;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout3, layoutParams4);
                }
                LinearLayout linearLayout4 = r7.g;
                if (linearLayout4 != null) {
                    linearLayout4.setPadding(0, 0, 0, 0);
                }
                r7.c = true;
                r7.o = new ALambdaS857S0100000_26((C1187040gt1) r7, 897);
                return new C1187020gsz(r7) { // from class: X.0gsy
                };
            }

            @Override // X.AbstractC880060YXp
            public final void LLLLIL(Object obj, RecyclerView.ViewHolder holder, int i) {
                C1187020gsz c1187020gsz;
                AbstractViewOnClickListenerC1187620gtx abstractViewOnClickListenerC1187620gtx;
                RenderItem renderItem = (RenderItem) obj;
                Intrinsics.checkNotNullParameter(holder, "holder");
                if (renderItem != null && (holder instanceof C1187020gsz) && (c1187020gsz = (C1187020gsz) holder) != null && (abstractViewOnClickListenerC1187620gtx = c1187020gsz.a) != null) {
                    abstractViewOnClickListenerC1187620gtx.LJIJI(this.b.LIZ, renderItem);
                }
            }
        };
        this.LJFF = r9;
        this.LJI = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f06013d);
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.transparent);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(recyclerView, new ViewGroup.LayoutParams(-1, -2));
        recyclerView.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 14, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        recyclerView.setAdapter(r9);
        recyclerView.setLayoutManager(new GridLayoutManager(context, 1));
        recyclerView.setItemAnimator(null);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new ViewGroup.LayoutParams(-1, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (float) 0.5d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
        view.setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        frameLayout.setBackgroundColor(this.LJI);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new ViewGroup.LayoutParams(-1, -2));
        frameLayout.addView(recyclerView);
        frameLayout.addView(view);
    }
}
