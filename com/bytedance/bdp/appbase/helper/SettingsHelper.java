package com.bytedance.bdp.appbase.helper;

import android.text.TextUtils;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class SettingsHelper {
    public static final SettingsHelper INSTANCE = new SettingsHelper();

    public final String getSdkInnerSceneByLaunchFrom(JSONObject jSONObject, String innerLaunchFrom) {
        String strOptString;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        Intrinsics.checkNotNullParameter(innerLaunchFrom, "innerLaunchFrom");
        if (jSONObject != null && (jSONObjectOptJSONObject = jSONObject.optJSONObject("bdp_navigate_scene")) != null && (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("scene_list")) != null) {
            strOptString = jSONObjectOptJSONObject2.optString(innerLaunchFrom);
        } else {
            strOptString = null;
        }
        if (TextUtils.isEmpty(strOptString)) {
            int iHashCode = innerLaunchFrom.hashCode();
            if (iHashCode != -347213829) {
                if (iHashCode != 100341501) {
                    if (iHashCode != 1557106716 || !innerLaunchFrom.equals("desktop")) {
                        return null;
                    }
                    return "991020";
                }
                if (!innerLaunchFrom.equals("in_mp")) {
                    return null;
                }
                return "991009";
            }
            if (!innerLaunchFrom.equals("back_mp")) {
                return null;
            }
            return "991010";
        }
        return strOptString;
    }
}
