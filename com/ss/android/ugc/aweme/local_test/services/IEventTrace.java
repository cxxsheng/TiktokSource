package com.ss.android.ugc.aweme.local_test.services;

import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes.dex */
public interface IEventTrace {
    void logEvent(String str, Map<String, String> map);

    void logEvent(String str, JSONObject jSONObject);
}
