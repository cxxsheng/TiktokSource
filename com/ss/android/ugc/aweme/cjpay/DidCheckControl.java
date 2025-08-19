package com.ss.android.ugc.aweme.cjpay;

import X.C12XB;
import X.InterfaceC466510IBa;
import android.content.Context;
import com.bytedance.caijing.sdk.infra.base.api.env.IDidCheckControl;
import com.bytedance.ies.ugc.statisticlogger.DeviceidManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.cjpay.DidCheckControl;
import com.ss.android.ugc.aweme.cjpay.helper.CJHelper;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitTimerTask;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import java.lang.ref.Reference;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.ALambdaS564S0200000_39;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class DidCheckControl implements IDidCheckControl {
    public static final DidCheckControl LIZ = new DidCheckControl();
    public static DidControlStatus LIZIZ;
    public static boolean LIZJ;
    public static final ReentrantLock LIZLLL;
    public static final Condition LJ;
    public static PthreadTimer LJFF;
    public static final C12XB LJI;

    @Override // com.bytedance.caijing.sdk.infra.base.api.env.IDidCheckControl
    public final boolean hasDid() {
        String strTryGetDeviceId = DeviceidManager.INSTANCE.tryGetDeviceId();
        if (StringExtKt.isNotNullOrEmpty(strTryGetDeviceId) && !Intrinsics.areEqual(strTryGetDeviceId, "null") && !Intrinsics.areEqual(strTryGetDeviceId, "0")) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.12XB] */
    static {
        ReentrantLock reentrantLock = new ReentrantLock();
        LIZLLL = reentrantLock;
        LJ = reentrantLock.newCondition();
        DeviceRegisterManager.OnDeviceConfigUpdateListener onDeviceConfigUpdateListener = new DeviceRegisterManager.OnDeviceConfigUpdateListener() { // from class: X.12XC
            @Override // com.ss.android.deviceregister.DeviceRegisterManager.OnDeviceConfigUpdateListener
            public final void onDeviceRegistrationInfoChanged(String str, String str2) {
            }

            @Override // com.ss.android.deviceregister.DeviceRegisterManager.OnDeviceConfigUpdateListener
            public final void onDidLoadLocally(boolean z) {
            }

            @Override // com.ss.android.deviceregister.DeviceRegisterManager.OnDeviceConfigUpdateListener
            public final void onRemoteConfigUpdate(boolean z, boolean z2) {
                int i;
                if (z) {
                    i = 0;
                } else {
                    i = 5;
                }
                DidCheckControl didCheckControl = DidCheckControl.LIZ;
                DidCheckControl.LIZ(i);
            }
        };
        LJI = new InterfaceC466510IBa() { // from class: X.12XB
            @Override // X.InterfaceC466510IBa
            public final void onTimeout() {
                DidCheckControl didCheckControl = DidCheckControl.LIZ;
                DidCheckControl.LIZ(3);
            }

            @Override // X.InterfaceC466510IBa
            public final void LIZ(C466030I9e c466030I9e) {
                String str;
                DidCheckControl didCheckControl = DidCheckControl.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onDidUpdate: did=");
                if (c466030I9e != null) {
                    str = c466030I9e.a;
                } else {
                    str = null;
                }
                sb.append(str);
                DidCheckControl.LIZIZ(StringBuilderCache.release(sb));
            }
        };
        DeviceRegisterManager.addOnDeviceConfigUpdateListener(onDeviceConfigUpdateListener);
    }

    public static void LIZIZ(String str) {
        CJHelper.LIZJ().i("DidCheckControl", str);
    }

    public static void LIZ(final int i) {
        final IDidCheckControl.DidCheckCallback didCheckCallback;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleCallback: code=");
        sb.append(i);
        LIZIZ(StringBuilderCache.release(sb));
        DidControlStatus didControlStatus = LIZIZ;
        if (didControlStatus == null) {
            LIZIZ("handleCallback: currentDidControlStatus=null");
            return;
        }
        Reference reference = (Reference) didControlStatus.LIZ.getValue();
        if (reference != null) {
            didCheckCallback = (IDidCheckControl.DidCheckCallback) reference.get();
        } else {
            didCheckCallback = null;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("handleCallback: callback=");
        sb2.append(didCheckCallback);
        LIZIZ(StringBuilderCache.release(sb2));
        ThreadUtils.LIZIZ(new Runnable() { // from class: X.11Jx
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                DidCheckControl didCheckControl = DidCheckControl.LIZ;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("handleCallback: callback invoke, callback=");
                sb3.append(didCheckCallback);
                sb3.append(", code=");
                sb3.append(i);
                DidCheckControl.LIZIZ(StringBuilderCache.release(sb3));
                IDidCheckControl.DidCheckCallback didCheckCallback2 = didCheckCallback;
                if (didCheckCallback2 != null) {
                    didCheckCallback2.onFetchResult(i);
                }
            }
        });
        LIZIZ = null;
        PthreadTimer pthreadTimer = LJFF;
        if (pthreadTimer != null) {
            pthreadTimer.cancel();
        }
        try {
            ReentrantLock reentrantLock = LIZLLL;
            reentrantLock.lock();
            LIZIZ("fetchNotify: enterLock");
            LIZJ = false;
            LJ.signal();
            LIZIZ("fetchNotify: exitLock");
            reentrantLock.unlock();
        } catch (Throwable th) {
            LIZIZ("fetchNotify: exitLock");
            LIZLLL.unlock();
            throw th;
        }
    }

    public static final class DidControlStatus {
        public final Lazy LIZ;

        public DidControlStatus(Context context, IDidCheckControl.DidCheckCallback didCheckCallback) {
            Intrinsics.checkNotNullParameter(context, "context");
            this.LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(didCheckCallback, 464));
        }
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.env.IDidCheckControl
    public final void fetchDid(Context context, IDidCheckControl.DidCheckCallback didCheckCallback) {
        Intrinsics.checkNotNullParameter(context, "context");
        LIZIZ("fetchDid");
        ALambdaS564S0200000_39 aLambdaS564S0200000_39 = new ALambdaS564S0200000_39(context, didCheckCallback, 84);
        AFLambdaS337S0000000_39 aFLambdaS337S0000000_39 = AFLambdaS337S0000000_39.get$arr$(368);
        try {
            LIZLLL.lock();
            LIZIZ("fetchWait: enterLock");
            while (LIZJ) {
                LIZIZ("fetchWait");
                LJ.await();
            }
            LIZJ = true;
            final ALambdaS870S0100000_39 aLambdaS870S0100000_39 = new ALambdaS870S0100000_39((Function0) aFLambdaS337S0000000_39, (Function0<Unit>) 465);
            PthreadTimer pthreadTimer = new PthreadTimer("DidCheckControl");
            LJFF = pthreadTimer;
            pthreadTimer.schedule(new TransmitTimerTask() { // from class: X.02hi
                public CallbackRunnable _d_p;

                @Override // java.util.TimerTask, java.lang.Runnable
                public final void run() {
                    try {
                        StackCarrier.replay(this);
                        aLambdaS870S0100000_39.invoke();
                    } finally {
                        StackCarrier.restore(this);
                    }
                }
            }, PageSessionHandleDelay.DEFAULT);
            LIZIZ("fetchWait: invoke block");
            aLambdaS564S0200000_39.invoke();
        } finally {
            LIZIZ("fetchWait: exitLock");
            LIZLLL.unlock();
        }
    }
}
