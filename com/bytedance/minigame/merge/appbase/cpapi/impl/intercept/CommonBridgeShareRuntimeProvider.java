package com.bytedance.minigame.merge.appbase.cpapi.impl.intercept;

import X.C0JRO;
import X.C484670Iso;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.minigame.merge.appbase.cpapi.contextservice.intercept.BaseBridgeShareContext;
import com.bytedance.minigame.merge.appbase.cpapi.contextservice.intercept.BridgeShareContextService;
import com.bytedance.minigame.merge.appbase.cpapi.contextservice.intercept.BridgeShareResult;
import com.bytedance.minigame.merge.appbase.cpapi.contextservice.intercept.BridgeType;
import com.bytedance.minigame.merge.appbase.cpapi.contextservice.intercept.CommonBridgeShareContext;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class CommonBridgeShareRuntimeProvider extends BaseBridgeShareRuntimeProvider<JSONObject, CommonBridgeShareContext> {
    public final CommonBridgeShareRuntimeProvider$commonBridgeRuntime$1 commonBridgeRuntime;

    @Override // com.bytedance.minigame.merge.appbase.cpapi.impl.intercept.IBridgeShareRuntimeProvider
    public BaseBridgeShareRuntime<JSONObject, CommonBridgeShareContext> createBridgeShareRuntime() {
        return this.commonBridgeRuntime;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.bytedance.minigame.merge.appbase.cpapi.impl.intercept.CommonBridgeShareRuntimeProvider$commonBridgeRuntime$1] */
    public CommonBridgeShareRuntimeProvider(final C484670Iso appcontext) {
        super(appcontext);
        Intrinsics.checkNotNullParameter(appcontext, "appcontext");
        final BdpAppContext appContext = getAppContext();
        this.commonBridgeRuntime = new BaseBridgeShareRuntime<JSONObject, CommonBridgeShareContext>(this, appContext) { // from class: com.bytedance.minigame.merge.appbase.cpapi.impl.intercept.CommonBridgeShareRuntimeProvider$commonBridgeRuntime$1
            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntimeBase
            public String getType() {
                return "CP_API";
            }

            @Override // com.bytedance.minigame.merge.appbase.cpapi.impl.intercept.BaseBridgeShareRuntime
            public void handle(ApiInvokeInfo apiInvokeInfo) {
                Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
                ((BridgeShareContextService) appcontext.getService(BridgeShareContextService.class)).nativeCallJs(BridgeType.API_COMMON, apiInvokeInfo.getApiName(), apiInvokeInfo.getJsonParams().toJson());
            }
        };
    }

    @Override // com.bytedance.minigame.merge.appbase.cpapi.impl.intercept.IBridgeShareRuntimeProvider
    public /* bridge */ /* synthetic */ ApiInvokeInfo createBridgeInvokeInfo(BaseBridgeShareContext baseBridgeShareContext, BridgeShareResult bridgeShareResult) {
        return createBridgeInvokeInfo((CommonBridgeShareContext) baseBridgeShareContext, (BridgeShareResult<JSONObject>) bridgeShareResult);
    }

    public ApiInvokeInfo createBridgeInvokeInfo(CommonBridgeShareContext context, BridgeShareResult<JSONObject> bridgeShareResult) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        C0JRO c0jro = new C0JRO(context.getParams());
        c0jro.LIZIZ("__bridge_type__", context.getType());
        ApiInvokeInfo.Builder builderCreate = ApiInvokeInfo.Builder.Companion.create(this.commonBridgeRuntime, context.getEvent(), c0jro);
        builderCreate.asyncApiConfig(getAsyncApiHandleExecutor(), createAsyncApiCallbackExecutor(bridgeShareResult));
        return builderCreate.build();
    }
}
