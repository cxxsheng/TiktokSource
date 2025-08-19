package com.umeng.message;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.umeng.mc.p.d;
import com.umeng.message.common.UPLog;
import org.android.agoo.control.BaseIntentService;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public abstract class c extends BaseIntentService {
    @Override // org.android.agoo.control.BaseIntentService, android.app.Service, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        com_umeng_message_c_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(this, context);
    }

    public void com_umeng_message_c__attachBaseContext$___twin___(Context context) {
        super.attachBaseContext(context);
    }

    public int com_umeng_message_c__onStartCommand$___twin___(Intent intent, int i, int i2) {
        return super.onStartCommand(intent, i, i2);
    }

    @Override // org.android.agoo.control.BaseIntentService, android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        return com_umeng_message_c_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(this, intent, i, i2);
    }

    @Override // org.android.agoo.control.BaseIntentService, android.app.Service
    public IBinder onBind(Intent intent) {
        try {
            return super.onBind(intent);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void com_umeng_message_c_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(c cVar, Context context) {
        if (!AppMonitor.INSTANCE.isAppBackground() && JatoBoostLancet.isEnable("serviceAttachBaseContext")) {
            PlayerJatoHelper.onStartService();
        }
        cVar.com_umeng_message_c__attachBaseContext$___twin___(context);
    }

    @Override // org.android.agoo.control.BaseIntentService
    public void onMessage(Context context, Intent intent) {
        try {
            UPLog.i("BaseService", "onMessage");
            String stringExtra = intent.getStringExtra("body");
            if (stringExtra == null || "ad".equals(new JSONObject(stringExtra).optString("display_type"))) {
                return;
            }
            String stringExtra2 = intent.getStringExtra("id");
            String stringExtra3 = intent.getStringExtra("task_id");
            String strE = a.a().e();
            if (!TextUtils.isEmpty(strE)) {
                try {
                    Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(strE);
                    if (clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName != null) {
                        Intent intent2 = new Intent();
                        intent2.setClassName(context, strE);
                        intent2.setPackage(context.getPackageName());
                        intent2.putExtra("body", stringExtra);
                        intent2.putExtra("id", stringExtra2);
                        intent2.putExtra("task_id", stringExtra3);
                        d.enqueueWork(context, clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, intent2);
                        return;
                    }
                } catch (Exception unused) {
                }
            }
            UPLog.i("BaseService", "cls empty! pls call PushAgent.setPushIntentServiceClass(...)");
        } catch (Throwable th) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("error:");
            sb.append(th.getMessage());
            UPLog.e("BaseService", StringBuilderCache.release(sb));
        }
    }

    public static int com_umeng_message_c_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(c cVar, Intent intent, int i, int i2) {
        int iCom_umeng_message_c__onStartCommand$___twin___ = cVar.com_umeng_message_c__onStartCommand$___twin___(intent, i, i2);
        if (ComplianceBusinessServiceImpl.LIZ().isNeedHookService(cVar.getClass().getName())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(cVar.getClass().getName());
            sb.append("： hook onStartCommand, return START_NOT_STICKY");
            ALog.i("KeepAliveLancet", StringBuilderCache.release(sb));
            return 2;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(cVar.getClass().getName());
        sb2.append("： didn't hook onStartCommand");
        ALog.i("KeepAliveLancet", StringBuilderCache.release(sb2));
        return iCom_umeng_message_c__onStartCommand$___twin___;
    }
}
