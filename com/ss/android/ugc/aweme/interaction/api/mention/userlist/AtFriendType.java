package com.ss.android.ugc.aweme.interaction.api.mention.userlist;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class AtFriendType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AtFriendType[] $VALUES;
    public static final AtFriendType DEFAULT;
    public final int value = 1;

    public static EnumEntries<AtFriendType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static AtFriendType[] values() {
        return (AtFriendType[]) $VALUES.clone();
    }

    static {
        AtFriendType atFriendType = new AtFriendType();
        DEFAULT = atFriendType;
        AtFriendType[] atFriendTypeArr = {atFriendType};
        $VALUES = atFriendTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(atFriendTypeArr);
    }

    public static AtFriendType valueOf(String str) {
        return (AtFriendType) Enum.valueOf(AtFriendType.class, str);
    }
}
