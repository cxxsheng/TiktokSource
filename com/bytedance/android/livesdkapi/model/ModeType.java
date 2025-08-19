package com.bytedance.android.livesdkapi.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class ModeType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ModeType[] $VALUES;
    public static final ModeType KTV_COMPONENT;
    public static final ModeType KTV_MODE;
    public static final ModeType MUSIC_EFFECT;
    public static final ModeType SOLO_KTV;
    public static final ModeType UNKNOWN;
    public static final ModeType VIDEO_CHORUS;
    public final String value;

    public static EnumEntries<ModeType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static ModeType[] values() {
        return (ModeType[]) $VALUES.clone();
    }

    static {
        ModeType modeType = new ModeType("KTV_MODE", 0, "ktv_mode");
        KTV_MODE = modeType;
        ModeType modeType2 = new ModeType("SOLO_KTV", 1, "solo_ktv");
        SOLO_KTV = modeType2;
        ModeType modeType3 = new ModeType("KTV_COMPONENT", 2, "ktv_component");
        KTV_COMPONENT = modeType3;
        ModeType modeType4 = new ModeType("VIDEO_CHORUS", 3, "video_chorus");
        VIDEO_CHORUS = modeType4;
        ModeType modeType5 = new ModeType("MUSIC_EFFECT", 4, "music_effect");
        MUSIC_EFFECT = modeType5;
        ModeType modeType6 = new ModeType("UNKNOWN", 5, "");
        UNKNOWN = modeType6;
        ModeType[] modeTypeArr = {modeType, modeType2, modeType3, modeType4, modeType5, modeType6};
        $VALUES = modeTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(modeTypeArr);
    }

    public static ModeType valueOf(String str) {
        return (ModeType) Enum.valueOf(ModeType.class, str);
    }

    public ModeType(String str, int i, String str2) {
        this.value = str2;
    }
}
