package com.ss.android.ugc.aweme.miniapp_impl.landingpage.v2;

import android.graphics.drawable.Drawable;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.core.widget.NestedScrollView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class v implements NestedScrollView.OnScrollChangeListener {
    public final /* synthetic */ MiniAppLandingPageActivityV2 a;
    public final /* synthetic */ Drawable b;
    public final /* synthetic */ Drawable c;
    public final /* synthetic */ Drawable d;

    public v(MiniAppLandingPageActivityV2 miniAppLandingPageActivityV2, Drawable drawable, Drawable drawable2, Drawable drawable3) {
        this.a = miniAppLandingPageActivityV2;
        this.b = drawable;
        this.c = drawable2;
        this.d = drawable3;
    }

    @Override // androidx.core.widget.NestedScrollView.OnScrollChangeListener
    public final void onScrollChange(NestedScrollView v, int i, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(v, "v");
        LandingPageNestedScrollView landingPageNestedScrollView = this.a.f;
        RelativeLayout relativeLayout = null;
        if (landingPageNestedScrollView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scrollView");
            landingPageNestedScrollView = null;
        }
        if (landingPageNestedScrollView.canScrollVertically(-1)) {
            LinearLayout linearLayout = this.a.g;
            if (linearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("titleBarContainer");
                linearLayout = null;
            }
            linearLayout.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.a.getResources(), R.color.__res_0x7f0613a7));
            RelativeLayout relativeLayout2 = this.a.l;
            if (relativeLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("searchBar");
            } else {
                relativeLayout = relativeLayout2;
            }
            relativeLayout.setBackground(this.b);
            return;
        }
        LinearLayout linearLayout2 = this.a.g;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleBarContainer");
            linearLayout2 = null;
        }
        linearLayout2.setBackground(this.c);
        RelativeLayout relativeLayout3 = this.a.l;
        if (relativeLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchBar");
        } else {
            relativeLayout = relativeLayout3;
        }
        relativeLayout.setBackground(this.d);
    }
}
