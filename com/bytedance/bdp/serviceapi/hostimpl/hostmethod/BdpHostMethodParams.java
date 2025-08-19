package com.bytedance.bdp.serviceapi.hostimpl.hostmethod;

import android.app.Activity;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class BdpHostMethodParams {
    public Activity activity;
    public Object appContext;
    public JSONObject params;

    public Activity getActivity() {
        return this.activity;
    }

    public <T> T getAppContext() {
        return (T) this.appContext;
    }

    public JSONObject getParams() {
        return this.params;
    }

    public BdpHostMethodParams(Object obj, Activity activity, JSONObject jSONObject) {
        this.appContext = obj;
        this.activity = activity;
        this.params = jSONObject;
    }
}
