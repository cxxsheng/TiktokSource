package com.bytedance.minigame.merge.netapi.apt.miniapp.service;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class RemoteValidateOnlineObj {
    public final long aid;
    public final String bdpos;
    public final String bdpversion;
    public final String schema;

    public final String paramErrMsg() {
        if (this.schema.length() == 0) {
            return "schema is empty!";
        }
        if (this.bdpos.length() == 0) {
            return "bdpos is empty!";
        }
        if (this.bdpversion.length() == 0) {
            return "bdpversion is empty!";
        }
        return null;
    }

    public final JSONObject toJSON() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("aid", this.aid);
        jSONObject.put("schema", this.schema);
        jSONObject.put("bdp_os", this.bdpos);
        jSONObject.put("bdp_version", this.bdpversion);
        return jSONObject;
    }

    public RemoteValidateOnlineObj(long j, String schema, String bdpos, String bdpversion) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(bdpos, "bdpos");
        Intrinsics.checkNotNullParameter(bdpversion, "bdpversion");
        this.aid = j;
        this.schema = schema;
        this.bdpos = bdpos;
        this.bdpversion = bdpversion;
    }
}
