package com.bytedance.minigame.merge.cpapi.impl.handler.account;

import X.AbstractC1808870x3y;
import X.C0JRY;
import X.C1808880x3z;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class GetAnonymousIdSyncApiHandler extends AbstractC1808870x3y {
    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
    public ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo) {
        String string;
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        String str = "";
        if (!getContext().getAppInfo().isInteractGame() ? (string = C0JRY.LIZIZ(getContext().getApplicationContext(), "mgl_user").getString("anonymousId", "")) != null : (string = C0JRY.LIZIZ(getContext().getApplicationContext(), "tmaUser").getString("anonymousId", "")) != null) {
            str = string;
        }
        if (str.length() == 0) {
            ApiCallbackData apiCallbackDataBuildHasNoLocalCache = buildHasNoLocalCache();
            Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildHasNoLocalCache, "buildHasNoLocalCache()");
            return apiCallbackDataBuildHasNoLocalCache;
        }
        C1808880x3z c1808880x3z = new C1808880x3z();
        c1808880x3z.LIZ.put("anonymousId", str);
        return buildOkResult(c1808880x3z.LIZ);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetAnonymousIdSyncApiHandler(IApiRuntime apiRuntime, ApiInfoEntity apiInfoEntity) {
        super(apiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }
}
