package com.ss.android.ugc.aweme.feed.controller;

import android.util.LruCache;
import com.bytedance.apm.ApmAgent;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public final class PlayerCallbackMonitor {
    public static final PlayerCallbackMonitor LIZ = new PlayerCallbackMonitor();
    public static final LruCache<String, String> LIZIZ = new LruCache<>(5);

    public static void LIZ(String type, String str) throws JSONException {
        Intrinsics.checkNotNullParameter(type, "type");
        int iHashCode = type.hashCode();
        if (iHashCode != -1235492779) {
            if (iHashCode != -771430052) {
                if (iHashCode != 220881356 || !type.equals("on_prepare_play")) {
                    return;
                }
            } else if (!type.equals("on_play_prepare")) {
                return;
            }
            if (str == null) {
                return;
            }
            LIZIZ.put(str, str);
            return;
        }
        if (!type.equals("on_render_first_frame") || str == null || LIZIZ.get(str) != null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(PushMessageHelper.ERROR_TYPE, 1);
        ApmAgent.monitorStatusRate("player_callback_sequence_error", 1, jSONObject);
    }
}
