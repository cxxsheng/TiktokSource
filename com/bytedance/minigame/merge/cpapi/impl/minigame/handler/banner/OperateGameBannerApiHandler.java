package com.bytedance.minigame.merge.cpapi.impl.minigame.handler.banner;

import X.C0J9U;
import X.C0JP3;
import X.C0JP4;
import X.C477550IhK;
import android.content.Context;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.view.View;
import android.widget.ImageView;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.base.thread.BdpThreadUtil;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntimeBase;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpLoadImageOptions;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.base.utils.NativeDimenUtil;
import com.bytedance.minigame.merge.cpapi.apt.api.miniGame.builder.OnClickGameBannerApiInvokeParamBuilder;
import com.bytedance.minigame.merge.cpapi.apt.api.miniGame.builder.OnGameBannerStateChangeApiInvokeParamBuilder;
import com.bytedance.minigame.merge.cpapi.apt.api.miniGame.handler.AbsOperateGameBannerApiHandler;
import com.minigame.merge.miniapp.component.game.GameBannerManager;
import com.minigame.merge.miniapp.game.more.MoreGameManager;
import com.minigame.merge.miniapp.game.more.common.MGDataManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.tt.miniapphost.AppBrandLogger;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class OperateGameBannerApiHandler extends AbsOperateGameBannerApiHandler {
    public static final Companion Companion = new Companion();

    public static final class Companion {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OperateGameBannerApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniGame.handler.AbsOperateGameBannerApiHandler
    public ApiCallbackData handleApi(AbsOperateGameBannerApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("operateGameBanner: ");
        sb.append(paramParser.type);
        AppBrandLogger.d("_MG_banner", StringBuilderCache.release(sb));
        GameBannerManager gameBannerManager = (GameBannerManager) getContext().getService(GameBannerManager.class);
        if (!gameBannerManager.isRendered()) {
            ApiCallbackData apiCallbackDataBuildNoRenderFound = buildNoRenderFound();
            Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildNoRenderFound, "buildNoRenderFound()");
            return apiCallbackDataBuildNoRenderFound;
        }
        if (Intrinsics.areEqual("create", paramParser.type)) {
            return createGameBanner(apiInvokeInfo, gameBannerManager, paramParser);
        }
        if (paramParser.bannerId == null) {
            ApiCallbackData apiCallbackDataBuildNoTargetBannerFound = buildNoTargetBannerFound();
            Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildNoTargetBannerFound, "buildNoTargetBannerFound()");
            return apiCallbackDataBuildNoTargetBannerFound;
        }
        String str = paramParser.type;
        switch (str.hashCode()) {
            case -838846263:
                if (str.equals("update")) {
                    Integer num = paramParser.bannerId;
                    Intrinsics.checkNotNullExpressionValue(num, "paramParser.bannerId");
                    return updateGameBanner(apiInvokeInfo, gameBannerManager, num.intValue(), paramParser.style);
                }
                break;
            case 3202370:
                if (str.equals("hide")) {
                    Integer num2 = paramParser.bannerId;
                    Intrinsics.checkNotNullExpressionValue(num2, "paramParser.bannerId");
                    if (gameBannerManager.setVisible(num2.intValue(), false)) {
                        return AbsSyncApiHandler.buildOkResult$default(this, null, 1, null);
                    }
                }
                break;
            case 3529469:
                if (str.equals("show")) {
                    Integer num3 = paramParser.bannerId;
                    Intrinsics.checkNotNullExpressionValue(num3, "paramParser.bannerId");
                    if (gameBannerManager.setVisible(num3.intValue(), true)) {
                        return AbsSyncApiHandler.buildOkResult$default(this, null, 1, null);
                    }
                }
                break;
            case 1557372922:
                if (str.equals("destroy")) {
                    Integer num4 = paramParser.bannerId;
                    Intrinsics.checkNotNullExpressionValue(num4, "paramParser.bannerId");
                    if (gameBannerManager.remove(num4.intValue())) {
                        return AbsSyncApiHandler.buildOkResult$default(this, null, 1, null);
                    }
                }
                break;
        }
        ApiCallbackData apiCallbackDataBuildNoTargetBannerFound2 = buildNoTargetBannerFound();
        Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildNoTargetBannerFound2, "buildNoTargetBannerFound()");
        return apiCallbackDataBuildNoTargetBannerFound2;
    }

    private final ApiCallbackData createGameBanner(ApiInvokeInfo apiInvokeInfo, GameBannerManager gameBannerManager, AbsOperateGameBannerApiHandler.ParamParser paramParser) {
        if (Intrinsics.areEqual("more_game", paramParser.callFrom)) {
            return createMGGameBanner(apiInvokeInfo, gameBannerManager, paramParser);
        }
        ApiCallbackData apiCallbackDataBuildUnSupportAction = buildUnSupportAction();
        Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildUnSupportAction, "buildUnSupportAction()");
        return apiCallbackDataBuildUnSupportAction;
    }

    /* JADX WARN: Type inference failed for: r9v0, types: [com.bytedance.minigame.merge.cpapi.impl.minigame.handler.banner.OperateGameBannerApiHandler$createMGGameBanner$resp$1] */
    private final ApiCallbackData createMGGameBanner(final ApiInvokeInfo apiInvokeInfo, final GameBannerManager gameBannerManager, AbsOperateGameBannerApiHandler.ParamParser paramParser) {
        final BdpAppContext context = getContext();
        final IApiRuntimeBase apiRuntime = apiInvokeInfo.getApiRuntime();
        final IApiRuntimeBase currentApiRuntime = getCurrentApiRuntime();
        JSONArray jSONArray = paramParser.appLaunchOptions;
        final JSONObject jSONObject = paramParser.style;
        final ?? r9 = new C0JP3() { // from class: com.bytedance.minigame.merge.cpapi.impl.minigame.handler.banner.OperateGameBannerApiHandler$createMGGameBanner$resp$1
            @Override // X.C0JP3
            public void onClick(final int i) {
                final ApiInvokeInfo apiInvokeInfo2 = apiInvokeInfo;
                final OperateGameBannerApiHandler operateGameBannerApiHandler = this;
                BdpThreadUtil.runOnWorkThread(new Runnable() { // from class: com.bytedance.minigame.merge.cpapi.impl.minigame.handler.banner.OperateGameBannerApiHandler$createMGGameBanner$resp$1$onClick$1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        OnClickGameBannerApiInvokeParamBuilder onClickGameBannerApiInvokeParamBuilderCreate = OnClickGameBannerApiInvokeParamBuilder.create();
                        Intrinsics.checkNotNullExpressionValue(onClickGameBannerApiInvokeParamBuilderCreate, "create()");
                        IApiRuntimeBase apiRuntime2 = apiInvokeInfo2.getApiRuntime();
                        ApiInvokeInfo.Builder.Companion companion = ApiInvokeInfo.Builder.Companion;
                        IApiRuntimeBase currentApiRuntime2 = operateGameBannerApiHandler.getCurrentApiRuntime();
                        onClickGameBannerApiInvokeParamBuilderCreate.bannerId(Integer.valueOf(i));
                        BdpCpApiInvokeParam bdpCpApiInvokeParamBuild = onClickGameBannerApiInvokeParamBuilderCreate.build();
                        Intrinsics.checkNotNullExpressionValue(bdpCpApiInvokeParamBuild, "output.bannerId(bannerId).build()");
                        apiRuntime2.handleApiInvoke(companion.create(currentApiRuntime2, "onClickGameBanner", bdpCpApiInvokeParamBuild).build());
                    }
                });
            }

            @Override // X.C0JP3
            public void onStateChange(final int i, final String state, final JSONObject jSONObject2) {
                Intrinsics.checkNotNullParameter(state, "state");
                final ApiInvokeInfo apiInvokeInfo2 = apiInvokeInfo;
                final OperateGameBannerApiHandler operateGameBannerApiHandler = this;
                BdpThreadUtil.runOnWorkThread(new Runnable() { // from class: com.bytedance.minigame.merge.cpapi.impl.minigame.handler.banner.OperateGameBannerApiHandler$createMGGameBanner$resp$1$onStateChange$1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        OnGameBannerStateChangeApiInvokeParamBuilder onGameBannerStateChangeApiInvokeParamBuilderCreate = OnGameBannerStateChangeApiInvokeParamBuilder.create();
                        Intrinsics.checkNotNullExpressionValue(onGameBannerStateChangeApiInvokeParamBuilderCreate, "create()");
                        IApiRuntimeBase apiRuntime2 = apiInvokeInfo2.getApiRuntime();
                        ApiInvokeInfo.Builder.Companion companion = ApiInvokeInfo.Builder.Companion;
                        IApiRuntimeBase currentApiRuntime2 = operateGameBannerApiHandler.getCurrentApiRuntime();
                        onGameBannerStateChangeApiInvokeParamBuilderCreate.bannerId(Integer.valueOf(i));
                        onGameBannerStateChangeApiInvokeParamBuilderCreate.state(state);
                        onGameBannerStateChangeApiInvokeParamBuilderCreate.data(jSONObject2);
                        BdpCpApiInvokeParam bdpCpApiInvokeParamBuild = onGameBannerStateChangeApiInvokeParamBuilderCreate.build();
                        Intrinsics.checkNotNullExpressionValue(bdpCpApiInvokeParamBuild, "output.bannerId(bannerId…state).data(data).build()");
                        apiRuntime2.handleApiInvoke(companion.create(currentApiRuntime2, "onGameBannerStateChange", bdpCpApiInvokeParamBuild).build());
                    }
                });
            }
        };
        final int iGenerateBannerId = gameBannerManager.generateBannerId();
        C0J9U.LIZLLL(new Runnable() { // from class: X.0JP1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                BdpAppContext bdpAppContext = context;
                IApiRuntimeBase iApiRuntimeBase = apiRuntime;
                IApiRuntimeBase iApiRuntimeBase2 = currentApiRuntime;
                GameBannerManager gameBannerManager2 = gameBannerManager;
                int i = iGenerateBannerId;
                JSONObject jSONObject2 = jSONObject;
                C0JP3 c0jp3 = r9;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("realCreateBannerView: id = ");
                sb.append(i);
                sb.append(", style=");
                sb.append(jSONObject2);
                AppBrandLogger.d("_MG_O.api", StringBuilderCache.release(sb));
                if (TextUtils.isEmpty(((MGDataManager) bdpAppContext.getService(MGDataManager.class)).getSetting().LJI)) {
                    if (c0jp3 != null) {
                        C477550IhK c477550IhK = new C477550IhK();
                        ((ArrayMap) c477550IhK.LIZIZ).put(BgAudioManagerClient.API_CALLBACK_ERRMSG, "no banner image");
                        c0jp3.onStateChange(i, "error", c477550IhK.LIZ());
                        return;
                    }
                    return;
                }
                ImageView imageView = new ImageView(bdpAppContext.getService(MoreGameManager.class).getAppContext().getApplicationContext());
                imageView.setScaleType(ImageView.ScaleType.FIT_XY);
                imageView.setAdjustViewBounds(true);
                C0JP0 c0jp0 = new C0JP0(gameBannerManager2, i, imageView, jSONObject2, c0jp3, bdpAppContext, iApiRuntimeBase, iApiRuntimeBase2);
                BdpImageService bdpImageService = (BdpImageService) BdpManager.getInst().getService(BdpImageService.class);
                Context context2 = imageView.getContext();
                BdpLoadImageOptions bdpLoadImageOptions = new BdpLoadImageOptions(((MGDataManager) bdpAppContext.getService(MGDataManager.class)).getSetting().LJI);
                bdpLoadImageOptions.bitmapLoadCallback(c0jp0);
                bdpLoadImageOptions.into(imageView);
                bdpImageService.loadImage(context2, bdpLoadImageOptions);
            }
        }, true);
        ((MGDataManager) context.getService(MGDataManager.class)).initLaunchOptions(jSONArray);
        C477550IhK c477550IhK = new C477550IhK();
        ((ArrayMap) c477550IhK.LIZIZ).put("bannerId", Integer.valueOf(iGenerateBannerId));
        return buildOkResult(new SandboxJsonObject(c477550IhK.LIZ()));
    }

    private final ApiCallbackData updateGameBanner(final ApiInvokeInfo apiInvokeInfo, GameBannerManager gameBannerManager, int i, JSONObject jSONObject) {
        boolean zUpdate = gameBannerManager.update(i, jSONObject, new C0JP4() { // from class: com.bytedance.minigame.merge.cpapi.impl.minigame.handler.banner.OperateGameBannerApiHandler$updateGameBanner$res$1
            @Override // X.C0JP4
            public final void onMeasured(final int i2, final View view) {
                final ApiInvokeInfo apiInvokeInfo2 = apiInvokeInfo;
                final OperateGameBannerApiHandler operateGameBannerApiHandler = this;
                BdpThreadUtil.runOnWorkThread(new Runnable() { // from class: com.bytedance.minigame.merge.cpapi.impl.minigame.handler.banner.OperateGameBannerApiHandler$updateGameBanner$res$1.1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws JSONException {
                        OnGameBannerStateChangeApiInvokeParamBuilder onGameBannerStateChangeApiInvokeParamBuilderCreate = OnGameBannerStateChangeApiInvokeParamBuilder.create();
                        Intrinsics.checkNotNullExpressionValue(onGameBannerStateChangeApiInvokeParamBuilderCreate, "create()");
                        C477550IhK c477550IhK = new C477550IhK();
                        ((ArrayMap) c477550IhK.LIZIZ).put("width", Integer.valueOf(NativeDimenUtil.convertPxToRx(view.getMeasuredWidth())));
                        ((ArrayMap) c477550IhK.LIZIZ).put("height", Integer.valueOf(NativeDimenUtil.convertPxToRx(view.getMeasuredHeight())));
                        JSONObject jSONObjectLIZ = c477550IhK.LIZ();
                        IApiRuntimeBase apiRuntime = apiInvokeInfo2.getApiRuntime();
                        ApiInvokeInfo.Builder.Companion companion = ApiInvokeInfo.Builder.Companion;
                        IApiRuntimeBase currentApiRuntime = operateGameBannerApiHandler.getCurrentApiRuntime();
                        onGameBannerStateChangeApiInvokeParamBuilderCreate.bannerId(Integer.valueOf(i2));
                        onGameBannerStateChangeApiInvokeParamBuilderCreate.state("resize");
                        onGameBannerStateChangeApiInvokeParamBuilderCreate.data(jSONObjectLIZ);
                        BdpCpApiInvokeParam bdpCpApiInvokeParamBuild = onGameBannerStateChangeApiInvokeParamBuilderCreate.build();
                        Intrinsics.checkNotNullExpressionValue(bdpCpApiInvokeParamBuild, "output.bannerId(viewId).…      .data(data).build()");
                        apiRuntime.handleApiInvoke(companion.create(currentApiRuntime, "onGameBannerStateChange", bdpCpApiInvokeParamBuild).build());
                    }
                });
            }
        });
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateGameBanner: id=");
        sb.append(i);
        sb.append(", res=");
        sb.append(zUpdate);
        sb.append(", style=");
        sb.append(jSONObject);
        AppBrandLogger.d("_MG_banner", StringBuilderCache.release(sb));
        if (zUpdate) {
            return AbsSyncApiHandler.buildOkResult$default(this, null, 1, null);
        }
        ApiCallbackData apiCallbackDataBuildNoTargetBannerFound = buildNoTargetBannerFound();
        Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildNoTargetBannerFound, "buildNoTargetBannerFound()");
        return apiCallbackDataBuildNoTargetBannerFound;
    }
}
