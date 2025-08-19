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
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class AbsFavoriteRequester extends AbsNetRequester {
    public final BdpAppContext appContext;

    public void check_AddCollect_RequestValidOrThrow(Map<String, String> queries, Map<String, String> reqHeader) {
        Intrinsics.checkNotNullParameter(queries, "queries");
        Intrinsics.checkNotNullParameter(reqHeader, "reqHeader");
    }

    public void check_AddCollect_ResultValidOrThrow(AddCollectModel data, Map<String, String> respHeader, Map<String, String> queries, Map<String, String> reqHeader) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(respHeader, "respHeader");
        Intrinsics.checkNotNullParameter(queries, "queries");
        Intrinsics.checkNotNullParameter(reqHeader, "reqHeader");
    }

    public void check_GetCollectList_RequestValidOrThrow(Map<String, String> queries, Map<String, String> reqHeader) {
        Intrinsics.checkNotNullParameter(queries, "queries");
        Intrinsics.checkNotNullParameter(reqHeader, "reqHeader");
    }

    public void check_GetCollectList_ResultValidOrThrow(GetCollectListModel data, Map<String, String> respHeader, Map<String, String> queries, Map<String, String> reqHeader) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(respHeader, "respHeader");
        Intrinsics.checkNotNullParameter(queries, "queries");
        Intrinsics.checkNotNullParameter(reqHeader, "reqHeader");
    }

    public void check_RemoveCollect_RequestValidOrThrow(Map<String, String> queries, Map<String, String> reqHeader) {
        Intrinsics.checkNotNullParameter(queries, "queries");
        Intrinsics.checkNotNullParameter(reqHeader, "reqHeader");
    }

    public void check_RemoveCollect_ResultValidOrThrow(JSONObject data, Map<String, String> respHeader, Map<String, String> queries, Map<String, String> reqHeader) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(respHeader, "respHeader");
        Intrinsics.checkNotNullParameter(queries, "queries");
        Intrinsics.checkNotNullParameter(reqHeader, "reqHeader");
    }

    public void check_SortCollect_RequestValidOrThrow(Map<String, String> queries, Map<String, String> reqHeader) {
        Intrinsics.checkNotNullParameter(queries, "queries");
        Intrinsics.checkNotNullParameter(reqHeader, "reqHeader");
    }

    public void check_SortCollect_ResultValidOrThrow(JSONObject data, Map<String, String> respHeader, Map<String, String> queries, Map<String, String> reqHeader) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(respHeader, "respHeader");
        Intrinsics.checkNotNullParameter(queries, "queries");
        Intrinsics.checkNotNullParameter(reqHeader, "reqHeader");
    }

    public final Chain<NetResult<GetCollectListModel>> requestGetCollectList() {
        ReqInfoCollect reqInfoCollect = new ReqInfoCollect("GetCollectList");
        stageCreate(reqInfoCollect);
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.onLifecycleOnlyDestroy(this.appContext);
        chainCreate.runOnIO();
        BdpTask.Builder builderBuildTask = buildTask("GetCollectList");
        if (builderBuildTask != null) {
            chainCreate.runOnTask(builderBuildTask);
        }
        return chainCreate.map(new ALambdaS587S0200000_11(this, reqInfoCollect, 125));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsFavoriteRequester(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.appContext = appContext;
    }

    public final Chain<NetResult<AddCollectModel>> requestAddCollect(AddCollectParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        ReqInfoCollect reqInfoCollect = new ReqInfoCollect("AddCollect");
        stageCreate(reqInfoCollect);
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.onLifecycleOnlyDestroy(this.appContext);
        chainCreate.runOnIO();
        BdpTask.Builder builderBuildTask = buildTask("AddCollect");
        if (builderBuildTask != null) {
            chainCreate.runOnTask(builderBuildTask);
        }
        return chainCreate.map(new ALambdaS331S0300000_11(this, reqInfoCollect, params, 112));
    }

    public final Chain<NetResult<JSONObject>> requestRemoveCollect(RemoveCollectParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        ReqInfoCollect reqInfoCollect = new ReqInfoCollect("removeCollect");
        stageCreate(reqInfoCollect);
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.onLifecycleOnlyDestroy(this.appContext);
        chainCreate.runOnIO();
        BdpTask.Builder builderBuildTask = buildTask("removeCollect");
        if (builderBuildTask != null) {
            chainCreate.runOnTask(builderBuildTask);
        }
        return chainCreate.map(new ALambdaS331S0300000_11(this, reqInfoCollect, params, 113));
    }

    public final Chain<NetResult<JSONObject>> requestSortCollect(SortCollectParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        ReqInfoCollect reqInfoCollect = new ReqInfoCollect("SortCollect");
        stageCreate(reqInfoCollect);
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.onLifecycleOnlyDestroy(this.appContext);
        chainCreate.runOnIO();
        BdpTask.Builder builderBuildTask = buildTask("SortCollect");
        if (builderBuildTask != null) {
            chainCreate.runOnTask(builderBuildTask);
        }
        return chainCreate.map(new ALambdaS331S0300000_11(this, reqInfoCollect, params, 114));
    }
}
