package com.ss.android.ugc.aweme.challenge.ui.header.widget;

import X.C1329700kb7;
import Y.AObjectS131S0300000_28;
import Y.AObjectS141S0100000_1;
import Y.AObjectS54S0400000_28;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import com.GlobalProxyLancet;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.AFLambdaS386S0000000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class BackgroundImageWidget extends CommonWidget {
    public final MutableLiveData<C1329700kb7> l;

    /* renamed from: m, reason: collision with root package name */
    public final MutableLiveData<Float> f8868m;

    @Override // X.AbstractC1330370kcC
    public final int LJIILLIIL() {
        return R.layout.__res_0x7f0d065f;
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.header.widget.CommonWidget, X.AbstractC1330370kcC, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public BackgroundImageWidget() {
        super(0);
        this.l = new MutableLiveData<>();
        this.f8868m = new MutableLiveData<>();
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.header.widget.CommonWidget
    public final void LJIJJ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c_t_res_0x7f0a19cf);
        SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bk_);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.blc);
        Transformations.switchMap(LJIJI().j, new ALambdaS912S0100000_28(this, 18)).observe(getLifecycleOwner(), new AObjectS131S0300000_28(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, smartImageView, this, 0));
        Transformations.map(LJIJI().j, AFLambdaS386S0000000_28.get$arr$(14)).observe(getLifecycleOwner(), new AObjectS54S0400000_28(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, this, smartImageView, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 1));
        this.f8868m.observe(getLifecycleOwner(), new AObjectS141S0100000_1(smartImageView, 15));
    }
}
