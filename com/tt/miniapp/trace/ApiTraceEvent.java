package com.tt.miniapp.trace;

import X.AbstractC2300541EuX;
import X.C2300611Eue;
import androidx.core.os.TraceCompat;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class ApiTraceEvent extends AbstractC2300541EuX {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ApiTraceEvent(final IApiRuntime sandboxAppApiRuntime, final ApiInfoEntity apiInfoEntity) {
        new AbsSyncApiHandler(sandboxAppApiRuntime, apiInfoEntity) { // from class: X.1EuX
            public BdpAppContext mContext;

            public abstract ApiCallbackData handleApi(C2300611Eue c2300611Eue, ApiInvokeInfo apiInvokeInfo);

            public BdpAppContext getContext() {
                return this.mContext;
            }

            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
            public final ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo) {
                C2300611Eue c2300611Eue = new C2300611Eue(apiInvokeInfo);
                ApiCallbackData apiCallbackData = c2300611Eue.LIZ;
                if (apiCallbackData != null) {
                    return apiCallbackData;
                }
                return handleApi(c2300611Eue, apiInvokeInfo);
            }

            {
                super(sandboxAppApiRuntime, apiInfoEntity);
                this.mContext = sandboxAppApiRuntime.getAppContext();
            }
        };
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // X.AbstractC2300541EuX
    public ApiCallbackData handleApi(C2300611Eue paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        if (!DebugUtil.debug()) {
            return buildOkResult(null);
        }
        String str = paramParser.LIZJ;
        int iHashCode = str.hashCode();
        if (iHashCode != 100571) {
            if (iHashCode != 93616297) {
                if (iHashCode == 106845584 && str.equals("point")) {
                    TraceCompat.beginSection(paramParser.LIZIZ);
                    TraceCompat.endSection();
                }
            } else if (str.equals("begin")) {
                TraceCompat.beginSection(paramParser.LIZIZ);
            }
        } else if (str.equals("end")) {
            TraceCompat.endSection();
        }
        return buildOkResult(null);
    }
}
