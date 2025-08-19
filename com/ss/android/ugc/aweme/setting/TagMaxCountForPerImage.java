package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.jvm.JvmStatic;

@SettingsKey("editor_tags_max_count_per_image")
/* loaded from: classes.dex */
public final class TagMaxCountForPerImage {
    public static final TagMaxCountForPerImage INSTANCE = new TagMaxCountForPerImage();

    @Group(isDefault = true, value = "每张图片默认标签数量")
    public static final int DEFAULT = 5;

    public final int getDEFAULT() {
        return DEFAULT;
    }

    @JvmStatic
    public static final int get() {
        return SettingsManager.getInstance().getIntValue("editor_tags_max_count_per_image", 5);
    }
}
