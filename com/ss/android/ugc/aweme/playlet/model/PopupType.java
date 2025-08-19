package com.ss.android.ugc.aweme.playlet.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class PopupType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PopupType[] $VALUES;
    public static final PopupType FREE_WATCH;
    public final int value = 1;

    public static EnumEntries<PopupType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static PopupType[] values() {
        return (PopupType[]) $VALUES.clone();
    }

    static {
        PopupType popupType = new PopupType();
        FREE_WATCH = popupType;
        PopupType[] popupTypeArr = {popupType};
        $VALUES = popupTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(popupTypeArr);
    }

    public static PopupType valueOf(String str) {
        return (PopupType) Enum.valueOf(PopupType.class, str);
    }
}
