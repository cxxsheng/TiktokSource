package com.bytedance.minigame.merge.netapi.apt.miniapp.service;

import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.netapi.base.AbsNetRequester;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.appbase.netapi.base.ReqInfoCollect;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS331S0300000_11;
import kotlin.jvm.internal.ALambdaS587S0200000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class AbsSubscribeRequester extends AbsNetRequester {
    public final BdpAppContext appContext;

    public void check_SubscribeQuery_RequestValidOrThrow(Map<String, String> queries, Map<String, String> reqHeader) {
        Intrinsics.checkNotNullParameter(queries, "queries");
        Intrinsics.checkNotNullParameter(reqHeader, "reqHeader");
    }

    public void check_SubscribeQuery_ResultValidOrThrow(SubscribeQueryModel data, Map<String, String> respHeader, Map<String, String> queries, Map<String, String> reqHeader) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(respHeader, "respHeader");
        Intrinsics.checkNotNullParameter(queries, "queries");
        Intrinsics.checkNotNullParameter(reqHeader, "reqHeader");
    }

    public void check_SubscribeShow_RequestValidOrThrow(Map<String, String> queries, Map<String, String> reqHeader, SubscribeShowObj postData) {
        Intrinsics.checkNotNullParameter(queries, "queries");
        Intrinsics.checkNotNullParameter(reqHeader, "reqHeader");
        Intrinsics.checkNotNullParameter(postData, "postData");
    }

    public void check_SubscribeShow_ResultValidOrThrow(SubscribeShowModel data, Map<String, String> respHeader, Map<String, String> queries, Map<String, String> reqHeader, SubscribeShowObj postData) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(respHeader, "respHeader");
        Intrinsics.checkNotNullParameter(queries, "queries");
        Intrinsics.checkNotNullParameter(reqHeader, "reqHeader");
        Intrinsics.checkNotNullParameter(postData, "postData");
    }

    public void check_SubscribeUpdate_RequestValidOrThrow(Map<String, String> queries, Map<String, String> reqHeader, SubscribeUpdateObj postData) {
        Intrinsics.checkNotNullParameter(queries, "queries");
        Intrinsics.checkNotNullParameter(reqHeader, "reqHeader");
        Intrinsics.checkNotNullParameter(postData, "postData");
    }

    public void check_SubscribeUpdate_ResultValidOrThrow(SubscribeUpdateModel data, Map<String, String> respHeader, Map<String, String> queries, Map<String, String> reqHeader, SubscribeUpdateObj postData) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(respHeader, "respHeader");
        Intrinsics.checkNotNullParameter(queries, "queries");
        Intrinsics.checkNotNullParameter(reqHeader, "reqHeader");
        Intrinsics.checkNotNullParameter(postData, "postData");
    }

    public void check_Subscribe_RequestValidOrThrow(Map<String, String> queries, Map<String, String> reqHeader, SubscribeObj postData) {
        Intrinsics.checkNotNullParameter(queries, "queries");
        Intrinsics.checkNotNullParameter(reqHeader, "reqHeader");
        Intrinsics.checkNotNullParameter(postData, "postData");
    }

    public void check_Subscribe_ResultValidOrThrow(SubscribeModel data, Map<String, String> respHeader, Map<String, String> queries, Map<String, String> reqHeader, SubscribeObj postData) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(respHeader, "respHeader");
        Intrinsics.checkNotNullParameter(queries, "queries");
        Intrinsics.checkNotNullParameter(reqHeader, "reqHeader");
        Intrinsics.checkNotNullParameter(postData, "postData");
    }

    public abstract long getAidNumParam();

    public final Chain<NetResult<SubscribeQueryModel>> requestSubscribeQuery() {
        ReqInfoCollect reqInfoCollect = new ReqInfoCollect("SubscribeQuery");
        stageCreate(reqInfoCollect);
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.onLifecycleOnlyDestroy(this.appContext);
        chainCreate.runOnIO();
        BdpTask.Builder builderBuildTask = buildTask("SubscribeQuery");
        if (builderBuildTask != null) {
            chainCreate.runOnTask(builderBuildTask);
        }
        return chainCreate.map(new ALambdaS587S0200000_11(this, reqInfoCollect, 130));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsSubscribeRequester(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.appContext = appContext;
    }

    public final Chain<NetResult<SubscribeModel>> requestSubscribe(SubscribeParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        ReqInfoCollect reqInfoCollect = new ReqInfoCollect("Subscribe");
        stageCreate(reqInfoCollect);
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.onLifecycleOnlyDestroy(this.appContext);
        chainCreate.runOnIO();
        BdpTask.Builder builderBuildTask = buildTask("Subscribe");
        if (builderBuildTask != null) {
            chainCreate.runOnTask(builderBuildTask);
        }
        return chainCreate.map(new ALambdaS331S0300000_11(this, reqInfoCollect, params, 129));
    }

    public final Chain<NetResult<SubscribeShowModel>> requestSubscribeShow(SubscribeShowParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        ReqInfoCollect reqInfoCollect = new ReqInfoCollect("SubscribeShow");
        stageCreate(reqInfoCollect);
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.onLifecycleOnlyDestroy(this.appContext);
        chainCreate.runOnIO();
        BdpTask.Builder builderBuildTask = buildTask("SubscribeShow");
        if (builderBuildTask != null) {
            chainCreate.runOnTask(builderBuildTask);
        }
        return chainCreate.map(new ALambdaS331S0300000_11(this, reqInfoCollect, params, 130));
    }

    public final Chain<NetResult<SubscribeUpdateModel>> requestSubscribeUpdate(SubscribeUpdateParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        ReqInfoCollect reqInfoCollect = new ReqInfoCollect("SubscribeUpdate");
        stageCreate(reqInfoCollect);
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.onLifecycleOnlyDestroy(this.appContext);
        chainCreate.runOnIO();
        BdpTask.Builder builderBuildTask = buildTask("SubscribeUpdate");
        if (builderBuildTask != null) {
            chainCreate.runOnTask(builderBuildTask);
        }
        return chainCreate.map(new ALambdaS331S0300000_11(this, reqInfoCollect, params, 131));
    }
}
