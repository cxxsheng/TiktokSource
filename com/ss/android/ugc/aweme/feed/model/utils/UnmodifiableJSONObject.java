package com.ss.android.ugc.aweme.feed.model.utils;

import org.json.JSONObject;

/* loaded from: classes32.dex */
public class UnmodifiableJSONObject extends JSONObject {
    public UnmodifiableJSONObject(String str) {
        super(str);
    }

    @Override // org.json.JSONObject
    public final JSONObject accumulate(String str, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // org.json.JSONObject
    public final JSONObject put(String str, long j) {
        throw new UnsupportedOperationException();
    }

    @Override // org.json.JSONObject
    public final JSONObject put(String str, double d) {
        throw new UnsupportedOperationException();
    }

    @Override // org.json.JSONObject
    public final JSONObject put(String str, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // org.json.JSONObject
    public final JSONObject put(String str, boolean z) {
        throw new UnsupportedOperationException();
    }

    @Override // org.json.JSONObject
    public final JSONObject put(String str, int i) {
        throw new UnsupportedOperationException();
    }
}
