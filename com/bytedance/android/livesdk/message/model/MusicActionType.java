package com.bytedance.android.livesdk.message.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class MusicActionType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MusicActionType[] $VALUES;
    public static final MusicActionType NONE;
    public static final MusicActionType PAUSE;
    public static final MusicActionType RESUME;

    public static EnumEntries<MusicActionType> getEntries() {
        return $ENTRIES;
    }

    public static MusicActionType[] values() {
        return (MusicActionType[]) $VALUES.clone();
    }

    static {
        MusicActionType musicActionType = new MusicActionType("NONE", 0);
        NONE = musicActionType;
        MusicActionType musicActionType2 = new MusicActionType("RESUME", 1);
        RESUME = musicActionType2;
        MusicActionType musicActionType3 = new MusicActionType("PAUSE", 2);
        PAUSE = musicActionType3;
        MusicActionType[] musicActionTypeArr = {musicActionType, musicActionType2, musicActionType3};
        $VALUES = musicActionTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(musicActionTypeArr);
    }

    public static MusicActionType valueOf(String str) {
        return (MusicActionType) Enum.valueOf(MusicActionType.class, str);
    }

    public MusicActionType(String str, int i) {
    }
}
