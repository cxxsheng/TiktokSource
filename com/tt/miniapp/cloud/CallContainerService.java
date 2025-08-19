package com.tt.miniapp.cloud;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.network.BdpNetResponse;
import com.tt.miniapp.jsworker.WorkerPrefetchSetting;
import com.tt.miniapp.manager.basebundle.prettrequest.PrefetchDetail;
import com.tt.miniapp.manager.basebundle.prettrequest.PrefetchSettings;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class CallContainerService extends ContextService<BdpAppContext> {
    public final ConcurrentHashMap<String, CloudPrefetchTask> prefetchTaskMap;

    public final ConcurrentHashMap<String, CloudPrefetchTask> getPrefetchTaskMap() {
        return this.prefetchTaskMap;
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
        super.onDestroy();
        this.prefetchTaskMap.clear();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CallContainerService(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.prefetchTaskMap = new ConcurrentHashMap<>();
    }

    public final Pair<PrefetchDetail, BdpNetResponse> queryPrefetchResult(CloudRequest cReq) {
        Intrinsics.checkNotNullParameter(cReq, "cReq");
        Pair<PrefetchDetail, BdpNetResponse> pairMatchPrefetchResult = matchPrefetchResult(cReq);
        cReq.getTask().setPrefetchDetail(pairMatchPrefetchResult.getFirst());
        return pairMatchPrefetchResult;
    }

    private final Pair<PrefetchDetail, BdpNetResponse> matchPrefetchResult(CloudRequest cloudRequest) {
        String appId = getAppContext().getAppInfo().getAppId();
        if (appId != null && WorkerPrefetchSetting.isRequestEnable(appId)) {
            boolean usePrefetchCache = cloudRequest.getUsePrefetchCache();
            CloudPrefetchTask task = cloudRequest.getTask();
            String prefetchKey = task.getPrefetchKey();
            if (prefetchKey == null) {
                PrefetchDetail prefetchDetail = PrefetchDetail.DEFAULT;
                prefetchDetail.setMismatchReason("prefetchKey is null");
                return TuplesKt.to(prefetchDetail, null);
            }
            CloudPrefetchTask cloudPrefetchTask = this.prefetchTaskMap.get(prefetchKey);
            if (usePrefetchCache) {
                if (cloudPrefetchTask == null) {
                    PrefetchDetail prefetchDetail2 = PrefetchDetail.NO_PREFETCH;
                    prefetchDetail2.setMismatchReason("workerCache is null");
                    return TuplesKt.to(prefetchDetail2, null);
                }
                BdpNetResponse resp = cloudPrefetchTask.getResp();
                if (resp == null) {
                    PrefetchDetail prefetchDetail3 = PrefetchDetail.NO_PREFETCH;
                    prefetchDetail3.setMismatchReason("workerResponse is null");
                    return TuplesKt.to(prefetchDetail3, null);
                }
                if (!resp.isSuccessful()) {
                    PrefetchDetail prefetchDetail4 = PrefetchDetail.PREFETCH_FAIL;
                    prefetchDetail4.setMismatchReason("workerResponse is failed");
                    return TuplesKt.to(prefetchDetail4, null);
                }
                if (System.currentTimeMillis() - task.getStartTs() > PrefetchSettings.INSTANCE.getExpiredTime()) {
                    PrefetchDetail prefetchDetail5 = PrefetchDetail.PREFETCH_EXPIRED;
                    prefetchDetail5.setMismatchReason("workerResponse is expired");
                    return TuplesKt.to(prefetchDetail5, null);
                }
                cloudPrefetchTask.getHitCount().getAndIncrement();
                if (task.getRequesting()) {
                    cloudPrefetchTask.getWaitCount().getAndIncrement();
                    return TuplesKt.to(PrefetchDetail.WAIT_RESPONSE_SUCCESS, resp);
                }
                return TuplesKt.to(PrefetchDetail.SUCCESS, resp);
            }
            PrefetchDetail prefetchDetail6 = PrefetchDetail.DEFAULT;
            if (cloudPrefetchTask != null) {
                prefetchDetail6.setMismatchReason("usePrefetchCache' is false");
                prefetchDetail6.setActualValue(prefetchKey);
            }
            return TuplesKt.to(prefetchDetail6, null);
        }
        PrefetchDetail prefetchDetail7 = PrefetchDetail.DEFAULT;
        prefetchDetail7.setMismatchReason("this miniapp not enable workerPrefetch");
        prefetchDetail7.setActualValue(appId);
        return TuplesKt.to(prefetchDetail7, null);
    }

    public final void fillJSONObject(JSONObject params) throws JSONException {
        Intrinsics.checkNotNullParameter(params, "params");
        JSONObject jSONObject = new JSONObject();
        params.put("worker_prefetch_call_container", jSONObject);
        JSONArray jSONArray = new JSONArray();
        int i = 0;
        int i2 = 0;
        for (Map.Entry<String, CloudPrefetchTask> entry : this.prefetchTaskMap.entrySet()) {
            entry.getKey();
            CloudPrefetchTask value = entry.getValue();
            int i3 = value.getHitCount().get();
            int i4 = value.getWaitCount().get();
            if (i3 > 0) {
                i2++;
            } else {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("prefetchId", value.getPrefetchKey());
                jSONObject2.put("waitCount", i4);
                jSONObject2.put("hitCount", i3);
                PrefetchDetail prefetchDetail = value.getPrefetchDetail();
                jSONObject2.put("detail", prefetchDetail.detail);
                jSONObject2.put(MiPushCommandMessage.KEY_REASON, prefetchDetail.mismatchReason);
            }
            if (i4 > 0) {
                i++;
            }
        }
        jSONObject.put("w_prefetch_wait_hit_count", i);
        jSONObject.put("w_prefetch_hit_count", i2);
        if (jSONArray.length() > 0) {
            jSONObject.put("w_prefetch_miss_list", jSONArray);
        }
    }

    public final CloudPrefetchTask getOrCreatePrefetchTask(String envID, String serviceID, String path, String str) {
        CloudPrefetchTask cloudPrefetchTaskPutIfAbsent;
        Intrinsics.checkNotNullParameter(envID, "envID");
        Intrinsics.checkNotNullParameter(serviceID, "serviceID");
        Intrinsics.checkNotNullParameter(path, "path");
        String strBuildPrefetchKey = CloudPrefetchTask.Companion.buildPrefetchKey(envID, serviceID, path, str);
        if (strBuildPrefetchKey == null) {
            return new CloudPrefetchTask(envID, serviceID, path, str);
        }
        ConcurrentHashMap<String, CloudPrefetchTask> concurrentHashMap = this.prefetchTaskMap;
        CloudPrefetchTask cloudPrefetchTask = concurrentHashMap.get(strBuildPrefetchKey);
        if (cloudPrefetchTask == null && (cloudPrefetchTaskPutIfAbsent = concurrentHashMap.putIfAbsent(strBuildPrefetchKey, (cloudPrefetchTask = new CloudPrefetchTask(envID, serviceID, path, str)))) != null) {
            cloudPrefetchTask = cloudPrefetchTaskPutIfAbsent;
        }
        return cloudPrefetchTask;
    }
}
