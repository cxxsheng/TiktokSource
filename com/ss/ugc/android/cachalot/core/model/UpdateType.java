package com.ss.ugc.android.cachalot.core.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes15.dex */
public final class UpdateType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ UpdateType[] $VALUES;
    public static final UpdateType CONTENT_CHANGE;
    public static final UpdateType INSERT;
    public static final UpdateType NOTIFY_ALL;
    public static final UpdateType REMOVE;
    public static final UpdateType REORDER;

    public static EnumEntries<UpdateType> getEntries() {
        return $ENTRIES;
    }

    public static UpdateType[] values() {
        return (UpdateType[]) $VALUES.clone();
    }

    static {
        UpdateType updateType = new UpdateType("INSERT", 0);
        INSERT = updateType;
        UpdateType updateType2 = new UpdateType("REMOVE", 1);
        REMOVE = updateType2;
        UpdateType updateType3 = new UpdateType("REORDER", 2);
        REORDER = updateType3;
        UpdateType updateType4 = new UpdateType("CONTENT_CHANGE", 3);
        CONTENT_CHANGE = updateType4;
        UpdateType updateType5 = new UpdateType("NOTIFY_ALL", 4);
        NOTIFY_ALL = updateType5;
        UpdateType[] updateTypeArr = {updateType, updateType2, updateType3, updateType4, updateType5};
        $VALUES = updateTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(updateTypeArr);
    }

    public static UpdateType valueOf(String str) {
        return (UpdateType) Enum.valueOf(UpdateType.class, str);
    }

    public UpdateType(String str, int i) {
    }
}
