package com.minigame.merge.miniapphost.ubasicbase.stark.starksdk.modules;

import X.C0JFO;
import X.C0JNB;
import X.C0JNH;
import X.C0JNK;
import X.C2228681C4p;
import X.InterfaceC495140JNd;
import android.text.TextUtils;
import com.bytedance.bdp.appbase.api.OpenApi;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.host.HostInfoService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.unbridge.IBridgeModule;
import com.bytedance.unbridge.UNBridgeContext;
import com.bytedance.unbridge.annotation.UNBridgeMethod;
import com.bytedance.unbridge.annotation.UNBridgeParam;
import com.minigame.merge.miniapphost.ubasicbase.stark.starksdk.modules.DyCloudModule;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class DyCloudModule implements IBridgeModule {
    public final BdpAppContext LIZ;
    public C0JNB LIZIZ;

    public final BdpAppContext getAppContext() {
        return this.LIZ;
    }

    public final C0JNB getDyCloudService() {
        return this.LIZIZ;
    }

    public final void setDyCloudService(C0JNB c0jnb) {
        Intrinsics.checkNotNullParameter(c0jnb, "<set-?>");
        this.LIZIZ = c0jnb;
    }

    public DyCloudModule(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.LIZ = appContext;
        this.LIZIZ = new C0JNB(appContext);
    }

    public final void getOpenid(final InterfaceC495140JNd callback) throws JSONException {
        Intrinsics.checkNotNullParameter(callback, "callback");
        String sessionId = ((HostInfoService) this.LIZ.getService(HostInfoService.class)).getHostAppUserInfo().getSessionId();
        C0JFO.LJIILLIIL.getHostInfo();
        C0JNK c0jnk = new C0JNK();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(OpenApi.getInst().getOpenIdUrl());
        sb.append("?appid=");
        sb.append(this.LIZ.getAppInfo().getAppId());
        c0jnk.LIZ(StringBuilderCache.release(sb));
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("content-type", "application/json");
        jSONObject.put("x-tma-host-sessionid", sessionId);
        c0jnk.LIZJ = jSONObject;
        c0jnk.LJFF = true;
        c0jnk.LJ = true;
        c0jnk.LIZIZ = "GET";
        C2228681C4p.LIZIZ(this.LIZ, c0jnk, new C0JNH() { // from class: X.0JNT
            @Override // X.C0JNH
            public final void onResult(C0JNI requestResult) {
                String strOptString;
                Intrinsics.checkNotNullParameter(requestResult, "requestResult");
                JSONObject jSONObjectOptJSONObject = requestResult.LIZ().optJSONObject("data");
                if (jSONObjectOptJSONObject == null || (strOptString = jSONObjectOptJSONObject.optString("openid")) == null) {
                    strOptString = "";
                }
                callback.LIZ(strOptString, requestResult);
            }
        });
    }

    @UNBridgeMethod
    public final void deleteFile(@UNBridgeParam final UNBridgeContext context, @UNBridgeParam("eveId") String eveId, @UNBridgeParam("cloudPaths") JSONArray cloudPaths) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(eveId, "eveId");
        Intrinsics.checkNotNullParameter(cloudPaths, "cloudPaths");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("cloudPaths", cloudPaths);
        this.LIZIZ.LIZ("/api/os/delete_object", eveId, "POST", null, jSONObject, new C0JNH() { // from class: X.0JNW
            @Override // X.C0JNH
            public final void onResult(C0JNI requestResult) {
                Intrinsics.checkNotNullParameter(requestResult, "requestResult");
                context.callBackResult(requestResult.LIZ);
            }
        });
    }

    @UNBridgeMethod
    public final void getTempFile(@UNBridgeParam final UNBridgeContext context, @UNBridgeParam("eveId") String eveId, @UNBridgeParam("cloudPaths") JSONArray cloudPaths, @UNBridgeParam("maxAge") int i) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(eveId, "eveId");
        Intrinsics.checkNotNullParameter(cloudPaths, "cloudPaths");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("action", "GET");
        jSONObject.put("maxAge", i);
        jSONObject.put("cloudPaths", cloudPaths);
        this.LIZIZ.LIZ("/api/os/get_object_pre_signed_url", eveId, "POST", null, jSONObject, new C0JNH() { // from class: X.0JNX
            @Override // X.C0JNH
            public final void onResult(C0JNI requestResult) {
                Intrinsics.checkNotNullParameter(requestResult, "requestResult");
                context.callBackResult(requestResult.LIZ);
            }
        });
    }

    @UNBridgeMethod
    public final void cloudDb(@UNBridgeParam final UNBridgeContext context, @UNBridgeParam("eveId") String eveId, @UNBridgeParam("action") String action, @UNBridgeParam("method") String method, @UNBridgeParam("body") JSONObject body) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(eveId, "eveId");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(body, "body");
        body.put("action", action);
        this.LIZIZ.LIZ("/api/cloud_db/exec_cloud_database", eveId, "POST", null, body, new C0JNH() { // from class: X.0JNP
            @Override // X.C0JNH
            public final void onResult(C0JNI requestResult) {
                Intrinsics.checkNotNullParameter(requestResult, "requestResult");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onResult: requestResult = ");
                sb.append(requestResult.LIZ());
                BdpLogger.d("DyCloudModule", StringBuilderCache.release(sb));
                context.callBackResult(requestResult.LIZ);
            }
        });
    }

    @UNBridgeMethod
    public final void downloadFile(@UNBridgeParam final UNBridgeContext context, @UNBridgeParam("eveId") final String eveId, @UNBridgeParam("cloudPath") final String cloudPath, @UNBridgeParam("filePath") final String filePath, @UNBridgeParam("progressCallbackId") final String progressCallbackId) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(eveId, "eveId");
        Intrinsics.checkNotNullParameter(cloudPath, "cloudPath");
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(progressCallbackId, "progressCallbackId");
        getOpenid(new InterfaceC495140JNd() { // from class: X.0JNO
            @Override // X.InterfaceC495140JNd
            public final void LIZ(String openId, C0JNI requestResult) throws JSONException {
                Intrinsics.checkNotNullParameter(openId, "openId");
                Intrinsics.checkNotNullParameter(requestResult, "requestResult");
                if (TextUtils.isEmpty(openId)) {
                    String strLIZIZ = requestResult.LIZIZ();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("downloadFile getOpenId failed ");
                    sb.append(strLIZIZ);
                    BdpLogger.e("DyCloudModule", StringBuilderCache.release(sb));
                    UNBridgeContext uNBridgeContext = context;
                    C0JND c0jnd = C0JNF.LJFF;
                    int i = c0jnd.LIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(c0jnd.LIZIZ);
                    sb2.append(strLIZIZ);
                    uNBridgeContext.callBackFailed(i, StringBuilderCache.release(sb2));
                    return;
                }
                JSONObject jSONObject = new JSONObject();
                String str = cloudPath;
                jSONObject.put("action", "GET");
                JSONArray jSONArray = new JSONArray();
                jSONArray.put(str);
                jSONObject.put("cloudPaths", jSONArray);
                HashMap map = new HashMap();
                map.put("X-TOS-META-OPENID", openId);
                C0JNB dyCloudService = this.getDyCloudService();
                String str2 = eveId;
                Intrinsics.checkNotNull(str2);
                final UNBridgeContext uNBridgeContext2 = context;
                final String str3 = filePath;
                final DyCloudModule dyCloudModule = this;
                final String str4 = progressCallbackId;
                dyCloudService.LIZ("/api/os/get_object_pre_signed_url", str2, "POST", map, jSONObject, new C0JNH() { // from class: X.0JNR
                    /* JADX WARN: Code restructure failed: missing block: B:36:0x0105, code lost:
                    
                        if (kotlin.text.StringsKt__StringsJVMKt.startsWith$default(r6, r1, false, 2, null) != false) goto L37;
                     */
                    /* JADX WARN: Type inference failed for: r4v0, types: [X.0JT9] */
                    @Override // X.C0JNH
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void onResult(X.C0JNI r12) {
                        /*
                            Method dump skipped, instructions count: 376
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C0JNR.onResult(X.0JNI):void");
                    }
                });
            }
        });
    }

    @UNBridgeMethod
    public final void uploadFile(@UNBridgeParam final UNBridgeContext context, @UNBridgeParam("eveId") final String eveId, @UNBridgeParam("cloudPath") final String cloudPath, @UNBridgeParam("filePath") final String filePath, @UNBridgeParam("progressCallbackId") final String str) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(eveId, "eveId");
        Intrinsics.checkNotNullParameter(cloudPath, "cloudPath");
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        getOpenid(new InterfaceC495140JNd() { // from class: X.0JNN
            @Override // X.InterfaceC495140JNd
            public final void LIZ(final String openId, C0JNI requestResult) throws JSONException {
                Intrinsics.checkNotNullParameter(openId, "openId");
                Intrinsics.checkNotNullParameter(requestResult, "requestResult");
                if (TextUtils.isEmpty(openId)) {
                    String strLIZIZ = requestResult.LIZIZ();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("uploadFile getOpenId failed ");
                    sb.append(strLIZIZ);
                    BdpLogger.e("DyCloudModule", StringBuilderCache.release(sb));
                    UNBridgeContext uNBridgeContext = context;
                    C0JND c0jnd = C0JNF.LJFF;
                    int i = c0jnd.LIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(c0jnd.LIZIZ);
                    sb2.append(strLIZIZ);
                    uNBridgeContext.callBackFailed(i, StringBuilderCache.release(sb2));
                    return;
                }
                JSONObject jSONObject = new JSONObject();
                String str2 = cloudPath;
                jSONObject.put("action", "PUT");
                jSONObject.put("maxAge", 86400);
                JSONArray jSONArray = new JSONArray();
                jSONArray.put(str2);
                jSONObject.put("cloudPaths", jSONArray);
                HashMap map = new HashMap();
                map.put("X-TOS-META-OPENID", openId);
                C0JNB dyCloudService = this.getDyCloudService();
                String str3 = eveId;
                Intrinsics.checkNotNull(str3);
                final UNBridgeContext uNBridgeContext2 = context;
                final String str4 = filePath;
                final DyCloudModule dyCloudModule = this;
                final String str5 = str;
                dyCloudService.LIZ("/api/os/get_object_pre_signed_url", str3, "POST", map, jSONObject, new C0JNH() { // from class: X.0JNQ
                    /* JADX WARN: Type inference failed for: r3v4, types: [X.1C5N] */
                    @Override // X.C0JNH
                    public final void onResult(C0JNI requestResult2) throws JSONException {
                        Object objOpt;
                        String strOptString;
                        String strRelease;
                        JSONArray jSONArrayOptJSONArray;
                        Intrinsics.checkNotNullParameter(requestResult2, "requestResult");
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("mockUploadFile onResult: requestResult = ");
                        sb3.append(requestResult2.LIZ);
                        BdpLogger.d("DyCloudModule", StringBuilderCache.release(sb3));
                        JSONObject jSONObjectOptJSONObject = requestResult2.LIZ().optJSONObject("data");
                        String strOptString2 = null;
                        if (jSONObjectOptJSONObject != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("fileLists")) != null) {
                            objOpt = jSONArrayOptJSONArray.opt(0);
                        } else {
                            objOpt = null;
                        }
                        JSONObject jSONObject2 = (JSONObject) objOpt;
                        if (jSONObject2 != null) {
                            strOptString = jSONObject2.optString("url");
                            strOptString2 = jSONObject2.optString("fileName");
                        } else {
                            strOptString = null;
                        }
                        if (TextUtils.isEmpty(strOptString)) {
                            if (jSONObject2 == null) {
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append(C0JNF.LJI.LIZIZ);
                                sb4.append(requestResult2.LIZIZ());
                                strRelease = StringBuilderCache.release(sb4);
                            } else {
                                StringBuilder sb5 = StringBuilderCache.get();
                                sb5.append(C0JNF.LJI.LIZIZ);
                                sb5.append(jSONObject2);
                                strRelease = StringBuilderCache.release(sb5);
                            }
                            uNBridgeContext2.callBackFailed(C0JNF.LJI.LIZ, strRelease);
                            return;
                        }
                        C0JNU c0jnu = new C0JNU();
                        Intrinsics.checkNotNull(strOptString);
                        Intrinsics.checkNotNullParameter(strOptString, "<set-?>");
                        c0jnu.LIZ = strOptString;
                        String str6 = str4;
                        Intrinsics.checkNotNull(str6);
                        Intrinsics.checkNotNullParameter(str6, "<set-?>");
                        c0jnu.LIZIZ = str6;
                        c0jnu.LJFF = true;
                        if (strOptString2 == null) {
                            strOptString2 = "";
                        }
                        c0jnu.LIZJ = strOptString2;
                        c0jnu.LJI = "PUT";
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("X-TOS-META-OPENID", openId);
                        c0jnu.LIZLLL = jSONObject3;
                        final BdpAppContext appContext = dyCloudModule.getAppContext();
                        new Object(appContext) { // from class: X.1C5N
                            public final BdpAppContext LIZ;

                            {
                                Intrinsics.checkNotNullParameter(appContext, "context");
                                this.LIZ = appContext;
                            }

                            /* JADX WARN: Removed duplicated region for block: B:64:0x01ce  */
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final void LIZ(X.C0JNU r30, X.C0JTA r31) {
                                /*
                                    Method dump skipped, instructions count: 913
                                    To view this dump add '--comments-level debug' option
                                */
                                throw new UnsupportedOperationException("Method not decompiled: X.C1C5N.LIZ(X.0JNU, X.0JTA):void");
                            }
                        }.LIZ(c0jnu, new C0JTA(uNBridgeContext2, str5));
                    }
                });
            }
        });
    }

    @UNBridgeMethod
    public final void callContainer(@UNBridgeParam final UNBridgeContext context, @UNBridgeParam("eveId") String eveId, @UNBridgeParam("serviceId") String serviceId, @UNBridgeParam(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH) String path, @UNBridgeParam("requestOption") JSONObject requestOption) throws JSONException {
        JSONObject jSONObject;
        HashMap map;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(eveId, "eveId");
        Intrinsics.checkNotNullParameter(serviceId, "serviceId");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(requestOption, "requestOption");
        JSONObject jSONObjectOptJSONObject = requestOption.optJSONObject("header");
        if (jSONObjectOptJSONObject == null) {
            jSONObjectOptJSONObject = new JSONObject();
        }
        String method = requestOption.optString("method", "GET");
        String strOptString = requestOption.optString("data", "");
        Intrinsics.checkNotNullExpressionValue(strOptString, "requestOption.optString(\"data\", \"\")");
        try {
            jSONObject = new JSONObject(strOptString);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.min1.ubasicbase.uc.ut.StringUtils", "stringToSafeJson", "java/lang/Exception", ProfileManager.VERSION);
            e.toString();
            jSONObject = null;
        }
        try {
            map = new HashMap();
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "strJson.keys()");
            while (itKeys.hasNext()) {
                String key = itKeys.next();
                Intrinsics.checkNotNullExpressionValue(key, "key");
                String strOptString2 = jSONObjectOptJSONObject.optString(key);
                Intrinsics.checkNotNullExpressionValue(strOptString2, "strJson.optString(key)");
                map.put(key, strOptString2);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.mi.me.min1.ubasicbase.uc.ut.StringUtils", "jsonToStrMap", "java/lang/Throwable", ProfileManager.VERSION);
            map = new HashMap();
        }
        map.put("X-TT-PATH", path);
        Intrinsics.checkNotNullExpressionValue(method, "method");
        map.put("X-TT-METHOD", method);
        map.put("X-TT-SERVICEID", serviceId);
        this.LIZIZ.LIZ("/api/gateway/service/v1/", eveId, method, map, jSONObject, new C0JNH() { // from class: X.0JNV
            @Override // X.C0JNH
            public final void onResult(C0JNI requestResult) {
                Intrinsics.checkNotNullParameter(requestResult, "requestResult");
                context.callBackResult(requestResult.LIZ);
            }
        });
    }
}
