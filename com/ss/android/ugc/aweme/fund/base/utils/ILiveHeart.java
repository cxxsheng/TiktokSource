package com.ss.android.ugc.aweme.fund.base.utils;

import X.C1AY6;
import X.C1AYA;
import Y.AConsumerS133S0100000_46;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS930S0100000_46;

/* loaded from: classes42.dex */
public abstract class ILiveHeart<Q, R> implements Runnable {
    public CallbackRunnable _d_p;
    public final C1AYA<R> a;
    public final int b = LivePhotoEditExperiments.DEFAULT;
    public final int c = 5;
    public final long d = Long.MAX_VALUE;
    public final TransmitHandler e;
    public int f;
    public final AtomicBoolean g;
    public long h;

    public abstract Observable LIZIZ();

    public abstract boolean LIZJ(R r);

    public final boolean LIZLLL() {
        if (System.currentTimeMillis() - this.h < this.d) {
            return true;
        }
        return false;
    }

    public final void LJ() {
        Single.fromObservable(LIZIZ()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(this, 424), 67), new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(this, 423), 67));
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f == 0) {
            this.h = System.currentTimeMillis();
        }
        if (this.f < this.c && LIZLLL() && this.a != null) {
            if (this.g.get()) {
                try {
                    this.g.set(false);
                    LJ();
                    this.f++;
                    return;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fun.ba.ut.ili4", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    this.g.set(true);
                    return;
                }
            }
            return;
        }
        LIZ(null);
    }

    public final void LIZ(R r) {
        synchronized (this) {
            this.g.set(false);
            QmiHandler.removeCallbacks2(this.e, this);
            QmiHandler.removeCallbacksAndMessages2(this.e, null);
        }
        C1AYA<R> c1aya = this.a;
        if (c1aya != null) {
            c1aya.onResult(r);
        }
    }

    public ILiveHeart(C1AY6 c1ay6) {
        this.a = c1ay6;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ILiveHeart_<init>_handler");
        this.e = transmitHandler;
        this.g = new AtomicBoolean(true);
    }
}
