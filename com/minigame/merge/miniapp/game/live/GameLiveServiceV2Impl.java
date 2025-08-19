package com.minigame.merge.miniapp.game.live;

import X.C0IU8;
import X.C0J0N;
import X.C472780IZd;
import X.C489010Izo;
import X.SharedPreferencesC490270J4k;
import X.SharedPreferencesEditorC490300J4n;
import android.app.Dialog;
import android.net.Uri;
import android.text.TextUtils;
import android.text.format.DateUtils;
import com.byted.mgl.merge.service.api.aweme.BdpAwemeService;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendOperateResult;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.appbase.network.BdpRequestHelper;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.route.contextservice.RouterService;
import com.bytedance.minigame.merge.appbase.route.contextservice.entity.OpenSchemaError;
import com.bytedance.scene.Scene;
import com.minigame.merge.miniapp.game.live.net.GameLiveRequester;
import com.minigame.merge.miniapp.settings.keys.GameSettings;
import com.minigame.merge.miniapp.titlemenu.BdpMenuItem;
import com.minigame.merge.miniapp.titlemenu.view.MenuItemStyle;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS424S0000000_11;
import kotlin.jvm.internal.ALambdaS104S0201000_11;
import kotlin.jvm.internal.ALambdaS587S0200000_11;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.ALambdaS94S0100100_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class GameLiveServiceV2Impl extends IGameLiveServiceV2 {
    public static final C489010Izo Companion = new Object() { // from class: X.0Izo
    };
    public volatile int curGuideFrom;
    public C0J0N gameLiveMenuItem;
    public final Lazy gameLiveStrategy$delegate;
    public boolean hasGuidePanelShown;
    public volatile boolean isGuidePanelShowing;
    public boolean isRegistered;
    public final Lazy shouldUseNewGameLiveService$delegate;

    @Override // com.minigame.merge.miniapp.game.live.IGameLiveServiceV2
    public boolean shouldUseNewGameLiveService() {
        return getShouldUseNewGameLiveService();
    }

    private final int getGameLiveStrategy() {
        return ((Number) this.gameLiveStrategy$delegate.getValue()).intValue();
    }

    private final boolean getShouldUseNewGameLiveService() {
        return ((Boolean) this.shouldUseNewGameLiveService$delegate.getValue()).booleanValue();
    }

    public final JSONObject getGameLiveOptConfig() {
        return C472780IZd.LIZIZ(GameSettings.MGL_GAME_LIVE_OPT_CONFIG.toString());
    }

    public final void clearDailyFirstStart() {
        SharedPreferencesC490270J4k sharedPreferencesC490270J4kLIZJ = SharedPreferencesC490270J4k.LIZJ(getAppContext().getApplicationContext(), "sp_game_live_frequency");
        if (sharedPreferencesC490270J4kLIZJ == null) {
            return;
        }
        SharedPreferencesEditorC490300J4n sharedPreferencesEditorC490300J4n = (SharedPreferencesEditorC490300J4n) sharedPreferencesC490270J4kLIZJ.edit();
        sharedPreferencesEditorC490300J4n.remove("sp_game_live_last_start_time");
        sharedPreferencesEditorC490300J4n.apply();
    }

    public final void registerGameLiveGuidePanelCloseEvent() {
        ((BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class)).handlePageEventListenerInMainProcess("closeGameLiveGuideDialog", true, new BdpAwemeService.JsEventCallback() { // from class: com.minigame.merge.miniapp.game.live.GameLiveServiceV2Impl.registerGameLiveGuidePanelCloseEvent.1
            @Override // com.byted.mgl.merge.service.api.aweme.BdpAwemeService.JsEventCallback
            public final void onReceiveJsEvent(String str, JSONObject jSONObject) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("game live guide panel lynx jsb, event=");
                sb.append(str);
                sb.append(", params=");
                sb.append(jSONObject);
                BdpLogger.d("GameLiveServiceV2Impl", StringBuilderCache.release(sb));
                if (GameLiveServiceV2Impl.this.curGuideFrom != 1) {
                    return;
                }
                String strOptString = jSONObject.optString("close_type");
                if (!TextUtils.isEmpty(strOptString) && !Intrinsics.areEqual(strOptString, "jump")) {
                    new GameLiveRequester(GameLiveServiceV2Impl.this.getAppContext()).LIZIZ().map(AFLambdaS424S0000000_11.get$arr$(142)).start();
                }
                GameLiveServiceV2Impl.this.isGuidePanelShowing = false;
                GameLiveServiceV2Impl.this.unRegisterGameLiveGuidePanelEvent();
            }
        });
    }

    public final void registerGameLiveGuidePanelStartEvent() {
        if (this.isRegistered) {
            return;
        }
        this.isRegistered = true;
        ((BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class)).handlePageEventListenerInMainProcess("startGameLive", true, new BdpAwemeService.JsEventCallback() { // from class: X.0Izl
            @Override // com.byted.mgl.merge.service.api.aweme.BdpAwemeService.JsEventCallback
            public final void onReceiveJsEvent(String str, JSONObject jSONObject) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("game live guide panel lynx jsb, event=");
                sb.append(str);
                sb.append(", params=");
                sb.append(jSONObject);
                BdpLogger.d("GameLiveServiceV2Impl", StringBuilderCache.release(sb));
                String strOptString = jSONObject.optString("schema");
                String strOptString2 = jSONObject.optString("mp_id");
                if (!TextUtils.isEmpty(strOptString)) {
                    if (!TextUtils.equals(strOptString2, this.LIZ.getAppContext().getAppInfo().getAppId())) {
                        return;
                    }
                    RouterService routerService = (RouterService) this.LIZ.getAppContext().getService(RouterService.class);
                    Uri uri = Uri.parse(strOptString);
                    Intrinsics.checkNotNullExpressionValue(uri, "parse(schema)");
                    routerService.openSchema(new RouterService.OpenSchemaEntity(uri, false, false, false, false, false, LivePhotoEditExperiments.DEFAULT), new ExtendOperateListener<OpenSchemaError>() { // from class: X.0Izm
                        @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener
                        public final void onSuccess() {
                            BdpLogger.i("GameLiveServiceV2Impl", "start game live success");
                        }

                        @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener
                        public final void onCommonError(ExtendOperateResult<OpenSchemaError> operateResult) {
                            Intrinsics.checkNotNullParameter(operateResult, "operateResult");
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("start game live common failed, err=");
                            sb2.append(operateResult);
                            BdpLogger.i("GameLiveServiceV2Impl", StringBuilderCache.release(sb2));
                        }

                        @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener
                        public final void onBusinessError(Enum failType, ExtendOperateResult operateResult) {
                            Intrinsics.checkNotNullParameter(failType, "failType");
                            Intrinsics.checkNotNullParameter(operateResult, "operateResult");
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("start game live business failed, err=");
                            sb2.append(failType);
                            BdpLogger.i("GameLiveServiceV2Impl", StringBuilderCache.release(sb2));
                        }
                    });
                    return;
                }
                BdpLogger.e("GameLiveServiceV2Impl", "start game live failed, schema is empty");
            }
        });
    }

    public final void unRegisterGameLiveGuidePanelEvent() {
        ((BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class)).handlePageEventListenerInMainProcess("closeGameLiveGuideDialog", false, new BdpAwemeService.JsEventCallback() { // from class: X.0Izn
            @Override // com.byted.mgl.merge.service.api.aweme.BdpAwemeService.JsEventCallback
            public final void onReceiveJsEvent(String str, JSONObject jSONObject) {
                BdpLogger.i("GameLiveServiceV2Impl", "unRegisterGameLiveGuidePanelCloseEvent");
            }
        });
    }

    private final boolean checkFeaturePermission() {
        JSONObject gameLiveOptConfig = getGameLiveOptConfig();
        if (gameLiveOptConfig == null) {
            gameLiveOptConfig = new JSONObject();
        }
        List<String> listOptListString = BdpRequestHelper.optListString(gameLiveOptConfig, "disable_menu_live_item_list");
        if (listOptListString == null) {
            listOptListString = CollectionsKt__CollectionsKt.emptyList();
        }
        return !CollectionsKt___CollectionsKt.contains(listOptListString, getAppContext().getAppInfo().getAppId());
    }

    @Override // com.minigame.merge.miniapp.game.live.IGameLiveServiceV2
    public void onFirstPaint() {
        if (!isDailyFirstStart() || !checkFeaturePermission() || !checkScenePermission()) {
            return;
        }
        checkShowPanelServerPermission(ProfileManager.VERSION).map(new ALambdaS94S0100100_11(System.currentTimeMillis(), this, 5)).start();
    }

    private final boolean checkScenePermission() {
        JSONObject gameLiveOptConfig = getGameLiveOptConfig();
        if (gameLiveOptConfig == null) {
            gameLiveOptConfig = new JSONObject();
        }
        List<String> listOptListString = BdpRequestHelper.optListString(gameLiveOptConfig, "enable_guide_panel_scene_list");
        if (listOptListString == null) {
            listOptListString = CollectionsKt__CollectionsKt.emptyList();
        }
        String scene = getAppContext().getAppInfo().getScene();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkScenePermission: curScene=");
        sb.append(scene);
        sb.append(", list=");
        sb.append(listOptListString);
        BdpLogger.d("GameLiveServiceV2Impl", StringBuilderCache.release(sb));
        return listOptListString.contains(scene);
    }

    private final boolean isDailyFirstStart() {
        Boolean boolValueOf;
        JSONObject gameLiveOptConfig = getGameLiveOptConfig();
        if (gameLiveOptConfig != null) {
            boolValueOf = Boolean.valueOf(gameLiveOptConfig.optBoolean("should_check_daily_first_start", true));
        } else {
            boolValueOf = null;
        }
        if (Intrinsics.areEqual(boolValueOf, Boolean.FALSE)) {
            return true;
        }
        SharedPreferencesC490270J4k sharedPreferencesC490270J4kLIZJ = SharedPreferencesC490270J4k.LIZJ(getAppContext().getApplicationContext(), "sp_game_live_frequency");
        if (sharedPreferencesC490270J4kLIZJ == null) {
            BdpLogger.d("GameLiveServiceV2Impl", "get sp is null");
            return true;
        }
        if (DateUtils.isToday(sharedPreferencesC490270J4kLIZJ.getLong("sp_game_live_last_start_time", 0L))) {
            return false;
        }
        SharedPreferencesEditorC490300J4n sharedPreferencesEditorC490300J4n = (SharedPreferencesEditorC490300J4n) sharedPreferencesC490270J4kLIZJ.edit();
        sharedPreferencesEditorC490300J4n.putLong("sp_game_live_last_start_time", System.currentTimeMillis());
        sharedPreferencesEditorC490300J4n.apply();
        return true;
    }

    private final String appendCommonParams() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        IAppInfo appInfo = getAppContext().getAppInfo();
        String appId = appInfo.getAppId();
        if (appId == null) {
            appId = "";
        }
        linkedHashMap.put("mp_id", appId);
        linkedHashMap.put("mp_name", appInfo.getAppName());
        linkedHashMap.put(Scene.SCENE_SERVICE, appInfo.getScene());
        linkedHashMap.put("launch_from", appInfo.getLaunchFrom());
        linkedHashMap.put("location", appInfo.getLocation());
        StringBuilder sb = new StringBuilder();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append('&');
            sb2.append((String) entry.getKey());
            sb2.append('=');
            sb2.append((String) entry.getValue());
            sb.append(StringBuilderCache.release(sb2));
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "sb.toString()");
        return string;
    }

    private final Chain<NetResult<C0IU8>> checkShowPanelServerPermission(String str) {
        return new GameLiveRequester(getAppContext()).LIZ(str, String.valueOf(getGameLiveStrategy()));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GameLiveServiceV2Impl(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.shouldUseNewGameLiveService$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 412));
        this.gameLiveStrategy$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 410));
    }

    public final String getGameLiveGuidePanelLynxUrl(int i) {
        String strOptString;
        String str;
        JSONObject gameLiveOptConfig = getGameLiveOptConfig();
        if (gameLiveOptConfig != null) {
            strOptString = gameLiveOptConfig.optString("guide_panel_lynx_url");
        } else {
            strOptString = null;
        }
        if (i != 1) {
            if (i != 3) {
                str = "in_game";
            } else {
                str = "mp_more";
            }
        } else {
            str = "recommend";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strOptString);
        sb.append(appendCommonParams());
        sb.append("&popup_from=");
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    @Override // com.minigame.merge.miniapp.game.live.IGameLiveServiceV2
    public void showGameLiveGuidePanel(Function1<? super Integer, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!checkFeaturePermission()) {
            callback.invoke(2);
        } else if (!checkScenePermission()) {
            callback.invoke(3);
        } else {
            checkShowPanelServerPermission("2").map(new ALambdaS587S0200000_11(this, (GameLiveServiceV2Impl) callback, (Function1<? super Integer, Unit>) 162)).start();
        }
    }

    public final void doShowGameLiveGuidePanel(int i, Function1<? super Integer, Unit> function1) {
        if (this.isGuidePanelShowing && function1 != null) {
            function1.invoke(1);
        }
        BdpPool.runOnMain(new ALambdaS104S0201000_11(i, (int) this, (GameLiveServiceV2Impl) function1, (Function1<? super Integer, Unit>) 3));
    }

    @Override // com.minigame.merge.miniapp.game.live.IGameLiveServiceV2
    public BdpMenuItem<BdpAppContext> getMenuItem(Dialog dialog, MenuItemStyle style) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        Intrinsics.checkNotNullParameter(style, "style");
        if (checkFeaturePermission() && checkScenePermission()) {
            C0J0N c0j0n = this.gameLiveMenuItem;
            if (c0j0n != null) {
                return c0j0n;
            }
            C0J0N c0j0n2 = new C0J0N(this, style, dialog);
            this.gameLiveMenuItem = c0j0n2;
            return c0j0n2;
        }
        return null;
    }
}
