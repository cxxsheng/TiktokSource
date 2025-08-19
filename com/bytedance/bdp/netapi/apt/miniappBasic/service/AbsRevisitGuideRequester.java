package com.bytedance.bdp.netapi.apt.miniappBasic.service;

import X.C2227351Bzm;
import X.C2227441Bzv;
import X.C2227841C1j;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.netapi.base.AbsNetRequester;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.appbase.netapi.base.ReqInfoCollect;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS356S0300000_47;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public abstract class AbsRevisitGuideRequester extends AbsNetRequester {
    public final BdpAppContext appContext;

    public void check_UploadUsingInfo_RequestValidOrThrow(Map<String, String> queries, Map<String, String> reqHeader, C2227351Bzm postData) {
        Intrinsics.checkNotNullParameter(queries, "queries");
        Intrinsics.checkNotNullParameter(reqHeader, "reqHeader");
        Intrinsics.checkNotNullParameter(postData, "postData");
    }

    public void check_UploadUsingInfo_ResultValidOrThrow(C2227841C1j data, Map<String, String> respHeader, Map<String, String> queries, Map<String, String> reqHeader, C2227351Bzm postData) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(respHeader, "respHeader");
        Intrinsics.checkNotNullParameter(queries, "queries");
        Intrinsics.checkNotNullParameter(reqHeader, "reqHeader");
        Intrinsics.checkNotNullParameter(postData, "postData");
    }

    public String getInfoBizExtraParam() {
        return null;
    }

    public abstract String getPagePathParam();

    public abstract long getShowAdTimesParam();

    public abstract long getTimestampParam();

    public abstract long getUseDurationParam();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsRevisitGuideRequester(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.appContext = appContext;
    }

    public final Chain<NetResult<C2227841C1j>> requestUploadUsingInfo(C2227441Bzv params) {
        Intrinsics.checkNotNullParameter(params, "params");
        ReqInfoCollect reqInfoCollect = new ReqInfoCollect("uploadUsingInfo");
        stageCreate(reqInfoCollect);
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.runOnIO();
        BdpTask.Builder builderBuildTask = buildTask("uploadUsingInfo");
        if (builderBuildTask == null) {
            builderBuildTask = new BdpTask.Builder();
            builderBuildTask.onIO();
        }
        builderBuildTask.lifecycleOnlyDestroy(this.appContext);
        chainCreate.runOnTask(builderBuildTask);
        return chainCreate.map(new ALambdaS356S0300000_47(this, reqInfoCollect, params, 2));
    }
}
