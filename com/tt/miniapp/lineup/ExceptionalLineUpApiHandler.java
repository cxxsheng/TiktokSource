package com.tt.miniapp.lineup;

import X.AbstractC1794760whD;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class ExceptionalLineUpApiHandler extends AbstractC1794760whD {
    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
    public ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        BdpLogger.i("ExceptionalLineUpApiHandler", "LineUp - line up stop api received");
        return AbsSyncApiHandler.buildOkResult$default(this, null, 1, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExceptionalLineUpApiHandler(final IApiRuntime apiRuntime, final ApiInfoEntity apiInfoEntity) {
        new AbsSyncApiHandler(apiRuntime, apiInfoEntity) { // from class: X.0whD
            public BdpAppContext mContext;

            public BdpAppContext getContext() {
                return this.mContext;
            }

            {
                super(apiRuntime, apiInfoEntity);
                this.mContext = apiRuntime.getAppContext();
            }
        };
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }
}
