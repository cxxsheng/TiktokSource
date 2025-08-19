package com.bytedance.android.shopping.api.address;

import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class AddressUtil {
    public static final AddressUtil INSTANCE = new AddressUtil();

    public final JSONObject buildAddress(String id, int i, String str) throws JSONException {
        Intrinsics.checkNotNullParameter(id, "id");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("id", id);
        jSONObject.put("address_type", i);
        if (str != null) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("strategy", str);
            jSONObject.put(MiPushMessage.KEY_EXTRA, jSONObject2);
        }
        return jSONObject;
    }
}
