package com.ss.android.ugc.aweme.feed.model;

import java.util.HashMap;

/* loaded from: classes28.dex */
public class FeedPlayBaseParam {
    public String Id;
    public final HashMap<String, Object> businessProperties = new HashMap<>();

    public final HashMap<String, Object> LIZ() {
        return this.businessProperties;
    }

    public final String getId() {
        return this.Id;
    }

    public final void LIZIZ(String str) {
        this.Id = str;
    }
}
