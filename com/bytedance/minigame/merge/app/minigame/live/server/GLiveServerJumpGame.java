package com.bytedance.minigame.merge.app.minigame.live.server;

import android.os.Bundle;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapphost.AppBrandLogger;
import com.tt.miniapphost.AppbrandSupport;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class GLiveServerJumpGame {
    public static final Companion Companion = new Companion();

    public static final class Companion {
    }

    private final JSONObject toJson(String str) {
        try {
            return new JSONObject(str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.me.ap.mi.l.ser4.gli5", "tj", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public final boolean jump2Game(Bundle bundle) throws JSONException {
        String string;
        SchemaInfo.Host host;
        String schema;
        JSONObject json;
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        String string2 = bundle.getString("app_info_app_to_id");
        if (string2 == null || (string = bundle.getString("app_info_app_form_id")) == null) {
            return false;
        }
        String string3 = bundle.getString("app_info_start_page");
        String string4 = bundle.getString("app_info_query");
        String string5 = bundle.getString("app_info_version_type");
        if (string5 == null) {
            return false;
        }
        boolean z = bundle.getBoolean("app_info_is_game", true);
        String string6 = bundle.getString("app_info_original_entrance");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("launch_from", "live");
        jSONObject.put("location", "exit_game_popup");
        jSONObject.put("biz_location", string);
        SchemaInfo.Builder builder = new SchemaInfo.Builder();
        builder.appId(string2);
        builder.bdpLog(jSONObject);
        SchemaInfo.VersionType versionTypeFrom = SchemaInfo.VersionType.Companion.from(string5);
        if (versionTypeFrom == null) {
            versionTypeFrom = SchemaInfo.VersionType.current;
        }
        builder.versionType(versionTypeFrom);
        builder.scene("023019");
        if (z) {
            host = SchemaInfo.Host.MICROGAME;
        } else {
            host = SchemaInfo.Host.MICROAPP;
        }
        builder.host(host);
        if (string4 != null && (json = toJson(string4)) != null) {
            builder.query(json);
        }
        if (string3 != null) {
            builder.startPage(string3);
        }
        if (string6 != null) {
            builder.customField("origin_entrance", string6);
        }
        SchemaInfo schemaInfoBuild = builder.build();
        if (schemaInfoBuild != null) {
            schema = schemaInfoBuild.toSchema();
        } else {
            schema = null;
        }
        AppBrandLogger.i("GLive.server.m.jump", "jumpToApp schema:", schema);
        return AppbrandSupport.inst().openAppbrand(schema);
    }
}
