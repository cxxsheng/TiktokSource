package com.taobao.accs;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import com.bytedance.helios.statichook.lifecycle.ServiceLifecycleHook;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.taobao.accs.base.BaseService;
import com.taobao.accs.client.GlobalClientInfo;

/* loaded from: classes3.dex */
public class ChannelService extends BaseService {
    @Override // com.taobao.accs.base.BaseService, android.app.Service, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        com_taobao_accs_ChannelService_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(this, context);
    }

    public void com_taobao_accs_ChannelService__attachBaseContext$___twin___(Context context) {
        super.attachBaseContext(context);
    }

    public int com_taobao_accs_ChannelService__onStartCommand$___twin___(Intent intent, int i, int i2) {
        return super.onStartCommand(intent, i, i2);
    }

    @Override // com.taobao.accs.base.BaseService, android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        ServiceLifecycleHook.onStartCommand(this, intent, i, i2);
        return com_taobao_accs_ChannelService_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(this, intent, i, i2);
    }

    @Override // com.taobao.accs.base.BaseService, android.app.Service
    public void onCreate() {
        super.onCreate();
        GlobalClientInfo.setContext(getApplicationContext());
    }

    public static class KernelService extends Service {
        @Override // android.app.Service, android.content.ContextWrapper
        public void attachBaseContext(Context context) {
            com_taobao_accs_ChannelService$KernelService_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(this, context);
        }

        public void com_taobao_accs_ChannelService$KernelService__attachBaseContext$___twin___(Context context) {
            super.attachBaseContext(context);
        }

        public int com_taobao_accs_ChannelService$KernelService__onStartCommand$___twin___(Intent intent, int i, int i2) {
            return 2;
        }

        @Override // android.app.Service
        public IBinder onBind(Intent intent) {
            return null;
        }

        @Override // android.app.Service
        public int onStartCommand(Intent intent, int i, int i2) {
            ServiceLifecycleHook.onStartCommand(this, intent, i, i2);
            return com_taobao_accs_ChannelService$KernelService_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(this, intent, i, i2);
        }

        public static void com_taobao_accs_ChannelService$KernelService_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(KernelService kernelService, Context context) {
            if (!AppMonitor.INSTANCE.isAppBackground() && JatoBoostLancet.isEnable("serviceAttachBaseContext")) {
                PlayerJatoHelper.onStartService();
            }
            kernelService.com_taobao_accs_ChannelService$KernelService__attachBaseContext$___twin___(context);
        }

        public static int com_taobao_accs_ChannelService$KernelService_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(KernelService kernelService, Intent intent, int i, int i2) {
            int iCom_taobao_accs_ChannelService$KernelService__onStartCommand$___twin___ = kernelService.com_taobao_accs_ChannelService$KernelService__onStartCommand$___twin___(intent, i, i2);
            if (ComplianceBusinessServiceImpl.LIZ().isNeedHookService(kernelService.getClass().getName())) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(kernelService.getClass().getName());
                sb.append("： hook onStartCommand, return START_NOT_STICKY");
                ALog.i("KeepAliveLancet", StringBuilderCache.release(sb));
                return 2;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(kernelService.getClass().getName());
            sb2.append("： didn't hook onStartCommand");
            ALog.i("KeepAliveLancet", StringBuilderCache.release(sb2));
            return iCom_taobao_accs_ChannelService$KernelService__onStartCommand$___twin___;
        }
    }

    public static void com_taobao_accs_ChannelService_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(ChannelService channelService, Context context) {
        if (!AppMonitor.INSTANCE.isAppBackground() && JatoBoostLancet.isEnable("serviceAttachBaseContext")) {
            PlayerJatoHelper.onStartService();
        }
        channelService.com_taobao_accs_ChannelService__attachBaseContext$___twin___(context);
    }

    public static int com_taobao_accs_ChannelService_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(ChannelService channelService, Intent intent, int i, int i2) {
        int iCom_taobao_accs_ChannelService__onStartCommand$___twin___ = channelService.com_taobao_accs_ChannelService__onStartCommand$___twin___(intent, i, i2);
        if (ComplianceBusinessServiceImpl.LIZ().isNeedHookService(channelService.getClass().getName())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(channelService.getClass().getName());
            sb.append("： hook onStartCommand, return START_NOT_STICKY");
            ALog.i("KeepAliveLancet", StringBuilderCache.release(sb));
            return 2;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(channelService.getClass().getName());
        sb2.append("： didn't hook onStartCommand");
        ALog.i("KeepAliveLancet", StringBuilderCache.release(sb2));
        return iCom_taobao_accs_ChannelService__onStartCommand$___twin___;
    }
}
