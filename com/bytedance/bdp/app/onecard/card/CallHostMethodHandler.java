package com.bytedance.bdp.app.onecard.card;

import android.app.Activity;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public interface CallHostMethodHandler {
    void callHostMethodAsync(Activity activity, String str, JSONObject jSONObject, CallHostMethodCallback callHostMethodCallback);
}
