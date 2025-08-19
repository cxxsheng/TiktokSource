package com.bytedance.common;

import X.C0HZA;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.support.PushCommonSupport;
import com.bytedance.helios.statichook.lifecycle.ServiceLifecycleHook;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class MainProcessEventService extends Service {
    public static String KEY_EVENT_NAME = "event_name";
    public static String KEY_EVENT_PARAMS = "event_params";

    @Override // android.app.Service, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        com_bytedance_common_MainProcessEventService_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(this, context);
    }

    public void com_bytedance_common_MainProcessEventService__attachBaseContext$___twin___(Context context) {
        super.attachBaseContext(context);
    }

    public int com_bytedance_common_MainProcessEventService__onStartCommand$___twin___(Intent intent, int i, int i2) {
        return 2;
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        ServiceLifecycleHook.onStartCommand(this, intent, i, i2);
        return com_bytedance_common_MainProcessEventService_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(this, intent, i, i2);
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        C0HZA.LIZIZ("MainProcessEventServiceTag", "onBind");
        Bundle extras = intent.getExtras();
        if (extras != null) {
            String string = extras.getString(KEY_EVENT_NAME);
            String string2 = extras.getString(KEY_EVENT_PARAMS);
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("report ");
                sb.append(string);
                sb.append(" :");
                sb.append(string2);
                C0HZA.LIZIZ("MainProcessEventServiceTag", StringBuilderCache.release(sb));
                PushCommonSupport.getInstance().getPushConfigurationService().getPushCommonConfiguration().mIPushCommonEventSender.onEventV3(string, new JSONObject(string2));
                return null;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.com.MainProcessEventService", "obi", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }
        return null;
    }

    public static void com_bytedance_common_MainProcessEventService_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(MainProcessEventService mainProcessEventService, Context context) {
        if (!AppMonitor.INSTANCE.isAppBackground() && JatoBoostLancet.isEnable("serviceAttachBaseContext")) {
            PlayerJatoHelper.onStartService();
        }
        mainProcessEventService.com_bytedance_common_MainProcessEventService__attachBaseContext$___twin___(context);
    }

    public static int com_bytedance_common_MainProcessEventService_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(MainProcessEventService mainProcessEventService, Intent intent, int i, int i2) {
        int iCom_bytedance_common_MainProcessEventService__onStartCommand$___twin___ = mainProcessEventService.com_bytedance_common_MainProcessEventService__onStartCommand$___twin___(intent, i, i2);
        if (ComplianceBusinessServiceImpl.LIZ().isNeedHookService(mainProcessEventService.getClass().getName())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(mainProcessEventService.getClass().getName());
            sb.append("： hook onStartCommand, return START_NOT_STICKY");
            ALog.i("KeepAliveLancet", StringBuilderCache.release(sb));
            return 2;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(mainProcessEventService.getClass().getName());
        sb2.append("： didn't hook onStartCommand");
        ALog.i("KeepAliveLancet", StringBuilderCache.release(sb2));
        return iCom_bytedance_common_MainProcessEventService__onStartCommand$___twin___;
    }
}
