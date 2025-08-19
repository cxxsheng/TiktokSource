package com.bytedance.ug.sdk.luckydog.task;

import O.O;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.lifecycle.ServiceLifecycleHook;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogApiConfigManager;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import kotlin.TypeCastException;

/* loaded from: classes3.dex */
public final class CrossoverService extends Service {
    public final Messenger a;
    public final String b;

    @Override // android.app.Service
    public final void onDestroy() {
        LuckyDogLogger.i(this.b, "Service onDestroy onCall");
        super.onDestroy();
    }

    public CrossoverService() {
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("luckydog_cross_opt_broadcast_importer_thread");
        this.b = "CrossoverService";
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        final String strValueOf = String.valueOf(LuckyDogApiConfigManager.INSTANCE.getAppId());
        final Looper looper = pthreadHandlerThreadV2.getLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looper) { // from class: X.0Hxj
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public final void LJI(Message message) {
                Message messageObtain = Message.obtain();
                if (message.what == 36865) {
                    messageObtain.what = 36866;
                    try {
                        Object obj = message.obj;
                        if (obj instanceof Bundle) {
                            if (obj == null) {
                                throw new TypeCastException("null cannot be cast to non-null type android.os.Bundle");
                            }
                            C462330Hxs.LIZIZ((Bundle) obj);
                        }
                        LuckyDogLogger.i(this.r.b, O.C("importer [", strValueOf, "] send TOKEN_CONSUME back"));
                        AsyncStackHandler.send(message.replyTo, messageObtain);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.ta.CrossoverService$mHandler$1", "com_bytedance_ug_sdk_luckydog_task_CrossoverService$mHandler$1_fork_by_async_handleMessage", "java/lang/Throwable", ProfileManager.VERSION);
                        LuckyDogLogger.i(this.r.b, th.getLocalizedMessage(), th);
                    }
                }
                super.handleMessage(message);
            }
        };
        QmiHandler.setName2(transmitHandler, "CrossoverService_<init>_mHandler");
        this.a = new Messenger(transmitHandler);
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        LuckyDogLogger.i(this.b, "Service onBind onCall");
        return this.a.getBinder();
    }

    @Override // android.app.Service, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        if (!AppMonitor.INSTANCE.isAppBackground() && JatoBoostLancet.isEnable("serviceAttachBaseContext")) {
            PlayerJatoHelper.onStartService();
        }
        super.attachBaseContext(context);
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        ServiceLifecycleHook.onStartCommand(this, intent, i, i2);
        if (ComplianceBusinessServiceImpl.LIZ().isNeedHookService(CrossoverService.class.getName())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(CrossoverService.class.getName());
            sb.append("： hook onStartCommand, return START_NOT_STICKY");
            ALog.i("KeepAliveLancet", StringBuilderCache.release(sb));
            return 2;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(CrossoverService.class.getName());
        sb2.append("： didn't hook onStartCommand");
        ALog.i("KeepAliveLancet", StringBuilderCache.release(sb2));
        return 2;
    }
}
