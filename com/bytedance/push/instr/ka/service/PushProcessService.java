package com.bytedance.push.instr.ka.service;

import android.content.Context;
import android.content.Intent;
import com.bytedance.common.model.ProcessEnum;
import com.bytedance.common.process.cross.CrossProcessHelper;
import com.bytedance.common.process.cross.ICrossProcessAbilityInitListener;
import com.bytedance.helios.statichook.lifecycle.ServiceLifecycleHook;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.platform.ka.UnDeadLog;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;

/* loaded from: classes3.dex */
public class PushProcessService extends BaseKaService {
    @Override // com.bytedance.push.instr.ka.service.BaseKaService
    public final String LIZ() {
        return "PushProcessService";
    }

    @Override // com.bytedance.push.instr.ka.service.BaseKaService
    public final void LIZIZ() {
        UnDeadLog.d("PushProcessService", "[handleIntent]");
        super.LIZIZ();
        CrossProcessHelper.getInstance().addTargetProcessAbilityInitListener(ProcessEnum.MAIN, new ICrossProcessAbilityInitListener() { // from class: X.0H9x
            @Override // com.bytedance.common.process.cross.ICrossProcessAbilityInitListener
            public final void initFinished() {
                this.LIZ.getClass();
                UnDeadLog.d("PushProcessService", "[handleIntent]on CrossProcessAbility initFinished");
                CrossProcessHelper.getInstance().callMethod(ProcessEnum.MAIN, "startKaAbility", null);
            }
        });
    }

    @Override // com.bytedance.push.instr.ka.service.BaseKaService, android.app.Service, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        if (!AppMonitor.INSTANCE.isAppBackground() && JatoBoostLancet.isEnable("serviceAttachBaseContext")) {
            PlayerJatoHelper.onStartService();
        }
        super.attachBaseContext(context);
    }

    @Override // com.bytedance.push.instr.ka.service.BaseKaService, android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        ServiceLifecycleHook.onStartCommand(this, intent, i, i2);
        UnDeadLog.d("PushProcessService", "[onStartCommand]");
        LIZIZ();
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
