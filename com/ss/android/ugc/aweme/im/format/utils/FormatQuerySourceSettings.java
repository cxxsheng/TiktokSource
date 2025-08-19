package com.ss.android.ugc.aweme.im.format.utils;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.google.gson.JsonObject;
import kotlin.jvm.JvmStatic;

@SettingsKey("format_query_source_setting")
/* loaded from: classes20.dex */
public final class FormatQuerySourceSettings {

    @Group("默认兜底内容")
    public static final JsonObject DEFAULT;
    public static final FormatQuerySourceSettings INSTANCE = new FormatQuerySourceSettings();

    public final JsonObject getDEFAULT() {
        return DEFAULT;
    }

    @JvmStatic
    public static final String getValue() {
        return String.valueOf(SettingsManager.getInstance().getValueSafely("format_query_source_setting", JsonObject.class, DEFAULT));
    }

    static {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("general_search", "来自搜索");
        jsonObject.addProperty("user_search", "来自搜索");
        jsonObject.addProperty("search_result", "来自AI搜索");
        jsonObject.addProperty("chat", "来自AI聊天");
        DEFAULT = jsonObject;
    }
}
