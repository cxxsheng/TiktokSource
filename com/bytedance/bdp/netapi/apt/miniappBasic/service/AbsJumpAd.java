package com.bytedance.bdp.netapi.apt.miniappBasic.service;

import X.C477030IgU;
import X.C477040IgV;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.netapi.base.AbsNetRequester;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.appbase.netapi.base.ReqInfoCollect;
import kotlin.jvm.internal.ALambdaS331S0300000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class AbsJumpAd extends AbsNetRequester {
    public final Chain<NetResult<C477030IgU>> LIZ(C477040IgV params) {
        Intrinsics.checkNotNullParameter(params, "params");
        ReqInfoCollect reqInfoCollect = new ReqInfoCollect("jumpAd");
        stageCreate(reqInfoCollect);
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.runOnIO();
        BdpTask.Builder builderBuildTask = buildTask("jumpAd");
        if (builderBuildTask != null) {
            chainCreate.runOnTask(builderBuildTask);
        }
        return chainCreate.map(new ALambdaS331S0300000_11(this, reqInfoCollect, params, 46));
    }
}
