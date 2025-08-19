package com.ss.ugc.android.editor.preview;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class RefreshLevel {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RefreshLevel[] $VALUES;
    public static final RefreshLevel ALL;
    public static final RefreshLevel NONE;
    public static final RefreshLevel PREVIEW_PANEL_AND_VE_SEQUENCE;
    public static final RefreshLevel PREVIEW_PANEL_INTERNAL;

    public static EnumEntries<RefreshLevel> getEntries() {
        return $ENTRIES;
    }

    public static RefreshLevel[] values() {
        return (RefreshLevel[]) $VALUES.clone();
    }

    static {
        RefreshLevel refreshLevel = new RefreshLevel("NONE", 0);
        NONE = refreshLevel;
        RefreshLevel refreshLevel2 = new RefreshLevel("PREVIEW_PANEL_INTERNAL", 1);
        PREVIEW_PANEL_INTERNAL = refreshLevel2;
        RefreshLevel refreshLevel3 = new RefreshLevel("PREVIEW_PANEL_AND_VE_SEQUENCE", 2);
        PREVIEW_PANEL_AND_VE_SEQUENCE = refreshLevel3;
        RefreshLevel refreshLevel4 = new RefreshLevel("ALL", 3);
        ALL = refreshLevel4;
        RefreshLevel[] refreshLevelArr = {refreshLevel, refreshLevel2, refreshLevel3, refreshLevel4};
        $VALUES = refreshLevelArr;
        $ENTRIES = EnumEntriesKt.enumEntries(refreshLevelArr);
    }

    public static RefreshLevel valueOf(String str) {
        return (RefreshLevel) Enum.valueOf(RefreshLevel.class, str);
    }

    public RefreshLevel(String str, int i) {
    }
}
