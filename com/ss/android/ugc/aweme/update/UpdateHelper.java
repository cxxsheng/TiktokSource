package com.ss.android.ugc.aweme.update;

import X.AnonymousClass1204;
import X.AnonymousClass1205;
import X.C0I88;
import X.C120K;
import X.C120L;
import X.C120O;
import X.C120P;
import X.C1295280jhb;
import X.C1440650nU4;
import X.C19581111cU;
import Y.ACListenerS76S1100000_39;
import Y.AOSubscribeS773S0100000_27;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.persistent.SharedPrefsEditorCompat;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Url;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.common.lib.MobClickCombiner;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.awemepaas_adapt.DefaultUpdateFlavorService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.requesttask.idle.CancelNotificationForUpdateTask;
import com.ss.android.ugc.aweme.update.UpdateActivity;
import com.ss.android.ugc.aweme.update.UpdateHelper;
import com.ss.android.ugc.aweme.update.ab.UpdateHelperInitExp;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.IBDNetworkTagContextProvider;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class UpdateHelper {
    public static UpdateHelper LJJJ;
    public static final AtomicBoolean LJJJI = new AtomicBoolean(false);
    public NotificationManager LIZIZ;
    public NotificationCompat.Builder LIZJ;
    public final Context LIZLLL;
    public final AnonymousClass1204 LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final String LJIIIZ;
    public boolean LJIIJ;
    public int LJIIL;
    public int LJIILIIL;
    public int LJIILJJIL;
    public long LJIJ;
    public boolean LJIJJLI;
    public boolean LJIL;
    public boolean LJJ;
    public int LJJIIZ;
    public int LJJIJ;
    public int LJJIJIIJI;
    public volatile boolean LJJIJIIJIL;
    public final C120L LJJIJIL;
    public C120P LJJIJL;
    public C120K LJJIJLIJ;
    public int LJJIL;
    public int LIZ = 1;
    public String LJIIJJI = "";
    public String LJIILL = "";
    public String LJIILLIIL = "";
    public String LJIIZILJ = "";
    public String LJIJI = "";
    public String LJIJJ = "";
    public String LJJI = "";
    public String LJJIFFI = "";
    public String LJJII = "";
    public String LJJIII = "";
    public int LJJIIJ = 2;
    public long LJJIIJZLJL = -1;
    public String LJJIIZI = "";
    public final List<AnonymousClass1205> LJJIZ = new ArrayList();

    /* loaded from: classes21.dex */
    public interface UpdateApi {
        @GET
        ListenableFuture<String> doGet(@Url String str);
    }

    public final synchronized boolean LJIIJJI() {
        return this.LJJIJIIJIL;
    }

    public static void LJIJJLI() {
        Lazy lazy = UpdateHelperInitExp.LIZ;
        if (((Boolean) UpdateHelperInitExp.LIZ.getValue()).booleanValue()) {
            LJIIIIZZ();
        }
    }

    public final NotificationCompat.Builder LIZIZ() {
        DefaultUpdateFlavorService.LIZLLL().LIZJ(this.LIZIZ);
        return new NotificationCompat.Builder(this.LIZLLL, "update_notification");
    }

    public final synchronized String LJ() {
        if (!this.LJIIJ) {
            LJIIL();
            this.LJIIJ = true;
        }
        if (!TextUtils.isEmpty(this.LJIILLIIL)) {
            return this.LJIILLIIL;
        }
        return this.LJIILL;
    }

    public final synchronized boolean LJIIIZ() {
        if (!this.LJIIJ) {
            LJIIL();
            this.LJIIJ = true;
        }
        return this.LJIJJLI;
    }

    public static void LJIIIIZZ() {
        if (LJJJ == null) {
            AtomicBoolean atomicBoolean = LJJJI;
            if (!atomicBoolean.get()) {
                try {
                    synchronized (atomicBoolean) {
                        LJJJ = new UpdateHelper();
                        atomicBoolean.set(true);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.upd.upd1", "in", "java/lang/Exception", ProfileManager.VERSION);
                }
                Logger.debug();
            }
        }
    }

    public final synchronized void LIZJ() {
        try {
            File file = new File(this.LJII);
            if (file.exists()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
            }
            File file2 = new File(this.LJI);
            if (file2.exists()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
            }
        } finally {
        }
    }

    public final synchronized boolean LJIIJ() {
        boolean z = false;
        if (AppContextManager.INSTANCE.isDouyinOS()) {
            return false;
        }
        if (!this.LJIIJ) {
            LJIIL();
            this.LJIIJ = true;
        }
        if (this.LJIIL < this.LJIILJJIL) {
            z = true;
        }
        return z;
    }

    public final C120O LJIILIIL() {
        int i = this.LIZ;
        if (i != -1 && i != 0) {
            if (i == 2) {
                try {
                    return (C120O) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("MMUpdateChecker").newInstance();
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.upd.upd1", "neuche2", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                }
            }
            return new C120O() { // from class: X.120M
                public final UpdateHelper LIZIZ;

                @Override // X.C120O
                public final boolean LIZJ() {
                    return this.LIZIZ.LJIIJ();
                }

                @Override // X.C120O
                public final boolean isUpdating() {
                    return this.LIZIZ.LJIIJJI();
                }

                {
                    UpdateHelper.LJIIIIZZ();
                    this.LIZIZ = UpdateHelper.LJJJ;
                }

                @Override // X.C120O
                public final boolean LIZIZ(BDNetworkTagContextProviderAdapter bDNetworkTagContextProviderAdapter) {
                    return this.LIZIZ.LIZLLL(bDNetworkTagContextProviderAdapter);
                }

                @Override // X.C120O
                public final void LIZ(Context context) {
                    this.LIZIZ.LJIJI(context, "more_tab", "update_version_confirm", null);
                }

                @Override // X.C120O
                public final void LIZLLL(Context context, String str) {
                    this.LIZIZ.LJIJI(context, null, null, str);
                }
            };
        }
        return C120O.LIZ;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003d A[Catch: all -> 0x005e, TryCatch #0 {all -> 0x005e, blocks: (B:7:0x000c, B:9:0x001d, B:11:0x0023, B:13:0x0030, B:15:0x003d, B:17:0x0043, B:22:0x0055, B:20:0x0050), top: B:34:0x000c, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized java.io.File LJII() {
        /*
            r10 = this;
            monitor-enter(r10)
            boolean r0 = r10.LJIIJ     // Catch: java.lang.Throwable -> L6f
            if (r0 != 0) goto Lb
            r10.LJIIL()     // Catch: java.lang.Throwable -> L6f
            r0 = 1
            r10.LJIIJ = r0     // Catch: java.lang.Throwable -> L6f
        Lb:
            r9 = 0
            long r7 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L5e
            java.io.File r4 = new java.io.File     // Catch: java.lang.Throwable -> L5e
            java.lang.String r0 = r10.LJI     // Catch: java.lang.Throwable -> L5e
            r4.<init>(r0)     // Catch: java.lang.Throwable -> L5e
            boolean r0 = r4.exists()     // Catch: java.lang.Throwable -> L5e
            if (r0 == 0) goto L53
            int r1 = r10.LJJIJ     // Catch: java.lang.Throwable -> L5e
            int r0 = r10.LJIILJJIL     // Catch: java.lang.Throwable -> L5e
            if (r1 != r0) goto L50
            long r0 = r4.lastModified()     // Catch: java.lang.Throwable -> L5e
            long r5 = r7 - r0
            r1 = 86400000(0x5265c00, double:4.2687272E-316)
            int r0 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r0 >= 0) goto L50
        L30:
            java.io.File r3 = new java.io.File     // Catch: java.lang.Throwable -> L5e
            java.lang.String r0 = r10.LJIIIIZZ     // Catch: java.lang.Throwable -> L5e
            r3.<init>(r0)     // Catch: java.lang.Throwable -> L5e
            boolean r0 = r3.exists()     // Catch: java.lang.Throwable -> L5e
            if (r0 == 0) goto L5c
            int r1 = r10.LJJIJ     // Catch: java.lang.Throwable -> L5e
            int r0 = r10.LJIILJJIL     // Catch: java.lang.Throwable -> L5e
            if (r1 != r0) goto L55
            long r0 = r3.lastModified()     // Catch: java.lang.Throwable -> L5e
            long r7 = r7 - r0
            r1 = 604800000(0x240c8400, double:2.988109026E-315)
            int r0 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r0 >= 0) goto L55
            goto L59
        L50:
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(r4)     // Catch: java.lang.Throwable -> L5e
        L53:
            r4 = r9
            goto L30
        L55:
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(r3)     // Catch: java.lang.Throwable -> L5e
            goto L5c
        L59:
            if (r4 != 0) goto L5c
            r4 = r3
        L5c:
            monitor-exit(r10)
            return r4
        L5e:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.upd.upd1"
            java.lang.String r2 = "gurea2apk"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> L6f
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)     // Catch: java.lang.Throwable -> L6f
            monitor-exit(r10)
            return r9
        L6f:
            r0 = move-exception
            monitor-exit(r10)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.update.UpdateHelper.LJII():java.io.File");
    }

    public final void LJIIL() {
        int updateVersionCode = (int) AppContextManager.INSTANCE.getUpdateVersionCode();
        this.LJIIL = updateVersionCode;
        if (updateVersionCode < 1) {
            this.LJIIL = 1;
        }
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(this.LIZLLL, "update_info", 0);
        this.LJIILIIL = sharedPreferences.getInt("tip_version_code", 0);
        this.LJIILJJIL = sharedPreferences.getInt("real_version_code", 0);
        this.LJIILL = sharedPreferences.getString("tip_version_name", "");
        this.LJIILLIIL = sharedPreferences.getString("real_version_name", "");
        this.LJIIZILJ = sharedPreferences.getString("whats_new", "");
        this.LJIJ = sharedPreferences.getLong("last_check_time", 0L);
        sharedPreferences.getLong("last_shown_time", 0L);
        this.LJIJJ = sharedPreferences.getString(MiPushMessage.KEY_TITLE, "");
        this.LJIIJJI = sharedPreferences.getString("download_url", "");
        this.LJIJJLI = sharedPreferences.getBoolean("force_update", false);
        this.LJIJI = sharedPreferences.getString("already_download_tips", "");
        this.LJJIIJ = sharedPreferences.getInt("interval_since_notify_update", 2);
        this.LJJIIJZLJL = sharedPreferences.getLong("pre_download_max_wait_seconds", -1L);
        this.LJJIIZ = sharedPreferences.getInt("latency", 0);
        this.LJJIIZI = sharedPreferences.getString("download_etag", "");
        this.LJJIJ = sharedPreferences.getInt("download_version", 0);
        this.LJJIJIIJI = sharedPreferences.getInt("download_size", -1);
        this.LJJIL = sharedPreferences.getInt("pre_download_size", -1);
        this.LJIL = sharedPreferences.getBoolean("bind_download_data", false);
        this.LJJ = sharedPreferences.getBoolean("hint_checked", false);
        this.LJJI = sharedPreferences.getString("hint_text", "");
        this.LJJIFFI = sharedPreferences.getString("name", "");
        this.LJJII = sharedPreferences.getString("package", "");
        this.LJJIII = sharedPreferences.getString("download_url", "");
    }

    public final void LJIILLIIL() {
        SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(this.LIZLLL, "update_info", 0).edit();
        editorEdit.putInt("tip_version_code", this.LJIILIIL);
        editorEdit.putInt("real_version_code", this.LJIILJJIL);
        editorEdit.putString("tip_version_name", this.LJIILL);
        editorEdit.putString("real_version_name", this.LJIILLIIL);
        editorEdit.putString(MiPushMessage.KEY_TITLE, this.LJIJJ);
        editorEdit.putString("download_url", this.LJIIJJI);
        editorEdit.putString("whats_new", this.LJIIZILJ);
        editorEdit.putLong("last_check_time", this.LJIJ);
        editorEdit.putBoolean("force_update", this.LJIJJLI);
        editorEdit.putString("already_download_tips", this.LJIJI);
        editorEdit.putInt("interval_since_notify_update", this.LJJIIJ);
        editorEdit.putLong("pre_download_max_wait_seconds", this.LJJIIJZLJL);
        editorEdit.putInt("latency", this.LJJIIZ);
        editorEdit.putBoolean("bind_download_data", this.LJIL);
        editorEdit.putBoolean("hint_checked", this.LJJ);
        editorEdit.putString("hint_text", this.LJJI);
        editorEdit.putString("name", this.LJJIFFI);
        editorEdit.putString("package", this.LJJII);
        editorEdit.putString("download_url", this.LJJIII);
        SharedPrefsEditorCompat.apply(editorEdit);
    }

    public UpdateHelper() {
        new AbsDownloadListener() { // from class: X.05gF
            public boolean a;

            public final void LIZ() {
                try {
                    if (this.a) {
                        return;
                    }
                    this.a = true;
                    this.b.getClass();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.upd.upd9", "trcoudow1", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onFirstSuccess(DownloadInfo downloadInfo) {
                LIZ();
            }

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onSuccessed(DownloadInfo downloadInfo) {
                LIZ();
            }
        };
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        Context applicationContext = appContextManager.getApplicationContext();
        this.LIZLLL = applicationContext;
        appContextManager.getAppName();
        DefaultUpdateFlavorService.LIZLLL().LIZ();
        this.LIZIZ = (NotificationManager) applicationContext.getSystemService("notification");
        if (Build.VERSION.SDK_INT >= 26) {
            NotificationChannel notificationChannel = new NotificationChannel("update_notification", appContextManager.getStringAppName(), 2);
            notificationChannel.setSound(null, null);
            notificationChannel.enableLights(false);
            notificationChannel.enableVibration(false);
            this.LIZIZ.createNotificationChannel(notificationChannel);
        }
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper, this) { // from class: X.1204
            public final WeakReference<UpdateHelper> r;

            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public final void LJI(Message message) {
                UpdateHelper updateHelper = this.r.get();
                if (updateHelper != null) {
                    int i = 0;
                    switch (message.what) {
                        case 1:
                            updateHelper.LIZIZ.cancel(R.id.ywt);
                            updateHelper.LIZIZ.cancel(R.id.ywu);
                            updateHelper.LIZIZ.cancel(R.id.ywr);
                            File file = new File(updateHelper.LJI);
                            if (file.exists() && file.isFile()) {
                                String stringAppName = AppContextManager.INSTANCE.getStringAppName();
                                String str = String.format(updateHelper.LIZLLL.getString(R.string.__res_0x7f118582), stringAppName, updateHelper.LJ());
                                String str2 = String.format(updateHelper.LIZLLL.getString(R.string.__res_0x7f118581), updateHelper.LJ());
                                Intent intent = new Intent("android.intent.action.VIEW");
                                intent.addFlags(1);
                                intent.setDataAndType(C0I88.LIZ(updateHelper.LIZLLL, file), "application/vnd.android.package-archive");
                                PendingIntent pendingIntentCom_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity(updateHelper.LIZLLL, 0, intent, 67108864);
                                NotificationCompat.Builder builderLIZIZ = updateHelper.LIZIZ();
                                DefaultUpdateFlavorService.LIZLLL().LIZIZ();
                                builderLIZIZ.setSmallIcon(R.drawable.__res_0x7f080184);
                                builderLIZIZ.setTicker(str);
                                builderLIZIZ.setWhen(System.currentTimeMillis());
                                builderLIZIZ.setContentTitle(stringAppName);
                                builderLIZIZ.setContentText(str2);
                                builderLIZIZ.setContentIntent(pendingIntentCom_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity);
                                builderLIZIZ.setAutoCancel(true);
                                if (Build.VERSION.SDK_INT < 24 || updateHelper.LIZIZ.areNotificationsEnabled()) {
                                    updateHelper.LIZIZ.notify(R.id.yws, builderLIZIZ.build());
                                }
                                try {
                                    Intent intent2 = new Intent("android.intent.action.VIEW");
                                    intent2.addFlags(1);
                                    intent2.setDataAndType(C0I88.LIZ(updateHelper.LIZLLL, file), "application/vnd.android.package-archive");
                                    intent2.addFlags(268435456);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(updateHelper.LIZLLL, intent2);
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.upd.upd1", "nodowrea2", "java/lang/Exception", ProfileManager.VERSION);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                }
                            }
                            Iterator it = ((ArrayList) updateHelper.LJJIZ).iterator();
                            while (it.hasNext()) {
                                ((AnonymousClass1205) it.next()).LIZ();
                            }
                            break;
                        case 2:
                            updateHelper.LIZIZ.cancel(R.id.yws);
                            updateHelper.LIZIZ.cancel(R.id.ywr);
                            if (updateHelper.LJIIJ()) {
                                String stringAppName2 = AppContextManager.INSTANCE.getStringAppName();
                                String str3 = String.format(updateHelper.LIZLLL.getString(R.string.__res_0x7f11857f), stringAppName2, updateHelper.LJ());
                                String str4 = String.format(updateHelper.LIZLLL.getString(R.string.__res_0x7f11857e), updateHelper.LJ());
                                Intent intent3 = new Intent(updateHelper.LIZLLL, (Class<?>) UpdateActivity.class);
                                intent3.putExtra("from_update_avail", true);
                                intent3.addFlags(536870912);
                                PendingIntent pendingIntentCom_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity(updateHelper.LIZLLL, 0, intent3, 67108864);
                                NotificationCompat.Builder builderLIZIZ2 = updateHelper.LIZIZ();
                                DefaultUpdateFlavorService.LIZLLL().LIZIZ();
                                builderLIZIZ2.setSmallIcon(R.drawable.__res_0x7f080184);
                                builderLIZIZ2.setTicker(str3);
                                builderLIZIZ2.setWhen(System.currentTimeMillis());
                                builderLIZIZ2.setContentTitle(stringAppName2);
                                builderLIZIZ2.setContentText(str4);
                                builderLIZIZ2.setContentIntent(pendingIntentCom_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity2);
                                builderLIZIZ2.setAutoCancel(true);
                                if (Build.VERSION.SDK_INT < 24 || updateHelper.LIZIZ.areNotificationsEnabled()) {
                                    updateHelper.LIZIZ.notify(R.id.ywu, builderLIZIZ2.build());
                                    break;
                                }
                            }
                            break;
                        case 3:
                            updateHelper.LIZIZ.cancel(R.id.ywt);
                            updateHelper.LIZIZ.cancel(R.id.ywr);
                            updateHelper.LIZIZ.cancel(R.id.yws);
                            updateHelper.LIZIZ.cancel(R.id.ywu);
                            if (Build.VERSION.SDK_INT < 24 || updateHelper.LIZIZ.areNotificationsEnabled()) {
                                updateHelper.LIZIZ.notify(R.id.ywt, updateHelper.LJFF(0));
                            }
                            Iterator it2 = ((ArrayList) updateHelper.LJJIZ).iterator();
                            while (it2.hasNext()) {
                                ((AnonymousClass1205) it2.next()).LIZIZ();
                            }
                            break;
                        case 4:
                            updateHelper.LIZIZ.cancel(R.id.ywt);
                            updateHelper.LIZIZ.cancel(R.id.yws);
                            updateHelper.LIZIZ.cancel(R.id.ywu);
                            if (updateHelper.LJIIJ()) {
                                String stringAppName3 = AppContextManager.INSTANCE.getStringAppName();
                                String string = updateHelper.LIZLLL.getString(R.string.__res_0x7f11857d);
                                PendingIntent pendingIntentCom_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity(updateHelper.LIZLLL, 0, new Intent(), 67108864);
                                NotificationCompat.Builder builderLIZIZ3 = updateHelper.LIZIZ();
                                DefaultUpdateFlavorService.LIZLLL().LIZIZ();
                                builderLIZIZ3.setSmallIcon(R.drawable.__res_0x7f080184);
                                builderLIZIZ3.setTicker(string);
                                builderLIZIZ3.setWhen(System.currentTimeMillis());
                                builderLIZIZ3.setContentTitle(stringAppName3);
                                builderLIZIZ3.setContentText(string);
                                builderLIZIZ3.setContentIntent(pendingIntentCom_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity3);
                                builderLIZIZ3.setAutoCancel(true);
                                if (Build.VERSION.SDK_INT < 24 || updateHelper.LIZIZ.areNotificationsEnabled()) {
                                    updateHelper.LIZIZ.notify(R.id.ywr, builderLIZIZ3.build());
                                }
                            }
                            Iterator it3 = ((ArrayList) updateHelper.LJJIZ).iterator();
                            while (it3.hasNext()) {
                                ((AnonymousClass1205) it3.next()).LIZJ();
                            }
                            break;
                        case 5:
                            int i2 = message.arg1;
                            if (i2 >= 0 && (i = i2) > 99) {
                                i = 99;
                            }
                            Iterator it4 = ((ArrayList) updateHelper.LJJIZ).iterator();
                            while (it4.hasNext()) {
                                ((AnonymousClass1205) it4.next()).LJ(i);
                            }
                            if (Build.VERSION.SDK_INT < 24 || updateHelper.LIZIZ.areNotificationsEnabled()) {
                                updateHelper.LIZIZ.notify(R.id.ywt, updateHelper.LJFF(i));
                                break;
                            }
                            break;
                        case 7:
                            Logger.debug();
                            break;
                        case 10:
                            updateHelper.LIZIZ.cancel(R.id.yws);
                            break;
                        case 11:
                            updateHelper.LIZIZ.cancel(R.id.ywu);
                            break;
                        case 12:
                            updateHelper.LIZIZ.cancel(R.id.ywr);
                            break;
                        case 13:
                            updateHelper.LIZIZ.cancel(R.id.ywt);
                            Iterator it5 = ((ArrayList) updateHelper.LJJIZ).iterator();
                            while (it5.hasNext()) {
                                ((AnonymousClass1205) it5.next()).LIZLLL();
                            }
                            Logger.debug();
                            break;
                    }
                }
            }

            {
                this.r = new WeakReference<>(this);
            }
        };
        QmiHandler.setName2(transmitHandler, "UpdateHelper_<init>_mHandler");
        this.LJ = (AnonymousClass1204) transmitHandler;
        String absolutePath = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(applicationContext, null).getAbsolutePath();
        this.LJFF = absolutePath;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(absolutePath);
        sb.append("/");
        sb.append("install_dmt.apk");
        this.LJI = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(absolutePath);
        sb2.append("/");
        sb2.append("install_dmt.apk.part");
        this.LJII = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(absolutePath);
        sb3.append("/");
        sb3.append("predownload.apk");
        this.LJIIIIZZ = StringBuilderCache.release(sb3);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(absolutePath);
        sb4.append("/");
        sb4.append("predownload.apk.part");
        this.LJIIIZ = StringBuilderCache.release(sb4);
        C120L c120l = new C120L();
        this.LJJIJIL = c120l;
        c120l.LIZ = 0L;
        c120l.LIZIZ = 0L;
        new C120L();
        Observable.create(new AOSubscribeS773S0100000_27(this, 3)).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe(new Observer<C1295280jhb>() { // from class: X.0jhc
            @Override // io.reactivex.Observer
            public final void onComplete() {
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable th) {
            }

            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable disposable) {
            }

            @Override // io.reactivex.Observer
            public final void onNext(C1295280jhb c1295280jhb) {
                C1295280jhb c1295280jhb2 = c1295280jhb;
                if (c1295280jhb2 != null) {
                    this.a.LIZ = c1295280jhb2.LIZ;
                }
            }
        });
        Lego.TaskTransaction taskTransaction = Lego.INSTANCE.taskTransaction();
        taskTransaction.addTask((LegoTask) new CancelNotificationForUpdateTask(this.LIZIZ));
        taskTransaction.commit();
    }

    public final void LJI(C120L c120l) {
        synchronized (this.LJJIJIL) {
            C120L c120l2 = this.LJJIJIL;
            c120l.LIZ = c120l2.LIZ;
            c120l.LIZIZ = c120l2.LIZIZ;
        }
    }

    public static String LJIILJJIL(String str) {
        if (str != null && str.length() != 0) {
            String[] strArrSplit = str.split("\\\\n");
            StringBuilder sb = new StringBuilder();
            for (String str2 : strArrSplit) {
                sb.append(str2.trim());
                sb.append("\n");
            }
            return sb.toString();
        }
        return "";
    }

    public final synchronized void LJIIZILJ(int i) {
        this.LJJIJ = i;
        this.LJJIJIIJI = -1;
        this.LJJIIZI = "";
        SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(this.LIZLLL, "update_info", 0).edit();
        editorEdit.putInt("download_version", this.LJJIJ);
        editorEdit.putInt("download_size", this.LJJIJIIJI);
        editorEdit.putString("download_etag", this.LJJIIZI);
        SharedPrefsEditorCompat.apply(editorEdit);
    }

    public static String LIZ(String str) {
        String string;
        C1440650nU4 c1440650nU4 = new C1440650nU4(str);
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        if (appContextManager.getUpdateVersionCode() > 0) {
            c1440650nU4.LIZLLL("update_version_code", String.valueOf(appContextManager.getUpdateVersionCode()));
        }
        if (appContextManager.getVersionCode() > 0) {
            c1440650nU4.LIZLLL("manifest_version_code", String.valueOf(appContextManager.getVersionCode()));
        }
        try {
            StringBuilder sb = new StringBuilder();
            if (Build.SUPPORTED_ABIS.length > 0) {
                int i = 0;
                while (true) {
                    String[] strArr = Build.SUPPORTED_ABIS;
                    if (i >= strArr.length) {
                        break;
                    }
                    sb.append(strArr[i]);
                    if (i != strArr.length - 1) {
                        sb.append(", ");
                    }
                    i++;
                }
            } else {
                sb = new StringBuilder(Build.CPU_ABI);
            }
            TextUtils.isEmpty(sb.toString());
            string = sb.toString();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.upd.upd1", "gcpabi", "java/lang/Exception", ProfileManager.VERSION);
            string = "unknown";
        }
        c1440650nU4.LIZLLL("cpu_abi", string);
        return c1440650nU4.LJ();
    }

    public final Notification LJFF(int i) {
        NotificationCompat.Builder builder;
        String stringAppName = AppContextManager.INSTANCE.getStringAppName();
        String str = String.format(this.LIZLLL.getString(R.string.__res_0x7f118580), stringAppName, LJ());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        sb.append(i);
        sb.append("%");
        String strRelease = StringBuilderCache.release(sb);
        Intent intent = new Intent(this.LIZLLL, (Class<?>) UpdateActivity.class);
        intent.addFlags(536870912);
        PendingIntent pendingIntentCom_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity(this.LIZLLL, 0, intent, 67108864);
        if (i != 0 && (builder = this.LIZJ) != null) {
            return C19581111cU.LIZ(builder, str, strRelease, i);
        }
        NotificationCompat.Builder builderLIZIZ = LIZIZ();
        this.LIZJ = builderLIZIZ;
        DefaultUpdateFlavorService.LIZLLL().LIZIZ();
        builderLIZIZ.setSmallIcon(R.drawable.__res_0x7f080184);
        builderLIZIZ.setTicker(stringAppName);
        builderLIZIZ.setWhen(System.currentTimeMillis());
        builderLIZIZ.setOngoing(true);
        builderLIZIZ.setContentIntent(pendingIntentCom_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity);
        return C19581111cU.LIZ(builderLIZIZ, str, strRelease, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x0246 A[Catch: all -> 0x02a3, TryCatch #1 {all -> 0x02a3, blocks: (B:75:0x0237, B:77:0x0246, B:78:0x024a, B:80:0x0254, B:81:0x025e), top: B:89:0x0237 }] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0254 A[Catch: all -> 0x02a3, TryCatch #1 {all -> 0x02a3, blocks: (B:75:0x0237, B:77:0x0246, B:78:0x024a, B:80:0x0254, B:81:0x025e), top: B:89:0x0237 }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x025e A[Catch: all -> 0x02a3, TRY_LEAVE, TryCatch #1 {all -> 0x02a3, blocks: (B:75:0x0237, B:77:0x0246, B:78:0x024a, B:80:0x0254, B:81:0x025e), top: B:89:0x0237 }] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x015c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZLLL(com.ss.android.ugc.quota.IBDNetworkTagContextProvider r27) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 735
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.update.UpdateHelper.LIZLLL(com.ss.android.ugc.quota.IBDNetworkTagContextProvider):boolean");
    }

    public final void LJIL(int i, int i2) {
        synchronized (this.LJJIJIL) {
            C120L c120l = this.LJJIJIL;
            c120l.LIZ = i;
            c120l.LIZIZ = i2;
        }
    }

    public final synchronized void LJIJ(int i, boolean z) {
        if (!z) {
            this.LJJIJIIJI = i;
        } else {
            this.LJJIL = i;
        }
        this.LJJIIZI = "";
        SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(this.LIZLLL, "update_info", 0).edit();
        if (z) {
            editorEdit.putInt("pre_download_size", this.LJJIL);
        } else {
            editorEdit.putInt("download_size", this.LJJIJIIJI);
        }
        editorEdit.putString("download_etag", this.LJJIIZI);
        SharedPrefsEditorCompat.apply(editorEdit);
    }

    public final void LJIJJ(IBDNetworkTagContextProvider iBDNetworkTagContextProvider, boolean z) {
        synchronized (this) {
            if (!this.LJIIJ) {
                LJIIL();
                this.LJIIJ = true;
            }
            if (this.LJJIJIIJIL) {
                return;
            }
            LJIJJLI();
            C120L c120l = this.LJJIJIL;
            c120l.LIZ = 0L;
            c120l.LIZIZ = 0L;
            this.LJJIJIIJIL = true;
            LIZJ();
            int i = this.LJJIJ;
            int i2 = this.LJIILJJIL;
            if (i != i2) {
                this.LJJIJ = i2;
                LJIIZILJ(i2);
            }
            C120P c120p = new C120P(this, z, iBDNetworkTagContextProvider);
            this.LJJIJL = c120p;
            ThreadMethodProxy.start(c120p);
            C120K c120k = new C120K(this);
            this.LJJIJLIJ = c120k;
            ThreadMethodProxy.start(c120k);
        }
    }

    public static void LJIILL(String str, Object obj, JSONObject jSONObject) throws JSONException {
        if (!StringUtils.isEmpty(str) && obj != null) {
            try {
                jSONObject.put(str, obj);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.upd.upd1", "safpujkv", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public final void LJIJI(final Context context, final String str, final String str2, final String str3) {
        String str4;
        if (!LJIIJ()) {
            return;
        }
        LJIJJLI();
        synchronized (this) {
            if (!this.LJIIJ) {
                LJIIL();
                this.LJIIJ = true;
            }
            str4 = this.LJIIZILJ;
        }
        String strLJIILJJIL = LJIILJJIL(str4);
        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: com.ss.android.ugc.aweme.update.UpdateHelper.2
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                if (!UpdateHelper.this.LJIIJ()) {
                    return;
                }
                AnonymousClass1204 anonymousClass1204 = UpdateHelper.this.LJ;
                if (anonymousClass1204 != null) {
                    anonymousClass1204.sendEmptyMessage(11);
                }
                String str5 = str;
                if (str5 != null) {
                    MobClickCombiner.onEvent(context, str5, str2);
                }
                File fileLJII = UpdateHelper.this.LJII();
                if (fileLJII != null) {
                    AnonymousClass1204 anonymousClass12042 = UpdateHelper.this.LJ;
                    if (anonymousClass12042 != null) {
                        anonymousClass12042.sendEmptyMessage(10);
                    }
                    Intent intent = new Intent("android.intent.action.VIEW");
                    intent.addFlags(1);
                    intent.setDataAndType(C0I88.LIZ(context, fileLJII), "application/vnd.android.package-archive");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
                } else {
                    UpdateHelper.this.LJIJJ(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.update.UpdateHelper.2.1
                        @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                        public final int triggerType() {
                            return 1;
                        }
                    }, true);
                }
                if (!TextUtils.isEmpty(str3)) {
                    String str6 = str3;
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("update_type", "prop_reminder");
                    eventMapBuilderNewBuilder.appendParam("prop_id", str6);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("app_update_confirm", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.update.UpdateHelper", "com.ss.android.ugc.aweme.update.UpdateHelper", "modUpdateConfirm", "(Landroid/content/Context;Ljava/lang/String;)V", "0");
                    Context context2 = UpdateHelper.this.LIZLLL;
                    String str7 = str3;
                    Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoFromSp = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoFromSp(context2, "ReuseStickerUpdateSP", 0);
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoFromSp.storeString("eid", str7);
                    kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoFromSp.storeLong("time", jCurrentTimeMillis);
                    kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoFromSp.storeInt("version_code", (int) AppContextManager.INSTANCE.getBussinessVersionCode());
                }
            }
        };
        if (!TextUtils.isEmpty(str3)) {
            ACListenerS76S1100000_39 aCListenerS76S1100000_39 = new ACListenerS76S1100000_39(this, str3, 1);
            DmtDialog.Builder builder = new DmtDialog.Builder(context);
            builder.setTitle(R.string.__res_0x7f118623);
            builder.setMessage(R.string.__res_0x7f118621);
            builder.setPositiveButton(R.string.__res_0x7f118624, onClickListener);
            builder.setNegativeButton(R.string.__res_0x7f118622, aCListenerS76S1100000_39);
            builder.create().showDmtDialog().setCanceledOnTouchOutside(false);
            return;
        }
        DmtDialog.Builder builder2 = new DmtDialog.Builder(context);
        builder2.setTitle(R.string.__res_0x7f11b52d);
        builder2.setMessage(strLJIILJJIL);
        builder2.setPositiveButton(R.string.__res_0x7f114fd2, onClickListener);
        builder2.setNegativeButton(R.string.__res_0x7f110cca, (DialogInterface.OnClickListener) null);
        builder2.create().showDefaultDialog();
    }
}
