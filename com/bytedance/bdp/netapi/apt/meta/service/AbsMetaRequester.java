package com.bytedance.bdp.netapi.apt.meta.service;

import android.net.Uri;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.netapi.base.AbsNetRequester;
import com.bytedance.bdp.appbase.netapi.base.DefLocalErrorCode;
import com.bytedance.bdp.appbase.netapi.base.ErrorCode;
import com.bytedance.bdp.appbase.netapi.base.ErrorInfo;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.appbase.netapi.base.ReqInfoCollect;
import com.bytedance.bdp.appbase.netapi.base.ReqParamError;
import com.bytedance.bdp.appbase.netapi.base.RequestCallback;
import com.bytedance.bdp.netapi.apt.meta.service.AbsMetaRequester;
import com.bytedance.bdp.netapi.apt.meta.service.BatchGameMetaModel;
import com.bytedance.bdp.netapi.apt.meta.service.BatchGameMetaParams;
import com.bytedance.bdp.netapi.apt.meta.service.BatchMetaModel;
import com.bytedance.bdp.netapi.apt.meta.service.BatchMetaParams;
import com.bytedance.bdp.netapi.apt.meta.service.GameMetaFromCDNModel;
import com.bytedance.bdp.netapi.apt.meta.service.GameMetaModel;
import com.bytedance.bdp.netapi.apt.meta.service.GameMetaParams;
import com.bytedance.bdp.netapi.apt.meta.service.LiveMetaModel;
import com.bytedance.bdp.netapi.apt.meta.service.LiveMetaParams;
import com.bytedance.bdp.netapi.apt.meta.service.MetaModel;
import com.bytedance.bdp.netapi.apt.meta.service.MetaParams;
import com.bytedance.bdp.serviceapi.defaults.network.BdpRequest;
import com.bytedance.bdp.serviceapi.defaults.network.BdpResponse;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.scene.Scene;
import com.coremedia.iso.boxes.MetaBox;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public abstract class AbsMetaRequester extends AbsNetRequester {
    public void check_BatchGameMeta_RequestValidOrThrow(Map<String, String> queries, Map<String, String> reqHeader) {
        Intrinsics.checkNotNullParameter(queries, "queries");
        Intrinsics.checkNotNullParameter(reqHeader, "reqHeader");
    }

    public void check_BatchGameMeta_ResultValidOrThrow(BatchGameMetaModel data, Map<String, String> respHeader, Map<String, String> queries, Map<String, String> reqHeader) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(respHeader, "respHeader");
        Intrinsics.checkNotNullParameter(queries, "queries");
        Intrinsics.checkNotNullParameter(reqHeader, "reqHeader");
    }

    public void check_BatchMeta_RequestValidOrThrow(Map<String, String> queries, Map<String, String> reqHeader) {
        Intrinsics.checkNotNullParameter(queries, "queries");
        Intrinsics.checkNotNullParameter(reqHeader, "reqHeader");
    }

    public void check_BatchMeta_ResultValidOrThrow(BatchMetaModel data, Map<String, String> respHeader, Map<String, String> queries, Map<String, String> reqHeader) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(respHeader, "respHeader");
        Intrinsics.checkNotNullParameter(queries, "queries");
        Intrinsics.checkNotNullParameter(reqHeader, "reqHeader");
    }

    public void check_GameMetaFromCDN_RequestValidOrThrow(Map<String, String> queries, Map<String, String> reqHeader) {
        Intrinsics.checkNotNullParameter(queries, "queries");
        Intrinsics.checkNotNullParameter(reqHeader, "reqHeader");
    }

    public void check_GameMetaFromCDN_ResultValidOrThrow(GameMetaFromCDNModel data, Map<String, String> respHeader, Map<String, String> queries, Map<String, String> reqHeader) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(respHeader, "respHeader");
        Intrinsics.checkNotNullParameter(queries, "queries");
        Intrinsics.checkNotNullParameter(reqHeader, "reqHeader");
    }

    public void check_GameMeta_RequestValidOrThrow(Map<String, String> queries, Map<String, String> reqHeader) {
        Intrinsics.checkNotNullParameter(queries, "queries");
        Intrinsics.checkNotNullParameter(reqHeader, "reqHeader");
    }

    public void check_GameMeta_ResultValidOrThrow(GameMetaModel data, Map<String, String> respHeader, Map<String, String> queries, Map<String, String> reqHeader) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(respHeader, "respHeader");
        Intrinsics.checkNotNullParameter(queries, "queries");
        Intrinsics.checkNotNullParameter(reqHeader, "reqHeader");
    }

    public void check_LiveMeta_RequestValidOrThrow(Map<String, String> queries, Map<String, String> reqHeader) {
        Intrinsics.checkNotNullParameter(queries, "queries");
        Intrinsics.checkNotNullParameter(reqHeader, "reqHeader");
    }

    public void check_LiveMeta_ResultValidOrThrow(LiveMetaModel data, Map<String, String> respHeader, Map<String, String> queries, Map<String, String> reqHeader) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(respHeader, "respHeader");
        Intrinsics.checkNotNullParameter(queries, "queries");
        Intrinsics.checkNotNullParameter(reqHeader, "reqHeader");
    }

    public void check_Meta_RequestValidOrThrow(Map<String, String> queries, Map<String, String> reqHeader) {
        Intrinsics.checkNotNullParameter(queries, "queries");
        Intrinsics.checkNotNullParameter(reqHeader, "reqHeader");
    }

    public void check_Meta_ResultValidOrThrow(MetaModel data, Map<String, String> respHeader, Map<String, String> queries, Map<String, String> reqHeader) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(respHeader, "respHeader");
        Intrinsics.checkNotNullParameter(queries, "queries");
        Intrinsics.checkNotNullParameter(reqHeader, "reqHeader");
    }

    public abstract String getAbi64Param();

    public String getAdExperimentParam() {
        return null;
    }

    public String getBdpJsSdkVersionParam() {
        return null;
    }

    public String getBdpSdkVersionParam() {
        return null;
    }

    public String getHeader_GameMeta_XTTENV() {
        return null;
    }

    public String getHeader_GameMeta_Xgwtype() {
        return null;
    }

    public String getHeader_LiveMeta_XTTENV() {
        return null;
    }

    public String getHeader_LiveMeta_Xgwtype() {
        return null;
    }

    public String getHeader_Meta_XTTENV() {
        return null;
    }

    public String getHeader_Meta_XUSEPPE() {
        return null;
    }

    public String getHeader_Meta_Xgwtype() {
        return null;
    }

    public String getIsSttpkgParam() {
        return null;
    }

    public abstract String getOsVersionParam();

    public String getPkgExperimentParam() {
        return null;
    }

    public String getQuery_BatchGameMeta_Bdpdeviceplatform() {
        return "Android";
    }

    public String getQuery_BatchGameMeta_Deviceplatform() {
        return "Android";
    }

    public String getQuery_BatchMeta_Bdpdeviceplatform() {
        return "Android";
    }

    public String getQuery_BatchMeta_Deviceplatform() {
        return "Android";
    }

    public String getQuery_GameMeta_Bdpdeviceplatform() {
        return "Android";
    }

    public String getQuery_GameMeta_Deviceplatform() {
        return "Android";
    }

    public String getQuery_LiveMeta_Bdpdeviceplatform() {
        return "Android";
    }

    public String getQuery_LiveMeta_Deviceplatform() {
        return "Android";
    }

    public String getQuery_Meta_Bdpdeviceplatform() {
        return "Android";
    }

    public String getQuery_Meta_Deviceplatform() {
        return "Android";
    }

    public String getSumUidParam() {
        return null;
    }

    public String getTmaAnnieJsSdkVersionParam() {
        return null;
    }

    public String getTmaJsSdkVersionParam() {
        return null;
    }

    public abstract String getTtCodeParam();

    public final void requestBatchGameMeta(final BatchGameMetaParams params, final RequestCallback<BatchGameMetaModel> callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        final ReqInfoCollect reqInfoCollect = new ReqInfoCollect("batchGameMeta");
        stageCreate(reqInfoCollect);
        Runnable runnable = new Runnable() { // from class: X.0If4
            public CallbackRunnable _d_p;

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public final void run() {
                NetResult<BatchGameMetaModel> netResult;
                String gameHostUrl;
                BatchGameMetaParams batchGameMetaParams;
                int i;
                String str;
                try {
                    params.getClass();
                    gameHostUrl = this.getGameHostUrl("batchGameMeta");
                    params.getClass();
                    this.stageStartUp(reqInfoCollect, gameHostUrl, "/mgplatform/api/apps/BatchMeta");
                    batchGameMetaParams = params;
                } finally {
                    try {
                        this.stageFinish(reqInfoCollect, netResult, "micro_game");
                        callback.onResult(netResult);
                        return;
                    } catch (Throwable th) {
                    }
                }
                if (batchGameMetaParams.LIZ.length() == 0) {
                    str = "queryVersion is empty!";
                } else if (batchGameMetaParams.LIZIZ.length() == 0) {
                    str = "queryAppidList is empty!";
                } else {
                    HashMap map = new HashMap();
                    String tmaJsSdkVersionParam = this.getTmaJsSdkVersionParam();
                    if (tmaJsSdkVersionParam != null) {
                        map.put("tma_jssdk_version", tmaJsSdkVersionParam);
                    }
                    String bdpJsSdkVersionParam = this.getBdpJsSdkVersionParam();
                    if (bdpJsSdkVersionParam != null) {
                        map.put("bdp_jssdk_version", bdpJsSdkVersionParam);
                    }
                    String tmaAnnieJsSdkVersionParam = this.getTmaAnnieJsSdkVersionParam();
                    if (tmaAnnieJsSdkVersionParam != null) {
                        map.put("tma_annie_jssdk_version", tmaAnnieJsSdkVersionParam);
                    }
                    String bdpSdkVersionParam = this.getBdpSdkVersionParam();
                    if (bdpSdkVersionParam != null) {
                        map.put("bdp_sdk_version", bdpSdkVersionParam);
                    }
                    map.put("version", params.LIZ);
                    map.put("appidList", params.LIZIZ);
                    String ttCodeParam = this.getTtCodeParam();
                    if (ttCodeParam.length() == 0) {
                        throw new ReqParamError("ttcode is empty!");
                    }
                    map.put("ttcode", ttCodeParam);
                    map.put("aid", this.getAidParam());
                    map.put("version_code", this.getHostVersionCodeParam());
                    map.put("bdp_version_code", this.getHostVersionCodeParam());
                    map.put("bdp_device_id", this.getDeviceIdParam());
                    map.put("channel", this.getChannelParam());
                    String query_BatchGameMeta_Deviceplatform = this.getQuery_BatchGameMeta_Deviceplatform();
                    if (query_BatchGameMeta_Deviceplatform.length() == 0) {
                        throw new ReqParamError("device_platform is empty!");
                    }
                    map.put("device_platform", query_BatchGameMeta_Deviceplatform);
                    String query_BatchGameMeta_Bdpdeviceplatform = this.getQuery_BatchGameMeta_Bdpdeviceplatform();
                    if (query_BatchGameMeta_Bdpdeviceplatform.length() == 0) {
                        throw new ReqParamError("bdp_device_platform is empty!");
                    }
                    map.put("bdp_device_platform", query_BatchGameMeta_Bdpdeviceplatform);
                    String osVersionParam = this.getOsVersionParam();
                    if (osVersionParam.length() == 0) {
                        throw new ReqParamError("os_version is empty!");
                    }
                    map.put("os_version", osVersionParam);
                    String abi64Param = this.getAbi64Param();
                    if (abi64Param.length() == 0) {
                        throw new ReqParamError("abi_64 is empty!");
                    }
                    map.put("abi_64", abi64Param);
                    String pkgExperimentParam = this.getPkgExperimentParam();
                    if (pkgExperimentParam != null) {
                        map.put("pkg_experiment", pkgExperimentParam);
                    }
                    String isSttpkgParam = this.getIsSttpkgParam();
                    if (isSttpkgParam != null) {
                        map.put("is_sttpkg", isSttpkgParam);
                    }
                    Uri.Builder builderPath = Uri.parse(gameHostUrl).buildUpon().path("/mgplatform/api/apps/BatchMeta");
                    for (Map.Entry entry : map.entrySet()) {
                        builderPath.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
                    }
                    BdpRequest bdpRequest = new BdpRequest();
                    bdpRequest.setUrl(builderPath.build().toString());
                    bdpRequest.setMethod("GET");
                    bdpRequest.setDyeTagType(Boolean.FALSE);
                    params.getClass();
                    bdpRequest.setConnectTimeOut(6000L);
                    bdpRequest.setWriteTimeOut(6000L);
                    bdpRequest.setReadTimeOut(6000L);
                    AbsMetaRequester absMetaRequester = this;
                    Map<String, String> headers = bdpRequest.getHeaders();
                    Intrinsics.checkNotNullExpressionValue(headers, "request.headers");
                    absMetaRequester.check_BatchGameMeta_RequestValidOrThrow(map, headers);
                    this.stageRequest(reqInfoCollect, map, bdpRequest);
                    BdpResponse bdpResponseDoRequest = this.doRequest("batchGameMeta", bdpRequest);
                    this.stageResponse(reqInfoCollect, bdpResponseDoRequest);
                    if (bdpResponseDoRequest.isSuccessful()) {
                        JSONObject jSONObject = new JSONObject(bdpResponseDoRequest.getStringBody());
                        JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(jSONObject, "data");
                        ArrayList arrayList = new ArrayList();
                        int length = jSONArray.length();
                        for (i = 0; i < length; i++) {
                            arrayList.add(JSONArrayProtectorUtils.getString(jSONArray, i));
                        }
                        BatchGameMetaModel batchGameMetaModel = new BatchGameMetaModel(arrayList, jSONObject);
                        AbsMetaRequester absMetaRequester2 = this;
                        Map<String, String> headers2 = bdpResponseDoRequest.getHeaders();
                        Intrinsics.checkNotNullExpressionValue(headers2, "response.headers");
                        Map<String, String> headers3 = bdpRequest.getHeaders();
                        Intrinsics.checkNotNullExpressionValue(headers3, "request.headers");
                        absMetaRequester2.check_BatchGameMeta_ResultValidOrThrow(batchGameMetaModel, headers2, map, headers3);
                        ErrorCode errorCode = DefLocalErrorCode.success;
                        netResult = new NetResult<>(batchGameMetaModel, jSONObject, bdpResponseDoRequest.getHeaders(), new ErrorInfo(errorCode.code, errorCode.msg));
                    } else {
                        AbsMetaRequester absMetaRequester3 = this;
                        int code = bdpResponseDoRequest.getCode();
                        String message = bdpResponseDoRequest.getMessage();
                        if (message == null) {
                            message = "";
                        }
                        netResult = new NetResult<>(null, null, bdpResponseDoRequest.getHeaders(), absMetaRequester3.createNetErrorInfo(code, message, bdpResponseDoRequest.getThrowable()));
                    }
                    this.stageFinish(reqInfoCollect, netResult, "micro_game");
                    callback.onResult(netResult);
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("API : batchGameMeta request param ");
                sb.append(str);
                throw new ReqParamError(StringBuilderCache.release(sb));
            }
        };
        BdpTask.Builder builderBuildTask = buildTask("batchGameMeta");
        if (builderBuildTask == null) {
            builderBuildTask = new BdpTask.Builder();
        }
        builderBuildTask.onIO();
        builderBuildTask.runnable(runnable);
        builderBuildTask.start();
    }

    public final void requestBatchMeta(final BatchMetaParams params, final RequestCallback<BatchMetaModel> callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        final ReqInfoCollect reqInfoCollect = new ReqInfoCollect("batchMeta");
        stageCreate(reqInfoCollect);
        Runnable runnable = new Runnable() { // from class: X.0If3
            public CallbackRunnable _d_p;

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public final void run() {
                NetResult<BatchMetaModel> netResult;
                String hostUrl;
                String str;
                BatchMetaParams batchMetaParams;
                int i;
                String str2;
                try {
                    hostUrl = params.hostUrl;
                    if (hostUrl == null) {
                        hostUrl = this.getHostUrl("batchMeta");
                    }
                    str = params.path;
                    if (str == null) {
                        str = "/api/apps/BatchMeta";
                    }
                    this.stageStartUp(reqInfoCollect, hostUrl, str);
                    batchMetaParams = params;
                } finally {
                    try {
                        this.stageFinish(reqInfoCollect, netResult, "");
                        callback.onResult(netResult);
                        return;
                    } catch (Throwable th) {
                    }
                }
                if (batchMetaParams.LIZ.length() == 0) {
                    str2 = "queryVersion is empty!";
                } else if (batchMetaParams.LIZIZ.length() == 0) {
                    str2 = "queryAppidList is empty!";
                } else {
                    HashMap map = new HashMap();
                    String tmaJsSdkVersionParam = this.getTmaJsSdkVersionParam();
                    if (tmaJsSdkVersionParam != null) {
                        map.put("tma_jssdk_version", tmaJsSdkVersionParam);
                    }
                    String bdpJsSdkVersionParam = this.getBdpJsSdkVersionParam();
                    if (bdpJsSdkVersionParam != null) {
                        map.put("bdp_jssdk_version", bdpJsSdkVersionParam);
                    }
                    String tmaAnnieJsSdkVersionParam = this.getTmaAnnieJsSdkVersionParam();
                    if (tmaAnnieJsSdkVersionParam != null) {
                        map.put("tma_annie_jssdk_version", tmaAnnieJsSdkVersionParam);
                    }
                    String bdpSdkVersionParam = this.getBdpSdkVersionParam();
                    if (bdpSdkVersionParam != null) {
                        map.put("bdp_sdk_version", bdpSdkVersionParam);
                    }
                    map.put("version", params.LIZ);
                    map.put("appidList", params.LIZIZ);
                    String ttCodeParam = this.getTtCodeParam();
                    if (ttCodeParam.length() == 0) {
                        throw new ReqParamError("ttcode is empty!");
                    }
                    map.put("ttcode", ttCodeParam);
                    map.put("aid", this.getAidParam());
                    map.put("version_code", this.getHostVersionCodeParam());
                    map.put("bdp_version_code", this.getHostVersionCodeParam());
                    map.put("bdp_device_id", this.getDeviceIdParam());
                    map.put("channel", this.getChannelParam());
                    String query_BatchMeta_Deviceplatform = this.getQuery_BatchMeta_Deviceplatform();
                    if (query_BatchMeta_Deviceplatform.length() == 0) {
                        throw new ReqParamError("device_platform is empty!");
                    }
                    map.put("device_platform", query_BatchMeta_Deviceplatform);
                    String query_BatchMeta_Bdpdeviceplatform = this.getQuery_BatchMeta_Bdpdeviceplatform();
                    if (query_BatchMeta_Bdpdeviceplatform.length() == 0) {
                        throw new ReqParamError("bdp_device_platform is empty!");
                    }
                    map.put("bdp_device_platform", query_BatchMeta_Bdpdeviceplatform);
                    String osVersionParam = this.getOsVersionParam();
                    if (osVersionParam.length() == 0) {
                        throw new ReqParamError("os_version is empty!");
                    }
                    map.put("os_version", osVersionParam);
                    String abi64Param = this.getAbi64Param();
                    if (abi64Param.length() == 0) {
                        throw new ReqParamError("abi_64 is empty!");
                    }
                    map.put("abi_64", abi64Param);
                    String pkgExperimentParam = this.getPkgExperimentParam();
                    if (pkgExperimentParam != null) {
                        map.put("pkg_experiment", pkgExperimentParam);
                    }
                    String isSttpkgParam = this.getIsSttpkgParam();
                    if (isSttpkgParam != null) {
                        map.put("is_sttpkg", isSttpkgParam);
                    }
                    Uri.Builder builderPath = Uri.parse(hostUrl).buildUpon().path(str);
                    for (Map.Entry entry : map.entrySet()) {
                        builderPath.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
                    }
                    BdpRequest bdpRequest = new BdpRequest();
                    bdpRequest.setUrl(builderPath.build().toString());
                    bdpRequest.setMethod("GET");
                    bdpRequest.setDyeTagType(Boolean.FALSE);
                    Map<String, String> map2 = params.headers;
                    if (map2 != null) {
                        for (Map.Entry<String, String> entry2 : map2.entrySet()) {
                            bdpRequest.addHeader(entry2.getKey(), entry2.getValue());
                        }
                    }
                    bdpRequest.setConnectTimeOut(20000L);
                    bdpRequest.setWriteTimeOut(20000L);
                    bdpRequest.setReadTimeOut(20000L);
                    AbsMetaRequester absMetaRequester = this;
                    Map<String, String> headers = bdpRequest.getHeaders();
                    Intrinsics.checkNotNullExpressionValue(headers, "request.headers");
                    absMetaRequester.check_BatchMeta_RequestValidOrThrow(map, headers);
                    this.stageRequest(reqInfoCollect, map, bdpRequest);
                    BdpResponse bdpResponseDoRequest = this.doRequest("batchMeta", bdpRequest);
                    this.stageResponse(reqInfoCollect, bdpResponseDoRequest);
                    if (bdpResponseDoRequest.isSuccessful()) {
                        JSONObject jSONObject = new JSONObject(bdpResponseDoRequest.getStringBody());
                        JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(jSONObject, "data");
                        ArrayList arrayList = new ArrayList();
                        int length = jSONArray.length();
                        for (i = 0; i < length; i++) {
                            arrayList.add(JSONArrayProtectorUtils.getString(jSONArray, i));
                        }
                        BatchMetaModel batchMetaModel = new BatchMetaModel(arrayList, jSONObject);
                        AbsMetaRequester absMetaRequester2 = this;
                        Map<String, String> headers2 = bdpResponseDoRequest.getHeaders();
                        Intrinsics.checkNotNullExpressionValue(headers2, "response.headers");
                        Map<String, String> headers3 = bdpRequest.getHeaders();
                        Intrinsics.checkNotNullExpressionValue(headers3, "request.headers");
                        absMetaRequester2.check_BatchMeta_ResultValidOrThrow(batchMetaModel, headers2, map, headers3);
                        ErrorCode errorCode = DefLocalErrorCode.success;
                        netResult = new NetResult<>(batchMetaModel, jSONObject, bdpResponseDoRequest.getHeaders(), new ErrorInfo(errorCode.code, errorCode.msg));
                    } else {
                        AbsMetaRequester absMetaRequester3 = this;
                        int code = bdpResponseDoRequest.getCode();
                        String message = bdpResponseDoRequest.getMessage();
                        if (message == null) {
                            message = "";
                        }
                        netResult = new NetResult<>(null, null, bdpResponseDoRequest.getHeaders(), absMetaRequester3.createNetErrorInfo(code, message, bdpResponseDoRequest.getThrowable()));
                    }
                    this.stageFinish(reqInfoCollect, netResult, "");
                    callback.onResult(netResult);
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("API : batchMeta request param ");
                sb.append(str2);
                throw new ReqParamError(StringBuilderCache.release(sb));
            }
        };
        BdpTask.Builder builderBuildTask = buildTask("batchMeta");
        if (builderBuildTask == null) {
            builderBuildTask = new BdpTask.Builder();
        }
        builderBuildTask.onIO();
        builderBuildTask.runnable(runnable);
        builderBuildTask.start();
    }

    public final void requestGameMeta(final GameMetaParams params, final RequestCallback<GameMetaModel> callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        final ReqInfoCollect reqInfoCollect = new ReqInfoCollect("gameMeta");
        stageCreate(reqInfoCollect);
        Runnable runnable = new Runnable() { // from class: X.0If1
            public CallbackRunnable _d_p;

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public final void run() {
                NetResult<GameMetaModel> netResult;
                String amemvUrl;
                String str;
                GameMetaParams gameMetaParams;
                String str2;
                try {
                    amemvUrl = params.hostUrl;
                    if (amemvUrl == null) {
                        amemvUrl = this.getAmemvUrl("gameMeta");
                    }
                    str = params.path;
                    if (str == null) {
                        str = "/mgplatform/api/apps/v3/meta";
                    }
                    this.stageStartUp(reqInfoCollect, amemvUrl, str);
                    gameMetaParams = params;
                } finally {
                    try {
                        this.stageFinish(reqInfoCollect, netResult, "micro_game");
                        callback.onResult(netResult);
                        return;
                    } catch (Throwable th) {
                    }
                }
                if (gameMetaParams.LIZ.length() == 0) {
                    str2 = "queryVersion is empty!";
                } else if (gameMetaParams.LIZIZ.length() == 0) {
                    str2 = "queryAppid is empty!";
                } else {
                    HashMap map = new HashMap();
                    String tmaJsSdkVersionParam = this.getTmaJsSdkVersionParam();
                    if (tmaJsSdkVersionParam != null) {
                        map.put("tma_jssdk_version", tmaJsSdkVersionParam);
                    }
                    String bdpJsSdkVersionParam = this.getBdpJsSdkVersionParam();
                    if (bdpJsSdkVersionParam != null) {
                        map.put("bdp_jssdk_version", bdpJsSdkVersionParam);
                    }
                    String tmaAnnieJsSdkVersionParam = this.getTmaAnnieJsSdkVersionParam();
                    if (tmaAnnieJsSdkVersionParam != null) {
                        map.put("tma_annie_jssdk_version", tmaAnnieJsSdkVersionParam);
                    }
                    String bdpSdkVersionParam = this.getBdpSdkVersionParam();
                    if (bdpSdkVersionParam != null) {
                        map.put("bdp_sdk_version", bdpSdkVersionParam);
                    }
                    map.put("version", params.LIZ);
                    map.put("appid", params.LIZIZ);
                    String str3 = params.queryToken;
                    if (str3 != null) {
                        map.put("token", str3);
                    }
                    String str4 = params.queryIdetoken;
                    if (str4 != null) {
                        map.put("ide_token", str4);
                    }
                    String ttCodeParam = this.getTtCodeParam();
                    if (ttCodeParam.length() == 0) {
                        throw new ReqParamError("ttcode is empty!");
                    }
                    map.put("ttcode", ttCodeParam);
                    map.put("aid", this.getAidParam());
                    map.put("version_code", this.getHostVersionCodeParam());
                    map.put("bdp_version_code", this.getHostVersionCodeParam());
                    map.put("bdp_device_id", this.getDeviceIdParam());
                    map.put("channel", this.getChannelParam());
                    String query_GameMeta_Deviceplatform = this.getQuery_GameMeta_Deviceplatform();
                    if (query_GameMeta_Deviceplatform.length() == 0) {
                        throw new ReqParamError("device_platform is empty!");
                    }
                    map.put("device_platform", query_GameMeta_Deviceplatform);
                    String query_GameMeta_Bdpdeviceplatform = this.getQuery_GameMeta_Bdpdeviceplatform();
                    if (query_GameMeta_Bdpdeviceplatform.length() == 0) {
                        throw new ReqParamError("bdp_device_platform is empty!");
                    }
                    map.put("bdp_device_platform", query_GameMeta_Bdpdeviceplatform);
                    String osVersionParam = this.getOsVersionParam();
                    if (osVersionParam.length() == 0) {
                        throw new ReqParamError("os_version is empty!");
                    }
                    map.put("os_version", osVersionParam);
                    String abi64Param = this.getAbi64Param();
                    if (abi64Param.length() == 0) {
                        throw new ReqParamError("abi_64 is empty!");
                    }
                    map.put("abi_64", abi64Param);
                    String pkgExperimentParam = this.getPkgExperimentParam();
                    if (pkgExperimentParam != null) {
                        map.put("pkg_experiment", pkgExperimentParam);
                    }
                    String isSttpkgParam = this.getIsSttpkgParam();
                    if (isSttpkgParam != null) {
                        map.put("is_sttpkg", isSttpkgParam);
                    }
                    String str5 = params.LIZJ;
                    if (str5 != null) {
                        map.put("multi_test_version", str5);
                    }
                    Uri.Builder builderPath = Uri.parse(amemvUrl).buildUpon().path(str);
                    for (Map.Entry entry : map.entrySet()) {
                        builderPath.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
                    }
                    BdpRequest bdpRequest = new BdpRequest();
                    bdpRequest.setUrl(builderPath.build().toString());
                    bdpRequest.setMethod("GET");
                    String header_GameMeta_Xgwtype = this.getHeader_GameMeta_Xgwtype();
                    if (header_GameMeta_Xgwtype != null) {
                        bdpRequest.addHeader("x-gw-type", header_GameMeta_Xgwtype);
                    }
                    String header_GameMeta_XTTENV = this.getHeader_GameMeta_XTTENV();
                    if (header_GameMeta_XTTENV != null) {
                        bdpRequest.addHeader("X-TT-ENV", header_GameMeta_XTTENV);
                    }
                    Map<String, String> map2 = params.headers;
                    if (map2 != null) {
                        for (Map.Entry<String, String> entry2 : map2.entrySet()) {
                            bdpRequest.addHeader(entry2.getKey(), entry2.getValue());
                        }
                    }
                    bdpRequest.setConnectTimeOut(params.connectTimeOutMs);
                    bdpRequest.setWriteTimeOut(params.writeTimeOutMs);
                    bdpRequest.setReadTimeOut(params.readTimeOutMs);
                    AbsMetaRequester absMetaRequester = this;
                    Map<String, String> headers = bdpRequest.getHeaders();
                    Intrinsics.checkNotNullExpressionValue(headers, "request.headers");
                    absMetaRequester.check_GameMeta_RequestValidOrThrow(map, headers);
                    this.stageRequest(reqInfoCollect, map, bdpRequest);
                    BdpResponse bdpResponseDoRequest = this.doRequest("gameMeta", bdpRequest);
                    this.stageResponse(reqInfoCollect, bdpResponseDoRequest);
                    if (bdpResponseDoRequest.isSuccessful()) {
                        JSONObject jSONObject = new JSONObject(bdpResponseDoRequest.getStringBody());
                        GameMetaModel model = GameMetaModel.Companion.parseModel(jSONObject);
                        AbsMetaRequester absMetaRequester2 = this;
                        Map<String, String> headers2 = bdpResponseDoRequest.getHeaders();
                        Intrinsics.checkNotNullExpressionValue(headers2, "response.headers");
                        Map<String, String> headers3 = bdpRequest.getHeaders();
                        Intrinsics.checkNotNullExpressionValue(headers3, "request.headers");
                        absMetaRequester2.check_GameMeta_ResultValidOrThrow(model, headers2, map, headers3);
                        ErrorCode errorCode = DefLocalErrorCode.success;
                        netResult = new NetResult<>(model, jSONObject, bdpResponseDoRequest.getHeaders(), new ErrorInfo(errorCode.code, errorCode.msg));
                    } else {
                        AbsMetaRequester absMetaRequester3 = this;
                        int code = bdpResponseDoRequest.getCode();
                        String message = bdpResponseDoRequest.getMessage();
                        if (message == null) {
                            message = "";
                        }
                        netResult = new NetResult<>(null, null, bdpResponseDoRequest.getHeaders(), absMetaRequester3.createNetErrorInfo(code, message, bdpResponseDoRequest.getThrowable()));
                    }
                    this.stageFinish(reqInfoCollect, netResult, "micro_game");
                    callback.onResult(netResult);
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("API : gameMeta request param ");
                sb.append(str2);
                throw new ReqParamError(StringBuilderCache.release(sb));
            }
        };
        BdpTask.Builder builderBuildTask = buildTask("gameMeta");
        if (builderBuildTask == null) {
            builderBuildTask = new BdpTask.Builder();
        }
        builderBuildTask.onIO();
        builderBuildTask.runnable(runnable);
        builderBuildTask.start();
    }

    public final void requestGameMetaFromCDN(final GameMetaFromCDNParams params, final RequestCallback<GameMetaFromCDNModel> callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        final ReqInfoCollect reqInfoCollect = new ReqInfoCollect("gameMetaFromCDN");
        stageCreate(reqInfoCollect);
        Runnable runnable = new Runnable() { // from class: X.0IeC
            public CallbackRunnable _d_p;

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public final void run() {
                NetResult<GameMetaFromCDNModel> netResult;
                try {
                    String amemvUrl = params.hostUrl;
                    if (amemvUrl == null) {
                        amemvUrl = this.getAmemvUrl("gameMetaFromCDN");
                    }
                    String str = params.path;
                    if (str == null) {
                        str = "/mgplatform/api/apps/v3/meta";
                    }
                    this.stageStartUp(reqInfoCollect, amemvUrl, str);
                    params.getClass();
                    HashMap map = new HashMap();
                    Uri.Builder builderPath = Uri.parse(amemvUrl).buildUpon().path(str);
                    for (Map.Entry entry : map.entrySet()) {
                        builderPath.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
                    }
                    BdpRequest bdpRequest = new BdpRequest();
                    bdpRequest.setUrl(builderPath.build().toString());
                    bdpRequest.setMethod("GET");
                    params.getClass();
                    bdpRequest.setConnectTimeOut(params.LIZJ);
                    bdpRequest.setWriteTimeOut(params.LIZ);
                    bdpRequest.setReadTimeOut(params.LIZIZ);
                    AbsMetaRequester absMetaRequester = this;
                    Map<String, String> headers = bdpRequest.getHeaders();
                    Intrinsics.checkNotNullExpressionValue(headers, "request.headers");
                    absMetaRequester.check_GameMetaFromCDN_RequestValidOrThrow(map, headers);
                    this.stageRequest(reqInfoCollect, map, bdpRequest);
                    BdpResponse bdpResponseDoRequest = this.doRequest("gameMetaFromCDN", bdpRequest);
                    this.stageResponse(reqInfoCollect, bdpResponseDoRequest);
                    if (bdpResponseDoRequest.isSuccessful()) {
                        JSONObject jSONObject = new JSONObject(bdpResponseDoRequest.getStringBody());
                        JSONObject dataPm = JSONObjectProtectorUtils.getJSONObject(jSONObject, "data");
                        Intrinsics.checkNotNullExpressionValue(dataPm, "dataPm");
                        GameMetaFromCDNModel gameMetaFromCDNModel = new GameMetaFromCDNModel(dataPm, jSONObject);
                        AbsMetaRequester absMetaRequester2 = this;
                        Map<String, String> headers2 = bdpResponseDoRequest.getHeaders();
                        Intrinsics.checkNotNullExpressionValue(headers2, "response.headers");
                        Map<String, String> headers3 = bdpRequest.getHeaders();
                        Intrinsics.checkNotNullExpressionValue(headers3, "request.headers");
                        absMetaRequester2.check_GameMetaFromCDN_ResultValidOrThrow(gameMetaFromCDNModel, headers2, map, headers3);
                        ErrorCode errorCode = DefLocalErrorCode.success;
                        netResult = new NetResult<>(gameMetaFromCDNModel, jSONObject, bdpResponseDoRequest.getHeaders(), new ErrorInfo(errorCode.code, errorCode.msg));
                    } else {
                        AbsMetaRequester absMetaRequester3 = this;
                        int code = bdpResponseDoRequest.getCode();
                        String message = bdpResponseDoRequest.getMessage();
                        if (message == null) {
                            message = "";
                        }
                        netResult = new NetResult<>(null, null, bdpResponseDoRequest.getHeaders(), absMetaRequester3.createNetErrorInfo(code, message, bdpResponseDoRequest.getThrowable()));
                    }
                } finally {
                    try {
                        this.stageFinish(reqInfoCollect, netResult, "micro_game");
                        callback.onResult(netResult);
                    } catch (Throwable th) {
                    }
                }
                this.stageFinish(reqInfoCollect, netResult, "micro_game");
                callback.onResult(netResult);
            }
        };
        BdpTask.Builder builderBuildTask = buildTask("gameMetaFromCDN");
        if (builderBuildTask == null) {
            builderBuildTask = new BdpTask.Builder();
        }
        builderBuildTask.onIO();
        builderBuildTask.runnable(runnable);
        builderBuildTask.start();
    }

    public final void requestLiveMeta(final LiveMetaParams params, final RequestCallback<LiveMetaModel> callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        final ReqInfoCollect reqInfoCollect = new ReqInfoCollect("liveMeta");
        stageCreate(reqInfoCollect);
        Runnable runnable = new Runnable() { // from class: X.0If5
            public CallbackRunnable _d_p;

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public final void run() {
                NetResult<LiveMetaModel> netResult;
                String hostUrl;
                String str;
                LiveMetaParams liveMetaParams;
                String str2;
                try {
                    hostUrl = params.hostUrl;
                    if (hostUrl == null) {
                        hostUrl = this.getHostUrl("liveMeta");
                    }
                    str = params.path;
                    if (str == null) {
                        str = "/api/apps/live_meta";
                    }
                    this.stageStartUp(reqInfoCollect, hostUrl, str);
                    liveMetaParams = params;
                } finally {
                    try {
                        this.stageFinish(reqInfoCollect, netResult, "sonic_game");
                        callback.onResult(netResult);
                        return;
                    } catch (Throwable th) {
                    }
                }
                if (liveMetaParams.queryVersion.length() == 0) {
                    str2 = "queryVersion is empty!";
                } else if (liveMetaParams.queryAppid.length() == 0) {
                    str2 = "queryAppid is empty!";
                } else {
                    HashMap map = new HashMap();
                    String tmaJsSdkVersionParam = this.getTmaJsSdkVersionParam();
                    if (tmaJsSdkVersionParam != null) {
                        map.put("tma_jssdk_version", tmaJsSdkVersionParam);
                    }
                    String bdpJsSdkVersionParam = this.getBdpJsSdkVersionParam();
                    if (bdpJsSdkVersionParam != null) {
                        map.put("bdp_jssdk_version", bdpJsSdkVersionParam);
                    }
                    String bdpSdkVersionParam = this.getBdpSdkVersionParam();
                    if (bdpSdkVersionParam != null) {
                        map.put("bdp_sdk_version", bdpSdkVersionParam);
                    }
                    map.put("version", params.queryVersion);
                    map.put(Constants.APP_ID, params.queryAppid);
                    String str3 = params.queryToken;
                    if (str3 != null) {
                        map.put("token", str3);
                    }
                    String ttCodeParam = this.getTtCodeParam();
                    if (ttCodeParam.length() == 0) {
                        throw new ReqParamError("ttcode is empty!");
                    }
                    map.put("ttcode", ttCodeParam);
                    map.put("aid", this.getAidParam());
                    map.put("version_code", this.getHostVersionCodeParam());
                    map.put("bdp_version_code", this.getHostVersionCodeParam());
                    map.put(Constants.EXTRA_KEY_APP_VERSION, this.getHostVersionCodeParam());
                    map.put("device_id", this.getDeviceIdParam());
                    map.put("channel", this.getChannelParam());
                    String query_LiveMeta_Deviceplatform = this.getQuery_LiveMeta_Deviceplatform();
                    if (query_LiveMeta_Deviceplatform.length() == 0) {
                        throw new ReqParamError("device_platform is empty!");
                    }
                    map.put("device_platform", query_LiveMeta_Deviceplatform);
                    String query_LiveMeta_Bdpdeviceplatform = this.getQuery_LiveMeta_Bdpdeviceplatform();
                    if (query_LiveMeta_Bdpdeviceplatform.length() == 0) {
                        throw new ReqParamError("bdp_device_platform is empty!");
                    }
                    map.put("bdp_device_platform", query_LiveMeta_Bdpdeviceplatform);
                    String osVersionParam = this.getOsVersionParam();
                    if (osVersionParam.length() == 0) {
                        throw new ReqParamError("os_version is empty!");
                    }
                    map.put("os_version", osVersionParam);
                    String abi64Param = this.getAbi64Param();
                    if (abi64Param.length() == 0) {
                        throw new ReqParamError("abi_64 is empty!");
                    }
                    map.put("abi_64", abi64Param);
                    Uri.Builder builderPath = Uri.parse(hostUrl).buildUpon().path(str);
                    for (Map.Entry entry : map.entrySet()) {
                        builderPath.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
                    }
                    BdpRequest bdpRequest = new BdpRequest();
                    bdpRequest.setUrl(builderPath.build().toString());
                    bdpRequest.setMethod("GET");
                    String header_LiveMeta_Xgwtype = this.getHeader_LiveMeta_Xgwtype();
                    if (header_LiveMeta_Xgwtype != null) {
                        bdpRequest.addHeader("x-gw-type", header_LiveMeta_Xgwtype);
                    }
                    String header_LiveMeta_XTTENV = this.getHeader_LiveMeta_XTTENV();
                    if (header_LiveMeta_XTTENV != null) {
                        bdpRequest.addHeader("X-TT-ENV", header_LiveMeta_XTTENV);
                    }
                    bdpRequest.setConnectTimeOut(6000L);
                    bdpRequest.setWriteTimeOut(6000L);
                    bdpRequest.setReadTimeOut(6000L);
                    AbsMetaRequester absMetaRequester = this;
                    Map<String, String> headers = bdpRequest.getHeaders();
                    Intrinsics.checkNotNullExpressionValue(headers, "request.headers");
                    absMetaRequester.check_LiveMeta_RequestValidOrThrow(map, headers);
                    this.stageRequest(reqInfoCollect, map, bdpRequest);
                    BdpResponse bdpResponseDoRequest = this.doRequest("liveMeta", bdpRequest);
                    this.stageResponse(reqInfoCollect, bdpResponseDoRequest);
                    if (bdpResponseDoRequest.isSuccessful()) {
                        JSONObject jSONObject = new JSONObject(bdpResponseDoRequest.getStringBody());
                        JSONObject dataPm = JSONObjectProtectorUtils.getJSONObject(jSONObject, "data");
                        Intrinsics.checkNotNullExpressionValue(dataPm, "dataPm");
                        LiveMetaModel liveMetaModel = new LiveMetaModel(dataPm, jSONObject);
                        AbsMetaRequester absMetaRequester2 = this;
                        Map<String, String> headers2 = bdpResponseDoRequest.getHeaders();
                        Intrinsics.checkNotNullExpressionValue(headers2, "response.headers");
                        Map<String, String> headers3 = bdpRequest.getHeaders();
                        Intrinsics.checkNotNullExpressionValue(headers3, "request.headers");
                        absMetaRequester2.check_LiveMeta_ResultValidOrThrow(liveMetaModel, headers2, map, headers3);
                        ErrorCode errorCode = DefLocalErrorCode.success;
                        netResult = new NetResult<>(liveMetaModel, jSONObject, bdpResponseDoRequest.getHeaders(), new ErrorInfo(errorCode.code, errorCode.msg));
                    } else {
                        AbsMetaRequester absMetaRequester3 = this;
                        int code = bdpResponseDoRequest.getCode();
                        String message = bdpResponseDoRequest.getMessage();
                        if (message == null) {
                            message = "";
                        }
                        netResult = new NetResult<>(null, null, bdpResponseDoRequest.getHeaders(), absMetaRequester3.createNetErrorInfo(code, message, bdpResponseDoRequest.getThrowable()));
                    }
                    this.stageFinish(reqInfoCollect, netResult, "sonic_game");
                    callback.onResult(netResult);
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("API : liveMeta request param ");
                sb.append(str2);
                throw new ReqParamError(StringBuilderCache.release(sb));
            }
        };
        BdpTask.Builder builderBuildTask = buildTask("liveMeta");
        if (builderBuildTask == null) {
            builderBuildTask = new BdpTask.Builder();
        }
        builderBuildTask.onIO();
        builderBuildTask.runnable(runnable);
        builderBuildTask.start();
    }

    public final void requestMeta(final MetaParams params, final RequestCallback<MetaModel> callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        final ReqInfoCollect reqInfoCollect = new ReqInfoCollect(MetaBox.TYPE);
        stageCreate(reqInfoCollect);
        Runnable runnable = new Runnable() { // from class: X.0If2
            public CallbackRunnable _d_p;

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public final void run() {
                NetResult<MetaModel> netResult;
                String hostUrl;
                String str;
                MetaParams metaParams;
                String str2;
                try {
                    hostUrl = params.hostUrl;
                    if (hostUrl == null) {
                        hostUrl = this.getHostUrl(MetaBox.TYPE);
                    }
                    str = params.path;
                    if (str == null) {
                        str = "/api/apps/v3/meta";
                    }
                    this.stageStartUp(reqInfoCollect, hostUrl, str);
                    metaParams = params;
                } finally {
                    try {
                        this.stageFinish(reqInfoCollect, netResult, "");
                        callback.onResult(netResult);
                        return;
                    } catch (Throwable th) {
                    }
                }
                if (metaParams.queryVersion.length() == 0) {
                    str2 = "queryVersion is empty!";
                } else if (metaParams.queryAppid.length() == 0) {
                    str2 = "queryAppid is empty!";
                } else {
                    HashMap map = new HashMap();
                    String tmaJsSdkVersionParam = this.getTmaJsSdkVersionParam();
                    if (tmaJsSdkVersionParam != null) {
                        map.put("tma_jssdk_version", tmaJsSdkVersionParam);
                    }
                    String bdpJsSdkVersionParam = this.getBdpJsSdkVersionParam();
                    if (bdpJsSdkVersionParam != null) {
                        map.put("bdp_jssdk_version", bdpJsSdkVersionParam);
                    }
                    String tmaAnnieJsSdkVersionParam = this.getTmaAnnieJsSdkVersionParam();
                    if (tmaAnnieJsSdkVersionParam != null) {
                        map.put("tma_annie_jssdk_version", tmaAnnieJsSdkVersionParam);
                    }
                    String bdpSdkVersionParam = this.getBdpSdkVersionParam();
                    if (bdpSdkVersionParam != null) {
                        map.put("bdp_sdk_version", bdpSdkVersionParam);
                    }
                    map.put("version", params.queryVersion);
                    String str3 = params.queryMultitestversion;
                    if (str3 != null) {
                        map.put("multi_test_version", str3);
                    }
                    map.put("appid", params.queryAppid);
                    String str4 = params.LIZIZ;
                    if (str4 != null) {
                        map.put("plugin_id", str4);
                    }
                    String str5 = params.LIZJ;
                    if (str5 != null) {
                        map.put("plugin_version", str5);
                    }
                    String str6 = params.queryToken;
                    if (str6 != null) {
                        map.put("token", str6);
                    }
                    String str7 = params.queryIdetoken;
                    if (str7 != null) {
                        map.put("ide_token", str7);
                    }
                    String ttCodeParam = this.getTtCodeParam();
                    if (ttCodeParam.length() == 0) {
                        throw new ReqParamError("ttcode is empty!");
                    }
                    map.put("ttcode", ttCodeParam);
                    map.put("aid", this.getAidParam());
                    map.put("version_code", this.getHostVersionCodeParam());
                    map.put("bdp_version_code", this.getHostVersionCodeParam());
                    map.put("bdp_device_id", this.getDeviceIdParam());
                    map.put("channel", this.getChannelParam());
                    String query_Meta_Deviceplatform = this.getQuery_Meta_Deviceplatform();
                    if (query_Meta_Deviceplatform.length() == 0) {
                        throw new ReqParamError("device_platform is empty!");
                    }
                    map.put("device_platform", query_Meta_Deviceplatform);
                    String query_Meta_Bdpdeviceplatform = this.getQuery_Meta_Bdpdeviceplatform();
                    if (query_Meta_Bdpdeviceplatform.length() == 0) {
                        throw new ReqParamError("bdp_device_platform is empty!");
                    }
                    map.put("bdp_device_platform", query_Meta_Bdpdeviceplatform);
                    String osVersionParam = this.getOsVersionParam();
                    if (osVersionParam.length() == 0) {
                        throw new ReqParamError("os_version is empty!");
                    }
                    map.put("os_version", osVersionParam);
                    String abi64Param = this.getAbi64Param();
                    if (abi64Param.length() == 0) {
                        throw new ReqParamError("abi_64 is empty!");
                    }
                    map.put("abi_64", abi64Param);
                    String pkgExperimentParam = this.getPkgExperimentParam();
                    if (pkgExperimentParam != null) {
                        map.put("pkg_experiment", pkgExperimentParam);
                    }
                    String sumUidParam = this.getSumUidParam();
                    if (sumUidParam != null) {
                        map.put("sum_uid", sumUidParam);
                    }
                    String isSttpkgParam = this.getIsSttpkgParam();
                    if (isSttpkgParam != null) {
                        map.put("is_sttpkg", isSttpkgParam);
                    }
                    String adExperimentParam = this.getAdExperimentParam();
                    if (adExperimentParam != null) {
                        map.put("ad_experiment", adExperimentParam);
                    }
                    String str8 = params.queryScene;
                    if (str8 != null) {
                        map.put(Scene.SCENE_SERVICE, str8);
                    }
                    String str9 = params.queryLaunchfrom;
                    if (str9 != null) {
                        map.put("launch_from", str9);
                    }
                    String str10 = params.queryLocation;
                    if (str10 != null) {
                        map.put("location", str10);
                    }
                    String str11 = params.queryEntranceform;
                    if (str11 != null) {
                        map.put("entrance_form", str11);
                    }
                    String str12 = params.queryEnterfrommerge;
                    if (str12 != null) {
                        map.put("enter_from_merge", str12);
                    }
                    String str13 = params.queryEnterposition;
                    if (str13 != null) {
                        map.put("enter_position", str13);
                    }
                    Map<String, String> map2 = params.LIZ;
                    if (map2 != null) {
                        map.putAll(map2);
                    }
                    Uri.Builder builderPath = Uri.parse(hostUrl).buildUpon().path(str);
                    for (Map.Entry entry : map.entrySet()) {
                        builderPath.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
                    }
                    BdpRequest bdpRequest = new BdpRequest();
                    bdpRequest.setUrl(builderPath.build().toString());
                    bdpRequest.setMethod("GET");
                    String header_Meta_Xgwtype = this.getHeader_Meta_Xgwtype();
                    if (header_Meta_Xgwtype != null) {
                        bdpRequest.addHeader("x-gw-type", header_Meta_Xgwtype);
                    }
                    String header_Meta_XTTENV = this.getHeader_Meta_XTTENV();
                    if (header_Meta_XTTENV != null) {
                        bdpRequest.addHeader("X-TT-ENV", header_Meta_XTTENV);
                    }
                    String header_Meta_XUSEPPE = this.getHeader_Meta_XUSEPPE();
                    if (header_Meta_XUSEPPE != null) {
                        bdpRequest.addHeader("X-USE-PPE", header_Meta_XUSEPPE);
                    }
                    Map<String, String> map3 = params.headers;
                    if (map3 != null) {
                        for (Map.Entry<String, String> entry2 : map3.entrySet()) {
                            bdpRequest.addHeader(entry2.getKey(), entry2.getValue());
                        }
                    }
                    bdpRequest.setConnectTimeOut(20000L);
                    bdpRequest.setWriteTimeOut(20000L);
                    bdpRequest.setReadTimeOut(20000L);
                    AbsMetaRequester absMetaRequester = this;
                    Map<String, String> headers = bdpRequest.getHeaders();
                    Intrinsics.checkNotNullExpressionValue(headers, "request.headers");
                    absMetaRequester.check_Meta_RequestValidOrThrow(map, headers);
                    this.stageRequest(reqInfoCollect, map, bdpRequest);
                    BdpResponse bdpResponseDoRequest = this.doRequest(MetaBox.TYPE, bdpRequest);
                    this.stageResponse(reqInfoCollect, bdpResponseDoRequest);
                    if (bdpResponseDoRequest.isSuccessful()) {
                        JSONObject jSONObject = new JSONObject(bdpResponseDoRequest.getStringBody());
                        MetaModel metaModel = new MetaModel(jSONObject);
                        metaModel.LIZ = jSONObject.optString("data", null);
                        AbsMetaRequester absMetaRequester2 = this;
                        Map<String, String> headers2 = bdpResponseDoRequest.getHeaders();
                        Intrinsics.checkNotNullExpressionValue(headers2, "response.headers");
                        Map<String, String> headers3 = bdpRequest.getHeaders();
                        Intrinsics.checkNotNullExpressionValue(headers3, "request.headers");
                        absMetaRequester2.check_Meta_ResultValidOrThrow(metaModel, headers2, map, headers3);
                        ErrorCode errorCode = DefLocalErrorCode.success;
                        netResult = new NetResult<>(metaModel, jSONObject, bdpResponseDoRequest.getHeaders(), new ErrorInfo(errorCode.code, errorCode.msg));
                    } else {
                        AbsMetaRequester absMetaRequester3 = this;
                        int code = bdpResponseDoRequest.getCode();
                        String message = bdpResponseDoRequest.getMessage();
                        if (message == null) {
                            message = "";
                        }
                        netResult = new NetResult<>(null, null, bdpResponseDoRequest.getHeaders(), absMetaRequester3.createNetErrorInfo(code, message, bdpResponseDoRequest.getThrowable()));
                    }
                    this.stageFinish(reqInfoCollect, netResult, "");
                    callback.onResult(netResult);
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("API : meta request param ");
                sb.append(str2);
                throw new ReqParamError(StringBuilderCache.release(sb));
            }
        };
        BdpTask.Builder builderBuildTask = buildTask(MetaBox.TYPE);
        if (builderBuildTask == null) {
            builderBuildTask = new BdpTask.Builder();
        }
        builderBuildTask.onIO();
        builderBuildTask.runnable(runnable);
        builderBuildTask.start();
    }
}
