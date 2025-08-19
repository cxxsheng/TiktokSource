package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("ug_diff_download_unreport_extra")
/* loaded from: classes.dex */
public final class UgDiffDownloadUnreportExtra {

    @Group("默认值")
    public static final boolean DEFAULT = false;
    public static final UgDiffDownloadUnreportExtra INSTANCE = new UgDiffDownloadUnreportExtra();

    public final boolean getDEFAULT() {
        return DEFAULT;
    }
}
