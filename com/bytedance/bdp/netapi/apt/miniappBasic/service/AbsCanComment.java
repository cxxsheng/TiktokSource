package com.bytedance.bdp.netapi.apt.miniappBasic.service;

import X.C2227881C1n;
import X.C2227961C1v;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.netapi.base.AbsNetRequester;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.appbase.netapi.base.ReqInfoCollect;
import kotlin.jvm.internal.ALambdaS356S0300000_47;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class AbsCanComment extends AbsNetRequester {
    public final Chain<NetResult<C2227961C1v>> LIZ(C2227881C1n params) {
        Intrinsics.checkNotNullParameter(params, "params");
        ReqInfoCollect reqInfoCollect = new ReqInfoCollect("canComment");
        stageCreate(reqInfoCollect);
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.runOnIO();
        BdpTask.Builder builderBuildTask = buildTask("canComment");
        if (builderBuildTask != null) {
            chainCreate.runOnTask(builderBuildTask);
        }
        return chainCreate.map(new ALambdaS356S0300000_47(this, reqInfoCollect, params, 0));
    }
}
