package com.bytedance.ug.sdk.luckydog.api.network;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.client.Response;
import com.bytedance.retrofit2.mime.TypedByteArray;
import com.bytedance.retrofit2.mime.TypedOutput;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogMonitor;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogApiConfigManager;
import com.bytedance.ug.sdk.luckydog.tokenunion.manager.TokenUnionConfigManager;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class NetworkWrapper {
    public static String LIZ(String str) {
        return LuckyDogApiConfigManager.INSTANCE.addCommonParams(str, true);
    }

    public static Header LJ(boolean z) {
        try {
            Pair<String, String> requestTagHeader = TokenUnionConfigManager.getInstance().getRequestTagHeader(z);
            if (requestTagHeader != null) {
                return new Header((String) requestTagHeader.first, (String) requestTagHeader.second);
            }
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.api.n.NetworkWrapper", "getTagHeader", "java/lang/Throwable", ProfileManager.VERSION);
            LuckyDogLogger.i("NetworkWrapper", th.getLocalizedMessage());
            return null;
        }
    }

    public static SsResponse<String> executeGeckoGet(String str, List<Header> list) {
        return LIZIZ(((CommonApi) NetUtil.LIZ(CommonApi.class)).getDataForGet(LIZ(str), list, true), str);
    }

    public static SsResponse<String> executeGeckoPost(String str, Map<String, String> map) {
        if (map == null) {
            map = new HashMap<>();
        }
        return LIZIZ(((CommonApi) NetUtil.LIZ(CommonApi.class)).getDataForPost(LIZ(str), map), str);
    }

    public static SsResponse<String> executePost(String str, Map<String, String> map) {
        if (map == null) {
            map = new HashMap<>();
        }
        return LIZIZ(((CommonApi) NetUtil.LIZ(CommonApi.class)).getDataForPost(LIZ(str), map), str);
    }

    public static String executeGetRequest(String str, List<Header> list) {
        if (StringUtils.isEmpty(str)) {
            return "";
        }
        return LIZIZ(((CommonApi) NetUtil.LIZ(CommonApi.class)).getDataForGet(LIZ(str), list, true), str).body();
    }

    public static SsResponse<String> LIZIZ(Call<String> call, String str) throws Exception {
        if (call == null || TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            SsResponse<String> ssResponseExecute = call.execute();
            LuckyDogLogger.i("NetworkWrapper", "execute, response: " + ssResponseExecute.body());
            LJFF(str, ssResponseExecute, null);
            return ssResponseExecute;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.api.n.NetworkWrapper", "exe", "java/lang/Exception", ProfileManager.VERSION);
            LJFF(str, null, e);
            LuckyDogLogger.e("NetworkWrapper", "execute meet exception: " + e);
            throw e;
        }
    }

    public static SsResponse<String> executePost(String str, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        return LIZIZ(((CommonApi) NetUtil.LIZ(CommonApi.class)).getDataForPost(LIZ(str), new TypedByteArray("application/json; charset=UTF-8", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject).getBytes("utf-8"), new String[0])), str);
    }

    public static SsResponse LIZLLL(String str, boolean z, byte[] bArr) {
        TypedByteArray typedByteArray = new TypedByteArray("application/json; charset=UTF-8", bArr, new String[0]);
        ArrayList arrayList = new ArrayList();
        Header headerLJ = LJ(z);
        if (headerLJ != null) {
            arrayList.add(headerLJ);
        }
        return executePost(str, typedByteArray, arrayList);
    }

    public static SsResponse<String> executePostAddTag(String str, JSONObject jSONObject, boolean z) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        return LIZLLL(str, z, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject).getBytes("utf-8"));
    }

    public static SsResponse LIZJ(String str, Map map, JSONObject jSONObject) {
        TypedByteArray typedByteArray = new TypedByteArray("application/json; charset=UTF-8", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject).getBytes("utf-8"), new String[0]);
        ArrayList arrayList = new ArrayList();
        Header headerLJ = LJ(true);
        if (headerLJ != null) {
            arrayList.add(headerLJ);
        }
        return LIZIZ(((CommonApi) NetUtil.LIZ(CommonApi.class)).getDataForPost(LIZ(str), arrayList, map, typedByteArray), str);
    }

    public static SsResponse<String> executeGeckoPost(String str, String str2, List<Header> list) {
        if (TextUtils.isEmpty(str2)) {
            str2 = "";
        }
        return LIZIZ(((CommonApi) NetUtil.LIZ(CommonApi.class)).getDataForPost(LIZ(str), new TypedByteArray("application/json; charset=UTF-8", str2.getBytes("utf-8"), new String[0]), list), str);
    }

    public static SsResponse<String> executePost(String str, TypedOutput typedOutput, List<Header> list) {
        return LIZIZ(((CommonApi) NetUtil.LIZ(CommonApi.class)).getDataForPost(LIZ(str), typedOutput, list), str);
    }

    public static SsResponse<String> executePostAddTag(String str, String str2, boolean z) {
        if (TextUtils.isEmpty(str2)) {
            str2 = "";
        }
        return LIZLLL(str, z, str2.getBytes("utf-8"));
    }

    public static void LJFF(String str, SsResponse<String> ssResponse, Exception exc) {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject.put("source", "luckydog");
            jSONObject.put("url", str);
            Uri uri = Uri.parse(str);
            jSONObject.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, uri.getPath());
            jSONObject.put("host", uri.getHost());
            int i = 0;
            if (ssResponse != null) {
                jSONObject.put("success", 1);
                Response responseRaw = ssResponse.raw();
                jSONObject.put("status_code", responseRaw.getStatus());
                JSONObject jSONObject3 = new JSONObject(ssResponse.body());
                int iOptInt = jSONObject3.optInt("err_no", -1);
                if (iOptInt == 0) {
                    i = 1;
                }
                jSONObject.put("server_success", i);
                jSONObject.put("server_err_num", iOptInt);
                jSONObject.put("server_error_msg", jSONObject3.optString("err_tips"));
                for (Header header : responseRaw.getHeaders()) {
                    if (header != null) {
                        jSONObject2.put(header.getName(), header.getValue());
                    }
                }
            } else {
                jSONObject.put("success", 0);
                jSONObject.put("error_code", NetworkExceptionUtil.checkApiException(LuckyDogApiConfigManager.INSTANCE.getAppContext(), exc));
                jSONObject.put("error_msg", exc.getMessage());
            }
            LuckyDogMonitor.onMonitorEvent("luckydog_network_request", 0, null, jSONObject, null, jSONObject2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.api.n.NetworkWrapper", "onNetworkRequestEvent", "java/lang/Throwable", ProfileManager.VERSION);
            LuckyDogLogger.e("NetworkWrapper", th.getMessage());
        }
    }
}
