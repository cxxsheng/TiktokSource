package com.ss.android.ugc.aweme.tile;

import X.C997103oM;
import Y.AConsumerS123S0100000_36;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.SystemClock;
import android.service.quicksettings.Tile;
import android.service.quicksettings.TileService;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.article.common.monitor.stack.ExceptionMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.framwork.core.monitor.MonitorUtils;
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
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes49.dex */
public final class HotVideoTileService extends TileService {
    public volatile boolean a;

    @Override // android.service.quicksettings.TileService
    public final void onStartListening() {
        super.onStartListening();
        Tile qsTile = getQsTile();
        if (qsTile != null) {
            qsTile.setState(1);
            qsTile.setLabel(getString(R.string.__res_0x7f112293));
            qsTile.updateTile();
        }
    }

    @Override // android.service.quicksettings.TileService
    public final void onTileAdded() {
        super.onTileAdded();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("features", "watch_video");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("add_to_notificationbar", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.tile.HotVideoTileService", "com.ss.android.ugc.aweme.tile.HotVideoTileService", "onTileAdded", "()V", "0");
    }

    @Override // android.service.quicksettings.TileService
    public final void onTileRemoved() {
        super.onTileRemoved();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("features", "watch_video");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("delete_from_notificationbar", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.tile.HotVideoTileService", "com.ss.android.ugc.aweme.tile.HotVideoTileService", "onTileRemoved", "()V", "0");
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        long jUptimeMillis = SystemClock.uptimeMillis() - C997103oM.LIZ.LJJI;
        if (jUptimeMillis <= 1000) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("time", jUptimeMillis);
            eventMapBuilderNewBuilder.appendParam("features", "watch_video");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("active_in_notificationbar", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.tile.HotVideoTileService", "com.ss.android.ugc.aweme.tile.HotVideoTileService", "onCreate", "()V", "0");
        }
        Tile qsTile = getQsTile();
        if (qsTile != null) {
            qsTile.setState(1);
            qsTile.setLabel(getString(R.string.__res_0x7f112293));
            qsTile.updateTile();
        }
    }

    @Override // android.service.quicksettings.TileService
    public final void onClick() {
        super.onClick();
        AppMonitor appMonitor = AppMonitor.INSTANCE;
        if (!appMonitor.isAppBackground()) {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setClass(this, DeepLinkServiceImpl.LIZ().DeepLinkHandlerActivity_class());
            intent.putExtra("from_tile_service", true);
            intent.addFlags(268435456);
            if (Build.VERSION.SDK_INT >= 34) {
                startActivityAndCollapse(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity(this, 0, intent, 67108864));
                return;
            } else {
                startActivityAndCollapse(intent);
                return;
            }
        }
        int appId = AppContextManager.INSTANCE.getAppId();
        if (appId <= 0) {
            appId = 1128;
        }
        Intent intent2 = new Intent("android.intent.action.VIEW");
        intent2.setClass(this, DeepLinkServiceImpl.LIZ().DeepLinkHandlerActivity_class());
        intent2.setData(Uri.parse("snssdk" + appId + "://feed?tab=1"));
        try {
            intent2.addFlags(268435456);
            intent2.putExtra("from_tile_service", true);
            if (Build.VERSION.SDK_INT >= 34) {
                startActivityAndCollapse(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity(this, 0, intent2, 67108864));
            } else {
                startActivityAndCollapse(intent2);
            }
            this.a = false;
            appMonitor.getActivityResumedOb().subscribe(new AConsumerS123S0100000_36((Function1) new Function1<Activity, Unit>() { // from class: com.ss.android.ugc.aweme.tile.HotVideoTileService.onClick.1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Activity activity) {
                    if (activity instanceof AppMonitor.IHomeActivity) {
                        HotVideoTileService.this.a = true;
                    }
                    return Unit.INSTANCE;
                }
            }, 89));
            Task.delay(2500L).continueWithTask(new Continuation() { // from class: X.0xZg
                @Override // bolts.Continuation
                public final Object then(Task task) throws JSONException {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("start_status", this.a.a ? 1 : 0);
                    MonitorUtils.monitorEvent("tile_service_open", jSONObject, null, null);
                    return task;
                }
            }, Task.UI_THREAD_EXECUTOR);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.til.hot46", "ocl", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            ExceptionMonitor.ensureNotReachHere(e);
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("features", "watch_video");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_notificationbar", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.tile.HotVideoTileService", "com.ss.android.ugc.aweme.tile.HotVideoTileService", "onClick", "()V", "0");
    }

    @Override // android.app.Service, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        if (!AppMonitor.INSTANCE.isAppBackground() && JatoBoostLancet.isEnable("serviceAttachBaseContext")) {
            PlayerJatoHelper.onStartService();
        }
        super.attachBaseContext(context);
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        int iOnStartCommand = super.onStartCommand(intent, i, i2);
        if (ComplianceBusinessServiceImpl.LIZ().isNeedHookService(HotVideoTileService.class.getName())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(HotVideoTileService.class.getName());
            sb.append("： hook onStartCommand, return START_NOT_STICKY");
            ALog.i("KeepAliveLancet", StringBuilderCache.release(sb));
            return 2;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(HotVideoTileService.class.getName());
        sb2.append("： didn't hook onStartCommand");
        ALog.i("KeepAliveLancet", StringBuilderCache.release(sb2));
        return iOnStartCommand;
    }
}
