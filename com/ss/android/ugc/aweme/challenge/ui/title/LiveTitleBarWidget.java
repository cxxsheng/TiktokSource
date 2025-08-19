package com.ss.android.ugc.aweme.challenge.ui.title;

import Y.ACListenerS43S0100000_6;
import Y.AObjectS76S0200000_20;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS386S0000000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class LiveTitleBarWidget extends AbsTitleBarWidget {

    /* renamed from: m, reason: collision with root package name */
    public final MutableLiveData<Unit> f8881m;
    public DmtTextView n;
    public View o;
    public View p;

    @Override // X.AbstractC1330370kcC
    public final int LJIILLIIL() {
        return R.layout.__res_0x7f0d065d;
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.title.AbsTitleBarWidget, com.ss.android.ugc.aweme.challenge.ui.header.widget.CommonWidget, X.AbstractC1330370kcC, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public LiveTitleBarWidget(MutableLiveData<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f8881m = listener;
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.title.AbsTitleBarWidget
    public final void setAlpha(float f) {
        View view = this.o;
        if (view != null) {
            view.setAlpha(f);
        }
        View view2 = this.p;
        if (view2 != null) {
            view2.setAlpha(f);
        }
        DmtTextView dmtTextView = this.n;
        if (dmtTextView != null) {
            dmtTextView.setAlpha(f);
        }
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.header.widget.CommonWidget
    public final void LJIJJ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0oi_res_0x7f0aadae);
        this.n = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.title);
        this.o = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.status_bar);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0n2_res_0x7f0aad9a);
        this.p = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setBackgroundResource(R.color.ConstBGInverse);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, R.id._0rf_res_0x7f0aae23), new ACListenerS43S0100000_6(view, 416));
        Transformations.map(LJIJI().j, AFLambdaS386S0000000_28.get$arr$(23)).observe(getLifecycleOwner(), new AObjectS76S0200000_20(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, this, 2));
        this.f8881m.setValue(Unit.INSTANCE);
    }
}
