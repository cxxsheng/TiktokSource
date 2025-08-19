package com.tt.miniapp.trade;

import com.bytedance.bdp.appbase.account.AccountHelper;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.netapi.base.ReqParamError;
import com.bytedance.bdp.netapi.apt.miniappBasic.service.AbsTradeEvaluationRequest;
import kotlin.jvm.internal.AFLambdaS424S0000000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class TradeEvaluationRequest extends AbsTradeEvaluationRequest {
    public final Chain<MicroAppCommentOverviewModel> doRequestMicroAppCommentOverview() {
        return requestMicroAppCommentOverview().map(AFLambdaS424S0000000_11.get$arr$(221));
    }

    @Override // com.bytedance.bdp.appbase.netapi.base.AbsNetRequester
    public String getHostSessionParam() throws ReqParamError {
        String str = AccountHelper.INSTANCE.getUserInfo("").sessionId;
        if (str != null) {
            return str;
        }
        throw new ReqParamError("host session is empty");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TradeEvaluationRequest(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
    }
}
