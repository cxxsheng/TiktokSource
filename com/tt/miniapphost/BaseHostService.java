package com.tt.miniapphost;

import android.app.Notification;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.os.IBinder;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.ipc.BdpIPCBinder;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.tt.miniapp.monitor.thread.ThreadMonitor;
import com.tt.miniapp.process.manager.base.IpcPermission;
import com.tt.miniapphost.util.DynamicAppAssetsCompat;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes3.dex */
public abstract class BaseHostService extends Service {
    public static final AtomicBoolean callInit = new AtomicBoolean(false);
    public BdpIPCBinder mIPCBinder;

    @Override // android.app.Service, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        com_tt_miniapphost_BaseHostService_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(this, context);
    }

    public void binderCreated(BdpIPCBinder bdpIPCBinder) {
    }

    public abstract void initSDK(Intent intent);

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        return com_tt_miniapphost_BaseHostService_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(this, intent, i, i2);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Context getApplicationContext() {
        DynamicAppAssetsCompat.ensureDynamicFeatureAssets(this, super.getAssets());
        return super.getApplicationContext();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public AssetManager getAssets() {
        DynamicAppAssetsCompat.ensureDynamicFeatureAssets(this, super.getAssets());
        return super.getAssets();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        DynamicAppAssetsCompat.ensureDynamicFeatureAssets(this, super.getAssets());
        return super.getResources();
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        ThreadMonitor.processStartUpTimeMs = SystemClock.elapsedRealtime();
        BdpLogger.i("MiniappHostService", "#onCreate");
        BdpIPCBinder bdpIPCBinderNewBinder = BdpIPCBinder.Factory.newBinder();
        this.mIPCBinder = bdpIPCBinderNewBinder;
        binderCreated(bdpIPCBinderNewBinder);
    }

    @Override // android.app.Service
    public void onDestroy() {
        this.mIPCBinder = null;
        BdpLogger.i("MiniappHostService", "#onDestroy");
        super.onDestroy();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$callInit$0(Intent intent) {
        initSDK(intent);
        return null;
    }

    public void com_tt_miniapphost_BaseHostService__attachBaseContext$___twin___(Context context) {
        super.attachBaseContext(context);
        BdpLogger.i("MiniappHostService", "#attachBaseContext");
        DynamicAppAssetsCompat.ensureDynamicFeatureAssets(this, super.getAssets());
    }

    @Override // android.app.Service
    public boolean onUnbind(Intent intent) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#onUnbind intent=");
        sb.append(intent);
        BdpLogger.i("MiniappHostService", StringBuilderCache.release(sb));
        return super.onUnbind(intent);
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        String processCommunicationPermission = IpcPermission.INSTANCE.getProcessCommunicationPermission();
        if (!TextUtils.isEmpty(processCommunicationPermission) && checkCallingOrSelfPermission(processCommunicationPermission) == -1) {
            BdpLogger.e("MiniappHostService", "#onBind (error no processCommunicationPermission)");
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#onBind (finish) intent=");
        sb.append(intent);
        BdpLogger.i("MiniappHostService", StringBuilderCache.release(sb));
        callInit(intent, "onBind");
        return this.mIPCBinder;
    }

    public static void com_tt_miniapphost_BaseHostService_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(BaseHostService baseHostService, Context context) {
        if (!AppMonitor.INSTANCE.isAppBackground() && JatoBoostLancet.isEnable("serviceAttachBaseContext")) {
            PlayerJatoHelper.onStartService();
        }
        baseHostService.com_tt_miniapphost_BaseHostService__attachBaseContext$___twin___(context);
    }

    private void callInit(final Intent intent, String str) {
        if (!callInit.compareAndSet(false, true)) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MiniappHostService ");
        sb.append(str);
        BdpPool.directRun(StringBuilderCache.release(sb), new Callable() { // from class: X.0HHM
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.a.lambda$callInit$0(intent);
            }
        });
    }

    public int com_tt_miniapphost_BaseHostService__onStartCommand$___twin___(Intent intent, int i, int i2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#onStartCommand intent=");
        sb.append(intent);
        sb.append(" flags=");
        sb.append(i);
        sb.append(" startId=");
        sb.append(i2);
        BdpLogger.i("MiniappHostService", StringBuilderCache.release(sb));
        callInit(intent, "onStartCommand");
        if (intent != null) {
            String stringExtra = intent.getStringExtra(MiPushCommandMessage.KEY_COMMAND);
            if (!TextUtils.isEmpty(stringExtra)) {
                stringExtra.getClass();
                if (!stringExtra.equals("startForeground")) {
                    if (stringExtra.equals("stopForeground")) {
                        stopForeground(true);
                        return 2;
                    }
                    return 2;
                }
                int intExtra = intent.getIntExtra("foregroundNotificationId", 0);
                if (intExtra == 0) {
                    return 2;
                }
                startForeground(intExtra, (Notification) intent.getParcelableExtra("foregroundNotification"));
                return 2;
            }
            return 2;
        }
        return 2;
    }

    public static int com_tt_miniapphost_BaseHostService_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(BaseHostService baseHostService, Intent intent, int i, int i2) {
        int iCom_tt_miniapphost_BaseHostService__onStartCommand$___twin___ = baseHostService.com_tt_miniapphost_BaseHostService__onStartCommand$___twin___(intent, i, i2);
        if (ComplianceBusinessServiceImpl.LIZ().isNeedHookService(baseHostService.getClass().getName())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(baseHostService.getClass().getName());
            sb.append("： hook onStartCommand, return START_NOT_STICKY");
            ALog.i("KeepAliveLancet", StringBuilderCache.release(sb));
            return 2;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(baseHostService.getClass().getName());
        sb2.append("： didn't hook onStartCommand");
        ALog.i("KeepAliveLancet", StringBuilderCache.release(sb2));
        return iCom_tt_miniapphost_BaseHostService__onStartCommand$___twin___;
    }
}
