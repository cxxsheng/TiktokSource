package com.ss.android.ugc.aweme.familiar.notice;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class FamiliarAvatarType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FamiliarAvatarType[] $VALUES;
    public static final FamiliarAvatarType TYPE_UNREAD_AVATAR;
    public final int value = 0;

    public static EnumEntries<FamiliarAvatarType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static FamiliarAvatarType[] values() {
        return (FamiliarAvatarType[]) $VALUES.clone();
    }

    static {
        FamiliarAvatarType familiarAvatarType = new FamiliarAvatarType();
        TYPE_UNREAD_AVATAR = familiarAvatarType;
        FamiliarAvatarType[] familiarAvatarTypeArr = {familiarAvatarType};
        $VALUES = familiarAvatarTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(familiarAvatarTypeArr);
    }

    public static FamiliarAvatarType valueOf(String str) {
        return (FamiliarAvatarType) Enum.valueOf(FamiliarAvatarType.class, str);
    }
}
