package com.ss.android.ugc.aweme.socialnotice.bean;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class DeleteState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DeleteState[] $VALUES;
    public static final DeleteState DELETED;
    public static final DeleteState UNDELETED;
    public final int value;

    public static EnumEntries<DeleteState> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static DeleteState[] values() {
        return (DeleteState[]) $VALUES.clone();
    }

    static {
        DeleteState deleteState = new DeleteState("UNDELETED", 0, 0);
        UNDELETED = deleteState;
        DeleteState deleteState2 = new DeleteState("DELETED", 1, 1);
        DELETED = deleteState2;
        DeleteState[] deleteStateArr = {deleteState, deleteState2};
        $VALUES = deleteStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(deleteStateArr);
    }

    public static DeleteState valueOf(String str) {
        return (DeleteState) Enum.valueOf(DeleteState.class, str);
    }

    public DeleteState(String str, int i, int i2) {
        this.value = i2;
    }
}
