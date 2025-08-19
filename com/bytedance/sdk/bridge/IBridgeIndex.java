package com.bytedance.sdk.bridge;

import java.util.Map;

/* loaded from: classes26.dex */
public interface IBridgeIndex {
    void getSubscriberClassMap(Map<String, Class<?>> map);

    void getSubscriberInfoMap(Map<Class<?>, SubscriberInfo> map, String str);
}
