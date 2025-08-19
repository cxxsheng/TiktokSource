package com.bytedance.minigame.merge.appbase.ipc;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import com.bytedance.bdp.bdpbase.ipc.BdpIPCBinder;
import com.bytedance.helios.statichook.lifecycle.ServiceLifecycleHook;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.tt.miniapphost.AppBrandLogger;

/* loaded from: classes3.dex */
public class MiniGameMainIpcService extends Service {
    public BdpIPCBinder mBdpIPCBinder;

    @Override // android.app.Service, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        com_bytedance_minigame_merge_appbase_ipc_MiniGameMainIpcService_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(this, context);
    }

    public void com_bytedance_minigame_merge_appbase_ipc_MiniGameMainIpcService__attachBaseContext$___twin___(Context context) {
        super.attachBaseContext(context);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        ServiceLifecycleHook.onStartCommand(this, intent, i, i2);
        return com_bytedance_minigame_merge_appbase_ipc_MiniGameMainIpcService_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(this, intent, i, i2);
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        this.mBdpIPCBinder = BdpIPCBinder.Factory.newBinder();
        AppBrandLogger.d("IPC_MiniGameMainIpcService", "onCreate");
    }

    @Override // android.app.Service
    public void onDestroy() {
        this.mBdpIPCBinder = null;
        AppBrandLogger.i("IPC_MiniGameMainIpcService", "onDestroy", "unRegisterToBinder");
        super.onDestroy();
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        AppBrandLogger.i("IPC_MiniGameMainIpcService", "onBind registerToBinder");
        MiniGameIPCCenter.getInst().registerToBinder(this.mBdpIPCBinder);
        return this.mBdpIPCBinder;
    }

    @Override // android.app.Service
    public boolean onUnbind(Intent intent) {
        AppBrandLogger.d("IPC_MiniGameMainIpcService", "onUnbind");
        return super.onUnbind(intent);
    }

    public static void com_bytedance_minigame_merge_appbase_ipc_MiniGameMainIpcService_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(MiniGameMainIpcService miniGameMainIpcService, Context context) {
        if (!AppMonitor.INSTANCE.isAppBackground() && JatoBoostLancet.isEnable("serviceAttachBaseContext")) {
            PlayerJatoHelper.onStartService();
        }
        miniGameMainIpcService.com_bytedance_minigame_merge_appbase_ipc_MiniGameMainIpcService__attachBaseContext$___twin___(context);
    }

    public int com_bytedance_minigame_merge_appbase_ipc_MiniGameMainIpcService__onStartCommand$___twin___(Intent intent, int i, int i2) {
        super.onStartCommand(intent, i, i2);
        return 2;
    }

    public static int com_bytedance_minigame_merge_appbase_ipc_MiniGameMainIpcService_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(MiniGameMainIpcService miniGameMainIpcService, Intent intent, int i, int i2) {
        int iCom_bytedance_minigame_merge_appbase_ipc_MiniGameMainIpcService__onStartCommand$___twin___ = miniGameMainIpcService.com_bytedance_minigame_merge_appbase_ipc_MiniGameMainIpcService__onStartCommand$___twin___(intent, i, i2);
        if (ComplianceBusinessServiceImpl.LIZ().isNeedHookService(miniGameMainIpcService.getClass().getName())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(miniGameMainIpcService.getClass().getName());
            sb.append("： hook onStartCommand, return START_NOT_STICKY");
            ALog.i("KeepAliveLancet", StringBuilderCache.release(sb));
            return 2;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(miniGameMainIpcService.getClass().getName());
        sb2.append("： didn't hook onStartCommand");
        ALog.i("KeepAliveLancet", StringBuilderCache.release(sb2));
        return iCom_bytedance_minigame_merge_appbase_ipc_MiniGameMainIpcService__onStartCommand$___twin___;
    }
}
