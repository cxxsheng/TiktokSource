package com.ss.android.ugc.aweme.services.social.composer.slabs;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class MusicType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MusicType[] $VALUES;
    public final int musicType;
    public static final MusicType Default = new MusicType("Default", 0, 0);
    public static final MusicType Commercial = new MusicType("Commercial", 1, 1);

    public static final /* synthetic */ MusicType[] $values() {
        return new MusicType[]{Default, Commercial};
    }

    public static EnumEntries<MusicType> getEntries() {
        return $ENTRIES;
    }

    public final int getMusicType() {
        return this.musicType;
    }

    public static MusicType[] values() {
        return (MusicType[]) $VALUES.clone();
    }

    static {
        MusicType[] musicTypeArr$values = $values();
        $VALUES = musicTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(musicTypeArr$values);
    }

    public static MusicType valueOf(String str) {
        return (MusicType) Enum.valueOf(MusicType.class, str);
    }

    public MusicType(String str, int i, int i2) {
        this.musicType = i2;
    }
}
