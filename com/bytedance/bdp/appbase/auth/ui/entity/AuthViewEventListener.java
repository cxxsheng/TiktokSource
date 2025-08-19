package com.bytedance.bdp.appbase.auth.ui.entity;

import com.bytedance.bdp.appbase.auth.constant.AuthEvent;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public interface AuthViewEventListener {
    void onAuthEvent(AuthEvent authEvent, JSONObject jSONObject);

    public static final class DefaultImpls {
        public static /* synthetic */ void onAuthEvent$default(AuthViewEventListener authViewEventListener, AuthEvent authEvent, JSONObject jSONObject, int i, Object obj) {
            if (obj == null) {
                if ((i & 2) != 0) {
                    jSONObject = null;
                }
                authViewEventListener.onAuthEvent(authEvent, jSONObject);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onAuthEvent");
        }
    }
}
