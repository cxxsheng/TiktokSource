package com.bytedance.bdp.app.interactgame.placeholder;

import android.content.Context;
import android.content.Intent;
import com.bytedance.bdp.app.interactgame.biz.launch.InteractPreloadManager;
import com.bytedance.bdp.app.interactgame.process.ipc.mini.InteractChildProcessInnerIpcProviderImpl;
import com.bytedance.bdp.bdpbase.ipc.BdpIPCBinder;
import com.bytedance.helios.statichook.lifecycle.ServiceLifecycleHook;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.tt.miniapphost.BaseHostService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class InteractProcessXService extends BaseHostService {
    @Override // com.tt.miniapphost.BaseHostService
    public final void initSDK(Intent intent) {
        InteractPreloadManager.LIZ();
    }

    @Override // com.tt.miniapphost.BaseHostService
    public final void binderCreated(BdpIPCBinder binder) {
        Intrinsics.checkNotNullParameter(binder, "binder");
        binder.registerObject(new InteractChildProcessInnerIpcProviderImpl());
    }

    @Override // com.tt.miniapphost.BaseHostService, android.app.Service, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        if (!AppMonitor.INSTANCE.isAppBackground() && JatoBoostLancet.isEnable("serviceAttachBaseContext")) {
            PlayerJatoHelper.onStartService();
        }
        super.attachBaseContext(context);
    }

    @Override // com.tt.miniapphost.BaseHostService, android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        ServiceLifecycleHook.onStartCommand(this, intent, i, i2);
        int iOnStartCommand = super.onStartCommand(intent, i, i2);
        if (ComplianceBusinessServiceImpl.LIZ().isNeedHookService(InteractProcessXService.class.getName())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(InteractProcessXService.class.getName());
            sb.append("： hook onStartCommand, return START_NOT_STICKY");
            ALog.i("KeepAliveLancet", StringBuilderCache.release(sb));
            return 2;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(InteractProcessXService.class.getName());
        sb2.append("： didn't hook onStartCommand");
        ALog.i("KeepAliveLancet", StringBuilderCache.release(sb2));
        return iOnStartCommand;
    }
}
