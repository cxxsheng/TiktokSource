package com.ss.android.ugc.aweme.im.business.chat.foundation.topbar;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes29.dex */
public final class BackGroundType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BackGroundType[] $VALUES;
    public static final BackGroundType COLOR;
    public static final BackGroundType RESOURCE;
    public final int value;

    public static EnumEntries<BackGroundType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static BackGroundType[] values() {
        return (BackGroundType[]) $VALUES.clone();
    }

    static {
        BackGroundType backGroundType = new BackGroundType("COLOR", 0, 0);
        COLOR = backGroundType;
        BackGroundType backGroundType2 = new BackGroundType("RESOURCE", 1, 1);
        RESOURCE = backGroundType2;
        BackGroundType[] backGroundTypeArr = {backGroundType, backGroundType2};
        $VALUES = backGroundTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(backGroundTypeArr);
    }

    public static BackGroundType valueOf(String str) {
        return (BackGroundType) Enum.valueOf(BackGroundType.class, str);
    }

    public BackGroundType(String str, int i, int i2) {
        this.value = i2;
    }
}
