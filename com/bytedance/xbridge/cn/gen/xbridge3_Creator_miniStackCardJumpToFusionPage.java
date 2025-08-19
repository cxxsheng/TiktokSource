package com.bytedance.xbridge.cn.gen;

import X.AbstractC1179180ggL;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public class xbridge3_Creator_miniStackCardJumpToFusionPage {
    public static IDLXBridgeMethod create() {
        return new AbstractC1179180ggL() { // from class: X.0ggN
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                InterfaceC1179190ggM params = (InterfaceC1179190ggM) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(bridgeContext.getOwnerActivity(), "//search");
                smartRouteBuildRoute.withParam("search_from", params.getSearchFrom());
                smartRouteBuildRoute.withParam("enter_from", params.getEnterFrom());
                smartRouteBuildRoute.withParam("enter_method", params.getEnterMethod());
                smartRouteBuildRoute.withParam("query_id", params.getQueryId());
                smartRouteBuildRoute.withParam("keyword", params.getKeyword());
                smartRouteBuildRoute.withParam("client_engine_extra", params.getClientEngineExtra());
                smartRouteBuildRoute.withParam("token_type", params.getTokenType());
                smartRouteBuildRoute.withParam(MiPushMessage.KEY_EXTRA, params.getExtra());
                smartRouteBuildRoute.withParam("hotspot_weak_hide_style", true);
                smartRouteBuildRoute.withParam("needBack2Origin", 1);
                smartRouteBuildRoute.open();
            }
        };
    }
}
