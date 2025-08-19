package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("fast_import_whitelist_enable")
/* loaded from: classes.dex */
public final class FastImportInBenchmarkWhiteList {

    @Group
    public static final boolean DEFAULT = false;
    public static final FastImportInBenchmarkWhiteList INSTANCE = new FastImportInBenchmarkWhiteList();

    public final boolean getDEFAULT() {
        return DEFAULT;
    }

    public final boolean enable() {
        return SettingsManager.getInstance().getBooleanValue("fast_import_whitelist_enable", false);
    }
}
