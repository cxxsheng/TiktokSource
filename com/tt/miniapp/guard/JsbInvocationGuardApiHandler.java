package com.tt.miniapp.guard;

import X.C1C2O;
import X.C1C2P;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class JsbInvocationGuardApiHandler extends C1C2P {
    public static final Companion Companion = new Companion();

    public static final class Companion {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JsbInvocationGuardApiHandler(final IApiRuntime apiRuntime, final ApiInfoEntity apiInfoEntity) {
        new AbsAsyncApiHandler(apiRuntime, apiInfoEntity) { // from class: X.1C2P
            public BdpAppContext mContext;

            public abstract void handleApi(C1C2O c1c2o, ApiInvokeInfo apiInvokeInfo);

            public BdpAppContext getContext() {
                return this.mContext;
            }

            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
            public final void handleApi(ApiInvokeInfo apiInvokeInfo) {
                handleApi(new C1C2O(this, apiInvokeInfo), apiInvokeInfo);
            }

            {
                super(apiRuntime, apiInfoEntity);
                this.mContext = apiRuntime.getAppContext();
            }
        };
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // X.C1C2P
    public void handleApi(C1C2O paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        int i = paramParser.LIZ.callBackCounts;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleApi: jsbInvocationGuard=");
        sb.append(i);
        String strRelease = StringBuilderCache.release(sb);
        BdpLogger.i("JsbInvocationGuardApiHandler", strRelease);
        for (int i2 = 0; i2 < i; i2++) {
            callbackOk();
        }
    }
}
