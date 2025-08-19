package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("ug_diff_download_report_only_diff")
/* loaded from: classes.dex */
public final class UgDiffDownloadReportOnlyDiff {

    @Group("默认值")
    public static final boolean DEFAULT = false;
    public static final UgDiffDownloadReportOnlyDiff INSTANCE = new UgDiffDownloadReportOnlyDiff();

    public final boolean getDEFAULT() {
        return DEFAULT;
    }
}
