package com.bytedance.bdp.serviceapi.hostimpl.aweme;

import org.json.JSONObject;

/* loaded from: classes43.dex */
public interface JoinConversationCallback {

    public enum Type {
        INTERNAL_ERROR,
        GROUP_FULL,
        REQUEST_FAIL,
        NOT_AUTHENTICATE,
        JUMP_FAIL,
        APPLY_FAIL
    }

    void onFail(JSONObject jSONObject, Type type);

    void onSuccess();
}
