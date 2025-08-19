package com.ss.android.ugc.aweme.simreporterdt.service;

import org.json.JSONObject;

/* loaded from: classes36.dex */
public interface ISimAntiLostService {

    /* loaded from: classes21.dex */
    public enum Status {
        VALID_STATUS,
        USING_STATUS
    }

    void LIZ(String str, String str2, JSONObject jSONObject);

    boolean LIZIZ(Status status);

    void free();
}
