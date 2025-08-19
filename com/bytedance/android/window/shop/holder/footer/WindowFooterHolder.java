package com.bytedance.android.window.shop.holder.footer;

import X.C0DY3;
import X.C0NL6;
import X.C0NPE;
import X.C597450NOq;
import X.C607990NmE;
import X.C608040NmJ;
import X.C608050NmK;
import X.C608060NmL;
import android.content.Context;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class WindowFooterHolder extends C0NL6<C597450NOq> {
    public FooterStatus r;
    public final WindowFooterStatusView s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f7322t;

    @Override // X.C0NL6
    public final void l2(C0NPE vo) {
        Intrinsics.checkNotNullParameter(vo, "vo");
        q2(this.r);
    }

    public WindowFooterHolder(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        FrameLayout frameLayout = new FrameLayout(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new RecyclerView.LayoutParams(-1, -2));
        super(frameLayout);
        this.r = FooterStatus.LOADING;
        this.s = new WindowFooterStatusView(context);
        this.f7322t = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 575));
    }

    public final void q2(FooterStatus newStatus) {
        C0DY3 c0dy3;
        Intrinsics.checkNotNullParameter(newStatus, "newStatus");
        this.f7322t.getValue();
        this.r = newStatus;
        WindowFooterStatusView windowFooterStatusView = this.s;
        int i = C607990NmE.LIZ[newStatus.ordinal()];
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
}
