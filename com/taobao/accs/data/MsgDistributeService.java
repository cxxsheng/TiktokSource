package com.taobao.accs.data;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.Messenger;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.helios.statichook.lifecycle.ServiceLifecycleHook;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.taobao.accs.common.ThreadPoolExecutorFactory;
import com.taobao.accs.utl.ALog;

/* loaded from: classes3.dex */
public class MsgDistributeService extends Service {
    public static boolean a;
    public final Messenger b;

    @Override // android.app.Service, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        com_taobao_accs_data_MsgDistributeService_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(this, context);
    }

    public void com_taobao_accs_data_MsgDistributeService__attachBaseContext$___twin___(Context context) {
        super.attachBaseContext(context);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        ServiceLifecycleHook.onStartCommand(this, intent, i, i2);
        return com_taobao_accs_data_MsgDistributeService_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(this, intent, i, i2);
    }

    public MsgDistributeService() {
        h hVar = new h(this, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(hVar, "MsgDistributeService_<init>");
        this.b = new Messenger(hVar);
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        if (com.taobao.accs.utl.i.a(this) && !a) {
            a = true;
            com.taobao.accs.utl.i.a((Context) getApplication(), getClass());
        }
        return this.b.getBinder();
    }

    public static void com_taobao_accs_data_MsgDistributeService_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(MsgDistributeService msgDistributeService, Context context) {
        if (!AppMonitor.INSTANCE.isAppBackground() && JatoBoostLancet.isEnable("serviceAttachBaseContext")) {
            PlayerJatoHelper.onStartService();
        }
        msgDistributeService.com_taobao_accs_data_MsgDistributeService__attachBaseContext$___twin___(context);
    }

    public int com_taobao_accs_data_MsgDistributeService__onStartCommand$___twin___(Intent intent, int i, int i2) {
        try {
            ALog.i("MsgDistributeService", "onStartCommand", "action", intent.getAction());
            if (!TextUtils.isEmpty(intent.getAction()) && TextUtils.equals(intent.getAction(), "com.taobao.accs.intent.action.SEND")) {
                ThreadPoolExecutorFactory.getScheduledExecutor().execute(new i(this, intent));
                return 2;
            }
            ALog.i("MsgDistributeService", "onStartCommand distribute message", new Object[0]);
            intent.setFlags(0);
            e.a(getApplicationContext(), intent);
            return 2;
        } catch (Throwable th) {
            ALog.e("MsgDistributeService", "onStartCommand", th, new Object[0]);
            return 2;
        }
    }

    public static int com_taobao_accs_data_MsgDistributeService_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(MsgDistributeService msgDistributeService, Intent intent, int i, int i2) {
        int iCom_taobao_accs_data_MsgDistributeService__onStartCommand$___twin___ = msgDistributeService.com_taobao_accs_data_MsgDistributeService__onStartCommand$___twin___(intent, i, i2);
        if (ComplianceBusinessServiceImpl.LIZ().isNeedHookService(msgDistributeService.getClass().getName())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(msgDistributeService.getClass().getName());
            sb.append("： hook onStartCommand, return START_NOT_STICKY");
            com.ss.android.agilelogger.ALog.i("KeepAliveLancet", StringBuilderCache.release(sb));
            return 2;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(msgDistributeService.getClass().getName());
        sb2.append("： didn't hook onStartCommand");
        com.ss.android.agilelogger.ALog.i("KeepAliveLancet", StringBuilderCache.release(sb2));
        return iCom_taobao_accs_data_MsgDistributeService__onStartCommand$___twin___;
    }
}
