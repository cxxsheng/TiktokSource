package com.bytedance.bdp.cpapi.apt.api.miniappSe.handler;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.xiaomi.mipush.sdk.MiPushMessage;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public abstract class AbsUploadDouyinVideoDirectlyApiHandler extends AbsAsyncApiHandler {
    public final BdpAppContext LIZ;

    /* loaded from: classes30.dex */
    public final class ParamParser {
        public final ApiCallbackData LIZ;
        public final JSONArray customStickers;
        public final JSONObject extra;
        public final JSONArray hashtagMarkers;
        public final JSONArray hashtagStickers;
        public final JSONObject imports;
        public final JSONArray mentionMarkers;
        public final JSONArray mentionStickers;
        public final JSONArray textStickers;
        public final String title;

        public ParamParser(ApiInvokeInfo apiInvokeInfo) {
            String apiName = apiInvokeInfo.getApiName();
            Object param = apiInvokeInfo.getParam("textStickers", JSONArray.class);
            if (param instanceof JSONArray) {
                this.textStickers = (JSONArray) param;
            } else {
                this.textStickers = null;
            }
            Object param2 = apiInvokeInfo.getParam("hashtagStickers", JSONArray.class);
            if (param2 instanceof JSONArray) {
                this.hashtagStickers = (JSONArray) param2;
            } else {
                this.hashtagStickers = null;
            }
            Object param3 = apiInvokeInfo.getParam("mentionStickers", JSONArray.class);
            if (param3 instanceof JSONArray) {
                this.mentionStickers = (JSONArray) param3;
            } else {
                this.mentionStickers = null;
            }
            Object param4 = apiInvokeInfo.getParam("customStickers", JSONArray.class);
            if (param4 instanceof JSONArray) {
                this.customStickers = (JSONArray) param4;
            } else {
                this.customStickers = null;
            }
            Object param5 = apiInvokeInfo.getParam(MiPushMessage.KEY_TITLE, String.class);
            if (param5 instanceof String) {
                this.title = (String) param5;
            } else {
                this.title = null;
            }
            Object param6 = apiInvokeInfo.getParam("mentionMarkers", JSONArray.class);
            if (param6 instanceof JSONArray) {
                this.mentionMarkers = (JSONArray) param6;
            } else {
                this.mentionMarkers = null;
            }
            Object param7 = apiInvokeInfo.getParam("hashtagMarkers", JSONArray.class);
            if (param7 instanceof JSONArray) {
                this.hashtagMarkers = (JSONArray) param7;
            } else {
                this.hashtagMarkers = null;
            }
            Object param8 = apiInvokeInfo.getParam("imports", JSONObject.class);
            if (param8 instanceof JSONObject) {
                this.imports = (JSONObject) param8;
            } else {
                if (param8 == null) {
                    this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "imports");
                } else {
                    this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "imports", "JSONObject");
                }
                this.imports = null;
            }
            Object param9 = apiInvokeInfo.getParam(MiPushMessage.KEY_EXTRA, JSONObject.class);
            if (param9 instanceof JSONObject) {
                this.extra = (JSONObject) param9;
            } else {
                this.extra = null;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:79:? A[RETURN, SYNTHETIC] */
    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handleApi(com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo r16) throws org.json.JSONException, java.lang.IllegalArgumentException {
        /*
            Method dump skipped, instructions count: 543
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.cpapi.apt.api.miniappSe.handler.AbsUploadDouyinVideoDirectlyApiHandler.handleApi(com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo):void");
    }

    public AbsUploadDouyinVideoDirectlyApiHandler(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
        this.LIZ = iApiRuntime.getAppContext();
    }
}
