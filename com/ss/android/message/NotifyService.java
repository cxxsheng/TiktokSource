package com.ss.android.message;

import X.C0HBU;
import X.C0HKM;
import X.C0HKW;
import X.C0HXO;
import X.C0HZA;
import X.C440770HAa;
import X.C443360HJz;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.lifecycle.ServiceLifecycleHook;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.message.NotifyService;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes3.dex */
public class NotifyService extends Service {
    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        C443360HJz.LIZJ(getApplicationContext()).LIZ();
        C440770HAa.LIZJ().LIZLLL(new Runnable() { // from class: X.0HAA
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                NotifyService notifyService = this.a;
                notifyService.getClass();
                try {
                    C0HKW.LJ().LJII(notifyService.getApplicationContext());
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.mes.NotifyService", "doOnCreate", "java/lang/Throwable", ProfileManager.VERSION);
                }
                C0HZA.LIZIZ("NotifyService", "do onCreate end");
            }
        });
    }

    @Override // android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        try {
            C0HKW.LJ().LIZLLL();
        } catch (Exception e) {
            try {
                CatcherTrace.reportThrowable(e, "c.s.a.mes.NotifyService", "odes", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.mes.NotifyService", "odes", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
        }
    }

    @Override // android.app.Service, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        if (!AppMonitor.INSTANCE.isAppBackground() && JatoBoostLancet.isEnable("serviceAttachBaseContext")) {
            PlayerJatoHelper.onStartService();
        }
        super.attachBaseContext(context);
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        C0HZA.LIZIZ("PushService NotifyService", "onBind");
        C440770HAa.LIZJ().LIZLLL(new C0HXO(intent));
        return null;
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        ServiceLifecycleHook.onStartCommand(this, intent, i, i2);
        int iOnStartCommand = super.onStartCommand(intent, i, i2);
        if (C0HZA.LIZ) {
            C0HZA.LIZIZ("PushService NotifyService", "onStartCommand");
        }
        C440770HAa.LIZJ().LIZLLL(new C0HXO(intent));
        C0HBU c0hbu = (C0HBU) C0HKM.LIZ(C0HBU.class);
        if (c0hbu == null || c0hbu.LJIIIIZZ()) {
            iOnStartCommand = 2;
        }
        if (ComplianceBusinessServiceImpl.LIZ().isNeedHookService(getClass().getName())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(getClass().getName());
            sb.append("： hook onStartCommand, return START_NOT_STICKY");
            ALog.i("KeepAliveLancet", StringBuilderCache.release(sb));
            return 2;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(getClass().getName());
        sb2.append("： didn't hook onStartCommand");
        ALog.i("KeepAliveLancet", StringBuilderCache.release(sb2));
        return iOnStartCommand;
    }
}
