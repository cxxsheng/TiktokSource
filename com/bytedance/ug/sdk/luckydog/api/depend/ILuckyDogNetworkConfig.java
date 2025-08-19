package com.bytedance.ug.sdk.luckydog.api.depend;

import java.util.Map;
import java.util.Set;

/* loaded from: classes19.dex */
public interface ILuckyDogNetworkConfig {
    Map LIZ();

    String addCommonParams(String str, boolean z);

    Set<String> addInterceptPathPrefix();

    String getHost();

    String getUrlPrefix();

    void putCommonParams(Map<String, String> map, boolean z);
}
