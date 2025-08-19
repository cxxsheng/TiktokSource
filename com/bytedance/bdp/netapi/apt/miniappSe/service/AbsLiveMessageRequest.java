package com.bytedance.bdp.netapi.apt.miniappSe.service;

import X.C479090Ijo;
import X.C479120Ijr;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.netapi.base.AbsNetRequester;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.appbase.netapi.base.ReqInfoCollect;
import kotlin.jvm.internal.ALambdaS331S0300000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public class AbsLiveMessageRequest extends AbsNetRequester {
    public final BdpAppContext LIZ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsLiveMessageRequest(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.LIZ = appContext;
    }

    public final Chain<NetResult<C479120Ijr>> LIZ(C479090Ijo params) {
        Intrinsics.checkNotNullParameter(params, "params");
        ReqInfoCollect reqInfoCollect = new ReqInfoCollect("liveMessage");
        stageCreate(reqInfoCollect);
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.runOnIO();
        BdpTask.Builder builderBuildTask = buildTask("liveMessage");
        if (builderBuildTask == null) {
            builderBuildTask = new BdpTask.Builder();
            builderBuildTask.onIO();
        }
        builderBuildTask.lifecycleOnlyDestroy(this.LIZ);
        chainCreate.runOnTask(builderBuildTask);
        return chainCreate.map(new ALambdaS331S0300000_11(this, reqInfoCollect, params, 69));
    }
}
