package com.tt.miniapp.settings.data;

import android.content.Context;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class SettingsDAO {
    public static JSONObject getSettingsJSONObject(Context context) {
        return MiniAppSettingsHelper.getSettings();
    }

    public static JSONObject getJSONObject(Context context, Enum... enumArr) {
        return MiniAppSettingsHelper.getSettingsNonNull((Enum<?>[]) enumArr);
    }

    public static JSONObject getLastJSONObject(Context context, Enum... enumArr) {
        if (enumArr.length == 0) {
            return MiniAppSettingsHelper.getSettings();
        }
        JSONObject settings = MiniAppSettingsHelper.getSettings(enumArr[0].toString());
        if (settings == null) {
            if (enumArr.length != 1) {
                return null;
            }
            return MiniAppSettingsHelper.getSettings();
        }
        for (int i = 1; i < enumArr.length - 1; i++) {
            if (settings == null) {
                return null;
            }
            settings = settings.optJSONObject(enumArr[i].toString());
        }
        return settings;
    }

    public static List<String> getListString(Context context, Enum... enumArr) {
        int length;
        JSONObject lastJSONObject = getLastJSONObject(context, enumArr);
        if (lastJSONObject != null && enumArr.length > 0) {
            JSONArray jSONArrayOptJSONArray = lastJSONObject.optJSONArray(enumArr[enumArr.length - 1].toString());
            if (jSONArrayOptJSONArray == null) {
                length = 0;
            } else {
                length = jSONArrayOptJSONArray.length();
            }
            ArrayList arrayList = new ArrayList(length);
            for (int i = 0; i < length; i++) {
                arrayList.add(jSONArrayOptJSONArray.optString(i));
            }
            return arrayList;
        }
        return new ArrayList();
    }

    public static Set<String> getSetString(Context context, Enum... enumArr) {
        int length;
        JSONObject lastJSONObject = getLastJSONObject(context, enumArr);
        if (lastJSONObject != null && enumArr.length > 0) {
            JSONArray jSONArrayOptJSONArray = lastJSONObject.optJSONArray(enumArr[enumArr.length - 1].toString());
            if (jSONArrayOptJSONArray == null) {
                length = 0;
            } else {
                length = jSONArrayOptJSONArray.length();
            }
            HashSet hashSet = new HashSet();
            for (int i = 0; i < length; i++) {
                hashSet.add(jSONArrayOptJSONArray.optString(i));
            }
            return hashSet;
        }
        return new HashSet();
    }

    public static boolean getBoolean(Context context, boolean z, Enum... enumArr) {
        JSONObject lastJSONObject = getLastJSONObject(context, enumArr);
        if (lastJSONObject != null && enumArr.length > 0) {
            return lastJSONObject.optBoolean(enumArr[enumArr.length - 1].toString(), z);
        }
        return z;
    }

    public static double getDouble(Context context, double d, Enum... enumArr) {
        JSONObject lastJSONObject = getLastJSONObject(context, enumArr);
        if (lastJSONObject != null && enumArr.length > 0) {
            return lastJSONObject.optDouble(enumArr[enumArr.length - 1].toString(), d);
        }
        return d;
    }

    public static int getInt(Context context, int i, Enum... enumArr) {
        JSONObject lastJSONObject = getLastJSONObject(context, enumArr);
        if (lastJSONObject != null && enumArr.length > 0) {
            return lastJSONObject.optInt(enumArr[enumArr.length - 1].toString(), i);
        }
        return i;
    }

    public static long getLong(Context context, long j, Enum... enumArr) {
        JSONObject lastJSONObject = getLastJSONObject(context, enumArr);
        if (lastJSONObject != null && enumArr.length > 0) {
            return lastJSONObject.optLong(enumArr[enumArr.length - 1].toString(), j);
        }
        return j;
    }

    public static String getString(Context context, String str, Enum... enumArr) {
        JSONObject lastJSONObject = getLastJSONObject(context, enumArr);
        if (lastJSONObject != null && enumArr.length > 0) {
            return lastJSONObject.optString(enumArr[enumArr.length - 1].toString(), str);
        }
        return str;
    }
}
