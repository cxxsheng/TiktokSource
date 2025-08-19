package com.bytedance.minigame.merge.netapi.apt.miniapp.service;

import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.netapi.base.AbsNetRequester;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.appbase.netapi.base.ReqInfoCollect;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS587S0200000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class AbsCustomerServiceRequester extends AbsNetRequester {
    public final BdpAppContext appContext;

    public void check_GenerateUrl_RequestValidOrThrow(Map<String, String> queries, Map<String, String> reqHeader) {
        Intrinsics.checkNotNullParameter(queries, "queries");
        Intrinsics.checkNotNullParameter(reqHeader, "reqHeader");
    }

    public void check_GenerateUrl_ResultValidOrThrow(GenerateUrlModel data, Map<String, String> respHeader, Map<String, String> queries, Map<String, String> reqHeader) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(respHeader, "respHeader");
        Intrinsics.checkNotNullParameter(queries, "queries");
        Intrinsics.checkNotNullParameter(reqHeader, "reqHeader");
    }

    public abstract String getUidParam();

    public final Chain<NetResult<GenerateUrlModel>> requestGenerateUrl() {
        ReqInfoCollect reqInfoCollect = new ReqInfoCollect("generateUrl");
        stageCreate(reqInfoCollect);
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.onLifecycleOnlyDestroy(this.appContext);
        chainCreate.runOnIO();
        BdpTask.Builder builderBuildTask = buildTask("generateUrl");
        if (builderBuildTask != null) {
            chainCreate.runOnTask(builderBuildTask);
        }
        return chainCreate.map(new ALambdaS587S0200000_11(this, reqInfoCollect, 124));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsCustomerServiceRequester(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.appContext = appContext;
    }
}
