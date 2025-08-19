package com.bytedance.timon.permission_keeper.utils;

import com.bytedance.scene.Scene;
import com.bytedance.timonbase.utils.TMThreadUtils;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public final class PermissionEventReporter {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(String str, String str2, String str3, boolean z) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("action", str);
        jSONObject.put("permission", str2);
        jSONObject.put(Scene.SCENE_SERVICE, str3);
        jSONObject.put("toggle_switch_to", z ? 1 : 0);
        Lazy lazy = TMThreadUtils.LIZ;
        TMThreadUtils.LIZ(new ALambdaS851S0100000_20(jSONObject, 225));
    }

    public static void LIZ(int i, int i2, int i3, String str, String str2, String str3) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("api_id", i);
        jSONObject.put("token", "");
        jSONObject.put("current_page", str3);
        jSONObject.put(Scene.SCENE_SERVICE, str2);
        jSONObject.put("permission", str);
        jSONObject.put("permission_status_system", i2);
        jSONObject.put("permission_status_app", i3);
        Lazy lazy = TMThreadUtils.LIZ;
        TMThreadUtils.LIZ(new ALambdaS842S0100000_11(jSONObject, 349));
    }

    public static void LIZJ(int i, String[] strArr, String str, String str2, String str3, String str4, String str5) throws JSONException {
        String string;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("api_id", i);
        if (strArr != null) {
            string = Arrays.toString(strArr);
            Intrinsics.checkNotNullExpressionValue(string, "java.util.Arrays.toString(this)");
        } else {
            string = "";
        }
        jSONObject.put("permissions", string);
        jSONObject.put("token", str);
        jSONObject.put("current_page", str3);
        jSONObject.put(Scene.SCENE_SERVICE, str2);
        jSONObject.put("type", str4);
        jSONObject.put("action", str5);
        Lazy lazy = TMThreadUtils.LIZ;
        TMThreadUtils.LIZ(new ALambdaS851S0100000_20(jSONObject, 226));
    }
}
