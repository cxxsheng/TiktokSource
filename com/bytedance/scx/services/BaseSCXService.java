package com.bytedance.scx.services;

import X.C19802412Tb;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import com.bytedance.bdp.bdpbase.ipc.BdpIPCBinder;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scx.engine.sc.ipc.impl.SCXRenderProcessIpcProviderImpl;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import kotlin.jvm.internal.ALambdaS894S0100000_10;
import kotlin.jvm.internal.ALambdaS947S0100000_10;

/* loaded from: classes3.dex */
public class BaseSCXService extends Service {
    public BdpIPCBinder a;

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCreate:");
        sb.append(getClass().getSimpleName());
        C19802412Tb.LIZ("BaseSCXService", StringBuilderCache.release(sb));
        BdpIPCBinder bdpIPCBinderNewBinder = BdpIPCBinder.Factory.newBinder();
        this.a = bdpIPCBinderNewBinder;
        if (bdpIPCBinderNewBinder != null) {
            bdpIPCBinderNewBinder.registerObject(new SCXRenderProcessIpcProviderImpl(new ALambdaS947S0100000_10(this, 4), new ALambdaS894S0100000_10(this, 16)));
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
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onBind:");
        sb.append(getClass().getSimpleName());
        C19802412Tb.LIZ("BaseSCXService", StringBuilderCache.release(sb));
        return this.a;
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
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
        return 2;
    }
}
