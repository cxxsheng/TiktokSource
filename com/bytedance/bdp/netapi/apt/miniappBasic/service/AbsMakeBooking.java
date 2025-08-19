package com.bytedance.bdp.netapi.apt.miniappBasic.service;

import X.C479710Iko;
import X.C479720Ikp;
import X.C479750Iks;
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
public abstract class AbsMakeBooking extends AbsNetRequester {
    public final BdpAppContext appContext;

    public void check_MakeBooking_RequestValidOrThrow(Map<String, String> queries, Map<String, String> reqHeader, C479720Ikp postData) {
        Intrinsics.checkNotNullParameter(queries, "queries");
        Intrinsics.checkNotNullParameter(reqHeader, "reqHeader");
        Intrinsics.checkNotNullParameter(postData, "postData");
    }

    public void check_MakeBooking_ResultValidOrThrow(C479750Iks data, Map<String, String> respHeader, Map<String, String> queries, Map<String, String> reqHeader, C479720Ikp postData) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(respHeader, "respHeader");
        Intrinsics.checkNotNullParameter(queries, "queries");
        Intrinsics.checkNotNullParameter(reqHeader, "reqHeader");
        Intrinsics.checkNotNullParameter(postData, "postData");
    }

    public abstract long getAidNumParam();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsMakeBooking(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.appContext = appContext;
    }

    public final Chain<NetResult<C479750Iks>> requestMakeBooking(C479710Iko params) {
        Intrinsics.checkNotNullParameter(params, "params");
        ReqInfoCollect reqInfoCollect = new ReqInfoCollect("makeBooking");
        stageCreate(reqInfoCollect);
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.runOnIO();
        BdpTask.Builder builderBuildTask = buildTask("makeBooking");
        if (builderBuildTask == null) {
            builderBuildTask = new BdpTask.Builder();
            builderBuildTask.onIO();
        }
        chainCreate.runOnTask(builderBuildTask);
        return chainCreate.map(new ALambdaS331S0300000_11(this, reqInfoCollect, params, 48));
    }
}
