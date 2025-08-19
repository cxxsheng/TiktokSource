package com.bytedance.minigame.nativegame.download;

import X.C473470Iak;
import X.C473750IbC;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaLoader;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.meta.impl.pkg.TriggerType;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.lifecycle.ServiceLifecycleHook;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.nativegame.download.SCDownloadManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.minigame.merge.miniapphost.ubasicbase.stark.download.impl.ParcelDownloadData;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Date;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class SCDownloadService extends Service {
    public static final Companion Companion = new Companion();
    public final ArrayList<String> downloadingGameList = new ArrayList<>();

    public static final class Companion {
    }

    @Override // android.app.Service, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        com_bytedance_minigame_nativegame_download_SCDownloadService_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(this, context);
    }

    public void com_bytedance_minigame_nativegame_download_SCDownloadService__attachBaseContext$___twin___(Context context) {
        super.attachBaseContext(context);
    }

    public final void onProgress(String str, int i, long j, long j2) {
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        ServiceLifecycleHook.onStartCommand(this, intent, i, i2);
        return com_bytedance_minigame_nativegame_download_SCDownloadService_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(this, intent, i, i2);
    }

    @Override // android.app.Service
    public void onDestroy() {
        BdpLogger.d("SCDownloadService", "onDestroy");
        SCDownloadManager.INSTANCE.stopAll();
        super.onDestroy();
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        BdpLogger.i("SCDownloadService", "onCreate");
        Intent intent = new Intent();
        intent.setAction("SCDownloadService");
        intent.putExtra("state", 1);
        sendBroadcast(intent);
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "SCDownloadService_onCreate");
        transmitHandler.postDelayed(new Runnable() { // from class: com.bytedance.minigame.nativegame.download.SCDownloadService.onCreate.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (SCDownloadService.this.downloadingGameList.size() == 0) {
                    BdpLogger.d("SCDownloadService", "Service isn't working, will be stop");
                    SCDownloadService.this.stopSelf();
                }
            }
        }, 30000L);
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        BdpLogger.i("SCDownloadService", "onBind");
        return null;
    }

    public static void com_bytedance_minigame_nativegame_download_SCDownloadService_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(SCDownloadService sCDownloadService, Context context) {
        if (!AppMonitor.INSTANCE.isAppBackground() && JatoBoostLancet.isEnable("serviceAttachBaseContext")) {
            PlayerJatoHelper.onStartService();
        }
        sCDownloadService.com_bytedance_minigame_nativegame_download_SCDownloadService__attachBaseContext$___twin___(context);
    }

    public int com_bytedance_minigame_nativegame_download_SCDownloadService__onStartCommand$___twin___(Intent intent, int i, int i2) throws JSONException {
        BdpLogger.i("SCDownloadService", "onStartCommand");
        BdpLogger.d("SCDownloadService", "startSCService_begin");
        if (intent == null) {
            BdpLogger.d("SCDownloadService", "intent == null");
            return super.onStartCommand(intent, i, i2);
        }
        String stringExtra = intent.getStringExtra("open_schema");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("schema  ");
        sb.append(stringExtra);
        BdpLogger.i("SCDownloadService", StringBuilderCache.release(sb));
        if (stringExtra == null) {
            Intent intent2 = new Intent();
            intent2.setAction("SCDownloadService");
            intent2.putExtra("state", 1);
            sendBroadcast(intent2);
            BdpLogger.d("SCDownloadService", "scheme from intent is null");
        } else {
            String stringExtra2 = intent.getStringExtra("appId");
            String stringExtra3 = intent.getStringExtra("versionType");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(stringExtra2);
            sb2.append(stringExtra3);
            String strRelease = StringBuilderCache.release(sb2);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("taskKey == ");
            sb3.append(strRelease);
            BdpLogger.d("SCDownloadService", StringBuilderCache.release(sb3));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("downloading game list ");
            sb4.append(this.downloadingGameList);
            sb4.append("   size");
            sb4.append(this.downloadingGameList.size());
            BdpLogger.d("SCDownloadService", StringBuilderCache.release(sb4));
            if (this.downloadingGameList.contains(strRelease)) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(this, "已经有相同游戏在后台下载队列中", 0));
                BdpLogger.e("SCDownloadService", "Task with the same appId has began");
                return super.onStartCommand(intent, i, i2);
            }
            String stringExtra4 = intent.getStringExtra("appName");
            String stringExtra5 = intent.getStringExtra("imageUrl");
            int intExtra = intent.getIntExtra("engine_code", 1001);
            ParcelDownloadData parcelDownloadData = (ParcelDownloadData) intent.getParcelableExtra("downloadData");
            long longExtra = intent.getLongExtra("commandStartTime", new Date().getTime());
            if (parcelDownloadData != null) {
                this.downloadingGameList.add(strRelease);
                Intrinsics.checkNotNull(stringExtra2);
                Intrinsics.checkNotNull(stringExtra4);
                Intrinsics.checkNotNull(stringExtra5);
                startDownload(strRelease, parcelDownloadData, stringExtra, stringExtra2, stringExtra4, stringExtra5, longExtra, intExtra);
            } else {
                BdpLogger.e("SCDownloadService", "Input Data is error, can't init downloadTask");
            }
        }
        return super.onStartCommand(intent, i, i2);
    }

    public static int com_bytedance_minigame_nativegame_download_SCDownloadService_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(SCDownloadService sCDownloadService, Intent intent, int i, int i2) throws JSONException {
        int iCom_bytedance_minigame_nativegame_download_SCDownloadService__onStartCommand$___twin___ = sCDownloadService.com_bytedance_minigame_nativegame_download_SCDownloadService__onStartCommand$___twin___(intent, i, i2);
        if (ComplianceBusinessServiceImpl.LIZ().isNeedHookService(SCDownloadService.class.getName())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(SCDownloadService.class.getName());
            sb.append("： hook onStartCommand, return START_NOT_STICKY");
            ALog.i("KeepAliveLancet", StringBuilderCache.release(sb));
            return 2;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(SCDownloadService.class.getName());
        sb2.append("： didn't hook onStartCommand");
        ALog.i("KeepAliveLancet", StringBuilderCache.release(sb2));
        return iCom_bytedance_minigame_nativegame_download_SCDownloadService__onStartCommand$___twin___;
    }

    private final void openWindow(MiniAppMetaInfo miniAppMetaInfo, String str, String str2, String str3, String str4, int i) throws JSONException {
        SchemaInfo schemaInfo = SchemaInfo.Companion.parse(str);
        if (schemaInfo != null) {
            JSONObject query = schemaInfo.getQuery();
            if (query == null) {
                query = new JSONObject();
            }
            query.put("mp_unity_silent_download_finish_click", true);
            SchemaInfo.Builder builder = new SchemaInfo.Builder(str);
            builder.query(query);
            String strValueOf = String.valueOf(builder.build());
            StringBuilder sb = StringBuilderCache.get();
            sb.append("gameTask ");
            sb.append(str3);
            sb.append(" will be restarted");
            BdpLogger.i("SCDownloadService", StringBuilderCache.release(sb));
            Context contextLIZ = C473470Iak.LIZ();
            Intent intent = new Intent(contextLIZ, (Class<?>) SCMainProcessService.class);
            intent.putExtra("open_schema", strValueOf);
            intent.putExtra("appName", str3);
            intent.putExtra("imageUrl", str4);
            intent.putExtra("engine_code", i);
            intent.addFlags(268435456);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_startService(contextLIZ, intent);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("mp_id", str2);
            jSONObject.put("mp_name", str3);
            C473750IbC.LIZIZ(schemaInfo, miniAppMetaInfo, "mp_unity_silent_download_finish_show", i, jSONObject);
        }
    }

    private final void startDownload(final String str, final ParcelDownloadData parcelDownloadData, final String str2, String str3, final String str4, final String str5, long j, final int i) throws JSONException {
        final SchemaInfo schemaInfo = SchemaInfo.Companion.parse(str2);
        final MiniAppMetaInfo orNull = MiniAppMetaLoader.loadUsableLocalMeta(this, str3, TriggerType.normal).getOrNull();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str4);
        sb.append("  startDownload");
        BdpLogger.i("SCDownloadService", StringBuilderCache.release(sb));
        if (((ArrayList) parcelDownloadData.g).size() > 0) {
            C473750IbC.LIZLLL(schemaInfo, orNull, LiveAudienceAvatarConfig.DEFAULT, "part", ProfileManager.VERSION, i);
        } else {
            C473750IbC.LIZLLL(schemaInfo, orNull, LiveAudienceAvatarConfig.DEFAULT, "no_subpkg", ProfileManager.VERSION, i);
        }
        SCDownloadManager.INSTANCE.createAndStartDownloadTask(parcelDownloadData, new SCDownloadManager.StarkDownloadListener() { // from class: com.bytedance.minigame.nativegame.download.SCDownloadService.startDownload.1
            @Override // com.bytedance.minigame.nativegame.download.SCDownloadManager.StarkDownloadListener
            public void downloadCancel() {
            }

            @Override // com.bytedance.minigame.nativegame.download.SCDownloadManager.StarkDownloadListener
            public void downloadPause() {
            }

            @Override // com.bytedance.minigame.nativegame.download.SCDownloadManager.StarkDownloadListener
            public void downloadStart() {
            }

            @Override // com.bytedance.minigame.nativegame.download.SCDownloadManager.StarkDownloadListener
            public void onSuccess(int i2, long j2, long j3) throws JSONException {
                SCDownloadService.this.onSuccess(schemaInfo, orNull, str, parcelDownloadData.a, i2, j2, str2, str4, str5, j3, i);
            }

            @Override // com.bytedance.minigame.nativegame.download.SCDownloadManager.StarkDownloadListener
            public void onProgress(int i2, long j2, long j3) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(str4);
                sb2.append("  onProgress ");
                sb2.append(i2);
                BdpLogger.i("SCDownloadService", StringBuilderCache.release(sb2));
                SCDownloadService.this.onProgress(parcelDownloadData.a, i2, j2, j3);
            }

            @Override // com.bytedance.minigame.nativegame.download.SCDownloadManager.StarkDownloadListener
            public void onFailed(String errMsg, int i2, long j2, long j3) throws JSONException {
                Intrinsics.checkNotNullParameter(errMsg, "errMsg");
                SCDownloadService.this.onFailed(schemaInfo, orNull, str, parcelDownloadData.a, errMsg, i2, j2, j3, i);
            }
        });
    }

    public final void onFailed(SchemaInfo schemaInfo, MiniAppMetaInfo miniAppMetaInfo, String str, String str2, String str3, int i, long j, long j2, int i2) throws JSONException {
        C473750IbC.LJI(schemaInfo, miniAppMetaInfo, j2, i, i, j, j, str3, i2);
        this.downloadingGameList.remove(str);
        if (this.downloadingGameList.size() == 0) {
            BdpLogger.d("SCDownloadService", "StopSelf");
            stopSelf();
        }
    }

    public final void onSuccess(SchemaInfo schemaInfo, MiniAppMetaInfo miniAppMetaInfo, String str, String str2, int i, long j, String str3, String str4, String str5, long j2, int i2) throws JSONException {
        C473750IbC.LJI(schemaInfo, miniAppMetaInfo, j2, i, i, j, j, "success", i2);
        openWindow(miniAppMetaInfo, str3, str2, str4, str5, i2);
        this.downloadingGameList.remove(str);
        if (this.downloadingGameList.size() == 0) {
            BdpLogger.d("SCDownloadService", "StopSelf");
            stopSelf();
        }
    }
}
