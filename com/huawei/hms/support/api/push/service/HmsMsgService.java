package com.huawei.hms.support.api.push.service;

import O.O;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import com.bytedance.helios.statichook.lifecycle.ServiceLifecycleHook;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.huawei.hms.push.b;
import com.huawei.hms.push.g;
import com.huawei.hms.push.r;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.HMSPackageManager;
import com.huawei.hms.utils.PackageManagerHelper;
import com.huawei.hms.utils.ResourceLoaderUtil;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.Objects;

/* loaded from: classes3.dex */
public class HmsMsgService extends Service {
    @Override // android.app.Service, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        com_huawei_hms_support_api_push_service_HmsMsgService_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(this, context);
    }

    public void com_huawei_hms_support_api_push_service_HmsMsgService__attachBaseContext$___twin___(Context context) {
        super.attachBaseContext(context);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        ServiceLifecycleHook.onStartCommand(this, intent, i, i2);
        return com_huawei_hms_support_api_push_service_HmsMsgService_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(this, intent, i, i2);
    }

    public static class a extends TransmitHandler {
        public Context a;

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            try {
                StackCarrier.replay(message);
                com_huawei_hms_support_api_push_service_HmsMsgService$a_fork_by_async_handleMessage(message);
            } finally {
                StackCarrier.restore();
            }
        }

        public a(Context context) {
            this.a = context;
        }

        public void com_huawei_hms_support_api_push_service_HmsMsgService$a_fork_by_async_handleMessage(Message message) {
            Bundle data = message.getData();
            if (Objects.equals(this.a.getApplicationContext().getPackageManager().getNameForUid(message.sendingUid), HMSPackageManager.getInstance(this.a).getHMSPackageName()) && data != null) {
                if (HMSPackageManager.getInstance(this.a).getHMSPackageStates() != PackageManagerHelper.PackageStates.ENABLED) {
                    HMSLog.i("HmsMsgService", "service not start by hms");
                } else {
                    HMSLog.i("HmsMsgService", "chose push type");
                    if (Objects.equals(b.b(data, "push_action"), "com.huawei.push.msg.NOTIFY_MSG")) {
                        if (ResourceLoaderUtil.getmContext() == null) {
                            ResourceLoaderUtil.setmContext(this.a.getApplicationContext());
                        }
                        HMSLog.i("HmsMsgService", "invokeSelfShow");
                        HmsMsgService.c(this.a, data);
                    } else if (Objects.equals(b.b(data, "push_action"), "com.huawei.push.msg.PASSBY_MSG")) {
                        HMSLog.i("HmsMsgService", "sendBroadcastToHms");
                        HmsMsgService.d(this.a, data);
                    }
                }
            }
            super.handleMessage(message);
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        HMSLog.i("HmsMsgService", "onBind");
        a aVar = new a(this);
        QmiHandler.setName2(aVar, "HmsMsgService_onBind");
        return new Messenger(aVar).getBinder();
    }

    public static void com_huawei_hms_support_api_push_service_HmsMsgService_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(HmsMsgService hmsMsgService, Context context) {
        if (!AppMonitor.INSTANCE.isAppBackground() && JatoBoostLancet.isEnable("serviceAttachBaseContext")) {
            PlayerJatoHelper.onStartService();
        }
        hmsMsgService.com_huawei_hms_support_api_push_service_HmsMsgService__attachBaseContext$___twin___(context);
    }

    public static void c(Context context, Bundle bundle) {
        if (!g.a(context)) {
            new StringBuilder();
            HMSLog.i("HmsMsgService", O.C(context.getPackageName(), " disable display notification."));
            return;
        }
        Intent intent = new Intent();
        intent.setAction("com.huawei.push.msg.NOTIFY_MSG");
        intent.putExtra("selfshow_info", b.a(bundle, "selfshow_info"));
        intent.putExtra("selfshow_token", b.a(bundle, "selfshow_token"));
        intent.setPackage(b.c(bundle, "push_package"));
        r.a(context, intent);
        HMSLog.i("HmsMsgService", "invokeSelfShow done");
    }

    public static void d(Context context, Bundle bundle) {
        try {
            Intent intent = new Intent();
            intent.setAction("com.huawei.android.push.intent.RECEIVE");
            intent.putExtra("msg_data", b.a(bundle, "msg_data"));
            intent.putExtra("device_token", b.a(bundle, "device_token"));
            intent.putExtra("msgIdStr", b.c(bundle, "msgIdStr"));
            intent.setFlags(32);
            intent.setPackage(b.c(bundle, "push_package"));
            new StringBuilder();
            context.sendBroadcast(intent, O.C(context.getPackageName(), ".permission.PROCESS_PUSH_MSG"));
            HMSLog.i("HmsMsgService", "send broadcast passby done");
        } catch (SecurityException unused) {
            HMSLog.i("HmsMsgService", "send broadcast SecurityException");
        } catch (Exception unused2) {
            HMSLog.i("HmsMsgService", "send broadcast Exception");
        }
    }

    public int com_huawei_hms_support_api_push_service_HmsMsgService__onStartCommand$___twin___(Intent intent, int i, int i2) {
        HMSLog.i("HmsMsgService", "Enter onStartCommand.");
        return 2;
    }

    public static int com_huawei_hms_support_api_push_service_HmsMsgService_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(HmsMsgService hmsMsgService, Intent intent, int i, int i2) {
        int iCom_huawei_hms_support_api_push_service_HmsMsgService__onStartCommand$___twin___ = hmsMsgService.com_huawei_hms_support_api_push_service_HmsMsgService__onStartCommand$___twin___(intent, i, i2);
        if (ComplianceBusinessServiceImpl.LIZ().isNeedHookService(hmsMsgService.getClass().getName())) {
            ALog.i("KeepAliveLancet", hmsMsgService.getClass().getName().concat("： hook onStartCommand, return START_NOT_STICKY"));
            return 2;
        }
        ALog.i("KeepAliveLancet", hmsMsgService.getClass().getName().concat("： didn't hook onStartCommand"));
        return iCom_huawei_hms_support_api_push_service_HmsMsgService__onStartCommand$___twin___;
    }
}
