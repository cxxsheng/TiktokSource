package com.bytedance.android.window.shop.innerflow.holder;

import X.AbstractC608080NmN;
import X.AbstractC608220Nmb;
import X.C0DY3;
import X.C608020NmH;
import X.C608040NmJ;
import X.C608050NmK;
import X.C608060NmL;
import X.C612950NuE;
import android.content.Context;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.window.shop.holder.footer.FooterStatus;
import com.bytedance.android.window.shop.holder.footer.WindowFooterStatusView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECWindowInnerFlowFooterHolder extends AbstractC608080NmN<C612950NuE> {
    public FooterStatus b;
    public final WindowFooterStatusView c;
    public final Lazy d;

    @Override // X.AbstractC608080NmN
    public final void i2() {
    }

    @Override // X.AbstractC608080NmN
    public final void h2(AbstractC608220Nmb vo) {
        Intrinsics.checkNotNullParameter(vo, "vo");
        j2(this.b);
    }

    public final void j2(FooterStatus newStatus) {
        C0DY3 c0dy3;
        Intrinsics.checkNotNullParameter(newStatus, "newStatus");
        this.d.getValue();
        this.b = newStatus;
        WindowFooterStatusView windowFooterStatusView = this.c;
        int i = C608020NmH.LIZ[newStatus.ordinal()];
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

    public ECWindowInnerFlowFooterHolder(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        QUIManager qUIManager = new QUIManager();
        FrameLayout frameLayout = new FrameLayout(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new RecyclerView.LayoutParams(-1, -2));
        super(frameLayout, qUIManager);
        this.b = FooterStatus.LOADING;
        WindowFooterStatusView windowFooterStatusView = new WindowFooterStatusView(context);
        windowFooterStatusView.setNoMoreContent(context.getText(R.string.__res_0x7f1128e9).toString());
        this.c = windowFooterStatusView;
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 759));
    }
}
