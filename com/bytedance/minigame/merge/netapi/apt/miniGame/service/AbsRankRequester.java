package com.bytedance.minigame.merge.netapi.apt.miniGame.service;

import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.netapi.base.AbsNetRequester;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.appbase.netapi.base.ReqInfoCollect;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS331S0300000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class AbsRankRequester extends AbsNetRequester {
    public final BdpAppContext appContext;

    public void check_GetRank_RequestValidOrThrow(Map<String, String> queries, Map<String, String> reqHeader) {
        Intrinsics.checkNotNullParameter(queries, "queries");
        Intrinsics.checkNotNullParameter(reqHeader, "reqHeader");
    }

    public void check_GetRank_ResultValidOrThrow(JSONObject data, Map<String, String> respHeader, Map<String, String> queries, Map<String, String> reqHeader) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(respHeader, "respHeader");
        Intrinsics.checkNotNullParameter(queries, "queries");
        Intrinsics.checkNotNullParameter(reqHeader, "reqHeader");
    }

    public void check_SetRank_RequestValidOrThrow(Map<String, String> queries, Map<String, String> reqHeader, SetRankObj postData) {
        Intrinsics.checkNotNullParameter(queries, "queries");
        Intrinsics.checkNotNullParameter(reqHeader, "reqHeader");
        Intrinsics.checkNotNullParameter(postData, "postData");
    }

    public void check_SetRank_ResultValidOrThrow(JSONObject data, Map<String, String> respHeader, Map<String, String> queries, Map<String, String> reqHeader, SetRankObj postData) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(respHeader, "respHeader");
        Intrinsics.checkNotNullParameter(queries, "queries");
        Intrinsics.checkNotNullParameter(reqHeader, "reqHeader");
        Intrinsics.checkNotNullParameter(postData, "postData");
    }

    public void check_SetUserGroup_RequestValidOrThrow(Map<String, String> queries, Map<String, String> reqHeader, SetUserGroupObj postData) {
        Intrinsics.checkNotNullParameter(queries, "queries");
        Intrinsics.checkNotNullParameter(reqHeader, "reqHeader");
        Intrinsics.checkNotNullParameter(postData, "postData");
    }

    public void check_SetUserGroup_ResultValidOrThrow(JSONObject data, Map<String, String> respHeader, Map<String, String> queries, Map<String, String> reqHeader, SetUserGroupObj postData) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(respHeader, "respHeader");
        Intrinsics.checkNotNullParameter(queries, "queries");
        Intrinsics.checkNotNullParameter(reqHeader, "reqHeader");
        Intrinsics.checkNotNullParameter(postData, "postData");
    }

    public String getQuery_GetRank_ScopeToken() {
        return null;
    }

    public String getQuery_GetRank_ScopeType() {
        return null;
    }

    public String getRankScopesParam() {
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsRankRequester(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.appContext = appContext;
    }

    public final Chain<NetResult<JSONObject>> requestGetRank(GetRankParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        ReqInfoCollect reqInfoCollect = new ReqInfoCollect("GetRank");
        stageCreate(reqInfoCollect);
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.onLifecycleOnlyDestroy(this.appContext);
        chainCreate.runOnIO();
        BdpTask.Builder builderBuildTask = buildTask("GetRank");
        if (builderBuildTask != null) {
            chainCreate.runOnTask(builderBuildTask);
        }
        return chainCreate.map(new ALambdaS331S0300000_11(this, reqInfoCollect, params, 108));
    }

    public final Chain<NetResult<JSONObject>> requestSetRank(SetRankParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        ReqInfoCollect reqInfoCollect = new ReqInfoCollect("SetRank");
        stageCreate(reqInfoCollect);
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.onLifecycleOnlyDestroy(this.appContext);
        chainCreate.runOnIO();
        BdpTask.Builder builderBuildTask = buildTask("SetRank");
        if (builderBuildTask != null) {
            chainCreate.runOnTask(builderBuildTask);
        }
        return chainCreate.map(new ALambdaS331S0300000_11(this, reqInfoCollect, params, 109));
    }

    public final Chain<NetResult<JSONObject>> requestSetUserGroup(SetUserGroupParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        ReqInfoCollect reqInfoCollect = new ReqInfoCollect("SetUserGroup");
        stageCreate(reqInfoCollect);
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.onLifecycleOnlyDestroy(this.appContext);
        chainCreate.runOnIO();
        BdpTask.Builder builderBuildTask = buildTask("SetUserGroup");
        if (builderBuildTask != null) {
            chainCreate.runOnTask(builderBuildTask);
        }
        return chainCreate.map(new ALambdaS331S0300000_11(this, reqInfoCollect, params, 110));
    }
}
