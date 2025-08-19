package com.bytedance.ug.sdk.luckydog.tokenunion.api;

import java.util.List;
import java.util.Set;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public interface ITokenUnionDepend {
    void LIZ(String str);

    Set<String> addBlockPathPrefix();

    String addCommonParams(String str, boolean z);

    Set<String> addInterceptPathPrefix();

    void execute(Runnable runnable);

    List<String> getClipBoardText();

    String getDeviceId();

    String getHost();

    boolean isBasicMode();

    boolean isTeenMode();

    void onAppLogEvent(String str, JSONObject jSONObject);

    boolean setClipBoardText(CharSequence charSequence, CharSequence charSequence2, boolean z);
}
