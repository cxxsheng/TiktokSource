package com.bytedance.ug.sdk.luckydog.tokenunion.interceptor;

import O.O;
import X.C1290790jaM;
import X.C461370HwK;
import X.C461390HwM;
import X.C461400HwN;
import X.C461430HwQ;
import X.C461440HwR;
import X.C461510HwY;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.bytedance.retrofit2.mime.TypedByteArray;
import com.bytedance.retrofit2.mime.TypedInput;
import com.bytedance.ug.sdk.luckydog.tokenunion.helper.TokenUnionHelper;
import com.bytedance.ug.sdk.luckydog.tokenunion.manager.TokenUnionConfigManager;
import com.bytedance.ug.sdk.luckydog.tokenunion.manager.TokenUnionManager;
import com.bytedance.ug.sdk.luckydog.tokenunion.model.TokenUnionConfig;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import java.util.HashMap;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class TokenUnionInterceptor implements Interceptor {

    public static class Response {

        @SerializedName("act_common")
        public C461370HwK actCommon;

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Response{actCommon=");
            sb.append(this.actCommon);
            sb.append('}');
            return StringBuilderCache.release(sb);
        }
    }

    /* renamed from: com.bytedance.ug.sdk.luckydog.tokenunion.interceptor.TokenUnionInterceptor$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$com$bytedance$ug$sdk$luckydog$tokenunion$model$TokenUnionConfig$ACT_COMMON_PARSE_TYPE;

        static {
            int[] iArr = new int[TokenUnionConfig.ACT_COMMON_PARSE_TYPE.values().length];
            $SwitchMap$com$bytedance$ug$sdk$luckydog$tokenunion$model$TokenUnionConfig$ACT_COMMON_PARSE_TYPE = iArr;
            try {
                iArr[TokenUnionConfig.ACT_COMMON_PARSE_TYPE.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.tokenunion.int2.TokenUnionInterceptor$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$bytedance$ug$sdk$luckydog$tokenunion$model$TokenUnionConfig$ACT_COMMON_PARSE_TYPE[TokenUnionConfig.ACT_COMMON_PARSE_TYPE.GSON.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.ug.sd.luc.tokenunion.int2.TokenUnionInterceptor$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$bytedance$ug$sdk$luckydog$tokenunion$model$TokenUnionConfig$ACT_COMMON_PARSE_TYPE[TokenUnionConfig.ACT_COMMON_PARSE_TYPE.GET_JSON_FROM_STR.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.b.ug.sd.luc.tokenunion.int2.TokenUnionInterceptor$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
        }
    }

    private JSONObject getActCommonFromResponseByJSONObject(String str) {
        try {
            return new JSONObject(str).optJSONObject("act_common");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.tokenunion.int2.TokenUnionInterceptor", "getActCommonFromResponseByJSONObject", "java/lang/Exception", ProfileManager.VERSION);
            C461510HwY.LIZIZ("TokenUnionInterceptor", e.getLocalizedMessage());
            return null;
        }
    }

    private JSONObject getActCommonFromResponseByJsonUtils(String str) {
        try {
            C461510HwY.LIZIZ("TokenUnionInterceptor", "getActCommonFromResponseByJsonUtils");
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            String strLIZ = C1290790jaM.LIZ("act_common", str);
            if (TextUtils.isEmpty(strLIZ)) {
                return null;
            }
            return new JSONObject(strLIZ);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.tokenunion.int2.TokenUnionInterceptor", "getActCommonFromResponseByJsonUtils", "java/lang/Throwable", ProfileManager.VERSION);
            C461510HwY.LIZIZ("TokenUnionInterceptor", Log.getStackTraceString(th));
            return null;
        }
    }

    private synchronized void handleResponse(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (TokenUnionConfigManager.getInstance().LJFF && !str.contains("act_common")) {
            return;
        }
        JSONObject actCommonFromResponse = getActCommonFromResponse(str);
        if (actCommonFromResponse == null) {
            return;
        }
        TokenUnionHelper.getInstance().LIZLLL(actCommonFromResponse);
    }

    private JSONObject getActCommonFromResponseByGson(String str) {
        try {
            C461510HwY.LIZIZ("TokenUnionInterceptor", "getActCommonFromResponseByGson");
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            Gson gson = new Gson();
            Response response = (Response) gson.fromJson(str, Response.class);
            if (response == null) {
                C461510HwY.LIZIZ("TokenUnionInterceptor", "response is null");
                return null;
            }
            C461370HwK c461370HwK = response.actCommon;
            if (c461370HwK == null) {
                C461510HwY.LIZIZ("TokenUnionInterceptor", "response is not null, act common is null");
                return null;
            }
            return new JSONObject(gson.toJson(c461370HwK));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.tokenunion.int2.TokenUnionInterceptor", "getActCommonFromResponseByGson", "java/lang/Throwable", ProfileManager.VERSION);
            C461510HwY.LIZIZ("TokenUnionInterceptor", Log.getStackTraceString(th));
            return null;
        }
    }

    private JSONObject getActCommonFromResponse(String str) {
        JSONObject actCommonFromResponseByJSONObject;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        TokenUnionConfig.ACT_COMMON_PARSE_TYPE act_common_parse_type = TokenUnionConfigManager.getInstance().LJIIJ;
        if (act_common_parse_type == null) {
            act_common_parse_type = TokenUnionConfig.ACT_COMMON_PARSE_TYPE.DEFAULT;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i = AnonymousClass1.$SwitchMap$com$bytedance$ug$sdk$luckydog$tokenunion$model$TokenUnionConfig$ACT_COMMON_PARSE_TYPE[act_common_parse_type.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    C461510HwY.LIZIZ("TokenUnionInterceptor", "fallback to default type");
                    actCommonFromResponseByJSONObject = getActCommonFromResponseByJSONObject(str);
                    reportActCommonParseTypeDuration(act_common_parse_type, str.length(), System.currentTimeMillis() - jCurrentTimeMillis);
                } else {
                    actCommonFromResponseByJSONObject = getActCommonFromResponseByJsonUtils(str);
                    reportActCommonParseTypeDuration(act_common_parse_type, str.length(), System.currentTimeMillis() - jCurrentTimeMillis);
                }
            } else {
                actCommonFromResponseByJSONObject = getActCommonFromResponseByGson(str);
                reportActCommonParseTypeDuration(act_common_parse_type, str.length(), System.currentTimeMillis() - jCurrentTimeMillis);
                checkParseResult(act_common_parse_type, str, actCommonFromResponseByJSONObject);
            }
        } else {
            actCommonFromResponseByJSONObject = getActCommonFromResponseByJSONObject(str);
            reportActCommonParseTypeDuration(act_common_parse_type, str.length(), System.currentTimeMillis() - jCurrentTimeMillis);
        }
        if (TokenUnionConfigManager.getInstance().LJ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("type : ");
            sb.append(act_common_parse_type.getTypeStr());
            sb.append("  result : ");
            sb.append(actCommonFromResponseByJSONObject);
            C461510HwY.LIZIZ("TokenUnionInterceptor", StringBuilderCache.release(sb));
        }
        return actCommonFromResponseByJSONObject;
    }

    @Override // com.bytedance.retrofit2.intercept.Interceptor
    public SsResponse intercept(Interceptor.Chain chain) {
        Request request = chain.request();
        if (request == null) {
            return chain.proceed(request);
        }
        if (!TokenUnionConfigManager.getInstance().LIZJ) {
            return chain.proceed(request);
        }
        if ("/luckycat/activity/apply_token/".equals(request.getPath())) {
            C461510HwY.LIZIZ("NetworkUtil", "checkNeedIntercept() path is apply_token return 不拦截");
        } else {
            int iLIZJ = C461390HwM.LIZJ(request.getUrl());
            if (iLIZJ != 0 && (iLIZJ == 1 || C461390HwM.LIZLLL(request.getPath()))) {
                String url = request.getUrl();
                if (!TextUtils.isEmpty(url)) {
                    if (!TokenUnionConfigManager.getInstance().LIZJ) {
                        C461510HwY.LIZ("NetworkManager", "appendCommonParams() sdk没有初始化，返回");
                    } else {
                        try {
                            Uri.Builder builderBuildUpon = Uri.parse(url).buildUpon();
                            if (builderBuildUpon != null) {
                                C461510HwY.LIZIZ("NetworkManager", "getCommonParams called");
                                HashMap map = new HashMap();
                                if (!TokenUnionConfigManager.getInstance().LIZJ) {
                                    C461510HwY.LIZ("NetworkManager", "getCommonParams() sdk没有初始化，返回空");
                                } else {
                                    C461400HwN.LIZJ(map);
                                }
                                C461400HwN.LIZ(builderBuildUpon, map);
                                Uri uriBuild = builderBuildUpon.build();
                                if (!C461400HwN.LIZIZ(map)) {
                                    C461510HwY.LIZ("NetworkManager", O.C("appendCommonParams() 账号通参存在空，拼接后的 url = ", uriBuild.getPath()));
                                    C461430HwQ.LIZ("url", uriBuild.getPath(), map);
                                }
                                url = uriBuild.toString();
                            }
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.tokenunion.n.NetworkManager", "apcomp", "java/lang/Throwable", ProfileManager.VERSION);
                            C461510HwY.LIZIZ("NetworkManager", th.getLocalizedMessage());
                        }
                    }
                }
                C461510HwY.LIZIZ("TokenUnionInterceptor", O.C("intercept() called； 拦截成功；添加公参后url = ", url));
                Request.Builder builderNewBuilder = request.newBuilder();
                builderNewBuilder.url(url);
                Request requestBuild = builderNewBuilder.build();
                SsResponse ssResponseProceed = chain.proceed(requestBuild);
                String str = "";
                if (ssResponseProceed != null && ssResponseProceed.raw() != null && ssResponseProceed.isSuccessful()) {
                    try {
                        TypedInput body = ssResponseProceed.raw().getBody();
                        if (body instanceof TypedByteArray) {
                            TypedByteArray typedByteArray = (TypedByteArray) body;
                            if (typedByteArray != null) {
                                str = new String(typedByteArray.getBytes());
                            }
                        } else {
                            C461510HwY.LIZ("TokenUnionInterceptor", O.C("intercept() 不是TypedByteArray类型，没发解析 name = ", body.getClass().getName(), " url = ", requestBuild.getPath()));
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.ug.sd.luc.tokenunion.int2.TokenUnionInterceptor", "int", "java/lang/Throwable", ProfileManager.VERSION);
                        C461510HwY.LIZ("TokenUnionInterceptor", O.C("intercept() body转化成string异常了: body类型为：", ssResponseProceed.body().getClass().getName(), " url = ", requestBuild.getPath(), ", e: ", th2.getLocalizedMessage()));
                    }
                }
                handleResponse(str);
                return ssResponseProceed;
            }
        }
        return chain.proceed(request);
    }

    private C461440HwR findActivityInfo(List<C461440HwR> list, String str) {
        if (list != null && !TextUtils.isEmpty(str)) {
            for (C461440HwR c461440HwR : list) {
                if (c461440HwR != null && str.equals(c461440HwR.LIZ)) {
                    return c461440HwR;
                }
            }
        }
        return null;
    }

    private void reportCheckParseResult(TokenUnionConfig.ACT_COMMON_PARSE_TYPE act_common_parse_type, boolean z) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("parse_type", act_common_parse_type.getTypeStr());
            jSONObject.put("result", z);
            TokenUnionConfigManager.getInstance().onAppLogEvent("luckydog_act_common_parse_result", jSONObject);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.tokenunion.int2.TokenUnionInterceptor", "reportCheckParseResult", "java/lang/Throwable", ProfileManager.VERSION);
            C461510HwY.LIZIZ("TokenUnionInterceptor", Log.getStackTraceString(th));
        }
    }

    private boolean compareCommonResp(C461370HwK c461370HwK, C461370HwK c461370HwK2) {
        if (c461370HwK == null && c461370HwK2 == null) {
            return true;
        }
        if (c461370HwK == null) {
            if (c461370HwK2 != null) {
                return false;
            }
        } else if (c461370HwK2 == null) {
            return false;
        }
        if (!TextUtils.equals(c461370HwK.LIZ, c461370HwK2.LIZ) || !TextUtils.equals(c461370HwK.LIZIZ, c461370HwK2.LIZIZ) || c461370HwK.LIZLLL != c461370HwK2.LIZLLL) {
            return false;
        }
        C461440HwR c461440HwRFindActivityInfo = findActivityInfo(c461370HwK.LIZJ, "90000");
        C461440HwR c461440HwRFindActivityInfo2 = findActivityInfo(c461370HwK2.LIZJ, "90000");
        if (c461440HwRFindActivityInfo == null) {
            if (c461440HwRFindActivityInfo2 == null) {
                return true;
            }
            return false;
        }
        return c461440HwRFindActivityInfo.equals(c461440HwRFindActivityInfo2);
    }

    private boolean compareJSONObject(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject == null && jSONObject2 == null) {
            return true;
        }
        if (jSONObject == null) {
            if (jSONObject2 != null) {
                return false;
            }
        } else if (jSONObject2 == null) {
            return false;
        }
        if (TokenUnionConfigManager.getInstance().LJ) {
            C461510HwY.LIZIZ("TokenUnionInterceptor", "object1 : " + jSONObject);
            C461510HwY.LIZIZ("TokenUnionInterceptor", "object2 : " + jSONObject2);
        }
        try {
            Gson gson = new Gson();
            return compareCommonResp((C461370HwK) gson.fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), C461370HwK.class), (C461370HwK) gson.fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2), C461370HwK.class));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.tokenunion.int2.TokenUnionInterceptor", "compareJSONObject", "java/lang/Throwable", ProfileManager.VERSION);
            C461510HwY.LIZIZ("TokenUnionInterceptor", Log.getStackTraceString(th));
            return false;
        }
    }

    private void checkParseResult(TokenUnionConfig.ACT_COMMON_PARSE_TYPE act_common_parse_type, String str, JSONObject jSONObject) {
        C461510HwY.LIZIZ("TokenUnionInterceptor", "checkParseResult");
        if (!TokenUnionManager.getInstance().LJIIIZ) {
            C461510HwY.LIZIZ("TokenUnionInterceptor", "feed load not finish");
            return;
        }
        if (act_common_parse_type != null && str != null) {
            if (act_common_parse_type == TokenUnionConfig.ACT_COMMON_PARSE_TYPE.DEFAULT) {
                C461510HwY.LIZIZ("TokenUnionInterceptor", "type is default");
                return;
            }
            try {
                reportCheckParseResult(act_common_parse_type, compareJSONObject(jSONObject, getActCommonFromResponseByJSONObject(str)));
                return;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.tokenunion.int2.TokenUnionInterceptor", "checkParseResult", "java/lang/Throwable", ProfileManager.VERSION);
                C461510HwY.LIZIZ("TokenUnionInterceptor", Log.getStackTraceString(th));
                return;
            }
        }
        C461510HwY.LIZIZ("TokenUnionInterceptor", "type is null or response is null");
    }

    private void reportActCommonParseTypeDuration(TokenUnionConfig.ACT_COMMON_PARSE_TYPE act_common_parse_type, long j, long j2) {
        if (!TokenUnionManager.getInstance().LJIIIZ) {
            C461510HwY.LIZIZ("TokenUnionInterceptor", "feed load not finish");
            return;
        }
        if (act_common_parse_type != null && j >= 0 && j2 >= 0) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("parse_type", act_common_parse_type.getTypeStr());
                jSONObject.put("str_length", j);
                jSONObject.put("duration", j2);
                TokenUnionConfigManager.getInstance().onAppLogEvent("luckydog_act_common_parse_duration", jSONObject);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.tokenunion.int2.TokenUnionInterceptor", "reportActCommonParseTypeDuration", "java/lang/Throwable", ProfileManager.VERSION);
                C461510HwY.LIZIZ("TokenUnionInterceptor", Log.getStackTraceString(th));
            }
        }
    }
}
