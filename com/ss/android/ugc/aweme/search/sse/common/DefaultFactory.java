package com.ss.android.ugc.aweme.search.sse.common;

import com.google.gson.JsonObject;

/* loaded from: classes12.dex */
public class DefaultFactory implements SseBusinessDataType {
    @Override // com.ss.android.ugc.aweme.search.sse.common.SseBusinessDataType
    public final String getType() {
        return "999";
    }

    @Override // com.ss.android.ugc.aweme.search.sse.common.SseBusinessDataType
    public final Class<?> getDataType() {
        return JsonObject.class;
    }
}
