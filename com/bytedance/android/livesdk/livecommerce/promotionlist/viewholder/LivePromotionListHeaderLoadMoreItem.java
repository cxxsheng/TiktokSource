package com.bytedance.android.livesdk.livecommerce.promotionlist.viewholder;

import X.C1219080hih;
import X.C2330211G3c;
import X.C2344611GjQ;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.widget.LoadMoreStatusView;
import com.bytedance.android.livesdk.livecommerce.base.paging.PageListLoadStatus;
import com.bytedance.android.livesdk.livecommerce.promotionlist.viewmodel.LivePromotionListViewModel;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes48.dex */
public final class LivePromotionListHeaderLoadMoreItem {
    public final View LIZ;
    public boolean LIZIZ;
    public final LoadMoreStatusView LIZJ;
    public final View LIZLLL;

    public LivePromotionListHeaderLoadMoreItem(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        View viewInflate = PluginResourcesKt.inflate(context, R.layout.__res_0x7f0d3499, parent, false);
        this.LIZ = viewInflate;
        this.LIZJ = (LoadMoreStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.zkw);
        this.LIZLLL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._2e3_res_0x7f0ab8d4);
    }

    public final void LIZIZ(C2344611GjQ c2344611GjQ) {
        int i = C1219080hih.LIZ[c2344611GjQ.LIZ.ordinal()];
        if (i != 1) {
            if (i == 2) {
                this.LIZ.setVisibility(0);
                this.LIZJ.resetEC();
                View errorView = this.LIZLLL;
                Intrinsics.checkNotNullExpressionValue(errorView, "errorView");
                errorView.setVisibility(0);
                return;
            }
            return;
        }
        this.LIZ.setVisibility(0);
        this.LIZJ.showECLoading();
        View errorView2 = this.LIZLLL;
        Intrinsics.checkNotNullExpressionValue(errorView2, "errorView");
        errorView2.setVisibility(8);
    }

    public final void LIZ(LifecycleOwner lifecycleOwner, PageListLoadStatus pageListLoadStatus, LivePromotionListViewModel vm) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(vm, "vm");
        if (!this.LIZIZ) {
            this.LIZIZ = true;
            C2330211G3c.LIZJ(vm, lifecycleOwner, Reflection.getOrCreateKotlinClass(C2344611GjQ.class), new LivePromotionListHeaderLoadMoreItem$bindData$1(this));
        }
        if (pageListLoadStatus != null) {
            LIZIZ(new C2344611GjQ(pageListLoadStatus));
        }
    }
}
