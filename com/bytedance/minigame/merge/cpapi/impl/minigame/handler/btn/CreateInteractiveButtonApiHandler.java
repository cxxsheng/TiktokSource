package com.bytedance.minigame.merge.cpapi.impl.minigame.handler.btn;

import X.C0J9U;
import X.C1801430wry;
import X.C1801440wrz;
import X.C1801490ws4;
import X.C1801500ws5;
import X.C492590JDi;
import X.RunnableC1228304kY;
import X.RunnableC1801450ws0;
import X.RunnableC1801620wsH;
import android.text.TextUtils;
import android.widget.Button;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntimeBase;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.minigame.merge.appbase.ui.image.RoundedImageView;
import com.bytedance.minigame.merge.cpapi.apt.api.miniGame.builder.OnClickInteractiveButtonApiInvokeParamBuilder;
import com.bytedance.minigame.merge.cpapi.apt.api.miniGame.handler.AbsCreateInteractiveButtonApiHandler;
import com.minigame.merge.miniapp.component.game.GameButton;
import com.minigame.merge.miniapp.component.game.GameButtonManager;
import com.minigame.merge.miniapp.game.more.MoreGameManager;
import com.minigame.merge.miniapp.game.more.common.MGDataManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapphost.AppBrandLogger;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.ALambdaS560S0200000_35;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class CreateInteractiveButtonApiHandler extends AbsCreateInteractiveButtonApiHandler {
    public static final Companion Companion = new Companion();

    public static final class Companion {
    }

    private final void preloadImageList(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            String strLIZJ = C1801430wry.LIZJ(getContext(), true, jSONArray.optString(i), null);
            if (strLIZJ != null) {
                arrayList.add(strLIZJ);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        BdpPool.runOnMain(new ALambdaS560S0200000_35(this, (CreateInteractiveButtonApiHandler) arrayList, (List<String>) 31));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CreateInteractiveButtonApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniGame.handler.AbsCreateInteractiveButtonApiHandler
    public ApiCallbackData handleApi(final AbsCreateInteractiveButtonApiHandler.ParamParser input, final ApiInvokeInfo apiInvokeInfo) {
        GameButton c1801500ws5;
        JSONArray jSONArrayOptJSONArray;
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        if (StringsKt__StringsJVMKt.equals("more_game_fixed_btn", input.nativeType, true)) {
            if (input.appLaunchOptions == null) {
                AppBrandLogger.d("CreateInteractiveButton", "handleApi, mg_fixed_btn no appLaunchOptions");
                return AbsApiHandler.Companion.buildParamInvalid(getApiName(), "appLaunchOptions");
            }
            ((MGDataManager) getContext().getService(MGDataManager.class)).initLaunchOptions(input.appLaunchOptions);
            AppBrandLogger.d("CreateInteractiveButton", "handleApi, mg_fixed_btn ok");
            return AbsSyncApiHandler.buildOkResult$default(this, null, 1, null);
        }
        if (StringsKt__StringsJVMKt.equals("more_game_define_btn", input.nativeType, true)) {
            AppBrandLogger.d("CreateInteractiveButton", "handleApi, mg_define_btn init appLaunchOptions");
            ((MGDataManager) getContext().getService(MGDataManager.class)).initLaunchOptions(input.appLaunchOptions);
        }
        if (Intrinsics.areEqual("image", input.type)) {
            StringBuilder sb = new StringBuilder();
            String strLIZJ = C1801430wry.LIZJ(getContext(), true, input.image, sb);
            if (TextUtils.isEmpty(strLIZJ) && StringsKt__StringsJVMKt.equals("more_game_define_btn", input.nativeType, true)) {
                strLIZJ = ((MGDataManager) getContext().getService(MGDataManager.class)).getSetting().LJFF;
                if (TextUtils.isEmpty(strLIZJ)) {
                    sb.append("no button image");
                }
            }
            if (TextUtils.isEmpty(strLIZJ)) {
                AppBrandLogger.d("CreateInteractiveButton", "handleApi, error image:", input.image);
                ApiCallbackData apiCallbackDataBuildErrorImagePath = buildErrorImagePath(sb.toString());
                Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildErrorImagePath, "buildErrorImagePath(errMsg.toString())");
                return apiCallbackDataBuildErrorImagePath;
            }
            C1801440wrz c1801440wrzLIZJ = C1801440wrz.LIZJ(null, getContext().getApplicationContext(), strLIZJ, input.style);
            Intrinsics.checkNotNullExpressionValue(c1801440wrzLIZJ, "parse(context.applicatio…xt, imgPath, input.style)");
            RoundedImageView roundedImageView = new RoundedImageView(getContext().getApplicationContext());
            C0J9U.LIZLLL(new RunnableC1801450ws0(roundedImageView, c1801440wrzLIZJ), true);
            c1801500ws5 = new C1801490ws4(roundedImageView, c1801440wrzLIZJ);
        } else {
            C1801440wrz c1801440wrzLIZJ2 = C1801440wrz.LIZJ(null, getContext().getApplicationContext(), input.text, input.style);
            Intrinsics.checkNotNullExpressionValue(c1801440wrzLIZJ2, "parse(context.applicatio… input.text, input.style)");
            Button button = new Button(getContext().getApplicationContext());
            C0J9U.LIZLLL(new RunnableC1801620wsH(button, c1801440wrzLIZJ2), true);
            c1801500ws5 = new C1801500ws5(button, c1801440wrzLIZJ2);
        }
        GameButtonManager gameButtonManager = (GameButtonManager) getContext().getService(GameButtonManager.class);
        if (!gameButtonManager.isRendered()) {
            ApiCallbackData apiCallbackDataBuildNoRenderFound = buildNoRenderFound();
            Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildNoRenderFound, "buildNoRenderFound()");
            return apiCallbackDataBuildNoRenderFound;
        }
        final int iAddToParentView = gameButtonManager.addToParentView(c1801500ws5);
        C0J9U.LIZLLL(new RunnableC1228304kY(c1801500ws5, new Runnable() { // from class: com.bytedance.minigame.merge.cpapi.impl.minigame.handler.btn.CreateInteractiveButtonApiHandler.handleApi.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (StringsKt__StringsJVMKt.equals("more_game_define_btn", input.nativeType, true)) {
                    ((MoreGameManager) this.getContext().getService(MoreGameManager.class)).onV2EntranceTrigger("define", new C492590JDi(apiInvokeInfo.getApiRuntime(), this.getCurrentApiRuntime()));
                }
                OnClickInteractiveButtonApiInvokeParamBuilder onClickInteractiveButtonApiInvokeParamBuilderCreate = OnClickInteractiveButtonApiInvokeParamBuilder.create();
                Intrinsics.checkNotNullExpressionValue(onClickInteractiveButtonApiInvokeParamBuilderCreate, "create()");
                IApiRuntimeBase apiRuntime = apiInvokeInfo.getApiRuntime();
                ApiInvokeInfo.Builder.Companion companion = ApiInvokeInfo.Builder.Companion;
                IApiRuntimeBase currentApiRuntime = this.getCurrentApiRuntime();
                onClickInteractiveButtonApiInvokeParamBuilderCreate.buttonId(Integer.valueOf(iAddToParentView));
                BdpCpApiInvokeParam bdpCpApiInvokeParamBuild = onClickInteractiveButtonApiInvokeParamBuilderCreate.build();
                Intrinsics.checkNotNullExpressionValue(bdpCpApiInvokeParamBuild, "output.buttonId(viewId).build()");
                apiRuntime.handleApiInvoke(companion.create(currentApiRuntime, "onClickInteractiveButton", bdpCpApiInvokeParamBuild).build());
            }
        }), true);
        JSONObject jSONObject = input.data;
        if (jSONObject != null && (jSONArrayOptJSONArray = jSONObject.optJSONArray("preloadImageList")) != null && jSONArrayOptJSONArray.length() > 0) {
            preloadImageList(jSONArrayOptJSONArray);
            AppBrandLogger.d("CreateInteractiveButton", "handleApi, preload images:", jSONArrayOptJSONArray);
        }
        AppBrandLogger.d("CreateInteractiveButton", "handleApi, handle button ok");
        AbsCreateInteractiveButtonApiHandler.CallbackParamBuilder callbackParamBuilderCreate = AbsCreateInteractiveButtonApiHandler.CallbackParamBuilder.create();
        callbackParamBuilderCreate.buttonId(String.valueOf(iAddToParentView));
        return buildOkResult(callbackParamBuilderCreate.build());
    }
}
