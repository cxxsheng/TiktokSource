package com.ss.android.ugc.aweme.ai.data;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class UpdateId {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ UpdateId[] $VALUES;
    public static final UpdateId Empty;
    public static final UpdateId Init;
    public static final UpdateId Result;
    public final String value;

    public static EnumEntries<UpdateId> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static UpdateId[] values() {
        return (UpdateId[]) $VALUES.clone();
    }

    static {
        UpdateId updateId = new UpdateId("Init", 0, "init");
        Init = updateId;
        UpdateId updateId2 = new UpdateId("Result", 1, "result");
        Result = updateId2;
        UpdateId updateId3 = new UpdateId("Empty", 2, "empty");
        Empty = updateId3;
        UpdateId[] updateIdArr = {updateId, updateId2, updateId3};
        $VALUES = updateIdArr;
        $ENTRIES = EnumEntriesKt.enumEntries(updateIdArr);
    }

    public static UpdateId valueOf(String str) {
        return (UpdateId) Enum.valueOf(UpdateId.class, str);
    }

    public UpdateId(String str, int i, String str2) {
        this.value = str2;
    }
}
