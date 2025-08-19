package com.ss.android.ugc.aweme.search.filter.component;

import X.C1186590gsI;
import X.InterfaceC1186810gse;
import X.InterfaceC1187200gtH;
import X.InterfaceC1188230guw;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.keva.Keva;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.commodity.select.RenderItem;
import com.ss.android.ugc.aweme.discover.model.commodity.select.SelectItemStatus;
import com.ss.android.ugc.aweme.search.components.filter.FilterViewModel;
import com.ss.android.ugc.aweme.search.components.filter.mob.SearchFilterBackAreaClick;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS551S0200000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes20.dex */
public class FilterBoardView extends BaseFilterSubBoardView {
    public Map<String, Boolean> A;
    public final FilterBoardView$adapter$1 B;
    public final float C;
    public final float D;
    public final Lazy E;

    /* renamed from: t, reason: collision with root package name */
    public final ImageView f12121t;
    public final String u;
    public DmtTextView v;
    public ViewGroup w;
    public DmtTextView x;
    public ImageView y;
    public View z;

    public void LJJJJLI(RenderItem renderItem) {
    }

    public void LJJJJZI(float f) {
    }

    public void LJJJLIIL(RenderItem renderItem) {
        Intrinsics.checkNotNullParameter(renderItem, "renderItem");
    }

    public Map<String, InterfaceC1187200gtH> LJJJJLL() {
        return MapsKt__MapsKt.emptyMap();
    }

    @Override // com.ss.android.ugc.aweme.search.filter.component.BaseFilterSubBoardView, X.AbstractViewOnClickListenerC1187620gtx, com.ss.android.ugc.aweme.discover.model.commodity.select.BaseSelectItemView
    public void onPutCachedPool() {
        super.onPutCachedPool();
        this.v = null;
        this.w = null;
        this.x = null;
        this.y = null;
        this.z = null;
    }

    public final void LJJJJZ() {
        DmtTextView dmtTextView;
        List<SelectItemStatus> subSelectStatus;
        RenderItem renderItemLIZ = LIZ();
        if ((renderItemLIZ == null || (subSelectStatus = renderItemLIZ.getSubSelectStatus()) == null || subSelectStatus.size() == 0) && (dmtTextView = this.x) != null) {
            dmtTextView.setText(R.string.__res_0x7f1178b3);
        }
        LJJJJZI(1.0f);
    }

    @Override // com.ss.android.ugc.aweme.search.filter.component.BaseFilterSubBoardView
    public void LJJJJ() {
        SearchResultParam searchResultParamI0;
        InterfaceC1186810gse interfaceC1186810gse;
        InterfaceC1188230guw mob;
        InterfaceC1186810gse interfaceC1186810gse2;
        InterfaceC1188230guw mob2;
        FilterViewModel filterViewModel = this.b;
        String strW0 = null;
        if (filterViewModel != null && (interfaceC1186810gse2 = filterViewModel.p) != null && (mob2 = interfaceC1186810gse2.getMob()) != null) {
            searchResultParamI0 = mob2.i0();
        } else {
            searchResultParamI0 = null;
        }
        SearchFilterBackAreaClick searchFilterBackAreaClick = new SearchFilterBackAreaClick();
        FilterViewModel filterViewModel2 = this.b;
        if (filterViewModel2 != null && (interfaceC1186810gse = filterViewModel2.p) != null && (mob = interfaceC1186810gse.getMob()) != null) {
            strW0 = mob.w0();
        }
        searchFilterBackAreaClick.LJJIIZ(strW0);
        Context context = this.a.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        LJJIIZI(searchFilterBackAreaClick, searchResultParamI0, context);
        searchFilterBackAreaClick.LJJIIJ(ProfileManager.VERSION);
        searchFilterBackAreaClick.post();
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x010d  */
    @Override // com.ss.android.ugc.aweme.search.filter.component.BaseFilterSubBoardView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.view.View LJJJ() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 461
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.filter.component.FilterBoardView.LJJJ():android.view.View");
    }

