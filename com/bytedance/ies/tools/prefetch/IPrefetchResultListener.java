package com.bytedance.ies.tools.prefetch;

import com.bytedance.ies.tools.prefetch.INetworkExecutor;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public interface IPrefetchResultListener {
    void onFailed(Throwable th);

    void onSucceed(JSONObject jSONObject);

    public static class Stub implements IPrefetchResultListener {
        @Override // com.bytedance.ies.tools.prefetch.IPrefetchResultListener
        public void onFailed(Throwable th) {
        }

        @Override // com.bytedance.ies.tools.prefetch.IPrefetchResultListener
        public void onSucceed(JSONObject jSONObject) {
        }

        public void LIZ(INetworkExecutor.HttpResponse httpResponse) {
            onSucceed(httpResponse.getFormattedJSONObject(false));
        }
    }
}
