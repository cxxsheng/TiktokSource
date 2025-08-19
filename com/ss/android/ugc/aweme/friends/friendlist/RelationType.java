package com.ss.android.ugc.aweme.friends.friendlist;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes54.dex */
public final class RelationType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RelationType[] $VALUES;
    public static final RelationType FRIEND_LIST;
    public static final RelationType NON_FRIEND_LIST;
    public static final RelationType NOT_SEE_DAILY;
    public static final RelationType NOT_SHOW_DAILY;
    public static final RelationType USER_NOT_SEE;
    public static final RelationType USER_NOT_SHOW;
    public final int value;

    public static EnumEntries<RelationType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static RelationType[] values() {
        return (RelationType[]) $VALUES.clone();
    }

    static {
        RelationType relationType = new RelationType("USER_NOT_SEE", 0, 1);
        USER_NOT_SEE = relationType;
        RelationType relationType2 = new RelationType("USER_NOT_SHOW", 1, 2);
        USER_NOT_SHOW = relationType2;
        RelationType relationType3 = new RelationType("FRIEND_LIST", 2, 3);
        FRIEND_LIST = relationType3;
        RelationType relationType4 = new RelationType("NON_FRIEND_LIST", 3, 4);
        NON_FRIEND_LIST = relationType4;
        RelationType relationType5 = new RelationType("NOT_SHOW_DAILY", 4, 5);
        NOT_SHOW_DAILY = relationType5;
        RelationType relationType6 = new RelationType("NOT_SEE_DAILY", 5, 6);
        NOT_SEE_DAILY = relationType6;
        RelationType[] relationTypeArr = {relationType, relationType2, relationType3, relationType4, relationType5, relationType6};
        $VALUES = relationTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(relationTypeArr);
    }

    public static RelationType valueOf(String str) {
        return (RelationType) Enum.valueOf(RelationType.class, str);
    }

    public RelationType(String str, int i, int i2) {
        this.value = i2;
    }
}
