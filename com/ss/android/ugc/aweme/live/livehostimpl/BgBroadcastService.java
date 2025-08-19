package com.ss.android.ugc.aweme.live.livehostimpl;

import O.O;
import X.AbstractBinderC1450780nkP;
import X.C1451290nlE;
import X.C1EWD;
import Y.ARunnableS375S0100000_39;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.os.Build;
import android.os.IBinder;
import androidx.core.app.NotificationCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostApp;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.reflect.JavaCalls;
import com.bytedance.helios.statichook.lifecycle.ServiceLifecycleHook;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.live.livehostimpl.BgBroadcastService;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;

/* loaded from: classes35.dex */
public class BgBroadcastService extends Service {
    public C1451290nlE mNotificationConfig;
    public NotificationManager mNotificationManager;
    public AbstractBinderC1450780nkP mService;
    public BroadcastReceiver mBroadcastReceiver = new BroadcastReceiver() { // from class: X.0IQE
        public AsyncContext _async_context;

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                LIZ(context, intent);
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }

        public final void LIZ(Context context, Intent intent) {
            AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
            LocationManagerLancet.dealWithLocationEnableChanged(intent);
            if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                PlayerJatoHelper.onReceiverReceive();
            }
            if (context != null && intent != null) {
                BgBroadcastService bgBroadcastService = this.LIZ;
                if (bgBroadcastService.mNotificationConfig != null && bgBroadcastService.mService != null) {
                    String action = intent.getAction();
                    getClass();
                    if (action.equals("BgBroadcastService.CloseGameLive")) {
                        this.LIZ.mService.closeLive();
                    }
                }
            }
        }
    };
    public int foregroundServiceType = BalanceExecutionNormalLow.ID;

    @Override // android.app.Service, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        com_ss_android_ugc_aweme_live_livehostimpl_BgBroadcastService_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(this, context);
    }

    public void com_ss_android_ugc_aweme_live_livehostimpl_BgBroadcastService__attachBaseContext$___twin___(Context context) {
        super.attachBaseContext(context);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        ServiceLifecycleHook.onStartCommand(this, intent, i, i2);
        return com_ss_android_ugc_aweme_live_livehostimpl_BgBroadcastService_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(this, intent, i, i2);
    }

    private boolean isNewNotification() {
        C1451290nlE c1451290nlE = this.mNotificationConfig;
        if (c1451290nlE != null) {
            c1451290nlE.getClass();
            return true;
        }
        return false;
    }

    @Override // android.app.Service
    public void onDestroy() {
        if (TTLiveService.getLiveService() != null && ((Boolean) TTLiveService.getLiveService().getLiveSettingValue("live_screen_shot_fix_service_thread_crash", Boolean.FALSE)).booleanValue()) {
            ThreadUtils.LIZIZ(new ARunnableS375S0100000_39(this, 3));
        } else {
            lambda$onDestroy$0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: destroyService, reason: merged with bridge method [inline-methods] */
    public void lambda$onDestroy$0() {
        if (TTLiveService.getLiveService() != null && ((Boolean) TTLiveService.getLiveService().getLiveSettingValue("live_screen_shot_fix_start_service_crash", Boolean.FALSE)).booleanValue() && this.mNotificationManager != null && this.mService != null) {
            if (Build.VERSION.SDK_INT >= 33 && getApplicationInfo().targetSdkVersion >= 33) {
                startForeground(R.id.sdu, buildNotification(this), this.foregroundServiceType);
            } else {
                startForeground(R.id.sdu, buildNotification(this));
            }
        }
        stopForeground(true);
        super.onDestroy();
        this.mService.onDestroy();
        this.mService.unBindService(this);
        GlobalProxyLancet.com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(this, this.mBroadcastReceiver);
    }

    @Override // android.app.Service
    public void onCreate() throws Exception {
        super.onCreate();
        AbstractBinderC1450780nkP abstractBinderC1450780nkP = (AbstractBinderC1450780nkP) JavaCalls.newInstance("com.bytedance.android.live.broadcast.bgbroadcast.BgBroadcastServiceImpl", new Object[0]);
        this.mService = abstractBinderC1450780nkP;
        abstractBinderC1450780nkP.bindService(this);
        this.mNotificationManager = (NotificationManager) getSystemService("notification");
        this.mNotificationConfig = this.mService.getNotificationConfig();
        if (Build.VERSION.SDK_INT >= 33 && getApplicationInfo().targetSdkVersion >= 33) {
            startForeground(R.id.sdu, buildNotification(this), this.foregroundServiceType);
        } else {
            startForeground(R.id.sdu, buildNotification(this));
        }
        try {
            this.mService.onCreate();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.liv3.bgb2", "oc", "java/lang/Exception", ProfileManager.VERSION);
            C1EWD.LIZJ(6, "BgBroadcastService", O.C("onCreate ", e.getMessage()));
            stopSelf();
        }
        if (this.mNotificationConfig != null) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("BgBroadcastService.CloseGameLive");
            if (Build.VERSION.SDK_INT >= 31) {
                GlobalProxyLancet.com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(this, this.mBroadcastReceiver, intentFilter, 2);
            } else {
                GlobalProxyLancet.com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(this, this.mBroadcastReceiver, intentFilter);
            }
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.mService;
    }

    private PendingIntent buildPendingIntent(String str) {
        return PendingIntent.getBroadcast(this, 0, new Intent(str), 201326592);
    }

    @Override // android.app.Service, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.mService.onConfigurationChanged(configuration);
    }

    @Override // android.app.Service
    public void onTaskRemoved(Intent intent) {
        NotificationManager notificationManager = this.mNotificationManager;
        if (notificationManager != null) {
            notificationManager.cancelAll();
        }
        AbstractBinderC1450780nkP abstractBinderC1450780nkP = this.mService;
        if (abstractBinderC1450780nkP != null) {
            abstractBinderC1450780nkP.stopService("onTaskRemoved");
        }
    }

    private Notification buildNotification(Context context) {
        Intent notificationIntent;
        NotificationCompat.Builder builder;
        int i = Build.VERSION.SDK_INT;
        if (i >= 26 && this.mNotificationManager.getNotificationChannel("BgBroadcastService.notification") == null) {
            NotificationChannel notificationChannel = new NotificationChannel("BgBroadcastService.notification", getString(R.string.__res_0x7f11527b), 3);
            notificationChannel.enableVibration(false);
            this.mNotificationManager.createNotificationChannel(notificationChannel);
        }
        IHostApp iHostApp = (IHostApp) ServiceManager.getService(IHostApp.class);
        if (i >= 31 && iHostApp != null) {
            notificationIntent = new Intent(this, (Class<?>) iHostApp.getHostActivity(6));
        } else {
            notificationIntent = this.mService.getNotificationIntent();
            if (notificationIntent == null) {
                notificationIntent = new Intent();
            }
        }
        PendingIntent pendingIntentCom_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity(context, 0, notificationIntent, 201326592);
        if (i >= 26) {
            builder = new NotificationCompat.Builder(context, "BgBroadcastService.notification");
        } else {
            builder = new NotificationCompat.Builder(context);
        }
        builder.setContentTitle(getString(R.string.__res_0x7f11529b));
        builder.setSmallIcon(R.drawable.icon);
        builder.setOngoing(true);
        builder.setWhen(System.currentTimeMillis());
        builder.setContentIntent(pendingIntentCom_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity);
        builder.setCategory("service");
        builder.setOnlyAlertOnce(true);
        builder.setAutoCancel(true);
        builder.setOngoing(true);
        builder.setVisibility(1);
        if (isNewNotification()) {
            getClass();
            builder.addAction(R.drawable.icon, "关闭通知", buildPendingIntent("BgBroadcastService.CloseGameLive"));
        }
        return builder.build();
    }

    public static void com_ss_android_ugc_aweme_live_livehostimpl_BgBroadcastService_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(BgBroadcastService bgBroadcastService, Context context) {
        if (!AppMonitor.INSTANCE.isAppBackground() && JatoBoostLancet.isEnable("serviceAttachBaseContext")) {
            PlayerJatoHelper.onStartService();
        }
        bgBroadcastService.com_ss_android_ugc_aweme_live_livehostimpl_BgBroadcastService__attachBaseContext$___twin___(context);
    }

    public int com_ss_android_ugc_aweme_live_livehostimpl_BgBroadcastService__onStartCommand$___twin___(Intent intent, int i, int i2) {
        if (TTLiveService.getLiveService() != null && ((Boolean) TTLiveService.getLiveService().getLiveSettingValue("live_screen_shot_fix_start_service_crash", Boolean.FALSE)).booleanValue() && this.mNotificationManager != null && this.mService != null) {
            if (Build.VERSION.SDK_INT >= 33 && getApplicationInfo().targetSdkVersion >= 33) {
                startForeground(R.id.sdu, buildNotification(this), this.foregroundServiceType);
            } else {
                startForeground(R.id.sdu, buildNotification(this));
            }
        }
        if (TTLiveService.getLiveService() != null && ((Boolean) TTLiveService.getLiveService().getLiveSettingValue("live_screen_shot_fix_service_crash", Boolean.FALSE)).booleanValue()) {
            return 2;
        }
        return super.onStartCommand(intent, i, i2);
    }

    public static int com_ss_android_ugc_aweme_live_livehostimpl_BgBroadcastService_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(BgBroadcastService bgBroadcastService, Intent intent, int i, int i2) {
        int iCom_ss_android_ugc_aweme_live_livehostimpl_BgBroadcastService__onStartCommand$___twin___ = bgBroadcastService.com_ss_android_ugc_aweme_live_livehostimpl_BgBroadcastService__onStartCommand$___twin___(intent, i, i2);
        if (ComplianceBusinessServiceImpl.LIZ().isNeedHookService(bgBroadcastService.getClass().getName())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(bgBroadcastService.getClass().getName());
            sb.append("： hook onStartCommand, return START_NOT_STICKY");
            ALog.i("KeepAliveLancet", StringBuilderCache.release(sb));
            return 2;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(bgBroadcastService.getClass().getName());
        sb2.append("： didn't hook onStartCommand");
        ALog.i("KeepAliveLancet", StringBuilderCache.release(sb2));
        return iCom_ss_android_ugc_aweme_live_livehostimpl_BgBroadcastService__onStartCommand$___twin___;
    }
}
