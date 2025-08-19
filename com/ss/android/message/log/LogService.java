package com.ss.android.message.log;

import X.C0HAB;
import X.C0HAC;
import X.C0HAR;
import X.C0HBU;
import X.C0HKM;
import X.C0HZA;
import X.C440770HAa;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.ArrayUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.helios.statichook.lifecycle.ServiceLifecycleHook;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import org.json.JSONArray;

/* loaded from: classes3.dex */
public class LogService extends Service implements WeakHandler.IHandler {
    public Messenger a;

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        C0HZA.LIZIZ("PushLog", "onCreate " + this);
        try {
            C0HAC c0hac = (C0HAC) C0HKM.LIZ(C0HAC.class);
            if (c0hac != null) {
                c0hac.tryInit();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.mes.log.LogService", "oc", "java/lang/Throwable", ProfileManager.VERSION);
        }
        WeakHandler weakHandler = new WeakHandler(C440770HAa.LIZJ().LIZIZ(), this);
        QmiHandler.setName2(weakHandler, "LogService_onCreate_hook");
        this.a = new Messenger(weakHandler);
    }

    @Override // android.app.Service, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        if (!AppMonitor.INSTANCE.isAppBackground() && JatoBoostLancet.isEnable("serviceAttachBaseContext")) {
            PlayerJatoHelper.onStartService();
        }
        super.attachBaseContext(context);
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onBind ");
        sb.append(this);
        C0HZA.LIZIZ("PushLog", StringBuilderCache.release(sb));
        return this.a.getBinder();
    }

    @Override // android.app.Service
    public final boolean onUnbind(Intent intent) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onUnBind ");
        sb.append(this);
        C0HZA.LIZIZ("PushLog", StringBuilderCache.release(sb));
        return super.onUnbind(intent);
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        C0HAR c0harLIZJ;
        Messenger messenger;
        long[] longArray;
        try {
            try {
                c0harLIZJ = C0HAR.LIZJ(this);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.mes.log.LogService", "hms", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                c0harLIZJ = null;
            }
            C0HZA.LIZIZ("PushLog", "handleMsg msg.what = " + message.what);
            int i = message.what;
            if (i != 0) {
                if (i == 1 && (messenger = message.replyTo) != null && (longArray = ((Bundle) message.obj).getLongArray("event_ids")) != null) {
                    C0HZA.LIZIZ("PushLog", "event_ids = " + ArrayUtils.toList(longArray));
                    if (c0harLIZJ == null) {
                        AsyncStackHandler.send(messenger, Message.obtain((Handler) null, 2));
                        return;
                    }
                    for (long j : longArray) {
                        c0harLIZJ.LIZ(j);
                    }
                    return;
                }
                return;
            }
            Messenger messenger2 = message.replyTo;
            if (messenger2 != null) {
                long j2 = ((Bundle) message.obj).getLong("start_id", 0L);
                if (c0harLIZJ == null) {
                    AsyncStackHandler.send(messenger2, Message.obtain((Handler) null, 2));
                    return;
                }
                JSONArray jSONArrayLIZIZ = c0harLIZJ.LIZIZ(j2);
                if (jSONArrayLIZIZ == null) {
                    AsyncStackHandler.send(messenger2, Message.obtain((Handler) null, 2));
                    return;
                }
                Message messageObtain = Message.obtain((Handler) null, 0);
                Bundle bundle = new Bundle();
                bundle.putString("events", jSONArrayLIZIZ.toString());
                if (jSONArrayLIZIZ.length() < 5) {
                    bundle.putBoolean("has_more", false);
                } else {
                    bundle.putBoolean("has_more", true);
                }
                C0HZA.LIZIZ("PushLog", "events = " + bundle.get("events") + " has_more = " + bundle.get("has_more"));
                messageObtain.obj = bundle;
                AsyncStackHandler.send(messenger2, messageObtain);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.mes.log.LogService", "hms", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        ServiceLifecycleHook.onStartCommand(this, intent, i, i2);
        int iOnStartCommand = super.onStartCommand(intent, i, i2);
        C0HBU c0hbuLIZ = C0HAB.LIZ();
        if (c0hbuLIZ != null && c0hbuLIZ.LJIIIIZZ()) {
            iOnStartCommand = 2;
        }
        if (ComplianceBusinessServiceImpl.LIZ().isNeedHookService(getClass().getName())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(getClass().getName());
            sb.append("： hook onStartCommand, return START_NOT_STICKY");
            ALog.i("KeepAliveLancet", StringBuilderCache.release(sb));
            return 2;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(getClass().getName());
        sb2.append("： didn't hook onStartCommand");
        ALog.i("KeepAliveLancet", StringBuilderCache.release(sb2));
        return iOnStartCommand;
    }
}
