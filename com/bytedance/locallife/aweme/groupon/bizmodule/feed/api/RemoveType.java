package com.bytedance.locallife.aweme.groupon.bizmodule.feed.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes17.dex */
public final class RemoveType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RemoveType[] $VALUES;
    public static final RemoveType NOT_REMOVE;
    public static final RemoveType REMOVE_ALL;
    public static final RemoveType REMOVE_RECOMMEND_AFTER;
    public static final RemoveType REMOVE_SELF;
    public final int type;

    public static EnumEntries<RemoveType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static RemoveType[] values() {
        return (RemoveType[]) $VALUES.clone();
    }

    static {
        RemoveType removeType = new RemoveType("NOT_REMOVE", 0, 0);
        NOT_REMOVE = removeType;
        RemoveType removeType2 = new RemoveType("REMOVE_ALL", 1, 1);
        REMOVE_ALL = removeType2;
        RemoveType removeType3 = new RemoveType("REMOVE_SELF", 2, 2);
        REMOVE_SELF = removeType3;
        RemoveType removeType4 = new RemoveType("REMOVE_RECOMMEND_AFTER", 3, 3);
        REMOVE_RECOMMEND_AFTER = removeType4;
        RemoveType[] removeTypeArr = {removeType, removeType2, removeType3, removeType4};
        $VALUES = removeTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(removeTypeArr);
    }

    public static RemoveType valueOf(String str) {
        return (RemoveType) Enum.valueOf(RemoveType.class, str);
    }

    public RemoveType(String str, int i, int i2) {
        this.type = i2;
    }
}
