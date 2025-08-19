package com.bytedance.bpea.entry.api.location.sdk;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class LocationParams {
    public final JSONObject configParams;

    private Object[] getObjects() {
        return new Object[]{this.configParams};
    }

    public final LocationParams copy(JSONObject jSONObject) {
        return new LocationParams(jSONObject);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LocationParams) {
            return CheckNpe.checkEqual(((LocationParams) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("LocationParams:%s", getObjects());
    }

    public final JSONObject getConfigParams() {
        return this.configParams;
    }

    public LocationParams() {
        this(null);
    }

    public LocationParams(JSONObject jSONObject) {
        this.configParams = jSONObject;
    }
}
