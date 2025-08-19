package com.ss.android.ugc.aweme.challenge.ui.header.widget;

import X.C1329540kar;
import X.C282360AvH;
import X.C507950JpG;
import Y.AObjectS165S0100000_28;
import Y.AObjectS83S0200000_28;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class BasicInfoWidget extends CommonWidget {
    public final boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f8869m;
    public SmartImageView n;
    public NormalButtonWidget o;
    public final MutableLiveData<Unit> p;
    public TextView q;

    public BasicInfoWidget() {
        this(false, 3);
    }

    @Override // X.AbstractC1330370kcC
    public final int LJIILLIIL() {
        return R.layout.__res_0x7f0d0662;
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.header.widget.CommonWidget, X.AbstractC1330370kcC, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final void LJIJJLI(float f) {
        SmartImageView smartImageView = this.n;
        SmartImageView smartImageView2 = null;
        if (smartImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAvatar");
            smartImageView = null;
        }
        ViewGroup.LayoutParams layoutParams = smartImageView.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = (int) UIUtils.dip2Px(this.a, f);
            layoutParams.height = (int) UIUtils.dip2Px(this.a, f);
        }
        SmartImageView smartImageView3 = this.n;
        if (smartImageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAvatar");
        } else {
            smartImageView2 = smartImageView3;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView2, layoutParams);
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.header.widget.CommonWidget
    public final void LJIJJ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.avatar);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.n = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.q = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.dak);
        Transformations.map(LJIJI().j, new ALambdaS912S0100000_28(this, 19)).observe(getLifecycleOwner(), new AObjectS165S0100000_28(this, 22));
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        mediatorLiveData.addSource(LJIJI().o, new C507950JpG(new ALambdaS912S0100000_28(mediatorLiveData, (MediatorLiveData<C1329540kar>) 20)));
        mediatorLiveData.addSource(LJIJI().j, new C507950JpG(new ALambdaS912S0100000_28(mediatorLiveData, (MediatorLiveData<C1329540kar>) 21)));
        mediatorLiveData.observe(getLifecycleOwner(), new AObjectS165S0100000_28(this, 23));
        LJIJI().j.observe(getLifecycleOwner(), new AObjectS165S0100000_28(this, 18));
        C282360AvH.LIZ(Transformations.map(LJIJI().p, new ALambdaS912S0100000_28(this, 22))).observe(getLifecycleOwner(), new AObjectS165S0100000_28(this, 19));
        this.p.observe(getLifecycleOwner(), new AObjectS83S0200000_28(view, this, 3));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public BasicInfoWidget(boolean z, int i) {
        boolean z2;
        int i2 = 0;
        if ((i & 1) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        z = (i & 2) != 0 ? false : z;
        super(i2);
        this.l = z2;
        this.f8869m = z;
        this.p = new MutableLiveData<>();
    }
}
