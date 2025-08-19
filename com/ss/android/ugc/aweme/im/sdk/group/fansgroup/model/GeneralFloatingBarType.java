package com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes23.dex */
public final class GeneralFloatingBarType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GeneralFloatingBarType[] $VALUES;
    public static final GeneralFloatingBarType IM_TO_PIGEON;
    public final int type = 1;

    public static EnumEntries<GeneralFloatingBarType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static GeneralFloatingBarType[] values() {
        return (GeneralFloatingBarType[]) $VALUES.clone();
    }

    static {
        GeneralFloatingBarType generalFloatingBarType = new GeneralFloatingBarType();
        IM_TO_PIGEON = generalFloatingBarType;
        GeneralFloatingBarType[] generalFloatingBarTypeArr = {generalFloatingBarType};
        $VALUES = generalFloatingBarTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(generalFloatingBarTypeArr);
    }

    public static GeneralFloatingBarType valueOf(String str) {
        return (GeneralFloatingBarType) Enum.valueOf(GeneralFloatingBarType.class, str);
    }
}
