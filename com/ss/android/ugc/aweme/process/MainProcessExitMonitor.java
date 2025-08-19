package com.ss.android.ugc.aweme.process;

import X.C709802j7;
import Y.AConsumerS98S0100000_10;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Messenger;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.appcontext.AppMonitorProcessHelper;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.experiment.DisableMainProcessExitMonitorExp;
import com.ss.android.ugc.aweme.experiment.MainProcessExitOptExp;
import com.ss.android.ugc.aweme.experiment.MainProcessExitOptInterval;
import com.ss.android.ugc.aweme.process.MainProcessExitMonitor;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import io.reactivex.Observable;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.ALambdaS894S0100000_10;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class MainProcessExitMonitor {
    public static final MainProcessExitMonitor LIZ = new MainProcessExitMonitor();
    public static volatile AtomicInteger LIZIZ = new AtomicInteger();
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(252));
    public static volatile boolean LIZLLL;

    public static void LIZ(Context context) {
        if (!LIZIZ.compareAndSet(1, 2)) {
            return;
        }
        Intent intent = new Intent(context, (Class<?>) ListenerMainProcessExitService.class);
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "MainProcessExitMonitor_launchObserveProcess");
        Messenger messenger = new Messenger(transmitHandler);
        Bundle bundle = new Bundle();
        bundle.putBinder("main_process_exit_binder", messenger.getBinder());
        bundle.putInt("min_restart_interval", ((Number) MainProcessExitOptInterval.LIZ.getValue()).intValue());
        intent.putExtra("main_process_exit_bundle", bundle);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService(context, intent, new ServiceConnection() { // from class: X.0Bql
            public AsyncContext _async_context;

            @Override // android.content.ServiceConnection
            public final void onServiceDisconnected(ComponentName name) {
                Intrinsics.checkNotNullParameter(name, "name");
            }

            @Override // android.content.ServiceConnection
            public final void onServiceConnected(ComponentName name, IBinder service) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    Intrinsics.checkNotNullParameter(name, "name");
                    Intrinsics.checkNotNullParameter(service, "service");
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }
        }, 1);
        try {
            messenger.getBinder().linkToDeath(new IBinder.DeathRecipient() { // from class: X.0HEp
                @Override // android.os.IBinder.DeathRecipient
                public final void binderDied() {
                    MainProcessExitMonitor.LIZIZ.compareAndSet(2, 1);
                }
            }, 0);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pro3.mai32", "lauobspr", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static void LIZJ(Context context) {
        Observable<Boolean> observableLJ;
        Intrinsics.checkNotNullParameter(context, "context");
        if (!C709802j7.LIZIZ()) {
            return;
        }
        Lazy lazy = MainProcessExitOptExp.LIZ;
        if ((((Number) lazy.getValue()).intValue() & UserPublishActiveness.INVALID_VALUE) <= 0 || !PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy() || !LIZIZ.compareAndSet(0, 1)) {
            return;
        }
        if ((((Number) lazy.getValue()).intValue() & 2) > 0) {
            AppMonitorProcessHelper processHelper = AppMonitor.INSTANCE.getProcessHelper();
            if (processHelper != null && (observableLJ = processHelper.LJ()) != null) {
                observableLJ.subscribe(new AConsumerS98S0100000_10((Function1) new ALambdaS894S0100000_10(context, 26), 12));
                return;
            }
            return;
        }
        AppMonitor.INSTANCE.getAppEnterBackgroundOb().subscribe(new AConsumerS98S0100000_10((Function1) new ALambdaS894S0100000_10(context, 25), 12));
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [T, kotlin.Unit] */
    public final void LIZIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (C709802j7.LIZIZ() && !((Boolean) DisableMainProcessExitMonitorExp.LIZ.getValue()).booleanValue()) {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = Unit.INSTANCE;
            }
            callScope.getCallResult();
            if (!LIZLLL) {
                synchronized (this) {
                    if (!LIZLLL) {
                        LIZLLL = true;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService(context, new Intent(context, (Class<?>) KeepPushLaunchService.class), new ServiceConnection() { // from class: X.0Bqm
                            public AsyncContext _async_context;

                            @Override // android.content.ServiceConnection
                            public final void onServiceDisconnected(ComponentName name) {
                                Intrinsics.checkNotNullParameter(name, "name");
                            }

                            @Override // android.content.ServiceConnection
                            public final void onServiceConnected(ComponentName name, IBinder service) {
                                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                                try {
                                    Intrinsics.checkNotNullParameter(name, "name");
                                    Intrinsics.checkNotNullParameter(service, "service");
                                } finally {
                                    CallbackContextCarrier.restore(zReplay);
                                }
                            }
                        }, 1);
                    }
                }
            }
        }
        LIZJ(context);
    }
}
