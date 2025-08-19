package com.minigame.merge.miniapp.business.rank;

import X.C1809000x4B;
import X.C1809010x4C;
import X.C480050IlM;
import X.C483820IrR;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.netapi.base.DefLocalErrorCode;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.appbase.netapi.base.ReqParamError;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS461S0000000_47;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.ALambdaS972S0100000_35;
import kotlin.jvm.internal.ALambdaS983S0100000_47;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class RankListRequester extends C480050IlM {
    public static final /* synthetic */ int LIZIZ = 0;

    @Override // com.bytedance.bdp.appbase.netapi.base.AbsNetRequester
    public final String getPlatformSessionParam() throws ReqParamError {
        String appId = this.LIZ.getAppInfo().getAppId();
        if (appId == null) {
            appId = "";
        }
        String strLIZJ = C483820IrR.LIZJ(appId);
        if (strLIZJ != null && strLIZJ.length() > 0) {
            return strLIZJ;
        }
        throw new ReqParamError("platform session is empty");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RankListRequester(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
    }

    public static ResultType LIZIZ(int i) {
        if (i == 0) {
            return ResultType.SUCCESS;
        }
        if (i != 28004001 && i != DefLocalErrorCode.reqParamError.code) {
            if (i == 28006003) {
                return ResultType.ZONE_EXCEED_NUM;
            }
            if (i == 28001007) {
                return ResultType.REQUEST_DATA_PARAM_INVALID;
            }
            if (i != 28001005 && i != 28003002 && i != DefLocalErrorCode.netError.code && i != DefLocalErrorCode.interruptError.code && i != DefLocalErrorCode.resultParseError.code && i != DefLocalErrorCode.netNotAvailableError.code) {
                return ResultType.UNKNOWN_ERROR;
            }
            return ResultType.NETWORK_ERROR;
        }
        return ResultType.USER_NOT_LOGIN;
    }

    public final Chain<NetResult<C1809010x4C>> LIZ(C1809000x4B request) {
        Intrinsics.checkNotNullParameter(request, "request");
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.postOnIO();
        Chain map = chainCreate.map(new ALambdaS972S0100000_35(request, 34)).join(new ALambdaS983S0100000_47(this, 5)).map(AFLambdaS461S0000000_47.get$arr$(0));
        final ALambdaS948S0100000_11 aLambdaS948S0100000_11 = new ALambdaS948S0100000_11(this, 348);
        return map.catchJava(Throwable.class, new ICnCall() { // from class: X.0How
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final Object call(Object param, Flow flow) {
                Function2 function2 = aLambdaS948S0100000_11;
                Intrinsics.checkNotNullExpressionValue(flow, "flow");
                Intrinsics.checkNotNullExpressionValue(param, "param");
                return function2.invoke(flow, param);
            }
        });
    }
}
