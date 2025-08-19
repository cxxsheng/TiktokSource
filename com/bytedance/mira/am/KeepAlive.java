package com.bytedance.mira.am;

import android.app.Notification;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mira.Mira;
import com.bytedance.mira.log.MiraLogger;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;

/* loaded from: classes3.dex */
public class KeepAlive extends Service {
    public static final /* synthetic */ int a = 0;

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return null;
    }

    public static final class InnerService extends Service {
        @Override // android.app.Service
        public final IBinder onBind(Intent intent) {
            return null;
        }

        @Override // android.app.Service
        public final void onDestroy() {
            super.onDestroy();
            MiraLogger.LIZJ("mira/pam", "InnerService onDestroy");
            stopForeground(true);
        }

        @Override // android.app.Service
        public final void onCreate() {
            super.onCreate();
            MiraLogger.LIZJ("mira/pam", "InnerService onCreate, then startForeground, then stopSelf");
            startForeground(32, new Notification());
            stopSelf();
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
            int iOnStartCommand = super.onStartCommand(intent, i, i2);
            if (ComplianceBusinessServiceImpl.LIZ().isNeedHookService(InnerService.class.getName())) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(InnerService.class.getName());
                sb.append("： hook onStartCommand, return START_NOT_STICKY");
                ALog.i("KeepAliveLancet", StringBuilderCache.release(sb));
                return 2;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(InnerService.class.getName());
            sb2.append("： didn't hook onStartCommand");
            ALog.i("KeepAliveLancet", StringBuilderCache.release(sb2));
            return iOnStartCommand;
        }
    }

    @Override // android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        MiraLogger.LIZJ("mira/pam", "KeepAlive onDestroy");
        stopForeground(true);
    }

    public static void LIZ() {
        MiraLogger.LIZ("mira/pam", "KeepAlive stop KeepAlive");
        Mira.LIZ.stopService(new Intent(Mira.LIZ, (Class<?>) KeepAlive.class));
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        MiraLogger.LIZJ("mira/pam", "KeepAlive onCreate");
        MiraLogger.LIZ("mira/pam", "KeepAlive start InnerService with startForeground");
        startService(new Intent(this, (Class<?>) InnerService.class));
        startForeground(32, new Notification());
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
        int iOnStartCommand = super.onStartCommand(intent, i, i2);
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
