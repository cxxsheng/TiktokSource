package com.bytedance.bdp.netapi.apt.ecoCore.service;

import X.C485430Iu2;
import X.C485450Iu4;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.netapi.base.AbsNetRequester;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.appbase.netapi.base.ReqInfoCollect;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS331S0300000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class AbsXPluginDebugPermissionsRequester extends AbsNetRequester {
    public void check_XPluginDebugPermissions_RequestValidOrThrow(Map<String, String> queries, Map<String, String> reqHeader) {
        Intrinsics.checkNotNullParameter(queries, "queries");
        Intrinsics.checkNotNullParameter(reqHeader, "reqHeader");
    }

    public void check_XPluginDebugPermissions_ResultValidOrThrow(C485450Iu4 data, Map<String, String> respHeader, Map<String, String> queries, Map<String, String> reqHeader) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(respHeader, "respHeader");
        Intrinsics.checkNotNullParameter(queries, "queries");
        Intrinsics.checkNotNullParameter(reqHeader, "reqHeader");
    }

    public String getHeader_XPluginDebugPermissions_XTTENV() {
        return null;
    }

    public abstract String getQuery_XPluginDebugPermissions_Uid();

    public final Chain<NetResult<C485450Iu4>> requestXPluginDebugPermissions(C485430Iu2 params) {
        Intrinsics.checkNotNullParameter(params, "params");
        ReqInfoCollect reqInfoCollect = new ReqInfoCollect("XPluginDebugPermissions");
        stageCreate(reqInfoCollect);
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.runOnIO();
        BdpTask.Builder builderBuildTask = buildTask("XPluginDebugPermissions");
        if (builderBuildTask != null) {
            chainCreate.runOnTask(builderBuildTask);
        }
        return chainCreate.map(new ALambdaS331S0300000_11(this, reqInfoCollect, params, 37));
    }
}
