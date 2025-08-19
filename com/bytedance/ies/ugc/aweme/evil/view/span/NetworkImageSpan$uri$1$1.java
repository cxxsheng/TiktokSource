package com.bytedance.ies.ugc.aweme.evil.view.span;

import X.C1872480yiZ;
import X.C438710H2c;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.os.Looper;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final /* synthetic */ class NetworkImageSpan$uri$1$1 extends FunctionReferenceImpl implements Function1<Bitmap, Unit> {
    public NetworkImageSpan$uri$1$1(C1872480yiZ c1872480yiZ) {
        super(1, c1872480yiZ, C1872480yiZ.class, "action", "action(Landroid/graphics/Bitmap;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap) {
        invoke2(bitmap);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(final Bitmap bitmap) {
        final NetworkImageSpan networkImageSpan = ((C1872480yiZ) this.receiver).LIZ.get();
        if (networkImageSpan != null) {
            Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
            Intrinsics.checkNotNullExpressionValue(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper, "Looper.getMainLooper()");
            if (Intrinsics.areEqual(ThreadMethodProxy.getLooperThread(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper), ThreadMethodProxy.currentThread())) {
                networkImageSpan.g = new BitmapDrawable(networkImageSpan.i.getResources(), bitmap);
                TextView textView = networkImageSpan.h;
                if (textView != null) {
                    textView.setText(textView.getText());
                    return;
                }
                return;
            }
            TransmitHandler transmitHandler = C438710H2c.LIZ;
            C438710H2c.LIZ.post(new Runnable() { // from class: X.0yiY
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    networkImageSpan.g = new BitmapDrawable(networkImageSpan.i.getResources(), bitmap);
                    TextView textView2 = networkImageSpan.h;
                    if (textView2 != null) {
                        textView2.setText(textView2.getText());
                    }
                }
            });
        }
    }
}
