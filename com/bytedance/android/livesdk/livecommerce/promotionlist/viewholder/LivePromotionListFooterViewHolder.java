package com.bytedance.android.livesdk.livecommerce.promotionlist.viewholder;

import X.C0OKN;
import X.C1219060hif;
import X.C2330211G3c;
import X.C2344551GjK;
import X.C2344621GjR;
import X.C2344641GjT;
import X.InterfaceC2344581GjN;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.Space;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.widget.LoadMoreStatusView;
import com.bytedance.android.livesdk.livecommerce.base.paging.PageListLoadStatus;
import com.bytedance.android.livesdk.livecommerce.iron.ui.ECPromotionListFooterView;
import com.bytedance.android.livesdk.livecommerce.promotionlist.viewmodel.LivePromotionListViewModel;
import com.bytedance.android.ui.ec.widget.photodraweeview.ExtensionsKt;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.ALambdaS935S0100000_51;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes48.dex */
public final class LivePromotionListFooterViewHolder extends RecyclerView.ViewHolder implements InterfaceC2344581GjN {
    public final C0OKN a;
    public final LifecycleOwner b;
    public boolean c;
    public final LoadMoreStatusView d;
    public final View e;
    public final ECPromotionListFooterView f;
    public final Space g;

    @Override // X.InterfaceC2344581GjN
    public final void LJLLILLLL() {
        this.f.getClass();
    }

    public final void i2(C2344551GjK c2344551GjK) {
        c2344551GjK.getClass();
        int i = C1219060hif.LIZ[c2344551GjK.LIZ.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    View itemView = this.itemView;
                    Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                    ExtensionsKt.visible(itemView);
                    this.d.resetEC();
                    View errorView = this.e;
                    Intrinsics.checkNotNullExpressionValue(errorView, "errorView");
                    ExtensionsKt.gone(errorView);
                    ECPromotionListFooterView footerView = this.f;
                    Intrinsics.checkNotNullExpressionValue(footerView, "footerView");
                    ExtensionsKt.visible(footerView);
                    this.f.L1(this.a);
                    return;
                }
                return;
            }
            View itemView2 = this.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
            ExtensionsKt.visible(itemView2);
            this.d.resetEC();
            View errorView2 = this.e;
            Intrinsics.checkNotNullExpressionValue(errorView2, "errorView");
            ExtensionsKt.visible(errorView2);
            ECPromotionListFooterView footerView2 = this.f;
            Intrinsics.checkNotNullExpressionValue(footerView2, "footerView");
            ExtensionsKt.gone(footerView2);
            this.f.H1();
            return;
        }
        View itemView3 = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView3, "itemView");
        ExtensionsKt.visible(itemView3);
        this.d.showECLoading();
        View errorView3 = this.e;
        Intrinsics.checkNotNullExpressionValue(errorView3, "errorView");
        ExtensionsKt.gone(errorView3);
        ECPromotionListFooterView footerView3 = this.f;
        Intrinsics.checkNotNullExpressionValue(footerView3, "footerView");
        ExtensionsKt.gone(footerView3);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public LivePromotionListFooterViewHolder(ViewGroup parent, C0OKN footerViewModel, LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(footerViewModel, "footerViewModel");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        super(PluginResourcesKt.inflate(context, R.layout.__res_0x7f0d3498, parent, false));
        this.a = footerViewModel;
        this.b = lifecycleOwner;
        this.d = (LoadMoreStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.zkv);
        this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._2aj_res_0x7f0ab820);
        this.f = (ECPromotionListFooterView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.jpu);
        this.g = (Space) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.bottom_space);
    }

    public final void h2(LifecycleOwner lifecycleOwner, PageListLoadStatus pageListLoadStatus, LivePromotionListViewModel vm) {
        FrameLayout.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(vm, "vm");
        if (!this.c) {
            this.c = true;
            C2330211G3c.LIZJ(vm, lifecycleOwner, Reflection.getOrCreateKotlinClass(C2344551GjK.class), new LivePromotionListFooterViewHolder$bindData$1(this));
            C2330211G3c.LIZJ(vm, lifecycleOwner, Reflection.getOrCreateKotlinClass(C2344621GjR.class), new ALambdaS935S0100000_51(this, 95));
            C2330211G3c.LIZJ(vm, lifecycleOwner, Reflection.getOrCreateKotlinClass(C2344641GjT.class), new ALambdaS935S0100000_51(this, 96));
        }
        if (pageListLoadStatus != null) {
            i2(new C2344551GjK(pageListLoadStatus));
        }
        ViewGroup.LayoutParams layoutParams2 = this.f.getLayoutParams();
        if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null) {
            layoutParams.gravity = 80;
        }
    }
}
