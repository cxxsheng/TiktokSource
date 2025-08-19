package com.ss.android.ugc.aweme.ml.video.channel.component.jingxuan.insert;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class InsertType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ InsertType[] $VALUES;
    public static final InsertType INNER_ACTION_INSERT;
    public static final InsertType NEW_USER_DID_INSERT;
    public static final InsertType PUBLISH_INSERT;
    public final int priority;
    public final String value;

    public static EnumEntries<InsertType> getEntries() {
        return $ENTRIES;
    }

    public final int getPriority() {
        return this.priority;
    }

    public final String getValue() {
        return this.value;
    }

    public static InsertType[] values() {
        return (InsertType[]) $VALUES.clone();
    }

    static {
        InsertType insertType = new InsertType("NEW_USER_DID_INSERT", 0, "new_user_did_insert", 1);
        NEW_USER_DID_INSERT = insertType;
        InsertType insertType2 = new InsertType("INNER_ACTION_INSERT", 1, "inner_action_insert", 2);
        INNER_ACTION_INSERT = insertType2;
        InsertType insertType3 = new InsertType("PUBLISH_INSERT", 2, "publish_insert", 3);
        PUBLISH_INSERT = insertType3;
        InsertType[] insertTypeArr = {insertType, insertType2, insertType3};
        $VALUES = insertTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(insertTypeArr);
    }

    public static InsertType valueOf(String str) {
        return (InsertType) Enum.valueOf(InsertType.class, str);
    }

    public InsertType(String str, int i, String str2, int i2) {
        this.value = str2;
        this.priority = i2;
    }
}
