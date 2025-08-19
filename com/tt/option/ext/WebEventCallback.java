package com.tt.option.ext;

import org.json.JSONObject;

/* loaded from: classes4.dex */
public interface WebEventCallback {
    JSONObject buildErrorMsg(String str);

    void invokeHandler(String str);
}
