package com.ss.android.ugc.aweme.im.business.chat.feature.push.loading;

import X.C0K0U;
import X.C1750410vXg;
import X.C198000il;
import X.C205400jx;
import X.InterfaceC1728110uxi;
import Y.AObjectS171S0100000_34;
import android.animation.ObjectAnimator;
import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.dux.button.DuxButton;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.im.business.chat.foundation.topbar.TopBarUI;
import com.ss.android.ugc.aweme.im.sdk.chat.view.ShadowFrameLayout;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.RipsLiveDataDslKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS507S0200000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes29.dex */
public final class PushLoadAnimUI extends TopBarUI<PushLoadAnimLogic, C1750410vXg> {
    public final Runnable delayAnimator;
    public ShadowFrameLayout loadingBgView;
    public DuxButton loadingView;
    public final boolean needNotifyDrawTopBarWhenHide;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d1bde;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.foundation.topbar.TopBarUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1750410vXg initialState() {
        return new C1750410vXg(true);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1750410vXg provideInitialState() {
        return new C1750410vXg(true);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public PushLoadAnimLogic provideLogic() {
        return new PushLoadAnimLogic(getInjectionAware(), this.needNotifyDrawTopBarWhenHide);
    }

    public final void showLoading() {
        if (C198000il.LIZ == 1) {
            ThreadUtils.LIZJ(C205400jx.LIZ, this.delayAnimator);
        } else {
            realShowLoadingView();
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onCreate() {
        super.onCreate();
        IMExtKt.LJIIJ(RipsLiveDataDslKt.LJFF(RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.push.loading.PushLoadAnimUI.onCreate.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1750410vXg) obj).b);
            }
        }), AFLambdaS365S0000000_12.get$arr$(335)), getLifecycleOwner(), new AObjectS171S0100000_34(this, 47));
    }

    public final void realShowLoadingView() {
        getMyView().setVisibility(0);
        DuxButton duxButton = this.loadingView;
        if (duxButton != null) {
            duxButton.setIcon(ContextCompat.getDrawable(getMyView().getContext(), R.drawable.im_ic_loading_gradient));
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.loadingView, "rotation", 0.0f, 360.0f);
        if (objectAnimatorOfFloat != null) {
            objectAnimatorOfFloat.setDuration(800L);
            objectAnimatorOfFloat.setRepeatCount(-1);
            objectAnimatorOfFloat.start();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.foundation.topbar.TopBarUI, com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        this.loadingBgView = (ShadowFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.i1e);
        this.loadingView = (DuxButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.ckb);
        showLoading();
        RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.push.loading.PushLoadAnimUI.onViewCreated.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1750410vXg) obj).b);
            }
        }).observe(getLifecycleOwner(), new C0K0U(new ALambdaS507S0200000_34(this, myView, 44)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PushLoadAnimUI(InterfaceC1728110uxi ripsContext, boolean z) {
        super(ripsContext, DisplayTiming.WithFirstFrame);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.needNotifyDrawTopBarWhenHide = z;
        this.delayAnimator = new Runnable() { // from class: X.0vXi
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.realShowLoadingView();
            }
        };
    }
}
