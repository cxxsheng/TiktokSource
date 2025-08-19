package com.bytedance.ott.sourceui.api.common.interfaces;

import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes45.dex */
public interface ICastSourceUIAppLogEvent {

    public static final class DefaultImpls {
        public static void putBusinessParams(ICastSourceUIAppLogEvent iCastSourceUIAppLogEvent, HashMap<String, Object> map) {
        }
    }

    void onEventV3(String str, JSONObject jSONObject);

    void putBusinessParams(HashMap<String, Object> map);
}
