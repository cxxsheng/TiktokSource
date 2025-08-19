package com.ss.android.ecom.pigeon.depend.frontier;

import org.json.JSONObject;

/* loaded from: classes19.dex */
public interface IFrontierCallBack {
    void onFrontierEvent(int i, JSONObject jSONObject);

    void onReceiveFrontierMessage(FrontierMessage frontierMessage);
}
