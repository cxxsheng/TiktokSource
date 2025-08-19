package com.ss.android.ugc.aweme.familiar;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes5.dex */
public final class LayoutVersion {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LayoutVersion[] $VALUES;
    public static final LayoutVersion CUSTOM_LAYOUT;
    public static final LayoutVersion DYNAMIC_LAYOUT;

    public static EnumEntries<LayoutVersion> getEntries() {
        return $ENTRIES;
    }

    public static LayoutVersion[] values() {
        return (LayoutVersion[]) $VALUES.clone();
    }

    static {
        LayoutVersion layoutVersion = new LayoutVersion("CUSTOM_LAYOUT", 0);
        CUSTOM_LAYOUT = layoutVersion;
        LayoutVersion layoutVersion2 = new LayoutVersion("DYNAMIC_LAYOUT", 1);
        DYNAMIC_LAYOUT = layoutVersion2;
        LayoutVersion[] layoutVersionArr = {layoutVersion, layoutVersion2};
        $VALUES = layoutVersionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(layoutVersionArr);
    }

    public static LayoutVersion valueOf(String str) {
        return (LayoutVersion) Enum.valueOf(LayoutVersion.class, str);
    }

    public LayoutVersion(String str, int i) {
    }
}
