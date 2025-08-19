package com.ss.android.ugc.aweme.search.filter.component.panel;

import X.AbstractC880060YXp;
import X.C1187780guD;
import X.C1188270gv0;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.commodity.select.RenderItem;
import com.ss.android.ugc.aweme.discover.model.commodity.select.SelectInfo;
import com.ss.android.ugc.aweme.discover.model.commodity.select.StyleItem;
import com.ss.android.ugc.aweme.search.components.filter.FilterViewModel;
import com.ss.android.ugc.aweme.search.filter.component.panel.FilterDropdownPanelNoButton;
import com.ss.android.ugc.aweme.search.filter.coupon.FilterDropdownPanelViewNoButton;
import com.ss.android.ugc.aweme.search.mob.BaseSubFilterMobEvent;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class FilterDropdownPanelNoButton {
    public final FilterViewModel LIZ;
    public final Context LIZIZ;
    public final View LIZJ;
    public final RecyclerView LIZLLL;
    public final TextView LJ;
    public final C1187780guD LJFF;
    public RenderItem LJI;
    public Disposable LJII;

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

    public final void LIZIZ(RenderItem renderItems) {
        SelectInfo selectInfo;
        Map<String, StyleItem> styleInfo;
        StyleItem styleItem;
        String defaultPostscriptTextColor;
        Intrinsics.checkNotNullParameter(renderItems, "renderItems");
        if (!Intrinsics.areEqual(this.LJFF.a, renderItems.getChildrenComponent())) {
            C1187780guD c1187780guD = this.LJFF;
            List<RenderItem> childrenComponent = renderItems.getChildrenComponent();
            if (childrenComponent == null) {
                childrenComponent = new ArrayList<>();
            }
            c1187780guD.setData(childrenComponent);
        } else if (getItemCount() > 0) {
            notifyDataSetChanged();
        }
        String postscriptText = renderItems.getPostscriptText();
        String str = "";
        if (postscriptText == null) {
            postscriptText = "";
        }
        String styleId = renderItems.getStyleId();
        if (styleId != null) {
            str = styleId;
        }
        FilterViewModel filterViewModel = this.LIZ;
        if (filterViewModel != null && (selectInfo = filterViewModel.a) != null && (styleInfo = selectInfo.getStyleInfo()) != null && (styleItem = styleInfo.get(str)) != null && (defaultPostscriptTextColor = styleItem.getDefaultPostscriptTextColor()) != null) {
            this.LJ.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(defaultPostscriptTextColor));
        }
        this.LJ.setText(postscriptText);
        this.LJI = renderItems;
    }

    public final C1188270gv0 LIZ(long j) {
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        if (j > jCurrentTimeMillis) {
            long j2 = j - jCurrentTimeMillis;
            long j3 = 3600;
            long j4 = j2 / j3;
            if (j4 >= 24) {
                String string = this.LIZIZ.getString(R.string.__res_0x7f1178ba);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String str = String.format(string, Arrays.copyOf(new Object[]{String.valueOf(j2 / 86400)}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                return new C1188270gv0(false, true, "", str);
            }
            String strValueOf = String.valueOf(j4);
            long j5 = j2 - (j4 * j3);
            long j6 = 60;
            String strValueOf2 = String.valueOf(j5 / j6);
            String strValueOf3 = String.valueOf(j2 % j6);
            if (strValueOf.length() == 1) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append('0');
                sb.append(strValueOf);
                strValueOf = StringBuilderCache.release(sb);
            }
            if (strValueOf2.length() == 1) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append('0');
                sb2.append(strValueOf2);
                strValueOf2 = StringBuilderCache.release(sb2);
            }
            if (strValueOf3.length() == 1) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append('0');
                sb3.append(strValueOf3);
                strValueOf3 = StringBuilderCache.release(sb3);
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(strValueOf);
            sb4.append(':');
            sb4.append(strValueOf2);
            sb4.append(':');
            sb4.append(strValueOf3);
            String strRelease = StringBuilderCache.release(sb4);
            String string2 = this.LIZIZ.getString(R.string.__res_0x7f1178b9);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            return new C1188270gv0(true, false, strRelease, string2);
        }
        String string3 = this.LIZIZ.getString(R.string.__res_0x7f1178b8);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        return new C1188270gv0(false, false, "", string3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [X.0guD, androidx.recyclerview.widget.RecyclerView$Adapter] */
    public FilterDropdownPanelNoButton(FilterViewModel viewModel, Context context, FilterDropdownPanelViewNoButton filterView) throws Throwable {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(filterView, "filterView");
        this.LIZ = viewModel;
        this.LIZIZ = context;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d31dc, null, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        this.LIZJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.io5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.LIZLLL = recyclerView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ipl);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.LJ = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        ?? r2 = new AbstractC880060YXp<RenderItem>() { // from class: X.0guD
            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2fdd, parent, false);
                SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, R.id.w8u);
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, R.id.w8v);
                TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, R.id.w81);
                SmartImageView smartImageView2 = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, R.id.w8w);
                TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, R.id.w80);
                TextView textView4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, R.id.w8z);
                TextView textView5 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, R.id.e_8_res_0x7f0a2641);
                TextView textView6 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, R.id.e_n);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, R.id.e_d);
                SmartImageView smartImageView3 = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, R.id.w8x);
                FilterDropdownPanelNoButton filterDropdownPanelNoButton = this.b;
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                Intrinsics.checkNotNull(smartImageView);
                Intrinsics.checkNotNull(textView);
                Intrinsics.checkNotNull(textView2);
                Intrinsics.checkNotNull(smartImageView2);
                Intrinsics.checkNotNull(textView3);
                Intrinsics.checkNotNull(textView4);
                Intrinsics.checkNotNull(smartImageView3);
                Intrinsics.checkNotNull(textView5);
                Intrinsics.checkNotNull(textView6);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
                final C1187660gu1 c1187660gu1 = new C1187660gu1(filterDropdownPanelNoButton, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, smartImageView, textView, textView2, smartImageView2, textView3, textView4, smartImageView3, textView5, textView6, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, this.a);
                return new C1187020gsz(c1187660gu1) { // from class: X.0gvB
                };
            }

            @Override // X.AbstractC880060YXp
            public final void LLLLIL(Object obj, RecyclerView.ViewHolder holder, int i) {
                boolean z;
                C1187020gsz c1187020gsz;
                AbstractViewOnClickListenerC1187620gtx abstractViewOnClickListenerC1187620gtx;
                AbstractViewOnClickListenerC1187620gtx abstractViewOnClickListenerC1187620gtx2;
                RenderItem renderItem = (RenderItem) obj;
                Intrinsics.checkNotNullParameter(holder, "holder");
                if (renderItem != null && ((z = holder instanceof C1187020gsz))) {
                    C1187020gsz c1187020gsz2 = (C1187020gsz) holder;
                    if (c1187020gsz2 != null && (abstractViewOnClickListenerC1187620gtx2 = c1187020gsz2.a) != null) {
                        abstractViewOnClickListenerC1187620gtx2.LJIILJJIL(i);
                    }
                    if (z && (c1187020gsz = (C1187020gsz) holder) != null && (abstractViewOnClickListenerC1187620gtx = c1187020gsz.a) != null) {
                        abstractViewOnClickListenerC1187620gtx.LJIJI(this.b.LIZ, renderItem);
                    }
                }
            }
        };
        this.LJFF = r2;
        recyclerView.setLayoutManager(new GridLayoutManager(context, 2));
        recyclerView.setItemAnimator(null);
        recyclerView.setAdapter(r2);
    }

    public final void LIZJ(View countdownLayout, TextView countdown, TextView countdownTip, C1188270gv0 countdownModel) {
        Intrinsics.checkNotNullParameter(countdownLayout, "countdownLayout");
        Intrinsics.checkNotNullParameter(countdown, "countdown");
        Intrinsics.checkNotNullParameter(countdownTip, "countdownTip");
        Intrinsics.checkNotNullParameter(countdownModel, "countdownModel");
        if (countdownModel.LIZ) {
            countdownLayout.setVisibility(0);
            countdown.setVisibility(0);
            countdownTip.setVisibility(0);
            countdown.setText(countdownModel.LIZJ);
            countdownTip.setText(countdownModel.LIZLLL);
            countdownLayout.setBackground(this.LIZIZ.getResources().getDrawable(R.drawable.__res_0x7f0854f1));
            return;
        }
        if (countdownModel.LIZIZ) {
            countdownLayout.setVisibility(0);
            countdown.setVisibility(8);
            countdownTip.setVisibility(0);
            countdownTip.setText(countdownModel.LIZLLL);
            countdownLayout.setBackground(this.LIZIZ.getResources().getDrawable(R.drawable.__res_0x7f0854f1));
            return;
        }
        countdownLayout.setVisibility(0);
        countdown.setVisibility(8);
        countdownTip.setVisibility(0);
        countdownTip.setText(countdownModel.LIZLLL);
        countdownLayout.setBackground(this.LIZIZ.getResources().getDrawable(R.drawable.__res_0x7f0854f2));
    }
}
