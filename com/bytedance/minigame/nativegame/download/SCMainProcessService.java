package com.bytedance.minigame.nativegame.download;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.IBinder;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.lifecycle.ServiceLifecycleHook;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.miniapp.bdpservice.im.BdpImService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class SCMainProcessService extends Service {
    public static final Companion Companion = new Companion();

    public static final class Companion {
    }

    @Override // android.app.Service, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        com_bytedance_minigame_nativegame_download_SCMainProcessService_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(this, context);
    }

    public void com_bytedance_minigame_nativegame_download_SCMainProcessService__attachBaseContext$___twin___(Context context) {
        super.attachBaseContext(context);
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        return null;
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        ServiceLifecycleHook.onStartCommand(this, intent, i, i2);
        return com_bytedance_minigame_nativegame_download_SCMainProcessService_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(this, intent, i, i2);
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
    }

    public static void com_bytedance_minigame_nativegame_download_SCMainProcessService_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(SCMainProcessService sCMainProcessService, Context context) {
        if (!AppMonitor.INSTANCE.isAppBackground() && JatoBoostLancet.isEnable("serviceAttachBaseContext")) {
            PlayerJatoHelper.onStartService();
        }
        sCMainProcessService.com_bytedance_minigame_nativegame_download_SCMainProcessService__attachBaseContext$___twin___(context);
    }

    public int com_bytedance_minigame_nativegame_download_SCMainProcessService__onStartCommand$___twin___(Intent intent, int i, int i2) throws Resources.NotFoundException {
        if (intent == null) {
            stopSelf();
            return super.onStartCommand(intent, i, i2);
        }
        String stringExtra = intent.getStringExtra("open_schema");
        String stringExtra2 = intent.getStringExtra("appName");
        String stringExtra3 = intent.getStringExtra("imageUrl");
        if (stringExtra != null && stringExtra2 != null && stringExtra3 != null) {
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("showInnerPush: ");
                sb.append(stringExtra);
                BdpLogger.d("SCMainProcessService", StringBuilderCache.release(sb));
                BdpImService bdpImService = (BdpImService) BdpManager.getInst().getService(BdpImService.class);
                String string = getResources().getString(R.string.__res_0x7f115cff);
                Intrinsics.checkNotNullExpressionValue(string, "resources.getString(R.st…igame_uc_game_downloaded)");
                bdpImService.showImLocalInnerPush(stringExtra2, string, stringExtra3, stringExtra, "scgame");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.mi.nat.do.scm", "com_bytedance_minigame_nativegame_download_SCMainProcessService__onStartCommand$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("show im push error:");
                sb2.append(e.getMessage());
                BdpLogger.d("SCMainProcessService", StringBuilderCache.release(sb2));
            }
        }
        stopSelf();
        return super.onStartCommand(intent, i, i2);
    }

    public static int com_bytedance_minigame_nativegame_download_SCMainProcessService_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(SCMainProcessService sCMainProcessService, Intent intent, int i, int i2) throws Resources.NotFoundException {
        int iCom_bytedance_minigame_nativegame_download_SCMainProcessService__onStartCommand$___twin___ = sCMainProcessService.com_bytedance_minigame_nativegame_download_SCMainProcessService__onStartCommand$___twin___(intent, i, i2);
        if (ComplianceBusinessServiceImpl.LIZ().isNeedHookService(SCMainProcessService.class.getName())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(SCMainProcessService.class.getName());
            sb.append("： hook onStartCommand, return START_NOT_STICKY");
            ALog.i("KeepAliveLancet", StringBuilderCache.release(sb));
            return 2;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(SCMainProcessService.class.getName());
        sb2.append("： didn't hook onStartCommand");
        ALog.i("KeepAliveLancet", StringBuilderCache.release(sb2));
        return iCom_bytedance_minigame_nativegame_download_SCMainProcessService__onStartCommand$___twin___;
    }
}
