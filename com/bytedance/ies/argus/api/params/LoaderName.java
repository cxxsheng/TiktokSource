package com.bytedance.ies.argus.api.params;

import com.bytedance.forest.chain.fetchers.GeckoFetcher;

/* loaded from: classes26.dex */
public enum LoaderName {
    ResourceLoader("ResourceLoader"),
    Forest(GeckoFetcher.GECKO_SDK_INVOKE_ASYNC_TAG);

    public final String value;

    public final String getValue() {
        return this.value;
    }

    LoaderName(String str) {
        this.value = str;
    }
}
