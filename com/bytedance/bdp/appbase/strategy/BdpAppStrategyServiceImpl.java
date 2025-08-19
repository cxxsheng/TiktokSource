package com.bytedance.bdp.appbase.strategy;

import android.content.Context;
import android.graphics.Bitmap;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.strategy.BdpAppStrategyService;
import com.bytedance.bdp.appbase.strategy.BdpHostImageXUploadListener;
import com.bytedance.bdp.appbase.strategy.StrategyError;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpInfoService;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import java.util.Collection;
import java.util.LinkedList;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class BdpAppStrategyServiceImpl implements BdpAppStrategyService {
    public static final String AID;
    public static final Companion Companion = new Companion();
    public static final BdpHostInfo hostInfo;

    public static final class Companion {
    }

    @Override // com.bytedance.bdp.appbase.strategy.BdpAppStrategyService
    public void downloadStrategyPackage(String strategyName) {
        Intrinsics.checkNotNullParameter(strategyName, "strategyName");
    }

    @Override // com.bytedance.bdp.appbase.strategy.BdpAppStrategyService
    public int getActiveUser() {
        return -1;
    }

    @Override // com.bytedance.bdp.appbase.strategy.BdpAppStrategyService
    public int getActiveUserForColdBoot() {
        return -1;
    }

    @Override // com.bytedance.bdp.appbase.strategy.BdpAppStrategyService
    public double getModelScore(BdpAppStrategyService.modelType modelType, String awemeId) {
        Intrinsics.checkNotNullParameter(modelType, "modelType");
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        return 0.999d;
    }

    @Override // com.bytedance.bdp.appbase.strategy.BdpAppStrategyService
    public void init(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.bdp.appbase.strategy.BdpAppStrategyService
    public boolean isPitayaReady() {
        return false;
    }

    @Override // com.bytedance.bdp.appbase.strategy.BdpAppStrategyService
    public void setLoadAvgValidTime(long j) {
    }

    @Override // com.bytedance.bdp.appbase.strategy.BdpAppStrategyService
    public void setWatsonValidTime(long j) {
    }

    @Override // com.bytedance.bdp.appbase.strategy.BdpAppStrategyService
    public void updateStrategyPackage(String strategyName) {
        Intrinsics.checkNotNullParameter(strategyName, "strategyName");
    }

    @Override // com.bytedance.bdp.appbase.strategy.BdpAppStrategyService
    public JSONObject getCurrentLoadAvg() {
        return new JSONObject();
    }

    @Override // com.bytedance.bdp.appbase.strategy.BdpAppStrategyService
    public JSONObject getCurrentPythiaScore() {
        return new JSONObject();
    }

    @Override // com.bytedance.bdp.appbase.strategy.BdpAppStrategyService
    public JSONObject getCurrentWatson() {
        return new JSONObject();
    }

    static {
        BdpHostInfo hostInfo2 = ((BdpInfoService) BdpManager.getInst().getService(BdpInfoService.class)).getHostInfo();
        hostInfo = hostInfo2;
        AID = hostInfo2.getAppId();
    }

    @Override // com.bytedance.bdp.appbase.strategy.BdpAppStrategyService
    public void setStrategyConfig(JSONObject jSONObject, boolean z) {
        setStrategyConfig(jSONObject, z, null);
    }

    @Override // com.bytedance.bdp.appbase.strategy.BdpAppStrategyService
    public void setStrategyConfig(JSONObject jSONObject, boolean z, Function0<? extends JSONObject> function0) {
        if (function0 != null) {
            LinkedList<Pair<Boolean, Function0<JSONObject>>> linkedList = StrategyManager.LIZJ;
            synchronized (linkedList) {
                linkedList.add(TuplesKt.to(Boolean.valueOf(z), function0));
            }
            return;
        }
        StrategyManager.LIZ(jSONObject, z);
    }

    @Override // com.bytedance.bdp.appbase.strategy.BdpAppStrategyService
    public void pornCheck(TaskConfig taskConfig, TaskResultCallback taskResultCallback, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(taskConfig, "taskConfig");
        if (taskResultCallback != null) {
            taskResultCallback.onResult(false, new StrategyError("BDP", StrategyError.ErrorCode.UNKNOWN_EXCEPTION.getCode(), -1, "空实现", null), null, null, null);
        }
    }

    @Override // com.bytedance.bdp.appbase.strategy.BdpAppStrategyService
    public void uploadImageByImageX(Map<String, ? extends Object> params, File picFile, BdpHostImageXUploadListener callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(picFile, "picFile");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (DebugUtil.DEBUGLOG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("上传截图到imageX，入参：");
            sb.append(params);
            BdpLogger.d("BdpAppStrategyServiceImpl", StringBuilderCache.release(sb));
        }
        BdpHostImageXUploadListener.DefaultImpls.onResult$default(callback, false, null, "空实现", null, 8, null);
    }

    @Override // com.bytedance.bdp.appbase.strategy.BdpAppStrategyService
    public void executeModel(TaskConfig taskConfig, TaskResultCallback taskResultCallback, JSONObject jSONObject, Map<String, Bitmap> map) {
        Intrinsics.checkNotNullParameter(taskConfig, "taskConfig");
        inference(taskConfig, taskResultCallback, jSONObject, false);
    }

    @Override // com.bytedance.bdp.appbase.strategy.BdpAppStrategyService
    public void inference(TaskConfig taskConfig, TaskResultCallback taskResultCallback, JSONObject jSONObject, boolean z) {
        Intrinsics.checkNotNullParameter(taskConfig, "taskConfig");
        StrategyError.ErrorCode errorCode = StrategyError.ErrorCode.METHOD_NOT_IMPLEMENTED;
        if (taskResultCallback != null) {
            String domain = StrategyError.Domain.BDP.getDomain();
            int code = errorCode.getCode();
            int code2 = errorCode.getCode();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("BdpAppStrategyService.inference(): ");
            sb.append(errorCode.name());
            sb.append(" for ");
            sb.append(AID);
            taskResultCallback.onResult(false, new StrategyError(domain, code, code2, StringBuilderCache.release(sb), null), null, null, null);
        }
    }

    @Override // com.bytedance.bdp.appbase.strategy.BdpAppStrategyService
    public void inference(TaskConfig taskConfig, TaskResultCallback taskResultCallback, JSONObject jSONObject, Map<String, Bitmap> bitmapsInput, boolean z) {
        Intrinsics.checkNotNullParameter(taskConfig, "taskConfig");
        Intrinsics.checkNotNullParameter(bitmapsInput, "bitmapsInput");
        inference(taskConfig, taskResultCallback, jSONObject, z);
    }

    @Override // com.bytedance.bdp.appbase.strategy.BdpAppStrategyService
    public void partialBlankCheck(Bitmap bitmap, TaskConfig taskConfig, JSONObject data, TaskResultCallback taskResultCallback, boolean z) throws JSONException {
        boolean z2;
        Intrinsics.checkNotNullParameter(taskConfig, "taskConfig");
        Intrinsics.checkNotNullParameter(data, "data");
        if (bitmap != null && !bitmap.isRecycled()) {
            z2 = true;
        } else {
            z2 = false;
        }
        JSONObject jSONObjectPut = new JSONObject().put("result", 50).put("score", 99).put("bboxs", new JSONArray()).put("class_labels", new JSONArray((Collection) CollectionsKt__CollectionsJVMKt.listOf("blank"))).put("scores", new JSONArray());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("「半白屏检测」触发 Mock 检测, isSnapshotValid = ");
        sb.append(z2);
        sb.append(", ");
        sb.append(jSONObjectPut);
        BdpLogger.i("BdpAppStrategyServiceImpl", StringBuilderCache.release(sb));
        if (taskResultCallback != null) {
            taskResultCallback.onResult(true, null, jSONObjectPut, null, null);
        }
    }
}
