package com.tt.miniapphost.ad.mannor;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class GetDrawInfoObj {
    public final JSONObject track;
    public final String type;

    public final String paramErrMsg() {
        if (this.type.length() == 0) {
            return "type is empty!";
        }
        return null;
    }

    public final JSONObject toJSON() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", this.type);
        jSONObject.put("track", this.track);
        return jSONObject;
    }

    public GetDrawInfoObj(String type, JSONObject track) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(track, "track");
        this.type = type;
        this.track = track;
    }
}
