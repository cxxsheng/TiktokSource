package com.bytedance.common.process.service;

import X.C0HAY;
import X.C0HBB;
import X.C0HZA;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import com.bytedance.common.model.ProcessEnum;
import com.bytedance.common.process.cross.CrossProcessHelper;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.message.util.ToolUtils;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import java.util.List;

/* loaded from: classes3.dex */
public class BaseCrossProcessService extends Service {
    public final String TAG = "BaseCrossProcessService";
    public Context mContext = this;
    public final C0HBB mBinder = new C0HBB() { // from class: com.bytedance.common.process.service.BaseCrossProcessService.1
        @Override // X.C0HBA
        public String invoke(String str, String str2, List list) {
            ProcessEnum processEnumLJII = ToolUtils.LJII(BaseCrossProcessService.this.mContext);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(processEnumLJII);
            sb.append(" process method ");
            sb.append(str);
            sb.append("is called");
            C0HZA.LIZIZ("BaseCrossProcessService", StringBuilderCache.release(sb));
            return CrossProcessHelper.getInstance().onMethodCall(ProcessEnum.parseProcess(str2), str, list);
        }
    };

    @Override // android.app.Service, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        com_bytedance_common_process_service_BaseCrossProcessService_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(this, context);
    }

    public void com_bytedance_common_process_service_BaseCrossProcessService__attachBaseContext$___twin___(Context context) {
        super.attachBaseContext(context);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        return com_bytedance_common_process_service_BaseCrossProcessService_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(this, intent, i, i2);
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        ProcessEnum processEnumLJII = ToolUtils.LJII(this.mContext);
        Bundle extras = intent.getExtras();
        if (extras != null) {
            String string = extras.getString("process");
            if (!extras.getBoolean("is_from_on_bind")) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(processEnumLJII);
                sb.append(" process service is called by ");
                sb.append(string);
                C0HZA.LIZIZ("BaseCrossProcessService", StringBuilderCache.release(sb));
                C0HAY.LIZ(getApplication());
                CrossProcessHelper.getInstance().onServiceBind(string);
            }
        }
        return this.mBinder;
    }

    public static void com_bytedance_common_process_service_BaseCrossProcessService_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(BaseCrossProcessService baseCrossProcessService, Context context) {
        if (!AppMonitor.INSTANCE.isAppBackground() && JatoBoostLancet.isEnable("serviceAttachBaseContext")) {
            PlayerJatoHelper.onStartService();
        }
        baseCrossProcessService.com_bytedance_common_process_service_BaseCrossProcessService__attachBaseContext$___twin___(context);
    }

    public int com_bytedance_common_process_service_BaseCrossProcessService__onStartCommand$___twin___(Intent intent, int i, int i2) {
        super.onStartCommand(intent, i, i2);
        return 2;
    }

    public static int com_bytedance_common_process_service_BaseCrossProcessService_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(BaseCrossProcessService baseCrossProcessService, Intent intent, int i, int i2) {
        int iCom_bytedance_common_process_service_BaseCrossProcessService__onStartCommand$___twin___ = baseCrossProcessService.com_bytedance_common_process_service_BaseCrossProcessService__onStartCommand$___twin___(intent, i, i2);
        if (ComplianceBusinessServiceImpl.LIZ().isNeedHookService(baseCrossProcessService.getClass().getName())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(baseCrossProcessService.getClass().getName());
            sb.append("： hook onStartCommand, return START_NOT_STICKY");
            ALog.i("KeepAliveLancet", StringBuilderCache.release(sb));
            return 2;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(baseCrossProcessService.getClass().getName());
        sb2.append("： didn't hook onStartCommand");
        ALog.i("KeepAliveLancet", StringBuilderCache.release(sb2));
        return iCom_bytedance_common_process_service_BaseCrossProcessService__onStartCommand$___twin___;
    }
}
