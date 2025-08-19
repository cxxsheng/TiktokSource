package com.bytedance.bdp.bdpbase.util;

import android.os.Parcel;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class ParcelUtils {
    public static JSONArray readJSONArray(Parcel parcel) {
        String string = parcel.readString();
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        try {
            return new JSONArray(string);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.bdp.uti.par17", "reajsonar", "org/json/JSONException", ProfileManager.VERSION);
            return null;
        }
    }

    public static JSONObject readJSONObject(Parcel parcel) {
        String string = parcel.readString();
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        try {
            return new JSONObject(string);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.bdp.uti.par17", "reajsonob", "org/json/JSONException", ProfileManager.VERSION);
            return null;
        }
    }

    public static void writeJSONArray(Parcel parcel, JSONArray jSONArray) {
        String string;
        if (jSONArray != null) {
            string = jSONArray.toString();
        } else {
            string = null;
        }
        parcel.writeString(string);
    }

    public static void writeJSONObject(Parcel parcel, JSONObject jSONObject) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        if (jSONObject != null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        } else {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        }
        parcel.writeString(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
    }
}
