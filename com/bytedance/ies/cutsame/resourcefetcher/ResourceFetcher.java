package com.bytedance.ies.cutsame.resourcefetcher;

/* loaded from: classes19.dex */
public interface ResourceFetcher {

    public enum ResourceSchema {
        VIDEO,
        EFFECT,
        NORMAL
    }

    void fetch(String str, ResourceFetcherCallBack resourceFetcherCallBack);
}
