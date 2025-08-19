package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.jvm.JvmStatic;

@SettingsKey("editor_tags_max_count_total")
/* loaded from: classes.dex */
public final class TagMaxCountForImage {
    public static final TagMaxCountForImage INSTANCE = new TagMaxCountForImage();

    @Group(isDefault = true, value = "默认作品最大标签数")
    public static final int DEFAULT = 30;

    public final int getDEFAULT() {
        return DEFAULT;
    }

    @JvmStatic
    public static final int get() {
        return SettingsManager.getInstance().getIntValue("editor_tags_max_count_total", 30);
    }
}
