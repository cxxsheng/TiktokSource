package com.ss.android.newmedia.redbadge;

import X.C0HBV;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;

/* loaded from: classes3.dex */
public class RedBadgePushProcessService extends Service {
    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return null;
    }

    public RedBadgePushProcessService() {
        C0HBV.u = true;
    }

    @Override // android.app.Service, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        if (!AppMonitor.INSTANCE.isAppBackground() && JatoBoostLancet.isEnable("serviceAttachBaseContext")) {
            PlayerJatoHelper.onStartService();
        }
        super.attachBaseContext(context);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0062  */
    @Override // android.app.Service
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int onStartCommand(android.content.Intent r6, int r7, int r8) {
        /*
            r5 = this;
            com.bytedance.helios.statichook.lifecycle.ServiceLifecycleHook.onStartCommand(r5, r6, r7, r8)
            if (r6 == 0) goto L60
            android.os.Bundle r3 = r6.getExtras()
        L9:
            X.0HBU r2 = X.C0HAB.LIZ()
            X.0HAa r1 = X.C440770HAa.LIZJ()
            X.0HA8 r0 = new X.0HA8
            r0.<init>()
            r1.LIZLLL(r0)
            int r4 = super.onStartCommand(r6, r7, r8)
            r3 = 2
            if (r2 != 0) goto L59
            java.lang.String r1 = "RedbadgeService"
            java.lang.String r0 = "RedBadgePushProcessService#onStartCommand return START_NOT_STICKY because MessageAppHooks.getPushHook() is null"
            X.C0HZA.LIZIZ(r1, r0)
        L27:
            r4 = 2
        L28:
            com.ss.android.ugc.aweme.compliance.api.services.businesses.IComplianceBusinessService r1 = com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl.LIZ()
            java.lang.Class r0 = r5.getClass()
            java.lang.String r0 = r0.getName()
            boolean r0 = r1.isNeedHookService(r0)
            java.lang.String r2 = "KeepAliveLancet"
            if (r0 == 0) goto L62
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.Class r0 = r5.getClass()
            java.lang.String r0 = r0.getName()
            r1.append(r0)
            java.lang.String r0 = "： hook onStartCommand, return START_NOT_STICKY"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.agilelogger.ALog.i(r2, r0)
            return r3
        L59:
            boolean r0 = r2.LJIIIIZZ()
            if (r0 == 0) goto L28
            goto L27
        L60:
            r3 = 0
            goto L9
        L62:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.Class r0 = r5.getClass()
            java.lang.String r0 = r0.getName()
            r1.append(r0)
            java.lang.String r0 = "： didn't hook onStartCommand"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.agilelogger.ALog.i(r2, r0)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.newmedia.redbadge.RedBadgePushProcessService.onStartCommand(android.content.Intent, int, int):int");
    }
}
