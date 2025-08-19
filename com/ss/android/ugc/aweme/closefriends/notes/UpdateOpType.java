package com.ss.android.ugc.aweme.closefriends.notes;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes26.dex */
public final class UpdateOpType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ UpdateOpType[] $VALUES;
    public static final UpdateOpType ADD;
    public static final UpdateOpType DELETE;
    public static final UpdateOpType PUBLISH_FAIL;
    public static final UpdateOpType PUBLISH_SUCCESS;
    public static final UpdateOpType UPDATE;

    public static EnumEntries<UpdateOpType> getEntries() {
        return $ENTRIES;
    }

    public static UpdateOpType[] values() {
        return (UpdateOpType[]) $VALUES.clone();
    }

    static {
        UpdateOpType updateOpType = new UpdateOpType("UPDATE", 0);
        UPDATE = updateOpType;
        UpdateOpType updateOpType2 = new UpdateOpType("ADD", 1);
        ADD = updateOpType2;
        UpdateOpType updateOpType3 = new UpdateOpType("DELETE", 2);
        DELETE = updateOpType3;
        UpdateOpType updateOpType4 = new UpdateOpType("PUBLISH_FAIL", 3);
        PUBLISH_FAIL = updateOpType4;
        UpdateOpType updateOpType5 = new UpdateOpType("PUBLISH_SUCCESS", 4);
        PUBLISH_SUCCESS = updateOpType5;
        UpdateOpType[] updateOpTypeArr = {updateOpType, updateOpType2, updateOpType3, updateOpType4, updateOpType5};
        $VALUES = updateOpTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(updateOpTypeArr);
    }

    public static UpdateOpType valueOf(String str) {
        return (UpdateOpType) Enum.valueOf(UpdateOpType.class, str);
    }

    public UpdateOpType(String str, int i) {
    }
}
