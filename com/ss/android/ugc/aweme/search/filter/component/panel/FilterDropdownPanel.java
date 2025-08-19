package com.ss.android.ugc.aweme.search.filter.component.panel;

import X.AbstractC1186690gsS;
import X.C1184560gp1;
import X.C1187640gtz;
import X.C290960BLv;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.commodity.select.BaseSelectItemView;
import com.ss.android.ugc.aweme.discover.model.commodity.select.RenderItem;
import com.ss.android.ugc.aweme.discover.model.commodity.select.SelectItemStatus;
import com.ss.android.ugc.aweme.feed.ui.shareim.layout.MaxHeightRecyclerView;
import com.ss.android.ugc.aweme.search.components.filter.FilterViewModel;
import com.ss.android.ugc.aweme.search.mob.BaseSubFilterMobEvent;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes20.dex */
public final class FilterDropdownPanel {
    public final FilterViewModel LIZ;
    public final Context LIZIZ;
    public final AbstractC1186690gsS LIZJ;
    public final Function0<ItemMobParam> LIZLLL;
    public final View LJ;
    public final MaxHeightRecyclerView LJFF;
    public final DmtTextView LJI;
    public final DmtTextView LJII;
    public final ViewGroup LJIIIIZZ;
    public final View LJIIIZ;
    public final float LJIIJ;
    public final float LJIIJJI;
    public final Lazy LJIIL;
    public int LJIILIIL;
    public RenderItem LJIILJJIL;
    public final HashMap<RenderItem, Boolean> LJIILL;
    public final HashMap<RenderItem, SelectItemStatus> LJIILLIIL;
    public final C290960BLv LJIIZILJ;
    public final C1187640gtz LJIJ;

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
    }

    public final void LIZIZ() {
        List<RenderItem> childrenComponent;
        RenderItem renderItem = this.LJIILJJIL;
        if (renderItem != null && (childrenComponent = renderItem.getChildrenComponent()) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : childrenComponent) {
                BaseSelectItemView renderView = ((RenderItem) obj).getRenderView();
                if (renderView != null && renderView.LIZIZ()) {
                    arrayList.add(obj);
                }
            }
            if (arrayList.size() == 0) {
                this.LJII.setText(this.LIZIZ.getText(R.string.__res_0x7f1178aa));
                return;
            }
        }
        this.LJII.setText(this.LIZIZ.getText(R.string.__res_0x7f1178a9));
    }

    public final void LIZ(RenderItem renderItems) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(renderItems, "renderItems");
        if (!Intrinsics.areEqual(this.LJIJ.a, renderItems.getChildrenComponent())) {
            C1187640gtz c1187640gtz = this.LJIJ;
            List<RenderItem> childrenComponent = renderItems.getChildrenComponent();
            if (childrenComponent == null) {
                childrenComponent = new ArrayList<>();
            }
            c1187640gtz.setData(childrenComponent);
        }
        List<RenderItem> childrenComponent2 = renderItems.getChildrenComponent();
        if (childrenComponent2 != null) {
            for (RenderItem renderItem : childrenComponent2) {
                this.LJIILLIIL.put(renderItem, renderItem.getCurrentStatus());
                renderItem.setUiMode(renderItems.getUiMode());
            }
        }
        this.LJIILJJIL = renderItems;
        if (renderItems.getNewStyleWithTab()) {
            float f = 6;
            this.LJFF.setPadding(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            ViewGroup.LayoutParams layoutParams = this.LJFF.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            float f2 = 16;
            marginLayoutParams.setMargins(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LJFF, marginLayoutParams);
        } else {
            this.LJFF.setPadding(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            ViewGroup.LayoutParams layoutParams2 = this.LJFF.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
            float f3 = 12;
            marginLayoutParams2.setMargins(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LJFF, marginLayoutParams2);
        }
        Integer columnCount = renderItems.getColumnCount();
        if (columnCount != null) {
            iIntValue = columnCount.intValue();
        } else {
            iIntValue = 2;
        }
        this.LJIILIIL = iIntValue;
        RecyclerView.LayoutManager layoutManager = this.LJFF.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
            if (gridLayoutManager.getSpanCount() != iIntValue) {
                gridLayoutManager.setSpanCount(iIntValue);
            }
        } else {
            this.LJFF.setLayoutManager(new GridLayoutManager(this.LIZIZ, iIntValue));
        }
        C290960BLv c290960BLv = this.LJIIZILJ;
        c290960BLv.getClass();
        c290960BLv.a = Math.max(1, iIntValue);
        LIZIZ();
        Integer uiMode = renderItems.getUiMode();
        if (uiMode != null) {
            int iIntValue2 = uiMode.intValue();
            try {
                ViewGroup viewGroup = this.LJIIIIZZ;
                Context context = viewGroup.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                viewGroup.setBackgroundColor(C1184560gp1.LIZIZ(context, R.color.BGPrimary, iIntValue2, false));
                DmtTextView dmtTextView = this.LJI;
                Context context2 = dmtTextView.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                dmtTextView.setBackgroundColor(C1184560gp1.LIZIZ(context2, R.color.BGInput, iIntValue2, false));
                DmtTextView dmtTextView2 = this.LJI;
                Context context3 = dmtTextView2.getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                dmtTextView2.setTextColor(C1184560gp1.LIZIZ(context3, R.color.TextPrimary, iIntValue2, false));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.fi.com3.pa.fil37", "sed", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:8:0x00fa  */
    /* JADX WARN: Type inference failed for: r0v24, types: [X.0gtz, androidx.recyclerview.widget.RecyclerView$Adapter] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public FilterDropdownPanel(com.ss.android.ugc.aweme.search.components.filter.FilterViewModel r11, android.content.Context r12, com.ss.android.ugc.aweme.search.filter.component.FilterDropdownPanelView r13, kotlin.jvm.functions.Function0 r14) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 307
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.filter.component.panel.FilterDropdownPanel.<init>(com.ss.android.ugc.aweme.search.components.filter.FilterViewModel, android.content.Context, com.ss.android.ugc.aweme.search.filter.component.FilterDropdownPanelView, kotlin.jvm.functions.Function0):void");
    }
}
