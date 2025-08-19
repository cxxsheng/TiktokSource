package com.ss.android.ugc.aweme.poi.service;

import X.InterfaceC2320891FmG;
import android.content.Context;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public interface IGXDevTool {
    void addGXDevToolListener(InterfaceC2320891FmG interfaceC2320891FmG);

    void autoConnect(Context context, JSONObject jSONObject);

    void destroy();

    JSONObject getParams(String str);

    void init(Context context);

    void manualConnect(Context context, JSONObject jSONObject);
}
