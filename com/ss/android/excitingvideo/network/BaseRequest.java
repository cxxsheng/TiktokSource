package com.ss.android.excitingvideo.network;

import X.C21454418qx;
import X.C21465018sf;
import X.C444430HOc;
import Y.ARunnableS175S0200000_44;
import Y.ARunnableS380S0100000_44;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.rewarded.api.ITemplateReadCallback;
import com.bytedance.android.ad.rewarded.lynx.ForestTemplateReadTask;
import com.bytedance.android.ad.rewarded.lynx.ITemplateReadTask;
import com.bytedance.android.ad.rewarded.runtime.INetworkListenerCompat;
import com.bytedance.android.ad.rewarded.spi.BDAServiceManager;
import com.bytedance.android.ad.rewarded.utils.BDARExecutors;
import com.bytedance.android.ad.sdk.utils.ExtensionsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ad.lynx.api.model.TemplateDataInfo;
import com.ss.android.excitingvideo.INetworkListener;
import com.ss.android.excitingvideo.model.BaseAd;
import com.ss.android.excitingvideo.model.BaseRequestModel;
import com.ss.android.excitingvideo.model.Response;
import com.ss.android.excitingvideo.model.SdkAbTestParams;
import com.ss.android.excitingvideo.model.VideoAd;
import com.ss.android.excitingvideo.monitor.MonitorParams;
import com.ss.android.excitingvideo.network.BaseRequest;
import com.ss.android.excitingvideo.sdk.IAdRequestListener;
import com.ss.android.excitingvideo.utils.RewardLogUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public abstract class BaseRequest implements IRequest {
    public IAdRequestListener mAdRequestListener;
    public BaseRequestModel mBaseRequestModel;
    public String mFinalRequestUrl;
    public long mRequestDuration;
    public long mRequestEndTime;
    public Map<String, String> mRequestMap = new HashMap();
    public long mRequestStartTime;
    public Response mResponse;

    public abstract BaseAd convertJson2AdObject(JSONObject jSONObject);

    public abstract void handleParams();

    public abstract String subUrl();

    public String getFinalRequestUrl() {
        return this.mFinalRequestUrl;
    }

    public long getRequestDuration() {
        return this.mRequestDuration;
    }

    public long getRequestEndTime() {
        return this.mRequestEndTime;
    }

    public long getRequestStartTime() {
        return this.mRequestStartTime;
    }

    public Response getResponse() {
        return this.mResponse;
    }

    public BaseRequestModel getRewardRequestModel() {
        return this.mBaseRequestModel;
    }

    private void addDefaultParams() {
        C21454418qx.LIZ(this.mRequestMap, this.mBaseRequestModel.getAdParamsModel());
    }

    public Map<String, String> buildRequestMap() {
        addDefaultParams();
        handleParams();
        return this.mRequestMap;
    }

    @Override // com.ss.android.excitingvideo.network.IRequest
    public void execute() {
        if (ExtensionsKt.isMainThread()) {
            BDARExecutors.INSTANCE.background().execute(new ARunnableS380S0100000_44(this, 24));
        } else {
            buildRequestMap();
            beginRequest();
        }
    }

    public void beginRequest() {
        String strSubUrl = subUrl();
        if (TextUtils.isEmpty(strSubUrl)) {
            RewardLogUtils.error("subUrl is empty");
            return;
        }
        if (BDAServiceManager.getService(INetworkListenerCompat.class) == null) {
            RewardLogUtils.error("ServiceManager.getService(INetworkListener::class.java)() == null");
            IAdRequestListener iAdRequestListener = this.mAdRequestListener;
            if (iAdRequestListener != null) {
                iAdRequestListener.error(10, "ServiceManager.getService(INetworkListener::class.java)() == null", null, null);
                return;
            }
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://ad.zijieapi.com/api/ad/v1/");
        sb.append(strSubUrl);
        String strBuildRequestUrl = buildRequestUrl(StringBuilderCache.release(sb));
        this.mFinalRequestUrl = strBuildRequestUrl;
        this.mRequestStartTime = System.currentTimeMillis();
        this.mRequestDuration = 0L;
        ((INetworkListener) BDAServiceManager.getService(INetworkListenerCompat.class)).requestGet(strBuildRequestUrl, new BaseNetworkCallback() { // from class: X.18qY
            @Override // com.ss.android.excitingvideo.INetworkListener.NetworkCallback
            public final void onResponse(Response response) {
                this.LIZ.onResponseReceived(response);
                if (response != null && response.isSuccessful()) {
                    BaseRequest baseRequest = this.LIZ;
                    baseRequest.handleResponse(response, baseRequest.mAdRequestListener);
                } else {
                    BaseRequest baseRequest2 = this.LIZ;
                    baseRequest2.handleFail(response, baseRequest2.mAdRequestListener);
                }
            }
        });
    }

    @Override // com.ss.android.excitingvideo.network.IRequest
    public void setAdRequestListener(IAdRequestListener iAdRequestListener) {
        this.mAdRequestListener = iAdRequestListener;
    }

    public BaseRequest(BaseRequestModel baseRequestModel) {
        this.mBaseRequestModel = baseRequestModel;
    }

    public void onResponseReceived(Response response) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.mRequestEndTime = jCurrentTimeMillis;
        this.mRequestDuration = jCurrentTimeMillis - this.mRequestStartTime;
        this.mResponse = response;
        BDARExecutors.INSTANCE.background().execute(new ARunnableS175S0200000_44(this, response, 18));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onResponseReceived$0(Response response) {
        RewardLogUtils.LogInfo logInfo = new RewardLogUtils.LogInfo();
        logInfo.appendParam("url", this.mFinalRequestUrl);
        Pattern pattern = C444430HOc.LIZ;
        logInfo.appendParam("response", C444430HOc.LIZIZ(response.getHttpBody()));
        RewardLogUtils.aLogInfo(logInfo.toString());
    }

    public String buildRequestUrl(String str) {
        Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
        for (Map.Entry<String, String> entry : this.mRequestMap.entrySet()) {
            if (entry != null && !TextUtils.isEmpty(entry.getKey()) && !TextUtils.isEmpty(entry.getValue())) {
                builderBuildUpon.appendQueryParameter(entry.getKey(), entry.getValue());
            }
        }
        return builderBuildUpon.build().toString();
    }

    public void handleFail(final Response response, IAdRequestListener iAdRequestListener) {
        int errorCode = -1;
        String errorMessage = "empty response";
        JSONObject jSONObject = null;
        if (response != null) {
            try {
                errorCode = response.getErrorCode();
                errorMessage = response.getErrorMessage();
                jSONObject = new JSONObject(response) { // from class: X.18oZ
                    {
                        put("http_code", response.getHttpCode());
                    }
                };
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.exc.n.BaseRequest", "handleFail", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        String str = String.format("网络请求错误，errorCode = %d, message: %s", Integer.valueOf(errorCode), errorMessage);
        if (iAdRequestListener != null) {
            iAdRequestListener.error(1, str, jSONObject, response);
        }
    }

    public void handleResponse(final Response response, IAdRequestListener iAdRequestListener) {
        VideoAd videoAd;
        SdkAbTestParams sdkAbTestParams;
        C21465018sf c21465018sfLJJIIJ;
        ForestTemplateReadTask forestTemplateReadTask;
        if (TextUtils.isEmpty(response.getHttpBody())) {
            if (iAdRequestListener != null) {
                iAdRequestListener.error(7, "response is empty", null, response);
                return;
            }
            return;
        }
        try {
            final JSONObject jSONObject = new JSONObject(response.getHttpBody());
            int iOptInt = jSONObject.optInt("code");
            String strOptString = jSONObject.optString("message");
            JSONObject jSONObject2 = new JSONObject(response, jSONObject) { // from class: X.18ob
                {
                    put("http_code", response.getHttpCode());
                    put("business_code", jSONObject.optInt("business_code"));
                }
            };
            if (iOptInt != 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("服务端错误, errorCode = ");
                sb.append(iOptInt);
                sb.append(", message: ");
                sb.append(strOptString);
                String strRelease = StringBuilderCache.release(sb);
                if (iAdRequestListener != null) {
                    iAdRequestListener.error(iOptInt, strRelease, jSONObject2, response);
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strRelease);
                sb2.append("\nresponse: ");
                sb2.append(response);
                RewardLogUtils.error(StringBuilderCache.release(sb2));
                return;
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("ad_item");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() != 0) {
                int length = jSONArrayOptJSONArray.length();
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < length; i++) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                    if (jSONObjectOptJSONObject != null) {
                        BaseAd baseAdConvertJson2AdObject = convertJson2AdObject(jSONObjectOptJSONObject);
                        markAdOrderBeforeFilter(baseAdConvertJson2AdObject, i, length);
                        if (!baseAdConvertJson2AdObject.isValid()) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("无效的广告\nresponse: ");
                            sb3.append(response);
                            sb3.append(", index: ");
                            sb3.append(i);
                            RewardLogUtils.error(StringBuilderCache.release(sb3));
                        } else {
                            MonitorParams monitorParams = baseAdConvertJson2AdObject.getMonitorParams();
                            monitorParams.setRequestBeginTime(this.mRequestStartTime);
                            monitorParams.setRequestEndTime(this.mRequestEndTime);
                            monitorParams.setAdParserEndTime(System.currentTimeMillis());
                            baseAdConvertJson2AdObject.setRequestId(response.getRequestId());
                            baseAdConvertJson2AdObject.setAdParamsModel(this.mBaseRequestModel.getAdParamsModel());
                            arrayList.add(baseAdConvertJson2AdObject);
                        }
                    }
                }
                if (arrayList.isEmpty()) {
                    if (iAdRequestListener != null) {
                        iAdRequestListener.error(5, "无效的广告", jSONObject2, response);
                        return;
                    }
                    return;
                }
                if (iAdRequestListener != null) {
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        BaseAd baseAd = (BaseAd) arrayList.get(i2);
                        if ((baseAd instanceof VideoAd) && (videoAd = (VideoAd) baseAd) != null && (sdkAbTestParams = videoAd.getSdkAbTestParams()) != null && (c21465018sfLJJIIJ = sdkAbTestParams.LJJIIJ()) != null && c21465018sfLJJIIJ.LIZLLL()) {
                            ITemplateReadTask templateReadTask = videoAd.getTemplateReadTask();
                            if ((templateReadTask instanceof ForestTemplateReadTask) && (forestTemplateReadTask = (ForestTemplateReadTask) templateReadTask) != null) {
                                forestTemplateReadTask.executeAsync(new ITemplateReadCallback() { // from class: X.18qb
                                    @Override // com.bytedance.android.ad.rewarded.api.ITemplateReadCallback
                                    public final void onFail() {
                                        RewardLogUtils.debug("VideoAd preload lynx template onFail");
                                    }

                                    @Override // com.bytedance.android.ad.rewarded.api.ITemplateReadCallback
                                    public final void onSuccess(TemplateDataInfo templateDataInfo) {
                                        Intrinsics.checkNotNullParameter(templateDataInfo, "templateDataInfo");
                                        RewardLogUtils.debug("VideoAd preload lynx template onSuccess");
                                    }
                                }, null);
                            }
                        }
                    }
                    iAdRequestListener.success(arrayList, response);
                    return;
                }
                return;
            }
            if (iAdRequestListener != null) {
                iAdRequestListener.error(4, "服务端没有返回广告", jSONObject2, response);
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("服务端没有返回广告\nresponse: ");
            sb4.append(response);
            RewardLogUtils.error(StringBuilderCache.release(sb4));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.exc.n.BaseRequest", "hres1", "java/lang/Exception", ProfileManager.VERSION);
            if (iAdRequestListener != null) {
                iAdRequestListener.error(3, "JSON 数据解析异常", null, response);
            }
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("JSON 数据解析异常\nresponse: ");
            sb5.append(response);
            sb5.append("\nexception: ");
            sb5.append(e);
            RewardLogUtils.error(StringBuilderCache.release(sb5));
        }
    }

    public void markAdOrderBeforeFilter(BaseAd baseAd, int i, int i2) {
        baseAd.setAdIndex(i);
        baseAd.setAdCount(i2);
    }
}
