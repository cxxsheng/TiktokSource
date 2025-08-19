package com.ss.android.ugc.aweme.feed.ui.comps;

import X.C14GI;
import X.C20637215iR;
import X.InterfaceC1659530tB6;
import X.InterfaceC202449143g;
import X.InterfaceC20637815iX;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DoubleColorBallAnimationView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.widget.FeedSwipeRefreshLayout;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class FamiliarCompUiTopLayout extends FamiliarAbsComp {
    public FeedSwipeRefreshLayout o;
    public View p;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "FamiliarCompUiTopLayout";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FamiliarCompUiTopLayout(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.comps.FamiliarAbsComp, com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        ViewGroup layout;
        FeedSwipeRefreshLayout feedSwipeRefreshLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Function0<View> function0I0;
        Function0<View> function0H0;
        super.onViewCreated(view, bundle);
        Fragment fragment = getFragment();
        if (fragment != null) {
            C20637215iR c20637215iR = C20637215iR.LIZ;
            InterfaceC20637815iX interfaceC20637815iXLIZ = c20637215iR.LIZ();
            View viewG0 = null;
            if (interfaceC20637815iXLIZ != null) {
                layout = interfaceC20637815iXLIZ.getLayout();
            } else {
                layout = null;
            }
            this.p = layout;
            View view2 = fragment.getView();
            if (view2 != null) {
                feedSwipeRefreshLayout = (FeedSwipeRefreshLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.s73);
            } else {
                feedSwipeRefreshLayout = null;
            }
            this.o = feedSwipeRefreshLayout;
            View view3 = fragment.getView();
            if (view3 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.i1f);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.h___res_0x7f0a3921);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.h_k_res_0x7f0a3906);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
                }
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(0);
                }
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    DoubleColorBallAnimationView doubleColorBallAnimationView = (DoubleColorBallAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.pxs);
                    if (doubleColorBallAnimationView != null) {
                        doubleColorBallAnimationView.setVisibility(8);
                    }
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.pxs);
                    }
                }
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
            InterfaceC20637815iX interfaceC20637815iXLIZ2 = c20637215iR.LIZ();
            if (interfaceC20637815iXLIZ2 != null) {
                function0I0 = interfaceC20637815iXLIZ2.I0();
            } else {
                function0I0 = null;
            }
            InterfaceC20637815iX interfaceC20637815iXLIZ3 = c20637215iR.LIZ();
            if (interfaceC20637815iXLIZ3 != null) {
                function0H0 = interfaceC20637815iXLIZ3.H0();
            } else {
                function0H0 = null;
            }
            InterfaceC20637815iX interfaceC20637815iXLIZ4 = c20637215iR.LIZ();
            if (interfaceC20637815iXLIZ4 != null) {
                viewG0 = interfaceC20637815iXLIZ4.G0();
            }
            final C14GI c14gi = new C14GI(viewG0, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, function0I0, function0H0);
            FeedSwipeRefreshLayout feedSwipeRefreshLayout2 = this.o;
            if (feedSwipeRefreshLayout2 != null) {
                feedSwipeRefreshLayout2.setOnSwipeChangeListener(new InterfaceC202449143g(c14gi) { // from class: X.14GM
                    public final InterfaceC202449143g LIZ;

                    @Override // X.InterfaceC202449143g
                    public final /* synthetic */ void LIZ(boolean z) {
                    }

                    @Override // X.InterfaceC202449143g
                    public final void onRefreshFinish() {
                        this.LIZ.onRefreshFinish();
                    }

                    @Override // X.InterfaceC202449143g
                    public final void onRefreshStartManually() {
                        this.LIZ.onRefreshStartManually();
                    }

                    @Override // X.InterfaceC202449143g
                    public final void onReleaseAndRefresh() {
                        this.LIZ.onReleaseAndRefresh();
                    }

                    @Override // X.InterfaceC202449143g
                    public final void onReleaseAndScrollBack() {
                        this.LIZ.onReleaseAndScrollBack();
                    }

                    {
                        Intrinsics.checkNotNullParameter(c14gi, "loadingAnimHelper");
                        this.LIZ = c14gi;
                    }

                    @Override // X.InterfaceC202449143g
                    public final void onOverScroll(float f, float f2) {
                        this.LIZ.onOverScroll(f, f2);
                    }
                });
            }
        }
    }
}
