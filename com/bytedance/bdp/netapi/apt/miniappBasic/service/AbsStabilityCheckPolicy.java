package com.bytedance.bdp.netapi.apt.miniappBasic.service;

import X.C474410IcG;
import X.C475640IeF;
import X.C475650IeG;
import X.C475940Iej;
import X.C481260InJ;
import X.C481270InK;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.netapi.base.AbsNetRequester;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.appbase.netapi.base.ReqInfoCollect;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS331S0300000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public class AbsStabilityCheckPolicy extends AbsNetRequester {
    public final BdpAppContext appContext;

    public void check_StabilityAuthorizeQuotaApi_RequestValidOrThrow(Map<String, String> queries, Map<String, String> reqHeader, C481260InJ postData) {
        Intrinsics.checkNotNullParameter(queries, "queries");
        Intrinsics.checkNotNullParameter(reqHeader, "reqHeader");
        Intrinsics.checkNotNullParameter(postData, "postData");
    }

    public void check_StabilityAuthorizeQuotaApi_ResultValidOrThrow(C475940Iej data, Map<String, String> respHeader, Map<String, String> queries, Map<String, String> reqHeader, C481260InJ postData) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(respHeader, "respHeader");
        Intrinsics.checkNotNullParameter(queries, "queries");
        Intrinsics.checkNotNullParameter(reqHeader, "reqHeader");
        Intrinsics.checkNotNullParameter(postData, "postData");
    }

    public void check_UploadScreenshot_RequestValidOrThrow(Map<String, String> queries, Map<String, String> reqHeader, C481270InK postData) {
        Intrinsics.checkNotNullParameter(queries, "queries");
        Intrinsics.checkNotNullParameter(reqHeader, "reqHeader");
        Intrinsics.checkNotNullParameter(postData, "postData");
    }

    public void check_UploadScreenshot_ResultValidOrThrow(C474410IcG data, Map<String, String> respHeader, Map<String, String> queries, Map<String, String> reqHeader, C481270InK postData) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(respHeader, "respHeader");
        Intrinsics.checkNotNullParameter(queries, "queries");
        Intrinsics.checkNotNullParameter(reqHeader, "reqHeader");
        Intrinsics.checkNotNullParameter(postData, "postData");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsStabilityCheckPolicy(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.appContext = appContext;
    }

    public final Chain<NetResult<C475940Iej>> requestStabilityAuthorizeQuotaApi(C475650IeG params) {
        Intrinsics.checkNotNullParameter(params, "params");
        ReqInfoCollect reqInfoCollect = new ReqInfoCollect("stabilityAuthorizeQuotaApi");
        stageCreate(reqInfoCollect);
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.runOnIO();
        BdpTask.Builder builderBuildTask = buildTask("stabilityAuthorizeQuotaApi");
        if (builderBuildTask == null) {
            builderBuildTask = new BdpTask.Builder();
            builderBuildTask.onIO();
        }
        builderBuildTask.lifecycleOnlyDestroy(this.appContext);
        chainCreate.runOnTask(builderBuildTask);
        return chainCreate.map(new ALambdaS331S0300000_11(params, this, reqInfoCollect, 55));
    }

    public final Chain<NetResult<C474410IcG>> requestUploadScreenshot(C475640IeF params) {
        Intrinsics.checkNotNullParameter(params, "params");
        ReqInfoCollect reqInfoCollect = new ReqInfoCollect("uploadScreenshot");
        stageCreate(reqInfoCollect);
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.runOnIO();
        BdpTask.Builder builderBuildTask = buildTask("uploadScreenshot");
        if (builderBuildTask == null) {
            builderBuildTask = new BdpTask.Builder();
            builderBuildTask.onIO();
        }
        builderBuildTask.lifecycleOnlyDestroy(this.appContext);
        chainCreate.runOnTask(builderBuildTask);
        return chainCreate.map(new ALambdaS331S0300000_11(params, this, reqInfoCollect, 56));
    }
}
