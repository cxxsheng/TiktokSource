package com.bytedance.minigame.stark.container.utils;

import android.text.TextUtils;
import android.util.Base64;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import okio.ByteString;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public final class StarkArrayBufferUtil {
    public static final StarkArrayBufferUtil INSTANCE = new StarkArrayBufferUtil();

    public final JSONArray fillDataInArrayBuffer(byte[] bArr) throws JSONException {
        if (bArr == null) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("key", "data");
            jSONObject.put("value", bArr);
            jSONObject.put("base64", ByteString.Companion.of(Arrays.copyOf(bArr, bArr.length)).base64());
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(jSONObject);
            return jSONArray;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.sta.con.ut.sta60", "fil1dinarbuf", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public final byte[] getDataFromArrayBuffer(JSONArray jSONArray) {
        JSONObject jSONObjectOptJSONObject;
        if (jSONArray == null || (jSONObjectOptJSONObject = jSONArray.optJSONObject(0)) == null) {
            return null;
        }
        if (jSONObjectOptJSONObject.has("base64")) {
            String strOptString = jSONObjectOptJSONObject.optString("key");
            String base64Data = jSONObjectOptJSONObject.optString("base64");
            if (TextUtils.isEmpty(strOptString) || TextUtils.isEmpty(base64Data)) {
                return null;
            }
            Intrinsics.checkNotNullExpressionValue(base64Data, "base64Data");
            byte[] bytes = base64Data.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            return Base64.decode(bytes, 0);
        }
        return (byte[]) jSONObjectOptJSONObject.opt("value");
    }
}
