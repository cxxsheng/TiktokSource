package com.taobao.accs.internal;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.content.Context;
import android.content.Intent;
import com.bytedance.helios.statichook.lifecycle.ServiceLifecycleHook;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.taobao.accs.utl.ALog;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;

/* loaded from: classes3.dex */
public class AccsJobService extends JobService {
    @Override // android.app.Service, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        com_taobao_accs_internal_AccsJobService_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(this, context);
    }

    public void com_taobao_accs_internal_AccsJobService__attachBaseContext$___twin___(Context context) {
        super.attachBaseContext(context);
    }

    public int com_taobao_accs_internal_AccsJobService__onStartCommand$___twin___(Intent intent, int i, int i2) {
        return 2;
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        ServiceLifecycleHook.onStartCommand(this, intent, i, i2);
        return com_taobao_accs_internal_AccsJobService_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(this, intent, i, i2);
    }

    @Override // android.app.job.JobService
    public boolean onStopJob(JobParameters jobParameters) {
        return false;
    }

    @Override // android.app.job.JobService
    public boolean onStartJob(JobParameters jobParameters) {
        ALog.d("AccsJobService", "onStartJob", new Object[0]);
        try {
            String packageName = getPackageName();
            Intent intent = new Intent();
            intent.setPackage(packageName);
            intent.setAction("com.taobao.accs.intent.action.COMMAND");
            intent.putExtra(MiPushCommandMessage.KEY_COMMAND, 201);
            intent.setClassName(packageName, "com.taobao.accs.ChannelService");
            com.taobao.accs.a.a.a(getApplicationContext(), intent);
            return false;
        } catch (Throwable th) {
            ALog.e("AccsJobService", "onStartJob", th, new Object[0]);
            return false;
        }
    }

    public static void com_taobao_accs_internal_AccsJobService_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(AccsJobService accsJobService, Context context) {
        if (!AppMonitor.INSTANCE.isAppBackground() && JatoBoostLancet.isEnable("serviceAttachBaseContext")) {
            PlayerJatoHelper.onStartService();
        }
        accsJobService.com_taobao_accs_internal_AccsJobService__attachBaseContext$___twin___(context);
    }

    public static int com_taobao_accs_internal_AccsJobService_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(AccsJobService accsJobService, Intent intent, int i, int i2) {
        int iCom_taobao_accs_internal_AccsJobService__onStartCommand$___twin___ = accsJobService.com_taobao_accs_internal_AccsJobService__onStartCommand$___twin___(intent, i, i2);
        if (ComplianceBusinessServiceImpl.LIZ().isNeedHookService(accsJobService.getClass().getName())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(accsJobService.getClass().getName());
            sb.append("： hook onStartCommand, return START_NOT_STICKY");
            com.ss.android.agilelogger.ALog.i("KeepAliveLancet", StringBuilderCache.release(sb));
            return 2;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(accsJobService.getClass().getName());
        sb2.append("： didn't hook onStartCommand");
        com.ss.android.agilelogger.ALog.i("KeepAliveLancet", StringBuilderCache.release(sb2));
        return iCom_taobao_accs_internal_AccsJobService__onStartCommand$___twin___;
    }
}
