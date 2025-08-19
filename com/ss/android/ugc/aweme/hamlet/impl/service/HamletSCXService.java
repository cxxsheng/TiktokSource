package com.ss.android.ugc.aweme.hamlet.impl.service;

import X.C12R8;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import com.bytedance.helios.statichook.lifecycle.ServiceLifecycleHook;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scx.services.BaseSCXService;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.hamlet.impl.util.LogUtil;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import kotlin.Lazy;

/* loaded from: classes3.dex */
public final class HamletSCXService extends BaseSCXService {
    public final String b = "HamletSCXService";

    @Override // com.bytedance.scx.services.BaseSCXService, android.app.Service
    public final void onCreate() {
        Lazy lazy = LogUtil.LIZ;
        LogUtil.LIZ(this.b, "onCreate");
        C12R8.LJIIIZ();
        super.onCreate();
    }

    @Override // android.app.Service
    public final void onDestroy() {
        Lazy lazy = LogUtil.LIZ;
        LogUtil.LIZ(this.b, "onDestroy");
        super.onDestroy();
    }

    @Override // com.bytedance.scx.services.BaseSCXService, android.app.Service
    public final IBinder onBind(Intent intent) {
        Lazy lazy = LogUtil.LIZ;
        LogUtil.LIZ(this.b, "onBind");
        return super.onBind(intent);
    }

    @Override // android.app.Service
    public final boolean onUnbind(Intent intent) {
        Lazy lazy = LogUtil.LIZ;
        LogUtil.LIZ(this.b, "onUnbind");
        return super.onUnbind(intent);
    }

    @Override // com.bytedance.scx.services.BaseSCXService, android.app.Service, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        if (!AppMonitor.INSTANCE.isAppBackground() && JatoBoostLancet.isEnable("serviceAttachBaseContext")) {
            PlayerJatoHelper.onStartService();
        }
        super.attachBaseContext(context);
    }

    @Override // com.bytedance.scx.services.BaseSCXService, android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        ServiceLifecycleHook.onStartCommand(this, intent, i, i2);
        super.onStartCommand(intent, i, i2);
        if (ComplianceBusinessServiceImpl.LIZ().isNeedHookService(HamletSCXService.class.getName())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(HamletSCXService.class.getName());
            sb.append("： hook onStartCommand, return START_NOT_STICKY");
            ALog.i("KeepAliveLancet", StringBuilderCache.release(sb));
            return 2;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(HamletSCXService.class.getName());
        sb2.append("： didn't hook onStartCommand");
        ALog.i("KeepAliveLancet", StringBuilderCache.release(sb2));
        return 2;
    }
}
