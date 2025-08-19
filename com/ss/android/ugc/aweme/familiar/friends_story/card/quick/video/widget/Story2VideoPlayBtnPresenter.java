package com.ss.android.ugc.aweme.familiar.friends_story.card.quick.video.widget;

import X.AbstractC1078480e3v;
import X.C1668510tPa;
import X.C932503dw;
import android.view.View;
import android.view.animation.RotateAnimation;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class Story2VideoPlayBtnPresenter extends AbstractC1078480e3v {
    public ImageView n;
    public ImageView o;
    public ImageView p;
    public View q;
    public RotateAnimation r;
    public C1668510tPa s;

    @Override // X.AbstractC1078480e3v
    public final void V(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.V(fragment);
        this.s = (C1668510tPa) ViewModelProviders.of(fragment).get(C1668510tPa.class);
    }

    @Override // X.AbstractC1078480e3v
    public final void observeVM(Fragment fragment) {
        MutableLiveData mutableLiveData;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        C1668510tPa c1668510tPa = this.s;
        if (c1668510tPa != null && (mutableLiveData = c1668510tPa.w) != null) {
            mutableLiveData.observe(fragment, new C932503dw(new ALambdaS885S0100000_1(this, 118)));
        }
    }

    public final void X(boolean z) {
        ImageView imageView;
        if (z) {
            ImageView imageView2 = this.n;
            if (imageView2 != null && imageView2.getVisibility() == 0) {
                return;
            }
            RotateAnimation rotateAnimation = this.r;
            if (rotateAnimation != null && (imageView = this.n) != null) {
                imageView.startAnimation(rotateAnimation);
            }
            ImageView imageView3 = this.n;
            if (imageView3 == null) {
                return;
            }
            imageView3.setVisibility(0);
            return;
        }
        ImageView imageView4 = this.n;
        if (imageView4 != null && imageView4.getVisibility() == 8) {
            return;
        }
        ImageView imageView5 = this.n;
        if (imageView5 != null) {
            imageView5.clearAnimation();
        }
        ImageView imageView6 = this.n;
        if (imageView6 == null) {
            return;
        }
        imageView6.setVisibility(8);
    }

    @Override // X.AbstractC1078480e3v
    public final void initView(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.n = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.kf__res_0x7f0a4712);
        this.o = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.iv_play);
        this.p = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.naa);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.tkl);
        this.q = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ALambdaS885S0100000_1(this, 117));
        }
        this.r = new RotateAnimation(0.0f, 359.0f, 1, 0.5f, 1, 0.5f);
    }
}