    @Override // com.ss.android.ugc.aweme.discover.model.commodity.select.BaseSelectItemView
    public void LJIIIZ(List<? extends SelectItemStatus> subSelectItemStatus) {
        Intrinsics.checkNotNullParameter(subSelectItemStatus, "subSelectItemStatus");
        LJJJJZ();
        DmtTextView dmtTextView = this.x;
        if (dmtTextView != null) {
            dmtTextView.setVisibility(8);
        }
        RenderItem renderItemLIZ = LIZ();
        if (renderItemLIZ != null) {
            LJIIJ(renderItemLIZ);
        }
    }

    @Override // com.ss.android.ugc.aweme.search.filter.component.BaseFilterSubBoardView, X.C1187580gtt, X.AbstractC1186690gsS, X.AbstractViewOnClickListenerC1187620gtx, android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        super.onClick(view);
        Keva keva = C1186590gsI.LIZ;
        Keva keva2 = C1186590gsI.LIZ;
        if (!keva2.getBoolean(this.u, false)) {
            ImageView freshIcon = this.f12121t;
            Intrinsics.checkNotNullExpressionValue(freshIcon, "freshIcon");
            LJJ(freshIcon, false);
            keva2.storeBoolean(this.u, true);
        }
    }

    @Override // X.C1187580gtt, com.ss.android.ugc.aweme.discover.model.commodity.select.BaseSelectItemView
    public void LJIIJ(RenderItem renderItem) {
        FilterViewModel filterViewModel;
        Intrinsics.checkNotNullParameter(renderItem, "renderItem");
        LJIILIIL(!renderItem.getSubSelectStatus().isEmpty());
        super.LJIIJ(renderItem);
        ImageView imageView = this.f12121t;
        imageView.setOutlineProvider((ViewOutlineProvider) this.E.getValue());
        imageView.setClipToOutline(true);
        if (!C1186590gsI.LIZ.getBoolean(this.u, false) && (filterViewModel = this.b) != null && !filterViewModel.C) {
            ImageView freshIcon = this.f12121t;
            Intrinsics.checkNotNullExpressionValue(freshIcon, "freshIcon");
            LJJ(freshIcon, true);
        } else {
            ImageView freshIcon2 = this.f12121t;
            Intrinsics.checkNotNullExpressionValue(freshIcon2, "freshIcon");
            LJJ(freshIcon2, false);
        }
        if (!Intrinsics.areEqual(this.B.a, renderItem.getChildrenComponent())) {
            FilterBoardView$adapter$1 filterBoardView$adapter$1 = this.B;
            List<RenderItem> childrenComponent = renderItem.getChildrenComponent();
            if (childrenComponent == null) {
                childrenComponent = new ArrayList<>();
            }
            filterBoardView$adapter$1.setData(childrenComponent);
        }
        LJJJLIIL(renderItem);
        LJJJJJ(renderItem);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FilterBoardView(View root, SmartImageView rightIcon, TextView text) {
        super(root, null, rightIcon, null, text, 86);
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(rightIcon, "rightIcon");
        Intrinsics.checkNotNullParameter(text, "text");
        this.f12121t = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.inn);
        this.u = "search_filter_all_board_showed";
        this.A = new LinkedHashMap();
        this.B = new FilterBoardView$adapter$1(this);
        this.C = 18.0f;
        this.D = 6.0f;
        this.E = LazyKt__LazyJVMKt.lazy(new ALambdaS551S0200000_26(this, root, 56));
    }

    public void LJJJLL(int i, int i2, View itemView) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        ViewGroup.LayoutParams layoutParams = itemView.getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            if (i == 0) {
                float f = 8;
                marginLayoutParams.setMargins(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
            if (i == i2) {
                marginLayoutParams.setMargins(0, 0, 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(itemView, marginLayoutParams);
        }
    }
}
