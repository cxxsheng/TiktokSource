package com.ss.android.ugc.aweme.services.video;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("im_destroy_editor_sub_thread")
/* loaded from: classes.dex */
public final class ImDestroyVEEditorInSubThread {

    @Group
    public static final boolean DEFAULT = true;
    public static final ImDestroyVEEditorInSubThread INSTANCE = new ImDestroyVEEditorInSubThread();

    public final boolean isEnabled() {
        return SettingsManager.getInstance().getBooleanValue("im_destroy_editor_sub_thread", true);
    }
}
