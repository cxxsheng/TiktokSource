package com.bytedance.bdp.netapi.apt.miniappBasic.service;

import X.C479600Ikd;
import X.C479620Ikf;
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
public class AbsSuffixMetaRequester extends AbsNetRequester {
    public final BdpAppContext appContext;

    public void check_SuffixMeta_RequestValidOrThrow(Map<String, String> queries, Map<String, String> reqHeader) {
        Intrinsics.checkNotNullParameter(queries, "queries");
        Intrinsics.checkNotNullParameter(reqHeader, "reqHeader");
    }

    public void check_SuffixMeta_ResultValidOrThrow(C479600Ikd data, Map<String, String> respHeader, Map<String, String> queries, Map<String, String> reqHeader) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(respHeader, "respHeader");
        Intrinsics.checkNotNullParameter(queries, "queries");
        Intrinsics.checkNotNullParameter(reqHeader, "reqHeader");
    }

    public String getQuery_SuffixMeta_Bdpdeviceid() {
        return null;
    }

    public String getQuery_SuffixMeta_Bdpdeviceplatform() {
        return null;
    }

    public String getQuery_SuffixMeta_Bdpversioncode() {
        return null;
    }

    public String getQuery_SuffixMeta_Channel() {
        return null;
    }

    public String getQuery_SuffixMeta_Deviceplatform() {
        return null;
    }

    public String getQuery_SuffixMeta_Osversion() {
        return null;
    }

    public String getQuery_SuffixMeta_Sdkversion() {
        return null;
    }

    public String getQuery_SuffixMeta_Tmajssdkversion() {
        return null;
    }

    public String getQuery_SuffixMeta_Version() {
        return null;
    }

    public String getQuery_SuffixMeta_Versioncode() {
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsSuffixMetaRequester(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.appContext = appContext;
    }

    public final Chain<NetResult<C479600Ikd>> requestSuffixMeta(C479620Ikf params) {
        Intrinsics.checkNotNullParameter(params, "params");
        ReqInfoCollect reqInfoCollect = new ReqInfoCollect("SuffixMeta");
        stageCreate(reqInfoCollect);
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.runOnIO();
        BdpTask.Builder builderBuildTask = buildTask("SuffixMeta");
        if (builderBuildTask == null) {
            builderBuildTask = new BdpTask.Builder();
            builderBuildTask.onIO();
        }
        builderBuildTask.lifecycleOnlyDestroy(this.appContext);
        chainCreate.runOnTask(builderBuildTask);
        return chainCreate.map(new ALambdaS331S0300000_11(params, this, reqInfoCollect, 57));
    }
}
