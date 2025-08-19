package com.bytedance.android.shopping.api.address;

import org.json.JSONObject;

/* loaded from: classes48.dex */
public interface IResultCallback {
    void onFailed(int i, String str);

    void onSuccess(JSONObject jSONObject);

    public static final class DefaultImpls {
        public static /* synthetic */ void onSuccess$default(IResultCallback iResultCallback, JSONObject jSONObject, int i, Object obj) {
            if (obj == null) {
                if ((i & 1) != 0) {
                    jSONObject = null;
                }
                iResultCallback.onSuccess(jSONObject);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onSuccess");
        }
    }
}
