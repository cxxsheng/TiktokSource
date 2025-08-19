package com.ss.android.ugc.aweme.impl;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.wschannel.server.WsChannelService;
import com.bytedance.helios.statichook.lifecycle.ServiceLifecycleHook;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;

/* loaded from: classes3.dex */
public class ListenMainProcessService extends Service {
    public Messenger messenger;

    @Override // android.app.Service, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        com_ss_android_ugc_aweme_impl_ListenMainProcessService_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(this, context);
    }

    public void com_ss_android_ugc_aweme_impl_ListenMainProcessService__attachBaseContext$___twin___(Context context) {
        super.attachBaseContext(context);
    }

    public int com_ss_android_ugc_aweme_impl_ListenMainProcessService__onStartCommand$___twin___(Intent intent, int i, int i2) {
        return 2;
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        ServiceLifecycleHook.onStartCommand(this, intent, i, i2);
        return com_ss_android_ugc_aweme_impl_ListenMainProcessService_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(this, intent, i, i2);
    }

    private void listenerMainProcessAlive(Bundle bundle) throws RemoteException {
        IBinder binder;
        if (bundle == null || (binder = bundle.getBinder("main_process_binder")) == null) {
            return;
        }
        Messenger messenger = new Messenger(binder);
        this.messenger = messenger;
        AsyncStackHandler.send(messenger, Message.obtain());
        binder.linkToDeath(new IBinder.DeathRecipient() { // from class: X.0H9Q
            @Override // android.os.IBinder.DeathRecipient
            public final void binderDied() {
                this.a.startService(new Intent(this.a, (Class<?>) WsChannelService.class));
            }
        }, 0);
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        if (intent != null && intent.getExtras() != null) {
            try {
                listenerMainProcessAlive(intent.getExtras().getBundle("main_process_bundle"));
            } catch (RemoteException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.im.lis18", "obi", "android/os/RemoteException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        Messenger messenger = this.messenger;
        if (messenger != null) {
            return messenger.getBinder();
        }
        return null;
    }

    public static void com_ss_android_ugc_aweme_impl_ListenMainProcessService_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(ListenMainProcessService listenMainProcessService, Context context) {
        if (!AppMonitor.INSTANCE.isAppBackground() && JatoBoostLancet.isEnable("serviceAttachBaseContext")) {
            PlayerJatoHelper.onStartService();
        }
        listenMainProcessService.com_ss_android_ugc_aweme_impl_ListenMainProcessService__attachBaseContext$___twin___(context);
    }

    public static int com_ss_android_ugc_aweme_impl_ListenMainProcessService_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(ListenMainProcessService listenMainProcessService, Intent intent, int i, int i2) {
        int iCom_ss_android_ugc_aweme_impl_ListenMainProcessService__onStartCommand$___twin___ = listenMainProcessService.com_ss_android_ugc_aweme_impl_ListenMainProcessService__onStartCommand$___twin___(intent, i, i2);
        if (ComplianceBusinessServiceImpl.LIZ().isNeedHookService(listenMainProcessService.getClass().getName())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(listenMainProcessService.getClass().getName());
            sb.append("： hook onStartCommand, return START_NOT_STICKY");
            ALog.i("KeepAliveLancet", StringBuilderCache.release(sb));
            return 2;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(listenMainProcessService.getClass().getName());
        sb2.append("： didn't hook onStartCommand");
        ALog.i("KeepAliveLancet", StringBuilderCache.release(sb2));
        return iCom_ss_android_ugc_aweme_impl_ListenMainProcessService__onStartCommand$___twin___;
    }
}
