package com.minigame.merge.miniapp.game.directplay;

import X.C472780IZd;
import X.C482310Ip0;
import X.C484270IsA;
import X.C484670Iso;
import X.InterfaceC484260Is9;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Surface;
import androidx.lifecycle.Lifecycle;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.exit.ExitReason;
import com.bytedance.bdp.appbase.exit.ExitReasonService;
import com.bytedance.bdp.appbase.service.protocol.event.MpTimeLineReporterService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.serviceapi.hostimpl.devtool.BdpDevToolService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LaunchScheduler;
import com.bytedance.minigame.merge.app.miniapp.core.event.MiniGameEventBridge;
import com.bytedance.minigame.merge.appbase.history.BdpAppHistoryService;
import com.bytedance.minigame.merge.appbase.launchoption.contextservice.LaunchInfoService;
import com.bytedance.minigame.merge.appbase.service.protocol.gamegift.GameGiftService;
import com.bytedance.minigame.merge.appbase.service.protocol.subscribe.feed.SubscribeFeedService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.titlemenu.MenuDialogService;
import com.minigame.merge.miniapp.userrecord.AbsUserRecordContextService;
import com.minigame.merge.miniapphost.game.IUnityGameManagerService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.SafeBundle;
import com.tt.miniapp.broadcast.AppbrandBroadcastService;
import com.tt.miniapp.container.LaunchData;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS140S1200000_11;
import kotlin.jvm.internal.ALambdaS285S0300000_11;
import kotlin.jvm.internal.ALambdaS536S0200000_11;
import kotlin.jvm.internal.ALambdaS78S0210000_11;
import kotlin.jvm.internal.ALambdaS7S0600000_11;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.ALambdaS895S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class FeedDirectPlayCardService extends ContextService<C484670Iso> {
    public static final C484270IsA Companion = new Object() { // from class: X.0IsA
    };
    public Boolean a;
    public Boolean b;
    public Boolean c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean hasInitGameHealth;
    public boolean i;
    public boolean isFirstFrame;
    public boolean isSceneLoaded;
    public boolean j;
    public ExitReason k;
    public boolean l;
    public long launchDuration;

    /* renamed from: m, reason: collision with root package name */
    public JSONObject f8303m;
    public final Lazy n;
    public final Lazy o;
    public BdpTask p;

    public final boolean getEnterFromFeedDirectPlay() {
        return this.d;
    }

    public final JSONObject getPlayCardInfo() {
        return this.f8303m;
    }

    public final boolean isFirstEnterGame() {
        return this.e;
    }

    public final boolean isRestartWithActivity() {
        return this.l;
    }

    public final void exitActivity() {
        if (this.d) {
            getFeedGameEngineService().notifyExitToFeedFeedDirectPlay();
        }
        this.d = false;
    }

    public final InterfaceC484260Is9 getFeedGameEngineService() {
        return (InterfaceC484260Is9) this.o.getValue();
    }

    public final MiniGameActivityProxyHelper getGameActivityProxy() {
        return (MiniGameActivityProxyHelper) this.n.getValue();
    }

    public final void startCacheSpecialCrossProcessData() {
        BdpPool.runOnAsyncIfMain(new ALambdaS842S0100000_11(this, 397));
    }

    public final void generateAndUploadScreenShot() {
        BdpPool.execute(BdpTask.TaskType.IO, new ALambdaS78S0210000_11(this, (FeedDirectPlayCardService) false, (boolean) new ALambdaS895S0100000_11(this, 68), (Function1<? super Bitmap, Unit>) 1));
    }

    public final boolean interceptLifecycle() {
        if (this.d && this.k != ExitReason.OTHERS && this.h) {
            return true;
        }
        return false;
    }

    public final void unbindSurface() {
        BdpLogger.i("TAG", "call unbind surface");
        getFeedGameEngineService().unbindSurface();
    }

    public final boolean useLandscapeRotationAnimation() {
        if (this.c == null) {
            this.c = Boolean.valueOf(this.f8303m.optBoolean("use_landscape_rotation_animation"));
        }
        Boolean bool = this.c;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final boolean launchFromFeedAd() {
        boolean z;
        Boolean bool = this.b;
        if (bool != null) {
            return bool.booleanValue();
        }
        SafeBundle launchBundleData = ((LaunchScheduler) getAppContext().getService(LaunchScheduler.class)).getLaunchBundleData();
        if (launchBundleData != null) {
            z = launchBundleData.getBoolean("launch_from_feed_ad", Boolean.FALSE);
        } else {
            z = false;
        }
        this.b = Boolean.valueOf(z);
        return z;
    }

    public final boolean launchFromFeedDirectPlay() {
        Boolean boolValueOf;
        if (this.a == null) {
            SafeBundle launchBundleData = ((LaunchScheduler) getAppContext().getService(LaunchScheduler.class)).getLaunchBundleData();
            if (launchBundleData != null) {
                boolValueOf = Boolean.valueOf(launchBundleData.getBoolean("launch_from_feed_direct_play", Boolean.FALSE));
            } else {
                boolValueOf = null;
            }
            this.a = boolValueOf;
        }
        Boolean bool = this.a;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final void onActivityDestroy() {
        getAppContext().getService(AppbrandBroadcastService.class).onDestroy();
        getAppContext().getService(MpTimeLineReporterService.class).onDestroy();
        ((MenuDialogService) getAppContext().getService(MenuDialogService.class)).clearMenuDialog();
        BdpTask bdpTask = this.p;
        if (bdpTask != null) {
            try {
                BdpPool.cancelTask(bdpTask.taskId);
                this.p = null;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.m.gam.dir.fee51", "oacdes", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
        super.onDestroy();
        ConcurrentHashMap<String, Bundle> concurrentHashMap = FeedDirectPlayController.LIZ;
        Bundle bundle = FeedDirectPlayController.LIZ.get(getAppContext().e.getAppId());
        if (bundle != null) {
            bundle.putBoolean("enter_from_direct_play", this.d);
            bundle.putBoolean("first_enter_from_direct_play", this.e);
            bundle.putString("direct_play_card_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(this.f8303m));
            bundle.putBoolean("direct_play_in_mute_mode", this.g);
            bundle.putBoolean("direct_play_selected", this.h);
        }
    }

    public final void firstStartGame() {
        boolean zOptBoolean;
        if (!launchFromFeedDirectPlay()) {
            return;
        }
        if (!this.l) {
            this.launchDuration = System.currentTimeMillis() - this.launchDuration;
            MiniGameEventBridge miniGameEventBridge = MiniGameEventBridge.INSTANCE;
            String appId = getAppContext().e.getAppId();
            Bundle bundle = new Bundle();
            bundle.putString("mp_version", getAppContext().e.getVersion());
            miniGameEventBridge.dispatchEvent(appId, "on_first_paint", bundle);
        }
        this.isFirstFrame = true;
        int iOptInt = -1;
        try {
            String str = ((LaunchInfoService) getAppContext().getService(LaunchInfoService.class)).getColdLaunchOption().query;
            if (str != null) {
                iOptInt = new JSONObject(str).optInt("feed_game_scene", -1);
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.gam.dir.fee51", "autrsce", "org/json/JSONException", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("autoReportScene get launchOption query fail: ");
            sb.append(e);
            BdpLogger.e("FeedDirectPlayCardService", StringBuilderCache.release(sb));
        }
        JSONObject jSONObjectLIZ = C472780IZd.LIZ("tmg_feed_game_config");
        if (jSONObjectLIZ != null) {
            zOptBoolean = jSONObjectLIZ.optBoolean("auto_report_scene", false);
        } else {
            zOptBoolean = false;
        }
        if (((BdpDevToolService) BdpManager.getInst().getService(BdpDevToolService.class)).skipFeedPlayScene() || ((iOptInt == 0 && zOptBoolean) || launchFromFeedAd())) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("scene_id", 7001);
                notifyHostGameSceneEvent("mp_report_scene", jSONObject);
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.mi.me.m.gam.dir.fee51", "nofirfrae", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        if (launchFromFeedDirectPlay() && !this.i) {
            this.i = true;
            getFeedGameEngineService().preBootGame();
        }
        if (this.l) {
            setGameAudioPause(this.g);
        } else {
            setGameAudioPause(true);
        }
    }

    public final void resumeFromRestart() {
        Surface surface;
        if ((!getAppContext().e.isSCGame() || !((IUnityGameManagerService) getAppContext().getService(IUnityGameManagerService.class)).isNativeGame()) && this.l) {
            ConcurrentHashMap<String, Bundle> concurrentHashMap = FeedDirectPlayController.LIZ;
            Bundle bundle = FeedDirectPlayController.LIZ.get(getAppContext().e.getAppId());
            if (bundle != null && (surface = (Surface) bundle.getParcelable("feed_surface")) != null) {
                BdpLogger.i("FeedDirectPlayCardService", "bind surface after restart");
                bindSurface(surface, Integer.valueOf(bundle.getInt("feed_surface_width")), Integer.valueOf(bundle.getInt("feed_surface_height")), Integer.valueOf(bundle.getInt("feed_surface_x")), Integer.valueOf(bundle.getInt("feed_surface_y")));
            }
        }
    }

    public final void setGameMuteMode(boolean z) {
        this.g = z;
    }

    public final void recordExitReason(ExitReason reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.k = reason;
    }

    public final void notifyUpdateGradientColor(Bitmap bitmap) {
        String appId;
        if (launchFromFeedDirectPlay() && (appId = getAppContext().e.getAppId()) != null) {
            BdpPool.execute(BdpTask.TaskType.IO, new ALambdaS140S1200000_11(bitmap, appId, this, 14));
        }
    }

    public final void setGameAudioPause(boolean z) {
        if (!launchFromFeedDirectPlay()) {
            return;
        }
        if (z) {
            if (!this.f) {
                this.f = true;
                getFeedGameEngineService().muteAudio(true);
                return;
            }
            return;
        }
        if (!this.f) {
            return;
        }
        this.f = false;
        getFeedGameEngineService().muteAudio(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedDirectPlayCardService(C484670Iso context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.k = ExitReason.OTHERS;
        this.f8303m = new JSONObject();
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 395));
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS536S0200000_11(this, context, 83));
        ConcurrentHashMap<String, Bundle> concurrentHashMap = FeedDirectPlayController.LIZ;
        Bundle bundle = FeedDirectPlayController.LIZ.get(getAppContext().e.getAppId());
        if (bundle != null) {
            this.d = bundle.getBoolean("enter_from_direct_play", false);
            this.e = bundle.getBoolean("first_enter_from_direct_play", false);
            this.h = bundle.getBoolean("direct_play_selected", false);
            String string = bundle.getString("direct_play_card_info", "");
            this.g = bundle.getBoolean("direct_play_in_mute_mode", false);
            if (!TextUtils.isEmpty(string)) {
                try {
                    this.f8303m = new JSONObject(string);
                    ((SubscribeFeedService) getAppContext().getService(SubscribeFeedService.class)).preloadExitSubscribeDialog(this.f8303m);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.mi.me.m.gam.dir.fee51", "<i", "org/json/JSONException", ProfileManager.VERSION);
                }
            }
            this.k = ((ExitReasonService) getAppContext().getService(ExitReasonService.class)).getExitReason().getExitReason();
        }
    }

    public final void startLaunch(SchemaInfo schemaEntity, LaunchData launchData) {
        Intrinsics.checkNotNullParameter(schemaEntity, "schemaEntity");
        Intrinsics.checkNotNullParameter(launchData, "launchData");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#startLaunch launchId=");
        sb.append(launchData.routeId);
        sb.append(" isRecreate=");
        sb.append(launchData.getFromHistory());
        sb.append(" launchExtra=");
        sb.append(launchData.bundleData);
        sb.append(" schema=");
        sb.append(schemaEntity);
        BdpLogger.i("FeedDirectPlayCardService", StringBuilderCache.release(sb));
        BdpPool.runOnMainQuickly(new ALambdaS285S0300000_11(this, schemaEntity, launchData, 33));
    }

    public final void notifyHostGameSceneEvent(String event, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (jSONObject != null && launchFromFeedDirectPlay() && Intrinsics.areEqual(event, "mp_report_scene") && jSONObject.optInt("scene_id") == 7001) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("report_scene: 7001, isSceneLoaded=");
            sb.append(this.isSceneLoaded);
            BdpLogger.i("FeedDirectPlayCardService", StringBuilderCache.release(sb));
            if (this.isSceneLoaded) {
                return;
            }
            this.isSceneLoaded = true;
            if (!this.l) {
                MiniGameEventBridge.INSTANCE.dispatchEvent(getAppContext().e.getAppId(), "on_game_scene_finish", null);
                getFeedGameEngineService().changeEngineState(false);
                ((MiniAppStatusService) getAppContext().getService(MiniAppStatusService.class)).onHide();
                ((MiniAppStatusService) getAppContext().getService(MiniAppStatusService.class)).getForeBackgroundManager().LIZ();
            }
            BdpPool.execute(BdpTask.TaskType.IO, new ALambdaS78S0210000_11(this, (FeedDirectPlayCardService) true, (boolean) new ALambdaS895S0100000_11(this, 69), (Function1<? super Bitmap, Unit>) 1));
        }
    }

    public final void operateHostCommand(String command, Bundle bundle) {
        String string;
        Intrinsics.checkNotNullParameter(command, "command");
        try {
            if (bundle == null || (string = bundle.getString("params")) == null) {
                string = "";
            }
            JSONObject jSONObject = new JSONObject(string);
            int iHashCode = command.hashCode();
            if (iHashCode != -940344120) {
                if (iHashCode != 759364444) {
                    if (iHashCode == 1115671322 && command.equals("command_card_select_status")) {
                        boolean zOptBoolean = jSONObject.optBoolean("is_selected", false);
                        this.h = zOptBoolean;
                        if (!zOptBoolean) {
                            ((MiniAppStatusService) getAppContext().getService(MiniAppStatusService.class)).getForeBackgroundManager().LIZLLL();
                        } else {
                            ((MiniAppStatusService) getAppContext().getService(MiniAppStatusService.class)).getForeBackgroundManager().LIZ();
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onEventCallback: is_selected=");
                        sb.append(this.h);
                        BdpLogger.i("FeedDirectPlayCardService", StringBuilderCache.release(sb));
                        return;
                    }
                    return;
                }
                if (command.equals("command_mute_mode_status")) {
                    boolean zOptBoolean2 = jSONObject.optBoolean("current_mute_mode_status", false);
                    boolean zOptBoolean3 = jSONObject.optBoolean("need_change_audio_status", false);
                    setGameMuteMode(zOptBoolean2);
                    if (zOptBoolean3) {
                        setGameAudioPause(zOptBoolean2);
                        return;
                    }
                    return;
                }
                return;
            }
            if (command.equals("command_feed_direct_play_lifecycle")) {
                String strOptString = jSONObject.optString("event", "");
                boolean zOptBoolean4 = jSONObject.optBoolean("is_in_mute_mode", false);
                if (Intrinsics.areEqual(strOptString, "onResume")) {
                    if (launchFromFeedDirectPlay() && !this.j) {
                        this.j = true;
                        getFeedGameEngineService().realShowGame();
                    }
                    setGameAudioPause(zOptBoolean4);
                    if (interceptLifecycle()) {
                        return;
                    }
                    BdpLogger.i("FeedDirectPlayCardService", "host engine status: onResume");
                    BdpPool.runOnMain(new Runnable() { // from class: X.0Is7
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.getFeedGameEngineService().changeEngineState(true);
                            this.a.getAppContext().dispatchLifecycleEvent(Lifecycle.Event.ON_RESUME);
                            ((MiniAppStatusService) this.a.getAppContext().getService(MiniAppStatusService.class)).onShow();
                        }
                    });
                    return;
                }
                if (Intrinsics.areEqual(strOptString, "onPause")) {
                    BdpLogger.i("FeedDirectPlayCardService", "host engine status: onPause");
                    BdpPool.runOnMain(new Runnable() { // from class: X.0Is8
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.getFeedGameEngineService().changeEngineState(false);
                            this.a.getAppContext().dispatchLifecycleEvent(Lifecycle.Event.ON_STOP);
                            ((MiniAppStatusService) this.a.getAppContext().getService(MiniAppStatusService.class)).onHide();
                        }
                    });
                }
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.gam.dir.fee51", "opehoscom5", "org/json/JSONException", ProfileManager.VERSION);
        }
    }

    public final void onCreateContainerActivity(SchemaInfo schemaInfo, LaunchData launchData, boolean z) {
        Intrinsics.checkNotNullParameter(schemaInfo, "schemaInfo");
        Intrinsics.checkNotNullParameter(launchData, "launchData");
        ((LaunchScheduler) getAppContext().getService(LaunchScheduler.class)).updateLaunchBundleData(launchData.bundleData);
        getFeedGameEngineService().onCreateContainerActivity(z);
        if (z) {
            this.l = true;
            getFeedGameEngineService().startLaunch();
            return;
        }
        if (!this.e) {
            this.e = true;
            C482310Ip0.LJJ(getAppContext(), this.launchDuration, true, 0L, 0L);
            ((AbsUserRecordContextService) getAppContext().getService(AbsUserRecordContextService.class)).launchFromDirectPlay();
            ((BdpAppHistoryService) BdpManager.getInst().getService(BdpAppHistoryService.class)).addToRecentApps(getAppContext().e, getAppContext(), false);
        } else {
            ((AppbrandBroadcastService) getAppContext().getService(AppbrandBroadcastService.class)).onAppCreate();
            ((MpTimeLineReporterService) getAppContext().getService(MpTimeLineReporterService.class)).onAppCreate();
            setGameAudioPause(this.g);
        }
        if (!this.hasInitGameHealth) {
            ALambdaS842S0100000_11 aLambdaS842S0100000_11 = new ALambdaS842S0100000_11(this, 396);
            BdpTask.Builder builder = new BdpTask.Builder();
            builder.onOWN();
            builder.delayedMillis(5000L);
            builder.runnable(aLambdaS842S0100000_11);
            BdpTask bdpTaskBuild = builder.build();
            this.p = bdpTaskBuild;
            BdpPool.execute(bdpTaskBuild);
        }
        ((GameGiftService) getAppContext().getService(GameGiftService.class)).initFloatBall(null);
        try {
            String string = launchData.bundleData.getString("open_from_feed_direct_play", "");
            if (!TextUtils.isEmpty(string)) {
                this.d = true;
                this.f8303m = new JSONObject(string);
                ((SubscribeFeedService) getAppContext().getService(SubscribeFeedService.class)).preloadExitSubscribeDialog(this.f8303m);
                getFeedGameEngineService().notifyEnterFromFeedDirectPlay();
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.gam.dir.fee51", "occon4ac", "org/json/JSONException", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("hotLaunch exception: ");
            sb.append(e.getMessage());
            BdpLogger.i("FeedDirectPlayCardService", StringBuilderCache.release(sb));
        }
    }

    public final void bindSurface(Surface surface, Integer num, Integer num2, Integer num3, Integer num4) {
        BdpLogger.i("FeedDirectPlayCardService", "call bind surface");
        BdpPool.runOnMainQuickly(new ALambdaS7S0600000_11(this, surface, num, num2, num3, num4, 2));
    }
}
