package com.bytedance.bdp.netapi.apt.miniappBasic.service;

import X.C479690Ikm;
import X.C479700Ikn;
import X.C479790Ikw;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.netapi.base.AbsNetRequester;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.appbase.netapi.base.ReqInfoCollect;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS331S0300000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class AbsCancelBooking extends AbsNetRequester {
    public final BdpAppContext appContext;

    public void check_CancelBooking_RequestValidOrThrow(Map<String, String> queries, Map<String, String> reqHeader, C479700Ikn postData) {
        Intrinsics.checkNotNullParameter(queries, "queries");
        Intrinsics.checkNotNullParameter(reqHeader, "reqHeader");
        Intrinsics.checkNotNullParameter(postData, "postData");
    }

    public void check_CancelBooking_ResultValidOrThrow(C479790Ikw data, Map<String, String> respHeader, Map<String, String> queries, Map<String, String> reqHeader, C479700Ikn postData) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(respHeader, "respHeader");
        Intrinsics.checkNotNullParameter(queries, "queries");
        Intrinsics.checkNotNullParameter(reqHeader, "reqHeader");
        Intrinsics.checkNotNullParameter(postData, "postData");
    }

    public abstract long getAidNumParam();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsCancelBooking(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.appContext = appContext;
    }

    public final Chain<NetResult<C479790Ikw>> requestCancelBooking(C479690Ikm params) {
        Intrinsics.checkNotNullParameter(params, "params");
        ReqInfoCollect reqInfoCollect = new ReqInfoCollect("cancelBooking");
        stageCreate(reqInfoCollect);
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.runOnIO();
        BdpTask.Builder builderBuildTask = buildTask("cancelBooking");
        if (builderBuildTask == null) {
            builderBuildTask = new BdpTask.Builder();
            builderBuildTask.onIO();
        }
        chainCreate.runOnTask(builderBuildTask);
        return chainCreate.map(new ALambdaS331S0300000_11(this, reqInfoCollect, params, 44));
    }
}
