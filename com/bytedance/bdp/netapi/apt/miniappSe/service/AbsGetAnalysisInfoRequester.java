package com.bytedance.bdp.netapi.apt.miniappSe.service;

import X.C478910IjW;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.netapi.base.AbsNetRequester;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.appbase.netapi.base.ReqInfoCollect;
import kotlin.jvm.internal.ALambdaS587S0200000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class AbsGetAnalysisInfoRequester extends AbsNetRequester {
    public final BdpAppContext LIZ;

    public final Chain<NetResult<C478910IjW>> LIZ() {
        ReqInfoCollect reqInfoCollect = new ReqInfoCollect("GetAnalysisInfo");
        stageCreate(reqInfoCollect);
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.runOnIO();
        BdpTask.Builder builderBuildTask = buildTask("GetAnalysisInfo");
        if (builderBuildTask == null) {
            builderBuildTask = new BdpTask.Builder();
            builderBuildTask.onIO();
        }
        builderBuildTask.lifecycleOnlyDestroy(this.LIZ);
        chainCreate.runOnTask(builderBuildTask);
        return chainCreate.map(new ALambdaS587S0200000_11(this, reqInfoCollect, 100));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsGetAnalysisInfoRequester(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.LIZ = appContext;
    }
}
