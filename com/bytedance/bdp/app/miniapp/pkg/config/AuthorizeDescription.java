package com.bytedance.bdp.app.miniapp.pkg.config;

import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class AuthorizeDescription {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public final String getAddress() {
        return this.LIZIZ;
    }

    public final String getAlbum() {
        return this.LIZLLL;
    }

    public final String getCamera() {
        return this.LJ;
    }

    public final String getRecord() {
        return this.LIZJ;
    }

    public final String getUserLocation() {
        return this.LIZ;
    }

    public AuthorizeDescription(JSONObject jSONObject) {
        String strOptString;
        String strOptString2;
        String strOptString3;
        String strOptString4;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        JSONObject jSONObjectOptJSONObject3;
        JSONObject jSONObjectOptJSONObject4;
        JSONObject jSONObjectOptJSONObject5;
        String strOptString5 = null;
        if (jSONObject != null && (jSONObjectOptJSONObject5 = jSONObject.optJSONObject("scope.userLocation")) != null) {
            strOptString = jSONObjectOptJSONObject5.optString("desc", null);
        } else {
            strOptString = null;
        }
        this.LIZ = strOptString;
        if (jSONObject != null && (jSONObjectOptJSONObject4 = jSONObject.optJSONObject("scope.address")) != null) {
            strOptString2 = jSONObjectOptJSONObject4.optString("desc", null);
        } else {
            strOptString2 = null;
        }
        this.LIZIZ = strOptString2;
        if (jSONObject != null && (jSONObjectOptJSONObject3 = jSONObject.optJSONObject("scope.record")) != null) {
            strOptString3 = jSONObjectOptJSONObject3.optString("desc", null);
        } else {
            strOptString3 = null;
        }
        this.LIZJ = strOptString3;
        if (jSONObject != null && (jSONObjectOptJSONObject2 = jSONObject.optJSONObject("scope.album")) != null) {
            strOptString4 = jSONObjectOptJSONObject2.optString("desc", null);
        } else {
            strOptString4 = null;
        }
        this.LIZLLL = strOptString4;
        if (jSONObject != null && (jSONObjectOptJSONObject = jSONObject.optJSONObject("scope.camera")) != null) {
            strOptString5 = jSONObjectOptJSONObject.optString("desc", null);
        }
        this.LJ = strOptString5;
    }
}
