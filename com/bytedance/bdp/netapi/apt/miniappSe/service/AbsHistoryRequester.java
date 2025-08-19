package com.bytedance.bdp.netapi.apt.miniappSe.service;

import X.C1C84;
import X.C476010Ieq;
import X.C476020Ier;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.netapi.base.AbsNetRequester;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.appbase.netapi.base.ReqInfoCollect;
import kotlin.jvm.internal.ALambdaS331S0300000_11;
import kotlin.jvm.internal.ALambdaS587S0200000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public abstract class AbsHistoryRequester extends AbsNetRequester {
    public final Chain<NetResult<C1C84>> requestQueryHistory() {
        ReqInfoCollect reqInfoCollect = new ReqInfoCollect("QueryHistory");
        stageCreate(reqInfoCollect);
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.runOnIO();
        BdpTask.Builder builderBuildTask = buildTask("QueryHistory");
        if (builderBuildTask != null) {
            chainCreate.runOnTask(builderBuildTask);
        }
        return chainCreate.map(new ALambdaS587S0200000_11(this, reqInfoCollect, 101));
    }

    public final Chain<NetResult<JSONObject>> LIZ(C476010Ieq params) {
        Intrinsics.checkNotNullParameter(params, "params");
        ReqInfoCollect reqInfoCollect = new ReqInfoCollect("AddHistory");
        stageCreate(reqInfoCollect);
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.runOnIO();
        BdpTask.Builder builderBuildTask = buildTask("AddHistory");
        if (builderBuildTask != null) {
            chainCreate.runOnTask(builderBuildTask);
        }
        return chainCreate.map(new ALambdaS331S0300000_11(this, reqInfoCollect, params, 67));
    }

    public final Chain<NetResult<JSONObject>> LIZIZ(C476020Ier params) {
        Intrinsics.checkNotNullParameter(params, "params");
        ReqInfoCollect reqInfoCollect = new ReqInfoCollect("RemoveHistory");
        stageCreate(reqInfoCollect);
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.runOnIO();
        BdpTask.Builder builderBuildTask = buildTask("RemoveHistory");
        if (builderBuildTask != null) {
            chainCreate.runOnTask(builderBuildTask);
        }
        return chainCreate.map(new ALambdaS331S0300000_11(this, reqInfoCollect, params, 68));
    }
}
