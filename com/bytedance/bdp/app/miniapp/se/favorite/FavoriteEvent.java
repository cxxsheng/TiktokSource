package com.bytedance.bdp.app.miniapp.se.favorite;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.scene.Scene;
import com.tt.miniapp.event.Event;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class FavoriteEvent {
    public static void LIZ(BdpAppContext bdpAppContext, boolean z) {
        String str;
        Event.Builder builder = Event.builder("mp_collect_guide_click_result", bdpAppContext, null, null);
        if (z) {
            str = "success";
        } else {
            str = "fail";
        }
        builder.kv("result_type", str);
        builder.flush();
    }

    public static void onCollectedDialogShow(String str, String str2, JSONObject jSONObject) {
        Event.Builder builder = Event.builder("mp_collect_guide_popup_show", null, null, null);
        builder.kv("mp_id", str2);
        builder.kv("entrance_form", jSONObject.opt("entrance_form"));
        builder.kv("enter_from_merge", jSONObject.opt("enter_from_merge"));
        builder.kv("enter_position", jSONObject.opt("enter_position"));
        builder.kv(Scene.SCENE_SERVICE, jSONObject.opt(Scene.SCENE_SERVICE));
        builder.kv("launch_from", jSONObject.opt("launch_from"));
        builder.kv("location", jSONObject.opt("location"));
        builder.kv("source", str);
        builder.flush();
    }

    public static void onCollectedDialogClose(boolean z, String str, String str2, JSONObject jSONObject) {
        String str3;
        Event.Builder builder = Event.builder("mp_collect_guide_popup_close", null, null, null);
        if (z) {
            str3 = "never_mind";
        } else {
            str3 = "iknow";
        }
        builder.kv("result_type", str3);
        builder.kv("source", str);
        builder.kv("mp_id", str2);
        builder.kv("entrance_form", jSONObject.opt("entrance_form"));
        builder.kv("enter_from_merge", jSONObject.opt("enter_from_merge"));
        builder.kv("enter_position", jSONObject.opt("enter_position"));
        builder.kv(Scene.SCENE_SERVICE, jSONObject.opt(Scene.SCENE_SERVICE));
        builder.kv("launch_from", jSONObject.opt("launch_from"));
        builder.kv("location", jSONObject.opt("location"));
        builder.flush();
    }
}
