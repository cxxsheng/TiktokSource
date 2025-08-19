package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.ArrayList;

@SettingsKey("not_show_after_publish_pop_activity_video_type")
/* loaded from: classes.dex */
public final class NotShowAfterPublishPopActivityVideoType {
    public static final NotShowAfterPublishPopActivityVideoType INSTANCE = new NotShowAfterPublishPopActivityVideoType();

    /* renamed from: default, reason: not valid java name */
    @Group(isDefault = true)
    public static final ArrayList<String> f63default = new ArrayList<>();

    public final ArrayList<String> getDefault() {
        return f63default;
    }

    public final ArrayList<String> getValue() {
        return (ArrayList) SettingsManager.getInstance().getValueSafely("not_show_after_publish_pop_activity_video_type", ArrayList.class, f63default);
    }
}
