package com.bytedance.minigame.merge.app.miniapp.base.helper;

import android.text.TextUtils;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.scene.Scene;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class MiniAppSchemaParseHelper {
    public static final MiniAppSchemaParseHelper INSTANCE = new MiniAppSchemaParseHelper();

    public final String getBdpLaunchQuery(SchemaInfo schemaInfo) {
        String customField;
        if (schemaInfo == null || (customField = schemaInfo.getCustomField("bdp_launch_query")) == null) {
            return "";
        }
        return customField;
    }

    public final String getExtra(SchemaInfo schemaInfo) {
        if (schemaInfo != null) {
            return schemaInfo.getCustomField(MiPushMessage.KEY_EXTRA);
        }
        return null;
    }

    public final String getScene(SchemaInfo schemaInfo) {
        if (schemaInfo != null) {
            return schemaInfo.getCustomField(Scene.SCENE_SERVICE);
        }
        return null;
    }

    public final String getShareTicket(SchemaInfo schemaInfo) {
        if (schemaInfo != null) {
            return schemaInfo.getCustomField("shareTicket");
        }
        return null;
    }

    public final String getSnapShotCompileVersion(SchemaInfo schemaInfo) {
        String customField;
        if (schemaInfo == null || (customField = schemaInfo.getCustomField("snapshot_compile_version")) == null) {
            return "";
        }
        return customField;
    }

    public final String getSourceMd5(SchemaInfo schemaInfo) {
        String customField;
        if (schemaInfo == null || (customField = schemaInfo.getCustomField("source_md5")) == null) {
            return "";
        }
        return customField;
    }

    public final String getSubScene(SchemaInfo schemaInfo) {
        if (schemaInfo != null) {
            return schemaInfo.getCustomField("sub_scene");
        }
        return null;
    }

    public final int getToolbarStyle(SchemaInfo schemaInfo) {
        String customField;
        if (schemaInfo != null && (customField = schemaInfo.getCustomField("toolbarStyle")) != null) {
            return Integer.parseInt(customField);
        }
        return 0;
    }

    public final boolean isAutoTest(SchemaInfo schemaInfo) {
        String customField;
        if (schemaInfo != null) {
            customField = schemaInfo.getCustomField("auto_test");
        } else {
            customField = null;
        }
        return TextUtils.equals(ProfileManager.VERSION, customField);
    }

    public final boolean isLandScape(SchemaInfo schemaInfo) {
        String customField;
        if (schemaInfo != null) {
            customField = schemaInfo.getCustomField("orientation");
        } else {
            customField = null;
        }
        return TextUtils.equals(ProfileManager.VERSION, customField);
    }

    public final String getBizLocation(SchemaInfo schemaInfo) {
        String strOptString;
        String bizLocation;
        JSONObject referer = getReferer(schemaInfo);
        if (referer != null) {
            strOptString = referer.optString("appId");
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
        JSONObject referer = getReferer(schemaInfo);
        if (referer != null && (jSONObjectOptJSONObject = referer.optJSONObject("extraData")) != null) {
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

    public final JSONObject getReferer(SchemaInfo schemaInfo) {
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
}
