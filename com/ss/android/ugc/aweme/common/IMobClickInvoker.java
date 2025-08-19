package com.ss.android.ugc.aweme.common;

import android.os.Bundle;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public interface IMobClickInvoker {
    boolean invokeAndInterceptOnEvent(String str, String str2, String str3, String str4, long j, JSONObject jSONObject);

    boolean invokeAndInterceptOnEventV3(String str);

    boolean invokeAndInterceptOnEventV3(String str, Bundle bundle);

    boolean invokeAndInterceptOnEventV3(String str, Map<String, String> map);

    boolean invokeAndInterceptOnEventV3(String str, JSONObject jSONObject);
}
