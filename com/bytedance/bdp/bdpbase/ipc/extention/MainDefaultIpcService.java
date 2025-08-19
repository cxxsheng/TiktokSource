package com.bytedance.bdp.bdpbase.ipc.extention;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.ipc.BdpIPCBinder;
import com.bytedance.helios.statichook.lifecycle.ServiceLifecycleHook;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;

/* loaded from: classes3.dex */
public class MainDefaultIpcService extends Service {
    public BdpIPCBinder a;

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        BdpLogger.i("MainDefaultIpcService", "#onCreate");
        this.a = BdpIPCCenter.getInst().getMainIpcBinder();
    }

    @Override // android.app.Service
    public final void onDestroy() {
        this.a = null;
        BdpLogger.i("MainDefaultIpcService", "#onDestroy (unRegisterToBinder)");
        super.onDestroy();
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        BdpLogger.i("MainDefaultIpcService", "#onBind (registerToBinder)");
        return this.a;
    }

    @Override // android.app.Service, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        if (!AppMonitor.INSTANCE.isAppBackground() && JatoBoostLancet.isEnable("serviceAttachBaseContext")) {
            PlayerJatoHelper.onStartService();
        }
        super.attachBaseContext(context);
    }

    @Override // android.app.Service
    public final boolean onUnbind(Intent intent) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#onUnbind intent=");
        sb.append(intent);
        BdpLogger.i("MainDefaultIpcService", StringBuilderCache.release(sb));
        return super.onUnbind(intent);
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        ServiceLifecycleHook.onStartCommand(this, intent, i, i2);
        super.onStartCommand(intent, i, i2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#onStartCommand intent=");
        sb.append(intent);
        sb.append(" flags=");
        sb.append(i);
        sb.append(" startId=");
        sb.append(i2);
        BdpLogger.i("MainDefaultIpcService", StringBuilderCache.release(sb));
        if (ComplianceBusinessServiceImpl.LIZ().isNeedHookService(getClass().getName())) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(getClass().getName());
            sb2.append("： hook onStartCommand, return START_NOT_STICKY");
            ALog.i("KeepAliveLancet", StringBuilderCache.release(sb2));
            return 2;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(getClass().getName());
        sb3.append("： didn't hook onStartCommand");
        ALog.i("KeepAliveLancet", StringBuilderCache.release(sb3));
        return 2;
    }
}
