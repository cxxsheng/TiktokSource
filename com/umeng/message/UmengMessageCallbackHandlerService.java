package com.umeng.message;

import android.content.Context;
import android.content.Intent;
import android.util.Base64;
import com.bytedance.helios.statichook.lifecycle.ServiceLifecycleHook;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.umeng.mc.g;
import com.umeng.mc.p.d;
import com.umeng.message.common.UPLog;
import com.umeng.message.core.UPushSdk;
import com.xiaomi.mipush.sdk.Constants;

/* loaded from: classes3.dex */
public class UmengMessageCallbackHandlerService extends d {
    @Override // com.umeng.mc.p.d, com.umeng.mc.p.c, android.app.Service, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        com_umeng_message_UmengMessageCallbackHandlerService_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(this, context);
    }

    public void com_umeng_message_UmengMessageCallbackHandlerService__attachBaseContext$___twin___(Context context) {
        super.attachBaseContext(context);
    }

    public int com_umeng_message_UmengMessageCallbackHandlerService__onStartCommand$___twin___(Intent intent, int i, int i2) {
        return super.onStartCommand(intent, i, i2);
    }

    @Override // com.umeng.mc.p.d, com.umeng.mc.p.c, android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        ServiceLifecycleHook.onStartCommand(this, intent, i, i2);
        return com_umeng_message_UmengMessageCallbackHandlerService_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(this, intent, i, i2);
    }

    @Override // com.umeng.mc.p.d, com.umeng.mc.p.c
    public void onHandleWork(Intent intent) {
        String action;
        Context context = UPushSdk.getContext();
        if (context == null || intent == null || (action = intent.getAction()) == null) {
            return;
        }
        int intExtra = intent.getIntExtra("cmd", -1);
        UPLog.i("MsgCb", "action:", action, " cmd:", Integer.valueOf(intExtra));
        if (!"com.umeng.message.action".equals(action) || intExtra < 0) {
            return;
        }
        if (intExtra == 1) {
            final String stringExtra = intent.getStringExtra(Constants.EXTRA_KEY_REG_ID);
            boolean booleanExtra = intent.getBooleanExtra("status", false);
            final IUmengRegisterCallback registerCallback = PushAgent.getInstance(context).getRegisterCallback();
            if (booleanExtra) {
                if (g.a() && stringExtra != null) {
                    UPLog.f("dt:", Base64.encodeToString(stringExtra.getBytes(), 0));
                }
                com.umeng.message.common.a.a(new Runnable() { // from class: com.umeng.message.UmengMessageCallbackHandlerService.1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        a aVarA = a.a();
                        String strF = aVarA.f();
                        try {
                            String str = stringExtra;
                            if (str != null && strF != null && !str.equals(strF)) {
                                aVarA.a(false);
                                aVarA.c(stringExtra);
                            }
                        } catch (Exception unused) {
                        }
                        IUmengRegisterCallback iUmengRegisterCallback = registerCallback;
                        if (iUmengRegisterCallback != null) {
                            iUmengRegisterCallback.onSuccess(stringExtra);
                        }
                        b.a().a(strF);
                    }
                });
                return;
            }
            String stringExtra2 = intent.getStringExtra("code");
            String stringExtra3 = intent.getStringExtra("msg");
            if (g.a()) {
                UPLog.f("register code:", stringExtra2, " msg:", stringExtra3);
            }
            if (registerCallback == null) {
                return;
            }
            registerCallback.onFailure(stringExtra2, stringExtra3);
            return;
        }
        if (intExtra == 2) {
            boolean booleanExtra2 = intent.getBooleanExtra("status", false);
            IUmengCallback callback = PushAgent.getInstance(context).getCallback();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("open status:");
            sb.append(booleanExtra2);
            UPLog.i("MsgCb", StringBuilderCache.release(sb));
            if (booleanExtra2) {
                if (callback != null) {
                    callback.onSuccess();
                    return;
                }
                return;
            }
            String stringExtra4 = intent.getStringExtra("code");
            String stringExtra5 = intent.getStringExtra("msg");
            if (g.a()) {
                UPLog.f("enable code:", stringExtra4, " msg:", stringExtra5);
            }
            if (callback == null) {
                return;
            }
            callback.onFailure(stringExtra4, stringExtra5);
            return;
        }
        if (intExtra == 3) {
            boolean booleanExtra3 = intent.getBooleanExtra("status", false);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("close status:");
            sb2.append(booleanExtra3);
            UPLog.i("MsgCb", StringBuilderCache.release(sb2));
            IUmengCallback callback2 = PushAgent.getInstance(context).getCallback();
            if (booleanExtra3) {
                if (callback2 != null) {
                    callback2.onSuccess();
                    return;
                }
                return;
            }
            String stringExtra6 = intent.getStringExtra("code");
            String stringExtra7 = intent.getStringExtra("msg");
            if (g.a()) {
                UPLog.f("disable code:", stringExtra6, " msg:", stringExtra7);
            }
            if (callback2 == null) {
                return;
            }
            callback2.onFailure(stringExtra6, stringExtra7);
        }
    }

    public static void com_umeng_message_UmengMessageCallbackHandlerService_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(UmengMessageCallbackHandlerService umengMessageCallbackHandlerService, Context context) {
        if (!AppMonitor.INSTANCE.isAppBackground() && JatoBoostLancet.isEnable("serviceAttachBaseContext")) {
            PlayerJatoHelper.onStartService();
        }
        umengMessageCallbackHandlerService.com_umeng_message_UmengMessageCallbackHandlerService__attachBaseContext$___twin___(context);
    }

    public static int com_umeng_message_UmengMessageCallbackHandlerService_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(UmengMessageCallbackHandlerService umengMessageCallbackHandlerService, Intent intent, int i, int i2) {
        int iCom_umeng_message_UmengMessageCallbackHandlerService__onStartCommand$___twin___ = umengMessageCallbackHandlerService.com_umeng_message_UmengMessageCallbackHandlerService__onStartCommand$___twin___(intent, i, i2);
        if (ComplianceBusinessServiceImpl.LIZ().isNeedHookService(umengMessageCallbackHandlerService.getClass().getName())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(umengMessageCallbackHandlerService.getClass().getName());
            sb.append("： hook onStartCommand, return START_NOT_STICKY");
            ALog.i("KeepAliveLancet", StringBuilderCache.release(sb));
            return 2;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(umengMessageCallbackHandlerService.getClass().getName());
        sb2.append("： didn't hook onStartCommand");
        ALog.i("KeepAliveLancet", StringBuilderCache.release(sb2));
        return iCom_umeng_message_UmengMessageCallbackHandlerService__onStartCommand$___twin___;
    }
}
