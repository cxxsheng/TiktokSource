package com.ss.android.ugc.aweme.main.guidemanager;

import X.AbstractC1022380cbR;
import X.C112J;
import X.C856600XcF;
import Y.AConsumerS131S0100000_44;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS928S0100000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public abstract class SplashAdTask extends AbstractC1022380cbR {
    public Disposable a;
    public long b;

    @Override // X.InterfaceC1022390cbS
    public final boolean canShowByAppEnvironment(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return false;
    }

    public void runAsyncTask(final C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = SplashAdServices.getSplashAdService().LJJIJ().subscribe(new AConsumerS131S0100000_44((Function1) new ALambdaS928S0100000_44(this, 165), 63));
        context.LIZIZ.getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0LYy
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    onDestroy();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public final void onDestroy() {
                C549160LYx.LIZ(this.a, false);
                context.LIZIZ.getLifecycle().removeObserver(this);
            }
        });
    }

    @Override // X.InterfaceC19820312Zy
    public final void showPopView(C112J context, C856600XcF wrapper) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(wrapper, "wrapper");
        wrapper.LIZJ();
    }
}
