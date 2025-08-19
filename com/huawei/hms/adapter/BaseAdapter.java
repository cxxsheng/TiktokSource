package com.huawei.hms.adapter;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.huawei.hms.activity.BridgeActivity;
import com.huawei.hms.adapter.AvailableAdapter;
import com.huawei.hms.adapter.sysobs.SystemManager;
import com.huawei.hms.adapter.sysobs.SystemObserver;
import com.huawei.hms.adapter.ui.BaseResolutionAdapter;
import com.huawei.hms.common.internal.RequestHeader;
import com.huawei.hms.common.internal.ResponseHeader;
import com.huawei.hms.common.internal.ResponseWrap;
import com.huawei.hms.core.aidl.IMessageEntity;
import com.huawei.hms.support.api.PendingResultImpl;
import com.huawei.hms.support.api.ResolveResult;
import com.huawei.hms.support.api.client.ApiClient;
import com.huawei.hms.support.api.client.PendingResult;
import com.huawei.hms.support.api.client.ResultCallback;
import com.huawei.hms.support.api.client.Status;
import com.huawei.hms.support.hianalytics.HiAnalyticsUtil;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.HMSPackageManager;
import com.huawei.hms.utils.JsonUtil;
import com.huawei.hms.utils.Util;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class BaseAdapter {
    public WeakReference<Activity> activityWeakReference;
    public WeakReference<ApiClient> api;
    public Context appContext;
    public BaseCallBack baseCallBackReplay;
    public BaseCallBack callback;
    public String jsonHeaderReplay;
    public String jsonObjectReplay;
    public SystemObserver observer;
    public Parcelable parcelableReplay;
    public RequestHeader requestHeader = new RequestHeader();
    public ResponseHeader responseHeader = new ResponseHeader();
    public String transactionId;

    public interface BaseCallBack {
        void onComplete(String str, String str2, Parcelable parcelable);

        void onError(String str);
    }

    private BaseCallBack getBaseCallBackReplay() {
        return this.baseCallBackReplay;
    }

    private String getJsonHeaderReplay() {
        return this.jsonHeaderReplay;
    }

    private String getJsonObjectReplay() {
        return this.jsonObjectReplay;
    }

    private Parcelable getParcelableReplay() {
        return this.parcelableReplay;
    }

    private void initObserver() {
        this.observer = new SystemObserver() { // from class: com.huawei.hms.adapter.BaseAdapter.1
            @Override // com.huawei.hms.adapter.sysobs.SystemObserver
            public boolean onNoticeResult(int i) {
                return false;
            }

            @Override // com.huawei.hms.adapter.sysobs.SystemObserver
            public boolean onUpdateResult(int i) {
                return false;
            }

            @Override // com.huawei.hms.adapter.sysobs.SystemObserver
            public boolean onSolutionResult(Intent intent, String str) throws JSONException {
                if (TextUtils.isEmpty(str)) {
                    HMSLog.e("BaseAdapter", "onSolutionResult but id is null");
                    BaseCallBack callBack = BaseAdapter.this.getCallBack();
                    if (callBack == null) {
                        HMSLog.e("BaseAdapter", "onSolutionResult baseCallBack null");
                        return true;
                    }
                    callBack.onError(BaseAdapter.this.getResponseHeaderForError(-6));
                    return true;
                }
                if (str.equals(BaseAdapter.this.transactionId)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onSolutionResult + id is :");
                    sb.append(str);
                    HMSLog.i("BaseAdapter", StringBuilderCache.release(sb));
                    BaseCallBack callBack2 = BaseAdapter.this.getCallBack();
                    if (callBack2 == null) {
                        HMSLog.e("BaseAdapter", "onResult baseCallBack null");
                        return true;
                    }
                    if (intent == null) {
                        HMSLog.e("BaseAdapter", "onSolutionResult but data is null");
                        String responseHeaderForError = BaseAdapter.this.getResponseHeaderForError(-7);
                        BaseAdapter baseAdapter = BaseAdapter.this;
                        baseAdapter.biReportRequestReturnSolution(baseAdapter.appContext, baseAdapter.responseHeader, 0L);
                        callBack2.onError(responseHeaderForError);
                        return true;
                    }
                    if (BaseAdapter.this.hasExtraUpdateResult(intent, callBack2) || BaseAdapter.this.hasExtraPrivacyResult(intent, callBack2)) {
                        return true;
                    }
                    HMSLog.e("BaseAdapter", "onComplete for on activity result");
                    BaseAdapter.this.onCompleteResult(intent, callBack2);
                    return true;
                }
                return false;
            }
        };
    }

    public BaseCallBack getCallBack() {
        BaseCallBack baseCallBack = this.callback;
        if (baseCallBack == null) {
            HMSLog.e("BaseAdapter", "callback null");
            return null;
        }
        return baseCallBack;
    }

    private void replayRequest() {
        if (this.jsonHeaderReplay != null && this.baseCallBackReplay != null) {
            this.responseHeader = null;
            this.responseHeader = new ResponseHeader();
            baseRequest(getJsonHeaderReplay(), getJsonObjectReplay(), getParcelableReplay(), getBaseCallBackReplay());
        }
    }

    public void sendBroadcastAfterResolutionHms() {
        if (this.appContext == null) {
            HMSLog.e("BaseAdapter", "sendBroadcastAfterResolutionHms, context is null");
            return;
        }
        Intent intent = new Intent("com.huawei.hms.core.action.SESSION_INVALID");
        intent.setPackage(this.appContext.getPackageName());
        this.appContext.sendBroadcast(intent);
    }

    public Activity getCpActivity() {
        if (this.activityWeakReference == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("activityWeakReference is ");
            sb.append(this.activityWeakReference);
            HMSLog.i("BaseAdapter", StringBuilderCache.release(sb));
            return null;
        }
        ApiClient apiClient = this.api.get();
        if (apiClient == null) {
            HMSLog.i("BaseAdapter", "tmpApi is null");
            return null;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("activityWeakReference has ");
        sb2.append(this.activityWeakReference.get());
        HMSLog.i("BaseAdapter", StringBuilderCache.release(sb2));
        return Util.getActiveActivity(this.activityWeakReference.get(), apiClient.getContext());
    }

    private void setBaseCallBackReplay(BaseCallBack baseCallBack) {
        this.baseCallBackReplay = baseCallBack;
    }

    private void setJsonHeaderReplay(String str) {
        this.jsonHeaderReplay = str;
    }

    private void setJsonObjectReplay(String str) {
        this.jsonObjectReplay = str;
    }

    private void setParcelableReplay(Parcelable parcelable) {
        this.parcelableReplay = parcelable;
    }

    public class BaseRequestResultCallback implements ResultCallback<ResolveResult<CoreBaseResponse>> {
        public AtomicBoolean isFirstRsp = new AtomicBoolean(true);

        public BaseRequestResultCallback() {
        }

        private void handleSolutionForHms(final BaseCallBack baseCallBack) {
            if (!Util.isAvailableLibExist(BaseAdapter.this.appContext)) {
                HMSLog.i("BaseAdapter", "handleSolutionForHms: no Available lib exist");
                baseCallBack.onError(BaseAdapter.this.getResponseHeaderForError(-9));
                return;
            }
            Activity cpActivity = BaseAdapter.this.getCpActivity();
            if (cpActivity != null && !cpActivity.isFinishing()) {
                HMSLog.i("BaseAdapter", "start handleSolutionForHMS");
                AvailableAdapter availableAdapter = new AvailableAdapter(10000000);
                availableAdapter.setCalledBySolutionInstallHms(true);
                availableAdapter.startResolution(cpActivity, new AvailableAdapter.AvailableCallBack() { // from class: com.huawei.hms.adapter.BaseAdapter.BaseRequestResultCallback.1
                    @Override // com.huawei.hms.adapter.AvailableAdapter.AvailableCallBack
                    public void onComplete(int i) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("complete handleSolutionForHMS, result: ");
                        sb.append(i);
                        HMSLog.i("BaseAdapter", StringBuilderCache.release(sb));
                        if (i == 0) {
                            HMSPackageManager.getInstance(BaseAdapter.this.appContext).resetMultiServiceState();
                            BaseAdapter baseAdapter = BaseAdapter.this;
                            baseCallBack.onError(baseAdapter.buildResponseWrap(11, baseAdapter.buildBodyStr(11)).toJson());
                            BaseAdapter.this.sendBroadcastAfterResolutionHms();
                            return;
                        }
                        BaseAdapter baseAdapter2 = BaseAdapter.this;
                        baseCallBack.onError(baseAdapter2.buildResponseWrap(i, baseAdapter2.buildBodyStr(i)).toJson());
                    }
                });
                return;
            }
            HMSLog.e("BaseAdapter", "activity is null");
            BaseAdapter baseAdapter = BaseAdapter.this;
            baseCallBack.onError(baseAdapter.buildResponseWrap(-3, baseAdapter.buildBodyStr(-3)).toJson());
        }

        @Override // com.huawei.hms.support.api.client.ResultCallback
        public void onResult(ResolveResult<CoreBaseResponse> resolveResult) {
            BaseCallBack callBack = BaseAdapter.this.getCallBack();
            if (callBack == null) {
                HMSLog.e("BaseAdapter", "onResult baseCallBack null");
                return;
            }
            if (resolveResult == null) {
                HMSLog.e("BaseAdapter", "result null");
                callBack.onError(BaseAdapter.this.getResponseHeaderForError(-1));
                return;
            }
            CoreBaseResponse value = resolveResult.getValue();
            if (value == null) {
                HMSLog.e("BaseAdapter", "response null");
                callBack.onError(BaseAdapter.this.getResponseHeaderForError(-1));
                return;
            }
            if (TextUtils.isEmpty(value.getJsonHeader())) {
                HMSLog.e("BaseAdapter", "jsonHeader null");
                callBack.onError(BaseAdapter.this.getResponseHeaderForError(-1));
                return;
            }
            JsonUtil.jsonToEntity(value.getJsonHeader(), BaseAdapter.this.responseHeader);
            if (this.isFirstRsp.compareAndSet(true, false)) {
                BaseAdapter baseAdapter = BaseAdapter.this;
                baseAdapter.biReportRequestReturnIpc(baseAdapter.appContext, baseAdapter.responseHeader);
            }
            String resolution = BaseAdapter.this.responseHeader.getResolution();
            int statusCode = BaseAdapter.this.responseHeader.getStatusCode();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("api is: ");
            sb.append(BaseAdapter.this.responseHeader.getApiName());
            sb.append(", resolution: ");
            sb.append(resolution);
            sb.append(", status_code: ");
            sb.append(statusCode);
            HMSLog.i("BaseAdapter", StringBuilderCache.release(sb));
            resolutionResult(resolution, callBack, value, statusCode);
        }

        private void handleSolutionIntent(BaseCallBack baseCallBack, CoreBaseResponse coreBaseResponse) {
            HMSLog.i("BaseAdapter", "baseCallBack.onComplete");
            PendingIntent pendingIntent = coreBaseResponse.getPendingIntent();
            if (pendingIntent != null) {
                baseCallBack.onComplete(coreBaseResponse.getJsonHeader(), coreBaseResponse.getJsonBody(), pendingIntent);
                return;
            }
            Intent intent = coreBaseResponse.getIntent();
            if (intent != null) {
                baseCallBack.onComplete(coreBaseResponse.getJsonHeader(), coreBaseResponse.getJsonBody(), intent);
            } else {
                baseCallBack.onComplete(coreBaseResponse.getJsonHeader(), coreBaseResponse.getJsonBody(), null);
            }
        }

        private void resolutionResult(String str, BaseCallBack baseCallBack, CoreBaseResponse coreBaseResponse, int i) {
            if ("intent".equals(str)) {
                Activity cpActivity = BaseAdapter.this.getCpActivity();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("activity is: ");
                sb.append(cpActivity);
                HMSLog.i("BaseAdapter", StringBuilderCache.release(sb));
                if (cpActivity != null && !cpActivity.isFinishing()) {
                    PendingIntent pendingIntent = coreBaseResponse.getPendingIntent();
                    if (pendingIntent != null) {
                        if (Util.isAvailableLibExist(BaseAdapter.this.appContext)) {
                            BaseAdapter.this.startResolution(cpActivity, pendingIntent);
                            return;
                        } else {
                            baseCallBack.onError(BaseAdapter.this.getResponseHeaderForError(-9));
                            return;
                        }
                    }
                    Intent intent = coreBaseResponse.getIntent();
                    if (intent != null) {
                        if (Util.isAvailableLibExist(BaseAdapter.this.appContext)) {
                            BaseAdapter.this.startResolution(cpActivity, intent);
                            return;
                        } else {
                            baseCallBack.onError(BaseAdapter.this.getResponseHeaderForError(-9));
                            return;
                        }
                    }
                    if (i == 2) {
                        BaseAdapter baseAdapter = BaseAdapter.this;
                        baseCallBack.onError(baseAdapter.getResponseHeaderForError(baseAdapter.responseHeader.getErrorCode()));
                        return;
                    } else {
                        HMSLog.e("BaseAdapter", "hasResolution is true but NO_SOLUTION");
                        baseCallBack.onError(BaseAdapter.this.getResponseHeaderForError(-4));
                        return;
                    }
                }
                HMSLog.e("BaseAdapter", "activity null");
                handleSolutionIntent(baseCallBack, coreBaseResponse);
                return;
            }
            if ("installHMS".equals(str)) {
                HMSLog.i("BaseAdapter", "has resolutin: installHMS, but base-sdk can't support to install HMS");
                handleSolutionForHms(baseCallBack);
            } else {
                handleSolutionIntent(baseCallBack, coreBaseResponse);
            }
        }
    }

    public static class MPendingResultImpl extends PendingResultImpl<ResolveResult<CoreBaseResponse>, CoreBaseResponse> {
        @Override // com.huawei.hms.support.api.PendingResultImpl
        public ResolveResult<CoreBaseResponse> onComplete(CoreBaseResponse coreBaseResponse) {
            ResolveResult<CoreBaseResponse> resolveResult = new ResolveResult<>(coreBaseResponse);
            resolveResult.setStatus(Status.SUCCESS);
            return resolveResult;
        }

        public MPendingResultImpl(ApiClient apiClient, String str, IMessageEntity iMessageEntity) {
            super(apiClient, str, iMessageEntity);
        }
    }

    public String getResponseHeaderForError(int i) {
        setResponseHeader(i);
        return this.responseHeader.toJson();
    }

    public BaseAdapter(ApiClient apiClient) {
        this.api = new WeakReference<>(apiClient);
        this.appContext = apiClient.getContext().getApplicationContext();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("In constructor, WeakReference is ");
        sb.append(this.api);
        HMSLog.i("BaseAdapter", StringBuilderCache.release(sb));
    }

    public String buildBodyStr(int i) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("errorCode", i);
        } catch (JSONException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("buildBodyStr failed: ");
            sb.append(e.getMessage());
            HMSLog.e("BaseAdapter", StringBuilderCache.release(sb));
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
    }

    private void setResponseHeader(int i) {
        this.responseHeader.setTransactionId(this.requestHeader.getTransactionId());
        this.responseHeader.setAppID(this.requestHeader.getAppID());
        this.responseHeader.setApiName(this.requestHeader.getApiName());
        this.responseHeader.setSrvName(this.requestHeader.getSrvName());
        this.responseHeader.setPkgName(this.requestHeader.getPkgName());
        this.responseHeader.setStatusCode(1);
        this.responseHeader.setErrorCode(i);
        this.responseHeader.setErrorReason("Core error");
    }

    public ResponseWrap buildResponseWrap(int i, String str) {
        setResponseHeader(i);
        ResponseWrap responseWrap = new ResponseWrap(this.responseHeader);
        responseWrap.setBody(str);
        return responseWrap;
    }

    private void biReportRequestEntryIpc(Context context, RequestHeader requestHeader) {
        Map<String, String> mapFromRequestHeader = HiAnalyticsUtil.getInstance().getMapFromRequestHeader(requestHeader);
        mapFromRequestHeader.put("direction", "req");
        mapFromRequestHeader.put("version", HiAnalyticsUtil.versionCodeToName(String.valueOf(requestHeader.getKitSdkVersion())));
        mapFromRequestHeader.put("phoneType", Util.getSystemProperties("ro.logsystem.usertype", ""));
        HiAnalyticsUtil.getInstance().onNewEvent(context, "HMS_SDK_BASE_CALL_AIDL", mapFromRequestHeader);
    }

    private void biReportRequestEntrySolution(Context context, RequestHeader requestHeader) {
        Map<String, String> mapFromRequestHeader = HiAnalyticsUtil.getInstance().getMapFromRequestHeader(requestHeader);
        mapFromRequestHeader.put("direction", "req");
        mapFromRequestHeader.put("version", HiAnalyticsUtil.versionCodeToName(String.valueOf(requestHeader.getKitSdkVersion())));
        mapFromRequestHeader.put("phoneType", Util.getSystemProperties("ro.logsystem.usertype", ""));
        HiAnalyticsUtil.getInstance().onNewEvent(context, "HMS_SDK_BASE_START_RESOLUTION", mapFromRequestHeader);
    }

    public void biReportRequestReturnIpc(Context context, ResponseHeader responseHeader) {
        HiAnalyticsUtil.getInstance();
        Map<String, String> mapFromRequestHeader = HiAnalyticsUtil.getMapFromRequestHeader(responseHeader);
        mapFromRequestHeader.put("direction", "rsp");
        mapFromRequestHeader.put("version", HiAnalyticsUtil.versionCodeToName(String.valueOf(this.requestHeader.getKitSdkVersion())));
        mapFromRequestHeader.put("phoneType", Util.getSystemProperties("ro.logsystem.usertype", ""));
        HiAnalyticsUtil.getInstance().onNewEvent(context, "HMS_SDK_BASE_CALL_AIDL", mapFromRequestHeader);
    }

    public boolean hasExtraPrivacyResult(Intent intent, BaseCallBack baseCallBack) {
        if (intent.hasExtra("privacy_statement_confirm_result")) {
            if (intent.getIntExtra("privacy_statement_confirm_result", 1001) == 1001) {
                HMSLog.i("BaseAdapter", "privacy_statement_confirm_result agreed, replay request");
                replayRequest();
                return true;
            }
            HMSLog.i("BaseAdapter", "privacy_statement_confirm_result rejected");
            baseCallBack.onError(buildResponseWrap(907135705, buildBodyStr(907135705)).toJson());
            return true;
        }
        return false;
    }

    public BaseAdapter(ApiClient apiClient, Activity activity) {
        this.api = new WeakReference<>(apiClient);
        this.activityWeakReference = new WeakReference<>(activity);
        this.appContext = activity.getApplicationContext();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("In constructor, activityWeakReference is ");
        sb.append(this.activityWeakReference);
        sb.append(", activity is ");
        sb.append(this.activityWeakReference.get());
        HMSLog.i("BaseAdapter", StringBuilderCache.release(sb));
    }

    public boolean hasExtraUpdateResult(Intent intent, BaseCallBack baseCallBack) {
        if (!intent.hasExtra("kit_update_result")) {
            return false;
        }
        int intExtra = intent.getIntExtra("kit_update_result", 0);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("kit_update_result is ");
        sb.append(intExtra);
        HMSLog.i("BaseAdapter", StringBuilderCache.release(sb));
        if (intExtra == 1) {
            HMSLog.e("BaseAdapter", "kit update success,replay request");
            replayRequest();
            return true;
        }
        HMSLog.e("BaseAdapter", "kit update failed");
        baseCallBack.onError(buildResponseWrap(-10, buildBodyStr(intExtra)).toJson());
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onCompleteResult(android.content.Intent r9, com.huawei.hms.adapter.BaseAdapter.BaseCallBack r10) throws org.json.JSONException {
        /*
            r8 = this;
            java.lang.String r0 = "json_header"
            java.lang.String r5 = r9.getStringExtra(r0)
            java.lang.String r0 = "json_body"
            java.lang.String r4 = r9.getStringExtra(r0)
            java.lang.String r0 = "status_code"
            java.lang.Object r7 = com.huawei.hms.utils.JsonUtil.getInfoFromJsonobject(r5, r0)
            java.lang.String r0 = "error_code"
            java.lang.Object r6 = com.huawei.hms.utils.JsonUtil.getInfoFromJsonobject(r5, r0)
            java.lang.String r1 = "HMS_FOREGROUND_RES_UI"
            boolean r0 = r9.hasExtra(r1)
            if (r0 == 0) goto L6a
            java.lang.String r1 = r9.getStringExtra(r1)
            java.lang.String r0 = "uiDuration"
            java.lang.Object r1 = com.huawei.hms.utils.JsonUtil.getInfoFromJsonobject(r1, r0)
            boolean r0 = r1 instanceof java.lang.Long
            if (r0 == 0) goto L6a
            java.lang.Long r1 = (java.lang.Long) r1
            long r2 = r1.longValue()
        L36:
            boolean r0 = r7 instanceof java.lang.Integer
            if (r0 == 0) goto L5e
            boolean r0 = r6 instanceof java.lang.Integer
            if (r0 == 0) goto L5e
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r1 = r7.intValue()
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r0 = r6.intValue()
            r8.getResponseHeaderForError(r0)
            com.huawei.hms.common.internal.ResponseHeader r0 = r8.responseHeader
            r0.setStatusCode(r1)
            android.content.Context r1 = r8.appContext
            com.huawei.hms.common.internal.ResponseHeader r0 = r8.responseHeader
            r8.biReportRequestReturnSolution(r1, r0, r2)
        L59:
            r0 = 0
            r10.onComplete(r5, r4, r0)
            return
        L5e:
            r0 = -8
            r8.getResponseHeaderForError(r0)
            android.content.Context r1 = r8.appContext
            com.huawei.hms.common.internal.ResponseHeader r0 = r8.responseHeader
            r8.biReportRequestReturnSolution(r1, r0, r2)
            goto L59
        L6a:
            r2 = 0
            goto L36
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.adapter.BaseAdapter.onCompleteResult(android.content.Intent, com.huawei.hms.adapter.BaseAdapter$BaseCallBack):void");
    }

    public void startResolution(Activity activity, Parcelable parcelable) {
        HMSLog.i("BaseAdapter", "startResolution");
        RequestHeader requestHeader = this.requestHeader;
        if (requestHeader != null) {
            biReportRequestEntrySolution(this.appContext, requestHeader);
        }
        if (this.observer == null) {
            initObserver();
        }
        SystemManager.getSystemNotifier().registerObserver(this.observer);
        Intent intentStartBridgeActivity = BridgeActivity.getIntentStartBridgeActivity(activity, BaseResolutionAdapter.class.getName());
        Bundle bundle = new Bundle();
        bundle.putParcelable("resolution", parcelable);
        intentStartBridgeActivity.putExtras(bundle);
        intentStartBridgeActivity.putExtra("transaction_id", this.transactionId);
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intentStartBridgeActivity);
    }

    private PendingResult<ResolveResult<CoreBaseResponse>> baseRequest(ApiClient apiClient, String str, CoreBaseRequest coreBaseRequest) {
        return new MPendingResultImpl(apiClient, str, coreBaseRequest);
    }

    public void biReportRequestReturnSolution(Context context, ResponseHeader responseHeader, long j) {
        HiAnalyticsUtil.getInstance();
        Map<String, String> mapFromRequestHeader = HiAnalyticsUtil.getMapFromRequestHeader(responseHeader);
        mapFromRequestHeader.put("direction", "rsp");
        mapFromRequestHeader.put("waitTime", String.valueOf(j));
        mapFromRequestHeader.put("version", HiAnalyticsUtil.versionCodeToName(String.valueOf(this.requestHeader.getKitSdkVersion())));
        mapFromRequestHeader.put("phoneType", Util.getSystemProperties("ro.logsystem.usertype", ""));
        HiAnalyticsUtil.getInstance().onNewEvent(context, "HMS_SDK_BASE_START_RESOLUTION", mapFromRequestHeader);
    }

    private void setReplayData(String str, String str2, Parcelable parcelable, BaseCallBack baseCallBack) {
        setJsonHeaderReplay(str);
        setJsonObjectReplay(str2);
        setParcelableReplay(parcelable);
        setBaseCallBackReplay(baseCallBack);
    }

    public void baseRequest(String str, String str2, Parcelable parcelable, BaseCallBack baseCallBack) {
        setReplayData(str, str2, parcelable, baseCallBack);
        if (this.api == null) {
            HMSLog.e("BaseAdapter", "client is null");
            baseCallBack.onError(getResponseHeaderForError(-2));
            return;
        }
        this.callback = baseCallBack;
        JsonUtil.jsonToEntity(str, this.requestHeader);
        CoreBaseRequest coreBaseRequest = new CoreBaseRequest();
        coreBaseRequest.setJsonObject(str2);
        coreBaseRequest.setJsonHeader(str);
        coreBaseRequest.setParcelable(parcelable);
        String apiName = this.requestHeader.getApiName();
        if (TextUtils.isEmpty(apiName)) {
            HMSLog.e("BaseAdapter", "get uri null");
            baseCallBack.onError(getResponseHeaderForError(-5));
            return;
        }
        String transactionId = this.requestHeader.getTransactionId();
        this.transactionId = transactionId;
        if (TextUtils.isEmpty(transactionId)) {
            HMSLog.e("BaseAdapter", "get transactionId null");
            baseCallBack.onError(getResponseHeaderForError(-6));
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("in baseRequest + uri is :");
        sb.append(apiName);
        sb.append(", transactionId is : ");
        sb.append(this.transactionId);
        HMSLog.i("BaseAdapter", StringBuilderCache.release(sb));
        biReportRequestEntryIpc(this.appContext, this.requestHeader);
        baseRequest(this.api.get(), apiName, coreBaseRequest).setResultCallback(new BaseRequestResultCallback());
    }
}
