package com.bytedance.bdp.netapi.apt.miniappBasic.service;

import X.C1C09;
import X.C1C0D;
import X.C2227851C1k;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.netapi.base.AbsNetRequester;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.appbase.netapi.base.ReqInfoCollect;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS356S0300000_47;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public class AbsQueryTaskTemplatesByAppid extends AbsNetRequester {
    public void check_QueryTaskTemplatesByAppid_RequestValidOrThrow(Map<String, String> queries, Map<String, String> reqHeader, C2227851C1k postData) {
        Intrinsics.checkNotNullParameter(queries, "queries");
        Intrinsics.checkNotNullParameter(reqHeader, "reqHeader");
        Intrinsics.checkNotNullParameter(postData, "postData");
    }

    public void check_QueryTaskTemplatesByAppid_ResultValidOrThrow(C1C09 data, Map<String, String> respHeader, Map<String, String> queries, Map<String, String> reqHeader, C2227851C1k postData) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(respHeader, "respHeader");
        Intrinsics.checkNotNullParameter(queries, "queries");
        Intrinsics.checkNotNullParameter(reqHeader, "reqHeader");
        Intrinsics.checkNotNullParameter(postData, "postData");
    }

    public String getTmaJsSdkVersionParam() {
        return null;
    }

    public String getVersionTypeParam() {
        return null;
    }

    public final Chain<NetResult<C1C09>> requestQueryTaskTemplatesByAppid(C1C0D params) {
        Intrinsics.checkNotNullParameter(params, "params");
        ReqInfoCollect reqInfoCollect = new ReqInfoCollect("queryTaskTemplatesByAppid");
        stageCreate(reqInfoCollect);
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.runOnIO();
        BdpTask.Builder builderBuildTask = buildTask("queryTaskTemplatesByAppid");
        if (builderBuildTask != null) {
            chainCreate.runOnTask(builderBuildTask);
        }
        return chainCreate.map(new ALambdaS356S0300000_47(this, reqInfoCollect, params, 1));
    }
}
