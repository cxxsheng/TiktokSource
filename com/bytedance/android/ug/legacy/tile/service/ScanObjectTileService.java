package com.bytedance.android.ug.legacy.tile.service;

import X.C14LL;
import X.C1918710zv8;
import X.C1918850zvM;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.IBinder;
import android.service.quicksettings.Tile;
import android.service.quicksettings.TileService;
import com.GlobalProxyLancet;
import com.bytedance.article.common.monitor.stack.ExceptionMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.lifecycle.ServiceLifecycleHook;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.service.DeepLinkServiceImpl;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import kotlin.Result;
import kotlin.ResultKt;

/* loaded from: classes49.dex */
public final class ScanObjectTileService extends TileService {
    @Override // android.service.quicksettings.TileService
    public final void onStopListening() {
        super.onStopListening();
    }

    @Override // android.service.quicksettings.TileService
    public final void onTileAdded() {
        super.onTileAdded();
    }

    @Override // android.service.quicksettings.TileService
    public final void onTileRemoved() {
        super.onTileRemoved();
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        Tile qsTile = getQsTile();
        if (qsTile != null) {
            qsTile.setState(2);
            qsTile.setLabel(getString(R.string.__res_0x7f11008f));
            qsTile.updateTile();
        }
    }

    @Override // android.service.quicksettings.TileService
    public final void onStartListening() {
        super.onStartListening();
        Tile qsTile = getQsTile();
        if (qsTile != null) {
            qsTile.setState(2);
            qsTile.setLabel(getString(R.string.__res_0x7f11008f));
            qsTile.updateTile();
        }
        ALog.i("TileManager", "ScanObjectTileService onStartListening");
        C14LL.LIZLLL("scan_object");
    }

    @Override // android.service.quicksettings.TileService
    public final void onClick() {
        String str;
        super.onClick();
        int appId = AppContextManager.INSTANCE.getAppId();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("&gd_label=scan_object_");
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        sb.append("click_schema_lhft_51371450a");
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("snssdk");
        sb2.append(appId);
        sb2.append(':');
        C1918710zv8 c1918710zv8LIZ = C1918850zvM.LIZ();
        if ((c1918710zv8LIZ == null || (str = c1918710zv8LIZ.LIZIZ) == null) && (str = C1918850zvM.LIZ.LIZIZ) == null) {
            str = "";
        }
        sb2.append(str);
        sb2.append(strRelease);
        String strRelease2 = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("ScanObjectTileService onClick schema = ");
        sb3.append(strRelease2);
        ALog.i("TileManager", StringBuilderCache.release(sb3));
        if (!AppMonitor.INSTANCE.isAppBackground()) {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setClass(this, DeepLinkServiceImpl.LIZ().DeepLinkHandlerActivity_class());
            intent.setData(Uri.parse(strRelease2));
            intent.addFlags(268435456);
            if (Build.VERSION.SDK_INT >= 34) {
                startActivityAndCollapse(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity(this, 0, intent, 67108864));
                return;
            } else {
                startActivityAndCollapse(intent);
                return;
            }
        }
        Intent intent2 = new Intent("android.intent.action.VIEW");
        intent2.setClass(this, DeepLinkServiceImpl.LIZ().DeepLinkHandlerActivity_class());
        intent2.setData(Uri.parse(strRelease2));
        try {
            intent2.addFlags(268435456);
            if (Build.VERSION.SDK_INT >= 34) {
                startActivityAndCollapse(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity(this, 0, intent2, 67108864));
            } else {
                startActivityAndCollapse(intent2);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ug.leg.til.se.ScanObjectTileService", "ocl", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            ExceptionMonitor.ensureNotReachHere(e);
        }
        C14LL.LIZJ("scan_object");
    }

    @Override // android.app.Service, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        if (!AppMonitor.INSTANCE.isAppBackground() && JatoBoostLancet.isEnable("serviceAttachBaseContext")) {
            PlayerJatoHelper.onStartService();
        }
        super.attachBaseContext(context);
    }

    @Override // android.service.quicksettings.TileService, android.app.Service
    public final IBinder onBind(Intent intent) {
        Object objCreateFailure;
        try {
            objCreateFailure = super.onBind(intent);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ug.leg.til.se.ScanObjectTileService", "obi", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        return (IBinder) objCreateFailure;
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        ServiceLifecycleHook.onStartCommand(this, intent, i, i2);
        if (ComplianceBusinessServiceImpl.LIZ().isNeedHookService(ScanObjectTileService.class.getName())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(ScanObjectTileService.class.getName());
            sb.append("： hook onStartCommand, return START_NOT_STICKY");
            ALog.i("KeepAliveLancet", StringBuilderCache.release(sb));
            return 2;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(ScanObjectTileService.class.getName());
        sb2.append("： didn't hook onStartCommand");
        ALog.i("KeepAliveLancet", StringBuilderCache.release(sb2));
        return 2;
    }
}
