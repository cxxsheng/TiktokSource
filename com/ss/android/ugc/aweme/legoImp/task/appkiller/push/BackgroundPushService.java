package com.ss.android.ugc.aweme.legoImp.task.appkiller.push;

import X.C438070Gzq;
import X.C440200H7v;
import X.InterfaceC437820GzR;
import android.app.Application;
import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.Process;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.lifecycle.ServiceLifecycleHook;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.legoImp.task.appkiller.push.BackgroundPushService;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes3.dex */
public class BackgroundPushService extends Service {
    public static boolean b;
    public static boolean c;
    public static final C440200H7v d = new InterfaceC437820GzR() { // from class: X.0H7v
        /* JADX WARN: Removed duplicated region for block: B:21:0x008a  */
        @Override // X.InterfaceC437820GzR
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final boolean LIZ() throws java.lang.SecurityException {
            /*
                r12 = this;
                boolean r0 = com.ss.android.ugc.aweme.legoImp.task.appkiller.push.BackgroundPushService.c
                r2 = 1
                if (r0 != 0) goto L87
                android.app.Application r1 = com.bytedance.ies.ugc.appcontext.ApplicationHolder.getApplication()
                java.lang.String r0 = "activity"
                java.lang.Object r8 = r1.getSystemService(r0)
                android.app.ActivityManager r8 = (android.app.ActivityManager) r8
                r4 = 101302(0x18bb6, float:1.41954E-40)
                boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r4, r8)
                r1 = 0
                r3 = 3
                if (r0 != 0) goto L8a
                java.lang.Object[] r9 = new java.lang.Object[r2]
                java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
                r9[r1] = r0
                boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r4, r8, r9)
                if (r0 != 0) goto L8a
                com.bytedance.helios.statichook.api.HeliosApiHook r4 = new com.bytedance.helios.statichook.api.HeliosApiHook
                r4.<init>()
                com.bytedance.helios.statichook.api.ExtraInfo r11 = new com.bytedance.helios.statichook.api.ExtraInfo
                java.lang.String r0 = "(I)Ljava/util/List;"
                r11.<init>(r1, r0)
                r0 = 58390067(0x37af633, float:7.375102E-37)
                r11.setHashTokenValue(r0)
                r11.psm = r1
                r5 = 101302(0x18bb6, float:1.41954E-40)
                java.lang.String r6 = "android/app/ActivityManager"
                java.lang.String r7 = "getRunningServices"
                java.lang.String r10 = "java.util.List"
                com.bytedance.helios.statichook.api.Result r1 = r4.preInvoke(r5, r6, r7, r8, r9, r10, r11)
                boolean r0 = r1.isIntercept()
                if (r0 == 0) goto L8a
                java.lang.Object r0 = r1.getReturnValue()
                java.util.List r0 = (java.util.List) r0
            L57:
                java.util.Iterator r5 = r0.iterator()
            L5b:
                boolean r0 = r5.hasNext()
                if (r0 == 0) goto L88
                java.lang.Object r4 = r5.next()
                android.app.ActivityManager$RunningServiceInfo r4 = (android.app.ActivityManager.RunningServiceInfo) r4
                android.content.ComponentName r0 = r4.service
                java.lang.String r3 = r0.getClassName()
                java.lang.String r1 = X.C709802j7.LIZ()
                java.lang.String r0 = r4.process
                boolean r0 = r1.equals(r0)
                if (r0 == 0) goto L5b
                java.lang.Class<com.ss.android.ugc.aweme.legoImp.task.appkiller.push.BackgroundPushService> r0 = com.ss.android.ugc.aweme.legoImp.task.appkiller.push.BackgroundPushService.class
                java.lang.String r0 = r0.getName()
                boolean r0 = r0.equals(r3)
                if (r0 != 0) goto L5b
            L85:
                com.ss.android.ugc.aweme.legoImp.task.appkiller.push.BackgroundPushService.c = r2
            L87:
                return r2
            L88:
                r2 = 0
                goto L85
            L8a:
                java.util.List r0 = r8.getRunningServices(r3)
                goto L57
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C440200H7v.LIZ():boolean");
        }
    };
    public static long e = 0;
    public Messenger a;

    @Override // android.app.Service, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        if (!AppMonitor.INSTANCE.isAppBackground() && JatoBoostLancet.isEnable("serviceAttachBaseContext")) {
            PlayerJatoHelper.onStartService();
        }
        super.attachBaseContext(context);
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) throws Exception {
        Bundle extras;
        Bundle bundle;
        if (intent == null) {
            extras = null;
        } else {
            extras = intent.getExtras();
        }
        if (extras != null && (bundle = extras.getBundle("main_process_exit_bundle")) != null) {
            if (!b) {
                b = true;
                Application application = ApplicationHolder.getApplication();
                String strLIZ = C438070Gzq.LIZ(application);
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction(strLIZ);
                GlobalProxyLancet.com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(application, new BroadcastReceiver() { // from class: X.0GzQ
                    public AsyncContext _async_context;

                    @Override // android.content.BroadcastReceiver
                    public final void onReceive(Context context, Intent intent2) {
                        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                        try {
                            LIZ(intent2);
                        } finally {
                            CallbackContextCarrier.restore(zReplay);
                        }
                    }

                    public static void LIZ(Intent intent2) {
                        AudioManagerLancet.dealWithVolumeChangedActionReceive(intent2);
                        LocationManagerLancet.dealWithLocationEnableChanged(intent2);
                        if (!AppMonitor.INSTANCE.isAppBackground() && intent2 != null && !JatoBoostLancet.ignoreActionList.contains(intent2.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                            PlayerJatoHelper.onReceiverReceive();
                        }
                        if (intent2.getIntExtra("KILL_EXTRA", 0) != 0) {
                            Iterator it = ((CopyOnWriteArrayList) C438070Gzq.LIZ).iterator();
                            while (it.hasNext()) {
                                if (((InterfaceC437820GzR) it.next()).LIZ()) {
                                    return;
                                }
                            }
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProcessLancet_killProcess(Process.myPid());
                        }
                    }
                }, intentFilter);
                ((CopyOnWriteArrayList) C438070Gzq.LIZ).add(d);
            }
            IBinder binder = bundle.getBinder("main_process_exit_binder");
            bundle.getInt("main_process_pid", -1);
            if (binder != null) {
                try {
                    Messenger messenger = new Messenger(binder);
                    this.a = messenger;
                    AsyncStackHandler.send(messenger, Message.obtain());
                    binder.linkToDeath(new IBinder.DeathRecipient() { // from class: X.0H1Q
                        @Override // android.os.IBinder.DeathRecipient
                        public final void binderDied() {
                            this.a.getClass();
                            try {
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                if (jCurrentTimeMillis - BackgroundPushService.e > Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL) {
                                    BackgroundPushService.e = jCurrentTimeMillis;
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append(ApplicationHolder.getApplication().getPackageName());
                                    sb.append(".RestartContentProvider");
                                    String strRelease = StringBuilderCache.release(sb);
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("content://");
                                    sb2.append(strRelease);
                                    sb2.append("/");
                                    Cursor cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(ApplicationHolder.getApplication().getContentResolver(), Uri.parse(StringBuilderCache.release(sb2)), new String[0], null, null, null);
                                    if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query != null) {
                                        cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
                                    }
                                }
                            } catch (Exception e2) {
                                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.le.ta.app7.pus.bac10", "res12app2", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    }, 0);
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.le.ta.app7.pus.bac10", "lismaiprali", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
        Messenger messenger2 = this.a;
        if (messenger2 == null) {
            return null;
        }
        return messenger2.getBinder();
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        ServiceLifecycleHook.onStartCommand(this, intent, i, i2);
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
        return 2;
    }
}
