package com.minigame.merge.miniapp.game.social.room;

import X.C1810310x6I;
import com.bytedance.memoryx.StringBuilderCache;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class RoomGameHelper {
    public static final /* synthetic */ int LIZ = 0;

    public enum SourceType {
        IM,
        OTHER
    }

    public static C1810310x6I LIZIZ(JSONObject jSONObject) {
        return new C1810310x6I(jSONObject.optString("game_id"), jSONObject.optString("game_name"), jSONObject.optString("icon"), jSONObject.optString("desc"), jSONObject.optString("cover_img"), Boolean.valueOf(jSONObject.optBoolean("is_new")));
    }

    public static String LIZ(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('_');
        sb.append(str2);
        return StringBuilderCache.release(sb);
    }
}
