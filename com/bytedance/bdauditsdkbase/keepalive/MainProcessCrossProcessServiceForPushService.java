package com.bytedance.bdauditsdkbase.keepalive;

import X.C438760H2h;
import android.content.Context;
import android.content.Intent;
import com.bytedance.common.process.service.CrossProcessServiceForPushService;
import com.bytedance.helios.statichook.lifecycle.ServiceLifecycleHook;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes3.dex */
public class MainProcessCrossProcessServiceForPushService extends CrossProcessServiceForPushService {
    @Override // com.bytedance.common.process.service.CrossProcessServiceForPushService, com.bytedance.common.process.service.BaseCrossProcessService, android.app.Service, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        if (!AppMonitor.INSTANCE.isAppBackground() && JatoBoostLancet.isEnable("serviceAttachBaseContext")) {
            PlayerJatoHelper.onStartService();
        }
        super.attachBaseContext(context);
    }

    @Override // com.bytedance.common.process.service.CrossProcessServiceForPushService, com.bytedance.common.process.service.BaseCrossProcessService, android.app.Service
    public final int onStartCommand(final Intent intent, final int i, final int i2) {
        ServiceLifecycleHook.onStartCommand(this, intent, i, i2);
        C438760H2h.LIZIZ().LIZ().execute(new Runnable() { // from class: X.0H9i
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                super/*com.bytedance.common.process.service.CrossProcessServiceForPushService*/.onStartCommand(intent, i, i2);
            }
        });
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
