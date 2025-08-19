package com.ss.android.ugc.aweme.tile;

import X.C997103oM;
import Y.AConsumerS128S0100000_41;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.IBinder;
import android.os.SystemClock;
import android.service.quicksettings.Tile;
import android.service.quicksettings.TileService;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.legacy.api.tile.ITileService;
import com.bytedance.android.ug.legacy.tile.TileServiceImpl;
import com.bytedance.article.common.monitor.stack.ExceptionMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.framwork.core.monitor.MonitorUtils;
import com.bytedance.helios.statichook.lifecycle.ServiceLifecycleHook;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.app.service.DeepLinkServiceImpl;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes49.dex */
public final class PublishTileService extends TileService {
    public volatile boolean a;

    @Override // android.service.quicksettings.TileService
    public final void onStartListening() {
        super.onStartListening();
        Tile qsTile = getQsTile();
        if (qsTile != null) {
            qsTile.setState(2);
            qsTile.setLabel(getString(R.string.__res_0x7f11006d));
            qsTile.updateTile();
        }
        ITileService iTileServiceLJIIIZ = TileServiceImpl.LJIIIZ();
        if (iTileServiceLJIIIZ != null) {
            iTileServiceLJIIIZ.LJIIIIZZ();
        }
    }

    @Override // android.service.quicksettings.TileService
    public final void onTileAdded() {
        super.onTileAdded();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("features", "record_video");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("add_to_notificationbar", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.tile.PublishTileService", "com.ss.android.ugc.aweme.tile.PublishTileService", "onTileAdded", "()V", "0");
    }

    @Override // android.service.quicksettings.TileService
    public final void onTileRemoved() {
        super.onTileRemoved();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("features", "record_video");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("delete_from_notificationbar", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.tile.PublishTileService", "com.ss.android.ugc.aweme.tile.PublishTileService", "onTileRemoved", "()V", "0");
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        long jUptimeMillis = SystemClock.uptimeMillis() - C997103oM.LIZ.LJJI;
        if (jUptimeMillis <= 1000) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("time", jUptimeMillis);
            eventMapBuilderNewBuilder.appendParam("features", "record_video");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("active_in_notificationbar", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.tile.PublishTileService", "com.ss.android.ugc.aweme.tile.PublishTileService", "onCreate", "()V", "0");
        }
        Tile qsTile = getQsTile();
        if (qsTile != null) {
            qsTile.setState(2);
            qsTile.setLabel(getString(R.string.__res_0x7f11006d));
            qsTile.updateTile();
        }
    }

    @Override // android.service.quicksettings.TileService
    public final void onClick() {
        String str;
        super.onClick();
        int appId = AppContextManager.INSTANCE.getAppId();
        if (appId <= 0) {
            appId = 1128;
        }
        StringBuilder sb = new StringBuilder("&gd_label=publish_");
        ITileService iTileServiceLJIIIZ = TileServiceImpl.LJIIIZ();
        String strLJII = null;
        if (iTileServiceLJIIIZ != null) {
            iTileServiceLJIIIZ.LIZLLL();
            str = "click_schema_lhft_51371450a";
        } else {
            str = null;
        }
        sb.append(str);
        String string = sb.toString();
        ITileService iTileServiceLJIIIZ2 = TileServiceImpl.LJIIIZ();
        if (iTileServiceLJIIIZ2 != null) {
            strLJII = iTileServiceLJIIIZ2.LJII();
        }
        String str2 = "snssdk" + appId + ':' + strLJII + string;
        AppMonitor appMonitor = AppMonitor.INSTANCE;
        if (!appMonitor.isAppBackground()) {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setClass(this, DeepLinkServiceImpl.LIZ().DeepLinkHandlerActivity_class());
            intent.putExtra("from_tile_service", true);
            intent.addFlags(268435456);
            intent.setData(Uri.parse(str2));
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
        intent2.setData(Uri.parse(str2));
        try {
            intent2.addFlags(268435456);
            intent2.putExtra("from_tile_service", true);
            if (Build.VERSION.SDK_INT >= 34) {
                startActivityAndCollapse(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity(this, 0, intent2, 67108864));
            } else {
                startActivityAndCollapse(intent2);
            }
            this.a = false;
            appMonitor.getActivityResumedOb().subscribe(new AConsumerS128S0100000_41((Function1) new Function1<Activity, Unit>() { // from class: com.ss.android.ugc.aweme.tile.PublishTileService.onClick.1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Activity activity) {
                    if (activity instanceof AppMonitor.IHomeActivity) {
                        PublishTileService.this.a = true;
                    }
                    return Unit.INSTANCE;
                }
            }, 61));
            Task.delay(2500L).continueWithTask(new Continuation() { // from class: X.0xZf
                @Override // bolts.Continuation
                public final Object then(Task task) throws JSONException {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("start_status", this.a.a ? 1 : 0);
                    MonitorUtils.monitorEvent("tile_service_open", jSONObject, null, null);
                    return task;
                }
            }, Task.UI_THREAD_EXECUTOR);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.til.pub17", "ocl", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            ExceptionMonitor.ensureNotReachHere(e);
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("features", "record_video");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_notificationbar", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.tile.PublishTileService", "com.ss.android.ugc.aweme.tile.PublishTileService", "onClick", "()V", "0");
        ITileService iTileServiceLJIIIZ3 = TileServiceImpl.LJIIIZ();
        if (iTileServiceLJIIIZ3 != null) {
            iTileServiceLJIIIZ3.LJI();
        }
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
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.til.pub17", "obi", "java/lang/Throwable", ProfileManager.VERSION);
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
        int iOnStartCommand = super.onStartCommand(intent, i, i2);
        if (ComplianceBusinessServiceImpl.LIZ().isNeedHookService(PublishTileService.class.getName())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(PublishTileService.class.getName());
            sb.append("： hook onStartCommand, return START_NOT_STICKY");
            ALog.i("KeepAliveLancet", StringBuilderCache.release(sb));
            return 2;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(PublishTileService.class.getName());
        sb2.append("： didn't hook onStartCommand");
        ALog.i("KeepAliveLancet", StringBuilderCache.release(sb2));
        return iOnStartCommand;
    }
}
