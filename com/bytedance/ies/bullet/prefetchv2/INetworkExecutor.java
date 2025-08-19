package com.bytedance.ies.bullet.prefetchv2;

import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public interface INetworkExecutor {

    public interface Callback {
        void onRequestFailed(Throwable th);

        void onRequestSucceed(HttpResponse httpResponse);
    }

    void get(String str, Map<String, String> map, boolean z, Map<String, String> map2, Callback callback);

    void post(String str, Map<String, String> map, String str2, JSONObject jSONObject, boolean z, Map<String, String> map2, Callback callback);

    public static class HttpResponse {
        public byte[] LIZ;
        public String LIZIZ;
        public Map<String, String> LIZJ;
        public int LIZLLL = -1;

        public final void setBodyString(String str) {
            this.LIZIZ = str;
        }

        public final void setHeaderMap(Map<String, String> map) {
            this.LIZJ = map;
        }

        public final void setStatusCode(int i) {
            this.LIZLLL = i;
        }
    }
}
