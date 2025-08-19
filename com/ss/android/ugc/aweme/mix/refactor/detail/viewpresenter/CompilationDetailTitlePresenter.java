package com.ss.android.ugc.aweme.mix.refactor.detail.viewpresenter;

import X.C10XR;
import X.InterfaceC1364630lVS;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.mix.refactor.detail.viewpresenter.CompilationDetailTitlePresenter;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes28.dex */
public final class CompilationDetailTitlePresenter {
    public final FragmentActivity LIZ;
    public final View LIZIZ;
    public final InterfaceC1364630lVS LIZJ;
    public boolean LIZLLL;
    public C10XR LJ;
    public int LJFF;
    public final Lazy LJI;

    public final void LIZ() {
        View view;
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (this.LIZLLL) {
            return;
        }
        this.LIZLLL = true;
        final FragmentActivity fragmentActivity = this.LIZ;
        if (fragmentActivity != null && (view = this.LIZIZ) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vx1)) != null) {
            TimonTransmit.android_view_View_postDelayed(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new Runnable() { // from class: X.0uDO
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.isAttachedToWindow()) {
                        CompilationDetailTitlePresenter compilationDetailTitlePresenter = this;
                        C1668590tPi c1668590tPi = new C1668590tPi(fragmentActivity);
                        c1668590tPi.LJII = 6000L;
                        c1668590tPi.LJ = false;
                        c1668590tPi.LJIIZILJ = true;
                        c1668590tPi.LJIJI = false;
                        c1668590tPi.LJIIJ = "点击标题快速回到合集顶部";
                        compilationDetailTitlePresenter.LJ = new C10XR(c1668590tPi);
                        C10XR c10xr = this.LJ;
                        if (c10xr != null) {
                            c10xr.LJIILIIL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 80, true);
                        }
                        Keva.getRepo("mix_repo").storeBoolean("mix_show_top_bubble_flag", true);
                    }
                }
            }, 500L);
        }
    }

    public CompilationDetailTitlePresenter(FragmentActivity fragmentActivity, View view, InterfaceC1364630lVS detailContext) {
        Intrinsics.checkNotNullParameter(detailContext, "detailContext");
        this.LIZ = fragmentActivity;
        this.LIZIZ = view;
        this.LIZJ = detailContext;
        this.LJI = FeedDescExternalKt.LIZLLL(new ALambdaS864S0100000_33(this, 565));
        this.LIZLLL = Keva.getRepo("mix_repo").getBoolean("mix_show_top_bubble_flag", false);
    }
}
