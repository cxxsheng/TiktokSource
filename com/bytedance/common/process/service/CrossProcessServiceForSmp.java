package com.bytedance.common.process.service;

import android.content.Context;
import android.content.Intent;
import com.bytedance.helios.statichook.lifecycle.ServiceLifecycleHook;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;

/* loaded from: classes3.dex */
public class CrossProcessServiceForSmp extends BaseCrossProcessService {
    @Override // com.bytedance.common.process.service.BaseCrossProcessService, android.app.Service, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        com_bytedance_common_process_service_CrossProcessServiceForSmp_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(this, context);
    }

    public void com_bytedance_common_process_service_CrossProcessServiceForSmp__attachBaseContext$___twin___(Context context) {
        super.attachBaseContext(context);
    }

    public int com_bytedance_common_process_service_CrossProcessServiceForSmp__onStartCommand$___twin___(Intent intent, int i, int i2) {
        return super.onStartCommand(intent, i, i2);
    }

    @Override // com.bytedance.common.process.service.BaseCrossProcessService, android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        ServiceLifecycleHook.onStartCommand(this, intent, i, i2);
        return com_bytedance_common_process_service_CrossProcessServiceForSmp_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(this, intent, i, i2);
    }

    public static void com_bytedance_common_process_service_CrossProcessServiceForSmp_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(CrossProcessServiceForSmp crossProcessServiceForSmp, Context context) {
        if (!AppMonitor.INSTANCE.isAppBackground() && JatoBoostLancet.isEnable("serviceAttachBaseContext")) {
            PlayerJatoHelper.onStartService();
        }
        crossProcessServiceForSmp.com_bytedance_common_process_service_CrossProcessServiceForSmp__attachBaseContext$___twin___(context);
    }

    public static int com_bytedance_common_process_service_CrossProcessServiceForSmp_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(CrossProcessServiceForSmp crossProcessServiceForSmp, Intent intent, int i, int i2) {
        int iCom_bytedance_common_process_service_CrossProcessServiceForSmp__onStartCommand$___twin___ = crossProcessServiceForSmp.com_bytedance_common_process_service_CrossProcessServiceForSmp__onStartCommand$___twin___(intent, i, i2);
        if (ComplianceBusinessServiceImpl.LIZ().isNeedHookService(crossProcessServiceForSmp.getClass().getName())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(crossProcessServiceForSmp.getClass().getName());
            sb.append("： hook onStartCommand, return START_NOT_STICKY");
            ALog.i("KeepAliveLancet", StringBuilderCache.release(sb));
            return 2;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(crossProcessServiceForSmp.getClass().getName());
        sb2.append("： didn't hook onStartCommand");
        ALog.i("KeepAliveLancet", StringBuilderCache.release(sb2));
        return iCom_bytedance_common_process_service_CrossProcessServiceForSmp__onStartCommand$___twin___;
    }
}
