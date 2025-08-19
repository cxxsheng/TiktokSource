package com.bytedance.bdp.appbase.util;

import android.text.TextUtils;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class MiniAppSchemaParseHelper {
    public static final MiniAppSchemaParseHelper INSTANCE = new MiniAppSchemaParseHelper();

    public final String getExtra(SchemaInfo schemaInfo) {
        if (schemaInfo != null) {
            return schemaInfo.getCustomField(MiPushMessage.KEY_EXTRA);
        }
        return null;
    }

    public static JSONObject LIZ(SchemaInfo schemaInfo) {
        String launchFrom;
        String launchFrom2;
        if (schemaInfo != null) {
            launchFrom = schemaInfo.getLaunchFrom();
        } else {
            launchFrom = null;
        }
        if (!Intrinsics.areEqual(launchFrom, "in_mp")) {
            if (schemaInfo != null) {
                launchFrom2 = schemaInfo.getLaunchFrom();
            } else {
                launchFrom2 = null;
            }
            if (!Intrinsics.areEqual(launchFrom2, "back_mp")) {
                return null;
            }
        }
        return schemaInfo.getJsonObjectCustomField("referer_info");
    }

    public final String getBizLocation(SchemaInfo schemaInfo) {
        String strOptString;
        String bizLocation;
        JSONObject jSONObjectLIZ = LIZ(schemaInfo);
        if (jSONObjectLIZ != null) {
            strOptString = jSONObjectLIZ.optString("appId");
        } else {
            strOptString = null;
        }
        if (!TextUtils.isEmpty(strOptString)) {
            Intrinsics.checkNotNull(strOptString);
            return strOptString;
        }
        if (schemaInfo == null || (bizLocation = schemaInfo.getBizLocation()) == null) {
            return "";
        }
        return bizLocation;
    }

    public final String getLocation(SchemaInfo schemaInfo) {
        String strOptString;
        String location;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectLIZ = LIZ(schemaInfo);
        if (jSONObjectLIZ != null && (jSONObjectOptJSONObject = jSONObjectLIZ.optJSONObject("extraData")) != null) {
            strOptString = jSONObjectOptJSONObject.optString("location");
        } else {
            strOptString = null;
        }
        if (!TextUtils.isEmpty(strOptString)) {
            Intrinsics.checkNotNull(strOptString);
            return strOptString;
        }
        if (schemaInfo == null || (location = schemaInfo.getLocation()) == null) {
            return "";
        }
        return location;
    }
}
