package com.ss.android.ugc.aweme.miniapp_impl.bdp.service.strategy;

import X.C912470ZkA;
import android.os.SystemClock;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.strategy.PitayaPackageInfo;
import com.bytedance.bdp.appbase.strategy.StrategyError;
import com.bytedance.bdp.appbase.strategy.StrategyManager;
import com.bytedance.bdp.appbase.strategy.TaskResultCallback;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pitaya.api.PTYTaskResultCallback;
import com.bytedance.pitaya.api.bean.PTYError;
import com.bytedance.pitaya.api.bean.PTYModelInfo;
import com.bytedance.pitaya.api.bean.PTYPackageInfo;
import com.bytedance.pitaya.api.bean.PTYTaskData;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class BdpHostStrategyServiceImpl$getAdapterCallback$1 implements PTYTaskResultCallback {
    public final /* synthetic */ TaskResultCallback $callback;
    public final /* synthetic */ JSONObject $extraParams;
    public final /* synthetic */ StrategyManager.Strategy $strategy;

    public BdpHostStrategyServiceImpl$getAdapterCallback$1(JSONObject jSONObject, StrategyManager.Strategy strategy, TaskResultCallback taskResultCallback) {
        this.$extraParams = jSONObject;
        this.$strategy = strategy;
        this.$callback = taskResultCallback;
    }

    @Override // com.bytedance.pitaya.api.PTYTaskResultCallback
    public void onResult(boolean z, PTYError pTYError, PTYTaskData pTYTaskData, PTYPackageInfo pTYPackageInfo) throws JSONException {
        JSONObject params;
        StrategyError strategyError;
        JSONObject params2;
        String name;
        String version;
        String deployment;
        Integer numValueOf;
        Integer numValueOf2;
        List<PTYModelInfo> models;
        JSONObject jSONObject = this.$extraParams;
        long jElapsedRealtime = -1;
        if (jSONObject != null) {
            long jOptLong = jSONObject.optLong("start_time", -1L);
            if (jOptLong != -1) {
                jElapsedRealtime = SystemClock.elapsedRealtime() - jOptLong;
            }
        }
        JSONObject jSONObject2 = this.$extraParams;
        if (jSONObject2 != null) {
            jSONObject2.put("algorithm_duration", jElapsedRealtime);
        }
        Object[] objArr = new Object[1];
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.$strategy);
        sb.append(" inference result: ");
        String buildTime = null;
        if (pTYTaskData != null) {
            params = pTYTaskData.getParams();
        } else {
            params = null;
        }
        sb.append(params);
        sb.append(", error is ");
        sb.append(pTYError);
        objArr[0] = StringBuilderCache.release(sb);
        BdpLogger.i("BdpHostStrategyServiceImpl", objArr);
        TaskResultCallback taskResultCallback = this.$callback;
        if (taskResultCallback != null) {
            if (pTYError == null) {
                strategyError = null;
            } else {
                strategyError = new StrategyError(pTYError.getDomain(), pTYError.getCode(), pTYError.getSubCode(), pTYError.getSummary(), pTYError.getStacks());
            }
            if (pTYTaskData != null) {
                params2 = pTYTaskData.getParams();
            } else {
                params2 = null;
            }
            JSONObject jSONObject3 = this.$extraParams;
            StrategyManager.Strategy strategy = this.$strategy;
            if (pTYPackageInfo != null) {
                name = pTYPackageInfo.getName();
                version = pTYPackageInfo.getVersion();
                deployment = pTYPackageInfo.getDeployment();
                numValueOf = Integer.valueOf(pTYPackageInfo.getTaskType());
                numValueOf2 = Integer.valueOf(pTYPackageInfo.getFrom());
                buildTime = pTYPackageInfo.getBuildTime();
            } else {
                name = null;
                version = null;
                deployment = null;
                numValueOf = null;
                numValueOf2 = null;
            }
            ArrayList arrayList = new ArrayList();
            if (pTYPackageInfo != null && (models = pTYPackageInfo.getModels()) != null) {
                for (PTYModelInfo pTYModelInfo : models) {
                    arrayList.add(new C912470ZkA(pTYModelInfo.getName(), pTYModelInfo.getVersion(), pTYModelInfo.getEngineType(), pTYModelInfo.getModelGroup(), pTYModelInfo.getOriginModelPath()));
                }
            }
            taskResultCallback.onResult(z, strategyError, params2, jSONObject3, new PitayaPackageInfo(strategy, name, version, deployment, numValueOf, numValueOf2, buildTime, arrayList));
        }
    }
}
