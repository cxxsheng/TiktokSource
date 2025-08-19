package com.bytedance.android.shopping.api.address;

import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class AddressResultItem {
    public static final Companion Companion = new Companion();
    public JSONObject LIZ;
    public JSONObject LIZIZ;
    public int LIZJ;
    public final boolean LIZLLL;
    public final String LJ;

    public final JSONObject getAddress() {
        return this.LIZ;
    }

    public final int getAddressType() {
        return this.LIZJ;
    }

    public final String getBizCode() {
        return this.LJ;
    }

    public final boolean isMainPage() {
        return this.LIZLLL;
    }

    public final void setAddress(JSONObject jSONObject) {
        this.LIZ = jSONObject;
    }

    public final void setAddressType(int i) {
        this.LIZJ = i;
    }

    public final void setLatestAddress(JSONObject jSONObject) {
        this.LIZIZ = jSONObject;
    }

    public static final class Companion {
        public final JSONObject simplifyAddress(JSONObject jSONObject, boolean z) throws JSONException {
            if (jSONObject == null) {
                return null;
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("id", jSONObject.opt("id"));
            jSONObject2.put("address_type", jSONObject.opt("address_type"));
            jSONObject2.put(MiPushMessage.KEY_EXTRA, jSONObject.opt(MiPushMessage.KEY_EXTRA));
            if (z) {
                jSONObject2.put("log_extra", jSONObject.opt("log_extra"));
            }
            return jSONObject2;
        }
    }

    public AddressResultItem(JSONObject jSONObject, JSONObject jSONObject2, int i, boolean z, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        jSONObject = (i2 & 1) != 0 ? null : jSONObject;
        jSONObject2 = (i2 & 2) != 0 ? null : jSONObject2;
        i = (i2 & 4) != 0 ? 0 : i;
        z = (i2 & 8) != 0 ? false : z;
        this.LIZ = jSONObject;
        this.LIZIZ = jSONObject2;
        this.LIZJ = i;
        this.LIZLLL = z;
        this.LJ = str;
    }
}
