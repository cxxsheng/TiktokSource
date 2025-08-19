package com.bytedance.ies.bullet.service.base;

import org.json.JSONObject;

/* loaded from: classes26.dex */
public interface IEventObserver {
    void onClearAll(JSONObject jSONObject);

    void onItemFetch(Event event);

    void onItemPut(Event event);

    void onItemRemove(Event event, JSONObject jSONObject);

    void onItemRemove(boolean z, String str, CacheItem cacheItem, CacheItem cacheItem2);
}
