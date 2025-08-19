package com.bytedance.minigame.merge.cpapi.impl.minigame.handler.uc;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.sc.IBdpScGameService;
import com.bytedance.minigame.merge.cpapi.apt.api.miniGame.handler.AbsCallUNMethodApiHandler;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class CallUNMethodApiHandler extends AbsCallUNMethodApiHandler {
    public static final Companion Companion = new Companion();

    public static final class Companion {
    }

    private final void callbackOnBuyGift(JSONObject jSONObject) throws JSONException {
        if (jSONObject != null) {
            String strOptString = jSONObject.optString("giftId");
            String strOptString2 = jSONObject.optString("giftName");
            long jOptLong = jSONObject.optLong("orderAmount");
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("giftId", strOptString);
            jSONObject2.put("giftName", strOptString2);
            jSONObject2.put("orderAmount", jOptLong);
            ((IBdpScGameService) BdpManager.getInst().getService(IBdpScGameService.class)).callBuyGiftCallback(jSONObject2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CallUNMethodApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniGame.handler.AbsCallUNMethodApiHandler
    public void handleApi(AbsCallUNMethodApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) throws JSONException {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        callbackOk();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Method-->");
        sb.append(paramParser.method);
        sb.append(", type-->");
        sb.append(paramParser.type);
        sb.append(", param-->");
        sb.append(paramParser.param);
        BdpLogger.d("CallUNMethodApiHandler", StringBuilderCache.release(sb));
        String str = paramParser.method;
        switch (str.hashCode()) {
            case -1827782682:
                if (str.equals("unbindUnionGroup")) {
                    callbackUnionGroup("unbindUnionGroup", paramParser.type, paramParser.param);
                    break;
                }
                break;
            case -551800563:
                if (str.equals("bindUnionGroup")) {
                    callbackUnionGroup("bindUnionGroup", paramParser.type, paramParser.param);
                    break;
                }
                break;
            case 798188986:
                if (str.equals("joinUnionGroup")) {
                    callbackUnionGroup("joinUnionGroup", paramParser.type, paramParser.param);
                    break;
                }
                break;
            case 1580902903:
                if (str.equals("onBuyGift")) {
                    callbackOnBuyGift(paramParser.param);
                    break;
                }
                break;
            case 1927235252:
                if (str.equals("getUnionGroupInfo")) {
                    callbackUnionGroup("getUnionGroupInfo", paramParser.type, paramParser.param);
                    break;
                }
                break;
        }
    }

    private final void callbackUnionGroup(String str, String str2, JSONObject jSONObject) {
        if (str2 != null && jSONObject != null) {
            ((IBdpScGameService) BdpManager.getInst().getService(IBdpScGameService.class)).callbackUnionGroup(str, str2, jSONObject);
        }
    }
}
