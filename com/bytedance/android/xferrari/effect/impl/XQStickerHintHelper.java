package com.bytedance.android.xferrari.effect.impl;

import X.RunnableC1812210x9M;
import android.os.Handler;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class XQStickerHintHelper implements ByteXGenericLifecycleObserver {
    public final TextView a;
    public final long b;
    public final Lazy c;
    public final RunnableC1812210x9M d;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        QmiHandler.removeCallbacksAndMessages2((Handler) this.c.getValue(), null);
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0x9M] */
    public XQStickerHintHelper(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "textView");
        this.a = textView;
        this.b = 200L;
        this.c = LazyKt__LazyJVMKt.lazy((XQStickerHintHelper$handler$2) new Function0<Handler>() { // from class: com.bytedance.android.xferrari.effect.impl.XQStickerHintHelper$handler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "XQStickerHintHelper$handler$2_invoke");
                return transmitHandler;
            }
        });
        this.d = new Runnable() { // from class: X.0x9M
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZ(true);
            }
        };
    }

    public final void LIZ(boolean z) {
        if (this.a.getVisibility() != 0) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimatorAnimate = this.a.animate();
        viewPropertyAnimatorAnimate.cancel();
        if (!z) {
            this.a.setVisibility(8);
            return;
        }
        viewPropertyAnimatorAnimate.alpha(0.0f);
        viewPropertyAnimatorAnimate.setDuration(this.b);
        viewPropertyAnimatorAnimate.withStartAction(new Runnable() { // from class: X.0x9K
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                QmiHandler.removeCallbacks2((Handler) this.a.c.getValue(), this.a.d);
            }
        });
        viewPropertyAnimatorAnimate.withEndAction(new Runnable() { // from class: X.0x9L
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.a.setVisibility(8);
            }
        });
        viewPropertyAnimatorAnimate.start();
    }
}
