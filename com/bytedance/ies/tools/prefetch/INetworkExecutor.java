package com.bytedance.ies.tools.prefetch;

import X.C617602Mh;
import X.C619002Mv;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.tools.prefetch.PrefetchProcess;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import java.util.SortedMap;
import kotlin.Deprecated;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.text.Charsets;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public interface INetworkExecutor {

    /* loaded from: classes3.dex */
    public interface Callback {
        void onRequestFailed(Throwable th);

        void onRequestSucceed(HttpResponse httpResponse);
    }

    @Deprecated(message = "Please implement the other 'get' method.")
    void get(String str, Map<String, String> map, Callback callback);

    void get(String str, Map<String, String> map, boolean z, Map<String, String> map2, Callback callback);

    @Deprecated(message = "Please implement the other 'post' method.")
    void post(String str, Map<String, String> map, String str2, JSONObject jSONObject, Callback callback);

    void post(String str, Map<String, String> map, String str2, JSONObject jSONObject, boolean z, Map<String, String> map2, Callback callback);

    public static class HttpResponse {
        public byte[] body;
        public String bodyString;
        public Map<String, String> extra;
        public Map<String, String> headerMap;
        public int statusCode = -1;
        public int cached = PrefetchProcess.HitState.FALLBACK.ordinal();

        public final byte[] getBody() {
            return this.body;
        }

        public final String getBodyString() {
            return this.bodyString;
        }

        public final int getCached() {
            return this.cached;
        }

        public final Map<String, String> getExtra() {
            return this.extra;
        }

        public final Map<String, String> getHeaderMap() {
            return this.headerMap;
        }

        public final int getStatusCode() {
            return this.statusCode;
        }

        public final String getBodyAsString() {
            String str = this.bodyString;
            if (str == null) {
                byte[] bArr = this.body;
                if (bArr != null) {
                    String str2 = new String(bArr, Charsets.UTF_8);
                    this.bodyString = str2;
                    return str2;
                }
                return null;
            }
            return str;
        }

        public final JSONObject toJSONObject$prefetch_release() throws JSONException {
            JSONObject jSONObjectLIZLLL;
            JSONObject jSONObject = new JSONObject();
            Map<String, String> map = this.headerMap;
            JSONObject jSONObjectLIZLLL2 = null;
            if (map != null) {
                jSONObjectLIZLLL = C619002Mv.LIZLLL(map);
            } else {
                jSONObjectLIZLLL = null;
            }
            jSONObject.put("headers", jSONObjectLIZLLL);
            jSONObject.put("body", getBodyAsString());
            jSONObject.put("status_code", this.statusCode);
            Map<String, String> map2 = this.extra;
            if (map2 != null) {
                jSONObjectLIZLLL2 = C619002Mv.LIZLLL(map2);
            }
            jSONObject.put(MiPushMessage.KEY_EXTRA, jSONObjectLIZLLL2);
            return jSONObject;
        }

        public final void setBody(byte[] bArr) {
            this.body = bArr;
        }

        public final void setBodyString(String str) {
            this.bodyString = str;
        }

        public final void setCached(int i) {
            this.cached = i;
        }

        public final void setExtra(Map<String, String> map) {
            this.extra = map;
        }

        public final void setHeaderMap(Map<String, String> map) {
            this.headerMap = map;
        }

        public final void setStatusCode(int i) {
            this.statusCode = i;
        }

        public final HttpResponse fromJSONObject$prefetch_release(JSONObject jSONObject) {
            SortedMap<String, String> sortedMapLJFF;
            HttpResponse httpResponse = new HttpResponse();
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("headers");
            SortedMap<String, String> sortedMapLJFF2 = null;
            if (jSONObjectOptJSONObject != null) {
                sortedMapLJFF = C619002Mv.LJFF(jSONObjectOptJSONObject);
            } else {
                sortedMapLJFF = null;
            }
            httpResponse.headerMap = sortedMapLJFF;
            httpResponse.bodyString = jSONObject.optString("body");
            httpResponse.statusCode = jSONObject.optInt("status_code");
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject(MiPushMessage.KEY_EXTRA);
            if (jSONObjectOptJSONObject2 != null) {
                sortedMapLJFF2 = C619002Mv.LJFF(jSONObjectOptJSONObject2);
            }
            httpResponse.extra = sortedMapLJFF2;
            return httpResponse;
        }

        @Deprecated(message = "Please build your json as you want.")
        public final JSONObject getFormattedJSONObject(boolean z) {
            Object objCreateFailure;
            Object bodyAsString;
            JSONObject jSONObject = new JSONObject();
            try {
                if (!z) {
                    String bodyAsString2 = getBodyAsString();
                    if (bodyAsString2 != null) {
                        bodyAsString = new JSONObject(bodyAsString2);
                    } else {
                        bodyAsString = new JSONObject();
                    }
                } else {
                    bodyAsString = getBodyAsString();
                }
                jSONObject.put("raw", bodyAsString);
                jSONObject.put("headers", C619002Mv.LIZLLL(this.headerMap));
                jSONObject.put("cached", this.cached);
                objCreateFailure = jSONObject.put("status_code", this.statusCode);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.t.pre3.INetworkExecutor$HttpResponse", "getFormattedJSONObject", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                C617602Mh.LIZ.onLog(3, "Format json error.", thM1869exceptionOrNullimpl);
            }
            return jSONObject;
        }
    }

    public static final class DefaultImpls {
        @Deprecated(message = "Please implement the other 'get' method.")
        public static void get(INetworkExecutor iNetworkExecutor, String str, Map<String, String> map, Callback callback) {
        }

        @Deprecated(message = "Please implement the other 'post' method.")
        public static void post(INetworkExecutor iNetworkExecutor, String str, Map<String, String> map, String str2, JSONObject jSONObject, Callback callback) {
        }

        public static void get(INetworkExecutor iNetworkExecutor, String str, Map<String, String> map, boolean z, Map<String, String> map2, Callback callback) {
            iNetworkExecutor.get(str, map, callback);
        }

        public static void post(INetworkExecutor iNetworkExecutor, String str, Map<String, String> map, String str2, JSONObject jSONObject, boolean z, Map<String, String> map2, Callback callback) {
            iNetworkExecutor.post(str, map, str2, jSONObject, callback);
        }
    }
}
