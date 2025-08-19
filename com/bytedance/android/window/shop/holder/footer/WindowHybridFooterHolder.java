package com.bytedance.android.window.shop.holder.footer;

import X.C0DY3;
import X.C608000NmF;
import X.C608040NmJ;
import X.C608050NmK;
import X.C608060NmL;
import android.content.Context;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListVO;
import com.bytedance.android.ec.hybrid.list.holder.ECLoadMoreViewHolder;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public class WindowHybridFooterHolder extends ECLoadMoreViewHolder {
    public FooterStatus p;
    public final WindowFooterStatusView q;
    public final Lazy r;

    public final void l2(FooterStatus newStatus) {
        Intrinsics.checkNotNullParameter(newStatus, "newStatus");
        m2(newStatus);
    }

    public WindowHybridFooterHolder(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        FrameLayout frameLayout = new FrameLayout(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new RecyclerView.LayoutParams(-1, -2));
        super(frameLayout);
        this.p = FooterStatus.LOADING;
        this.q = new WindowFooterStatusView(context);
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 576));
    }

    public final void m2(FooterStatus footerStatus) {
        C0DY3 c0dy3;
        this.r.getValue();
        this.p = footerStatus;
        WindowFooterStatusView windowFooterStatusView = this.q;
        int i = C608000NmF.LIZ[footerStatus.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    c0dy3 = C608060NmL.LIZIZ;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                c0dy3 = C608050NmK.LIZIZ;
            }
        } else {
            c0dy3 = C608040NmJ.LIZIZ;
        }
        windowFooterStatusView.LIZ(c0dy3);
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder, com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public void onBind(Object obj, String itemId, ECHybridListVO.ECHybridListItemConfig eCHybridListItemConfig) {
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        super.onBind(obj, itemId, eCHybridListItemConfig);
        m2(this.p);
    }
}
