package com.ss.android.ugc.aweme.process;

import android.app.Service;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.lifecycle.ServiceLifecycleHook;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.experiment.MainProcessExitOptInterval;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.process.ListenerMainProcessExitService;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import kotlin.Lazy;

/* loaded from: classes3.dex */
public class ListenerMainProcessExitService extends Service {
    public Messenger a;

    @Override // android.app.Service, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        if (!AppMonitor.INSTANCE.isAppBackground() && JatoBoostLancet.isEnable("serviceAttachBaseContext")) {
            PlayerJatoHelper.onStartService();
        }
        super.attachBaseContext(context);
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) throws RemoteException {
        IBinder binder;
        if (intent != null && intent.getExtras() != null) {
            try {
                Bundle bundle = intent.getExtras().getBundle("main_process_exit_bundle");
                if (bundle != null && (binder = bundle.getBinder("main_process_exit_binder")) != null) {
                    Messenger messenger = new Messenger(binder);
                    this.a = messenger;
                    AsyncStackHandler.send(messenger, Message.obtain());
                    final int i = bundle.getInt("min_restart_interval", 60);
                    binder.linkToDeath(new IBinder.DeathRecipient() { // from class: X.0H9E
                        @Override // android.os.IBinder.DeathRecipient
                        public final void binderDied() {
                            Cursor cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query;
                            ListenerMainProcessExitService listenerMainProcessExitService = this.b;
                            int i2 = i;
                            listenerMainProcessExitService.getClass();
                            Lazy lazy = MainProcessExitOptInterval.LIZ;
                            long jUptimeMillis = SystemClock.uptimeMillis();
                            SharedPreferences sharedPreferences = AppContextManager.INSTANCE.getApplicationContext().getSharedPreferences("exit_restart_record", 0);
                            long j = sharedPreferences.getLong("interval", 0L);
                            if (jUptimeMillis > j) {
                                if (jUptimeMillis - j > i2 * 1000) {
                                    sharedPreferences.edit().putLong("interval", jUptimeMillis).commit();
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append(ApplicationHolder.getApplication().getPackageName());
                                    sb.append(".RestartContentProvider");
                                    String strRelease = StringBuilderCache.release(sb);
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("content://");
                                    sb2.append(strRelease);
                                    sb2.append("/");
                                    Uri uri = Uri.parse(StringBuilderCache.release(sb2));
                                    ContentResolver contentResolver = listenerMainProcessExitService.getApplicationContext().getContentResolver();
                                    if (contentResolver != null && (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(contentResolver, uri, new String[]{"projection_key"}, null, null, null)) != null) {
                                        cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            sharedPreferences.edit().putLong("interval", jUptimeMillis).commit();
                        }
                    }, 0);
                }
            } catch (RemoteException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pro3.lis15", "obi", "android/os/RemoteException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        Messenger messenger2 = this.a;
        if (messenger2 != null) {
            return messenger2.getBinder();
        }
        return null;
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
