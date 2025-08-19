package com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler;

import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.game.AbsGameTwinApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public abstract class AbsReadZipEntryApiHandler extends AbsGameTwinApiHandler {
    public abstract ApiCallbackData handleApi(ParamParser paramParser, ApiInvokeInfo apiInvokeInfo);

    /* loaded from: classes30.dex */
    public static final class CallbackParamBuilder {
        public final SandboxJsonObject params = new SandboxJsonObject();

        public SandboxJsonObject build() {
            return this.params;
        }

        public static CallbackParamBuilder create() {
            return new CallbackParamBuilder();
        }

        public CallbackParamBuilder parse(JSONObject jSONObject) throws JSONException {
            if (jSONObject == null) {
                return this;
            }
            Iterator<String> itKeys = jSONObject.keys();
            JSONArray jSONArray = new JSONArray();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                try {
                    Object obj = jSONObject.get(next);
                    if (obj instanceof byte[]) {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("key", next);
                        jSONObject2.put("value", obj);
                        jSONArray.put(jSONObject2);
                    } else {
                        this.params.put(next, obj);
                    }
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.mi.me.cp.apt.api.min35.ha.abs125", "pa", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
            this.params.put("__nativeBuffers__", jSONArray);
            return this;
        }
    }

    public final ApiCallbackData buildUnzipOpenFileFail() {
        return ApiCallbackData.Builder.createFail(getApiName(), "unzip open file fail", 21106, 7, "F").build();
    }

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
    public final ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo) {
        return handleApi(new ParamParser(apiInvokeInfo), apiInvokeInfo);
    }

    public final ApiCallbackData buildInvalidPathType(String str) {
        return ApiCallbackData.Builder.createFail(getApiName(), String.format("operation not permitted, %s%s", getApiName(), str), 21102, 2, "D").build();
    }

    public final ApiCallbackData buildNoSuchFile(String str) {
        return ApiCallbackData.Builder.createFail(getApiName(), String.format("no such file or directory, %s%s", getApiName(), str), 21103, 3, "D").build();
    }

    public final ApiCallbackData buildReadPermissionDenied(String str) {
        return ApiCallbackData.Builder.createFail(getApiName(), String.format("permission denied, %s%s", getApiName(), str), 21101, 1, "D").build();
    }

    public AbsReadZipEntryApiHandler(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
    }

    public final class ParamParser {
        public final String encoding;
        public final JSONArray entries;
        public final String filePath;
        public final Boolean readAllEntries;

        public ParamParser(ApiInvokeInfo apiInvokeInfo) {
            String str;
            String str2;
            boolean zBooleanValue;
            Object param = apiInvokeInfo.getParam("filePath", String.class);
            if (param instanceof String) {
                str = (String) param;
            } else {
                str = "";
            }
            this.filePath = str;
            Object param2 = apiInvokeInfo.getParam("encoding", String.class);
            if (param2 instanceof String) {
                str2 = (String) param2;
            } else {
                str2 = null;
            }
            this.encoding = str2;
            Object param3 = apiInvokeInfo.getParam("readAllEntries", Boolean.class);
            if (param3 instanceof Boolean) {
                zBooleanValue = ((Boolean) param3).booleanValue();
            } else {
                zBooleanValue = false;
            }
            this.readAllEntries = Boolean.valueOf(zBooleanValue);
            Object param4 = apiInvokeInfo.getParam("entries", JSONArray.class);
            this.entries = param4 instanceof JSONArray ? (JSONArray) param4 : null;
        }
    }
}
