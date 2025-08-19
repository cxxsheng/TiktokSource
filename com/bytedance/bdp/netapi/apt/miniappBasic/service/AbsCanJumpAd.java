package com.bytedance.bdp.netapi.apt.miniappBasic.service;

import X.C477060IgX;
import X.C477080IgZ;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.netapi.base.AbsNetRequester;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.appbase.netapi.base.ReqInfoCollect;
import kotlin.jvm.internal.ALambdaS331S0300000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class AbsCanJumpAd extends AbsNetRequester {
    public final Chain<NetResult<C477080IgZ>> LIZ(C477060IgX params) {
        Intrinsics.checkNotNullParameter(params, "params");
        ReqInfoCollect reqInfoCollect = new ReqInfoCollect("canJumpAd");
        stageCreate(reqInfoCollect);
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.runOnIO();
        BdpTask.Builder builderBuildTask = buildTask("canJumpAd");
        if (builderBuildTask != null) {
            chainCreate.runOnTask(builderBuildTask);
        }
        return chainCreate.map(new ALambdaS331S0300000_11(this, reqInfoCollect, params, 42));
    }
}
