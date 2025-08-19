package com.bytedance.minigame.merge.cpapi.impl.handler.scene;

import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntimeBase;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.exit.ExitReason;
import com.bytedance.bdp.appbase.ui.contextservice.BasicUiService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LaunchScheduler;
import com.bytedance.minigame.merge.appbase.sc.IBdpScGameService;
import com.bytedance.minigame.merge.appbase.util.ResUtils;
import com.bytedance.minigame.merge.cpapi.impl.handler.scene.AbsOperateSceneApiHandler;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.scene.Scene;
import com.minigame.merge.miniapp.game.directplay.FeedDirectPlayCardService;
import com.minigame.merge.miniapp.livecast.MiniGameLiveCastService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS12S2400000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class OperateSceneApiHandler extends AbsOperateSceneApiHandler {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OperateSceneApiHandler(IApiRuntime currentApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(currentApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(currentApiRuntime, "currentApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // com.bytedance.minigame.merge.cpapi.impl.handler.scene.AbsOperateSceneApiHandler
    public void handleApi(AbsOperateSceneApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) throws JSONException {
        long j;
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        IApiRuntimeBase currentApiRuntime = getCurrentApiRuntime();
        Intrinsics.checkNotNull(currentApiRuntime, "null cannot be cast to non-null type com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime");
        BdpAppContext appContext = ((IApiRuntime) currentApiRuntime).getAppContext();
        String scene = paramParser.getScene();
        JSONObject params = paramParser.getParams();
        if (appContext != null) {
            IAppInfo appInfo = appContext.getAppInfo();
            params.put("_param_for_special", "micro_game");
            params.put("mp_id", appInfo.getAppId());
            params.put("mp_name", appInfo.getAppName());
            params.put("launch_from", appInfo.getLaunchFrom());
            params.put("location", appInfo.getLocation());
            params.put(Scene.SCENE_SERVICE, appInfo.getScene());
        }
        String apiName = apiInvokeInfo.getApiName();
        feedDirectNativeGameExitReason(appContext, apiName, false);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("api: ");
        sb.append(apiName);
        sb.append(" scene: ");
        sb.append(scene);
        sb.append(" params: ");
        sb.append(params);
        BdpLogger.d("OperateSceneApiHandler", StringBuilderCache.release(sb));
        if (((MiniGameLiveCastService) appContext.getService(MiniGameLiveCastService.class)).isLiveAnchor()) {
            AbsAsyncApiHandler.callbackFail$default(this, "disable in anchor living", 0, 2, null);
            if (!paramParser.isCheckScene()) {
                BasicUiService basicUiService = (BasicUiService) appContext.getService(BasicUiService.class);
                String string = ResUtils.getString(R.string.__res_0x7f115b82);
                Intrinsics.checkNotNullExpressionValue(string, "getString(R.string.micro…isable_navigate_to_scene)");
                basicUiService.showToast(string);
                return;
            }
            return;
        }
        final ALambdaS12S2400000_11 aLambdaS12S2400000_11 = new ALambdaS12S2400000_11(apiName, scene, params, paramParser, this, appContext, 0);
        if (needOperateSceneInLandscapeDirectPlay(appContext, apiName, scene)) {
            BdpLogger.d("OperateSceneApiHandler", "operate scene in landscape directPlay");
            ((LaunchScheduler) appContext.getService(LaunchScheduler.class)).tryFinishApp(100, ExitReason.FEED_GAME, "navigate to sidebar");
            j = 550;
        } else {
            j = 0;
        }
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "OperateSceneApiHandler_handleApi");
        transmitHandler.postDelayed(new Runnable(aLambdaS12S2400000_11) { // from class: com.bytedance.minigame.merge.cpapi.impl.handler.scene.OperateSceneApiHandler$sam$java_lang_Runnable$0
            public CallbackRunnable _d_p;
            public final /* synthetic */ Function0 function;

            {
                Intrinsics.checkNotNullParameter(aLambdaS12S2400000_11, "function");
                this.function = aLambdaS12S2400000_11;
            }

            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.function.invoke();
            }
        }, j);
    }

    private final boolean needOperateSceneInLandscapeDirectPlay(BdpAppContext bdpAppContext, String str, String str2) {
        FeedDirectPlayCardService feedDirectPlayCardService = (FeedDirectPlayCardService) bdpAppContext.getService(FeedDirectPlayCardService.class);
        if (Intrinsics.areEqual(str, "navigateToScene") && Intrinsics.areEqual(str2, "sidebar") && feedDirectPlayCardService.getEnterFromFeedDirectPlay() && bdpAppContext.getAppInfo().isLandScape()) {
            return true;
        }
        return false;
    }

    public final void feedDirectNativeGameExitReason(BdpAppContext bdpAppContext, String str, boolean z) {
        MetaInfo metaInfo;
        FeedDirectPlayCardService feedDirectPlayCardService = (FeedDirectPlayCardService) bdpAppContext.getService(FeedDirectPlayCardService.class);
        if (Intrinsics.areEqual(str, "navigateToScene") && feedDirectPlayCardService.launchFromFeedDirectPlay() && bdpAppContext.getAppInfo().isSCGame() && (metaInfo = bdpAppContext.getAppInfo().getMetaInfo()) != null && ((IBdpScGameService) BdpManager.getInst().getService(IBdpScGameService.class)).getEngineCode(metaInfo) == 1002) {
            if (z) {
                feedDirectPlayCardService.recordExitReason(ExitReason.OTHERS);
            } else {
                feedDirectPlayCardService.recordExitReason(ExitReason.FEED_GAME);
            }
        }
    }
}
