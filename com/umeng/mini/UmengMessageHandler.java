package com.umeng.mini;

import X.C0HBU;
import X.C0HKM;
import X.C0HZ3;
import X.C0HZA;
import X.C447270HZa;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.helios.statichook.lifecycle.ServiceLifecycleHook;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.push.notification.PushMsgHandler;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.um.mini.UmPushAdapter;
import com.umeng.message.UmengMessageService;
import com.umeng.message.entity.UMessage;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class UmengMessageHandler extends UmengMessageService {
    @Override // com.umeng.message.UmengMessageService, com.umeng.mc.p.d, com.umeng.mc.p.c, android.app.Service, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        com_umeng_mini_UmengMessageHandler_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(this, context);
    }

    public void com_umeng_mini_UmengMessageHandler__attachBaseContext$___twin___(Context context) {
        super.attachBaseContext(context);
    }

    @Override // com.umeng.message.UmengMessageService, com.umeng.mc.p.d, com.umeng.mc.p.c, android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        ServiceLifecycleHook.onStartCommand(this, intent, i, i2);
        return com_umeng_mini_UmengMessageHandler_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(this, intent, i, i2);
    }

    @Override // com.umeng.mc.p.c, android.app.Service
    public void onCreate() {
        try {
            super.onCreate();
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    @Override // com.umeng.mc.p.c, android.app.Service
    public void onDestroy() {
        try {
            super.onDestroy();
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    @Override // android.app.Service
    public void onStart(Intent intent, int i) {
        try {
            super.onStart(intent, i);
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public static void com_umeng_mini_UmengMessageHandler_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(UmengMessageHandler umengMessageHandler, Context context) {
        if (!AppMonitor.INSTANCE.isAppBackground() && JatoBoostLancet.isEnable("serviceAttachBaseContext")) {
            PlayerJatoHelper.onStartService();
        }
        umengMessageHandler.com_umeng_mini_UmengMessageHandler__attachBaseContext$___twin___(context);
    }

    @Override // com.umeng.message.UmengMessageService
    public void onMessage(Context context, Intent intent) {
        try {
            String stringExtra = intent.getStringExtra("body");
            UMessage uMessage = new UMessage(new JSONObject(stringExtra));
            C0HZ3 c0hz3 = C0HZ3.LJIJJLI;
            c0hz3.LIZ.getClass();
            if (C0HZA.LIZ && stringExtra != null) {
                C447270HZa c447270HZa = c0hz3.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("message=");
                sb.append(stringExtra);
                String strRelease = StringBuilderCache.release(sb);
                c447270HZa.getClass();
                C0HZA.LIZIZ("UmengPush", strRelease);
                C447270HZa c447270HZa2 = c0hz3.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("custom=");
                sb2.append(uMessage.custom);
                String strRelease2 = StringBuilderCache.release(sb2);
                c447270HZa2.getClass();
                C0HZA.LIZIZ("UmengPush", strRelease2);
                C447270HZa c447270HZa3 = c0hz3.LIZ;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("title=");
                sb3.append(uMessage.title);
                String strRelease3 = StringBuilderCache.release(sb3);
                c447270HZa3.getClass();
                C0HZA.LIZIZ("UmengPush", strRelease3);
                C447270HZa c447270HZa4 = c0hz3.LIZ;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("text=");
                sb4.append(uMessage.text);
                String strRelease4 = StringBuilderCache.release(sb4);
                c447270HZa4.getClass();
                C0HZA.LIZIZ("UmengPush", strRelease4);
            }
            String str = uMessage.custom;
            if (!TextUtils.isEmpty(str)) {
                ((PushMsgHandler) C0HZ3.LJIJ()).LIZLLL(UmPushAdapter.getUmMiniPush(), str, stringExtra);
            }
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public int com_umeng_mini_UmengMessageHandler__onStartCommand$___twin___(Intent intent, int i, int i2) {
        try {
            int iOnStartCommand = super.onStartCommand(intent, i, i2);
            if (((C0HBU) C0HKM.LIZ(C0HBU.class)).LJIIIIZZ()) {
                return 2;
            }
            return iOnStartCommand;
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return 2;
        }
    }

    public static int com_umeng_mini_UmengMessageHandler_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(UmengMessageHandler umengMessageHandler, Intent intent, int i, int i2) {
        int iCom_umeng_mini_UmengMessageHandler__onStartCommand$___twin___ = umengMessageHandler.com_umeng_mini_UmengMessageHandler__onStartCommand$___twin___(intent, i, i2);
        if (ComplianceBusinessServiceImpl.LIZ().isNeedHookService(umengMessageHandler.getClass().getName())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(umengMessageHandler.getClass().getName());
            sb.append("： hook onStartCommand, return START_NOT_STICKY");
            ALog.i("KeepAliveLancet", StringBuilderCache.release(sb));
            return 2;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(umengMessageHandler.getClass().getName());
        sb2.append("： didn't hook onStartCommand");
        ALog.i("KeepAliveLancet", StringBuilderCache.release(sb2));
        return iCom_umeng_mini_UmengMessageHandler__onStartCommand$___twin___;
    }
}
