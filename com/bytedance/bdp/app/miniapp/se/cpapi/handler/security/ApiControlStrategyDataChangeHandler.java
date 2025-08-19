package com.bytedance.bdp.app.miniapp.se.cpapi.handler.security;

import X.AbstractC474930Id6;
import com.bytedance.bdp.app.miniapp.business.smartclient.FeatureCenterService;
import com.bytedance.bdp.app.miniapp.business.smartclient.PageFeatures;
import com.bytedance.bdp.app.miniapp.se.cpapi.handler.security.ApiControlStrategyDataChangeHandler;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class ApiControlStrategyDataChangeHandler extends AbstractC474930Id6 {
    public final Lazy LIZIZ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ApiControlStrategyDataChangeHandler(final IApiRuntime sandboxAppApiRuntime, final ApiInfoEntity apiInfoEntity) {
        new AbsAsyncApiHandler(sandboxAppApiRuntime, apiInfoEntity) { // from class: X.0Id6
            public final BdpAppContext LIZ;

            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
            public final void handleApi(ApiInvokeInfo apiInvokeInfo) {
                C474940Id7 c474940Id7 = new C474940Id7(apiInvokeInfo);
                ApiCallbackData apiCallbackData = c474940Id7.LIZ;
                if (apiCallbackData != null) {
                    callbackData(apiCallbackData);
                    return;
                }
                ApiControlStrategyDataChangeHandler apiControlStrategyDataChangeHandler = (ApiControlStrategyDataChangeHandler) this;
                Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
                String appId = apiControlStrategyDataChangeHandler.LIZ.getAppInfo().getAppId();
                if (appId != null) {
                    FeatureCenterService featureCenterService = (FeatureCenterService) apiControlStrategyDataChangeHandler.LIZIZ.getValue();
                    Integer num = c474940Id7.LIZIZ;
                    Intrinsics.checkNotNullExpressionValue(num, "paramParser.webviewId");
                    PageFeatures.PageKey pageKey = new PageFeatures.PageKey(appId, num.intValue());
                    Boolean bool = c474940Id7.LJ;
                    Boolean bool2 = Boolean.TRUE;
                    featureCenterService.updatePageFeatures(pageKey, new PageFeatures.PageFeature(Intrinsics.areEqual(bool, bool2), Intrinsics.areEqual(c474940Id7.LIZLLL, bool2), Intrinsics.areEqual(c474940Id7.LJFF, bool2), Intrinsics.areEqual(c474940Id7.LIZJ, bool2)));
                }
            }

            {
                super(sandboxAppApiRuntime, apiInfoEntity);
                this.LIZ = sandboxAppApiRuntime.getAppContext();
            }
        };
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(165));
    }
}
