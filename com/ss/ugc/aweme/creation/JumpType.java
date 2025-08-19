package com.ss.ugc.aweme.creation;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes5.dex */
public final class JumpType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ JumpType[] $VALUES;
    public static final JumpType JUMPTYPE_ALBUM;
    public static final JumpType JUMPTYPE_DEFAULT;
    public static final JumpType JUMPTYPE_DOWNLOAD_PIC;
    public static final JumpType JUMPTYPE_DOWNLOAD_VIDEO;
    public static final JumpType JUMPTYPE_DUET_VIDEO;
    public static final JumpType JUMPTYPE_IMAGES;
    public static final JumpType JUMPTYPE_NORMAL;
    public static final JumpType JUMPTYPE_USE_CHALLENGE;
    public static final JumpType JUMPTYPE_USE_STICKER;
    public final int value;

    public static EnumEntries<JumpType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static JumpType[] values() {
        return (JumpType[]) $VALUES.clone();
    }

    static {
        JumpType jumpType = new JumpType("JUMPTYPE_DEFAULT", 0, 0);
        JUMPTYPE_DEFAULT = jumpType;
        JumpType jumpType2 = new JumpType("JUMPTYPE_NORMAL", 1, 1);
        JUMPTYPE_NORMAL = jumpType2;
        JumpType jumpType3 = new JumpType("JUMPTYPE_USE_STICKER", 2, 2);
        JUMPTYPE_USE_STICKER = jumpType3;
        JumpType jumpType4 = new JumpType("JUMPTYPE_DUET_VIDEO", 3, 4);
        JUMPTYPE_DUET_VIDEO = jumpType4;
        JumpType jumpType5 = new JumpType("JUMPTYPE_USE_CHALLENGE", 4, 5);
        JUMPTYPE_USE_CHALLENGE = jumpType5;
        JumpType jumpType6 = new JumpType("JUMPTYPE_DOWNLOAD_VIDEO", 5, 6);
        JUMPTYPE_DOWNLOAD_VIDEO = jumpType6;
        JumpType jumpType7 = new JumpType("JUMPTYPE_DOWNLOAD_PIC", 6, 7);
        JUMPTYPE_DOWNLOAD_PIC = jumpType7;
        JumpType jumpType8 = new JumpType("JUMPTYPE_IMAGES", 7, 8);
        JUMPTYPE_IMAGES = jumpType8;
        JumpType jumpType9 = new JumpType("JUMPTYPE_ALBUM", 8, 9);
        JUMPTYPE_ALBUM = jumpType9;
        JumpType[] jumpTypeArr = {jumpType, jumpType2, jumpType3, jumpType4, jumpType5, jumpType6, jumpType7, jumpType8, jumpType9};
        $VALUES = jumpTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(jumpTypeArr);
    }

    public static JumpType valueOf(String str) {
        return (JumpType) Enum.valueOf(JumpType.class, str);
    }

    public JumpType(String str, int i, int i2) {
        this.value = i2;
    }
}
