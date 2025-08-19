package com.ss.android.ugc.aweme.im;

import X.C03HC;
import X.C21337318Vk;
import X.C21337418Vl;
import X.C514260JzR;
import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.commercialize.splash.SplashPublicLifecycleVM;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.ALambdaS932S0100000_48;

/* loaded from: classes44.dex */
public final class IMPushTimeController {
    public static final /* synthetic */ int LJI = 0;
    public final Lazy LIZ;
    public volatile Function0<Unit> LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;

    public IMPushTimeController() {
        boolean z;
        Lazy lazy = LazyKt__LazyJVMKt.lazy((IMPushTimeController$mainHandler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.aweme.im.IMPushTimeController$mainHandler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "IMPushTimeController$mainHandler$2_invoke");
                return transmitHandler;
            }
        });
        this.LIZ = lazy;
        ((Handler) lazy.getValue()).post(new Runnable() { // from class: com.ss.android.ugc.aweme.im.IMPushTimeController.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Lazy<SplashPublicLifecycleVM> lazy2 = SplashPublicLifecycleVM.LJFF;
                C03HC.LIZ().LIZIZ.observeForever(new C514260JzR(new ALambdaS932S0100000_48(IMPushTimeController.this, 157)));
                C03HC.LIZ().LIZJ.observeForever(new C514260JzR(new ALambdaS932S0100000_48(IMPushTimeController.this, 158)));
            }
        });
        Lazy<SplashPublicLifecycleVM> lazy2 = SplashPublicLifecycleVM.LJFF;
        C21337318Vk value = C03HC.LIZ().LIZJ.getValue();
        if (value != null && value.LIZ) {
            z = true;
        } else {
            z = false;
        }
        this.LIZJ = z;
        C21337418Vl value2 = C03HC.LIZ().LIZIZ.getValue();
        this.LIZLLL = value2 != null && value2.LIZ;
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 172));
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 173));
    }

    public final boolean LIZ(boolean z) {
        if (z && (this.LIZLLL || this.LIZJ)) {
            return false;
        }
        Function0<Unit> function0 = this.LIZIZ;
        if (function0 != null) {
            QmiHandler.removeCallbacks2((Handler) this.LIZ.getValue(), (Runnable) this.LJFF.getValue());
            QmiHandler.removeCallbacks2((Handler) this.LIZ.getValue(), (Runnable) this.LJ.getValue());
            function0.invoke();
        }
        this.LIZIZ = null;
        return true;
    }
}
