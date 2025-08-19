package com.bytedance.android.window.shop.home.presenter;

import X.C609480Nod;
import Y.AObjectS152S0100000_14;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.sdk.ECSdk;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS845S0100000_14;

/* loaded from: classes7.dex */
public final class ECWindowDialogFloatLivePresenter extends AbsECWindowPresenter implements ByteXGenericLifecycleObserver {
    public Float h;
    public final Lazy i = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 653));

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        } else if (event == Lifecycle.Event.ON_STOP) {
            onStop();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        IAdapterService iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
        if (iAdapterService != null) {
            iAdapterService.cancelMuteLiveRoom();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public final void onStop() {
        if (!isFullScreen() && !b0()) {
            a0().N.LJI(false);
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        a0().N.LIZIZ(false);
        d0().getLifecycle().removeObserver(this);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        if (isFullScreen()) {
            C609480Nod c609480Nod = a0().N;
            if (c609480Nod.LJ()) {
                C609480Nod.LJIIIIZZ(c609480Nod, true, 2);
            } else {
                c609480Nod.LIZIZ(true);
            }
        } else {
            a0().N.LIZIZ(true);
        }
        if (isFullScreen()) {
            a0().N.LJI(true);
        } else {
            a0().N.LIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        a0().x.observe(d0(), new AObjectS152S0100000_14(this, 290));
        a0().u.LIZIZ(d0(), new AObjectS152S0100000_14(this, 291), false);
        a0().e.observe(d0(), new AObjectS152S0100000_14(this, 292));
        d0().getLifecycle().addObserver(this);
    }
}
