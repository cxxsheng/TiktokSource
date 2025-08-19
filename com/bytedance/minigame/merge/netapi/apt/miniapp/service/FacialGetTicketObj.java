package com.bytedance.minigame.merge.netapi.apt.miniapp.service;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class FacialGetTicketObj {
    public final String identifyid;
    public final String identifyname;

    public final String paramErrMsg() {
        if (this.identifyname.length() == 0) {
            return "identifyname is empty!";
        }
        if (this.identifyid.length() == 0) {
            return "identifyid is empty!";
        }
        return null;
    }

    public final JSONObject toJSON() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("identify_name", this.identifyname);
        jSONObject.put("identify_id", this.identifyid);
        return jSONObject;
    }

    public FacialGetTicketObj(String identifyname, String identifyid) {
        Intrinsics.checkNotNullParameter(identifyname, "identifyname");
        Intrinsics.checkNotNullParameter(identifyid, "identifyid");
        this.identifyname = identifyname;
        this.identifyid = identifyid;
    }
}
