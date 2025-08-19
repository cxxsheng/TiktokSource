package com.bytedance.ug.sdk.luckycat.lynx;

import X.C1516320pS7;
import X.InterfaceC1157480g7L;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class LynxJavaOnlyEntryConverterImpl implements InterfaceC1157480g7L {
    public Object jsonArrayToJavaOnlyArray(JSONArray jSONArray) {
        return C1516320pS7.LIZ(jSONArray);
    }

    @Override // X.InterfaceC1157480g7L
    public Object jsonObjectToJavaOnlyMap(JSONObject jSONObject) {
        return C1516320pS7.LIZIZ(jSONObject);
    }
}
