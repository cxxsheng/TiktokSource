package com.ss.android.ugc.aweme.discover.mixfeed.ui.widget;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class ComposerType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ComposerType[] $VALUES;
    public static final ComposerType ALBUM_TYPE;
    public static final ComposerType DISCUSS_TYPE;
    public static final ComposerType VIDEO_TYPE;

    public static EnumEntries<ComposerType> getEntries() {
        return $ENTRIES;
    }

    public static ComposerType[] values() {
        return (ComposerType[]) $VALUES.clone();
    }

    static {
        ComposerType composerType = new ComposerType("VIDEO_TYPE", 0);
        VIDEO_TYPE = composerType;
        ComposerType composerType2 = new ComposerType("DISCUSS_TYPE", 1);
        DISCUSS_TYPE = composerType2;
        ComposerType composerType3 = new ComposerType("ALBUM_TYPE", 2);
        ALBUM_TYPE = composerType3;
        ComposerType[] composerTypeArr = {composerType, composerType2, composerType3};
        $VALUES = composerTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(composerTypeArr);
    }

    public static ComposerType valueOf(String str) {
        return (ComposerType) Enum.valueOf(ComposerType.class, str);
    }

    public ComposerType(String str, int i) {
    }
}
