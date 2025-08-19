package com.bytedance.bdp.netapi.apt.commonBasic.service;

import X.C473900IbR;
import X.C474470IcM;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.netapi.base.AbsNetRequester;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.appbase.netapi.base.ReqInfoCollect;
import kotlin.jvm.internal.ALambdaS331S0300000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class AbsImageXRequester extends AbsNetRequester {
    public final Chain<NetResult<C474470IcM>> LIZ(C473900IbR params) {
        Intrinsics.checkNotNullParameter(params, "params");
        ReqInfoCollect reqInfoCollect = new ReqInfoCollect("token");
        stageCreate(reqInfoCollect);
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.runOnIO();
        BdpTask.Builder builderBuildTask = buildTask("token");
        if (builderBuildTask != null) {
            chainCreate.runOnTask(builderBuildTask);
        }
        return chainCreate.map(new ALambdaS331S0300000_11(this, reqInfoCollect, params, 30));
    }
}
