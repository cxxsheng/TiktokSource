package com.bytedance.im.core.utils;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class UpdateDataState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ UpdateDataState[] $VALUES;
    public static final UpdateDataState NET;
    public static final UpdateDataState NEW_MESSAGE;
    public final int type;

    public static EnumEntries<UpdateDataState> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static UpdateDataState[] values() {
        return (UpdateDataState[]) $VALUES.clone();
    }

    static {
        UpdateDataState updateDataState = new UpdateDataState("NEW_MESSAGE", 0, 1);
        NEW_MESSAGE = updateDataState;
        UpdateDataState updateDataState2 = new UpdateDataState("NET", 1, 2);
        NET = updateDataState2;
        UpdateDataState[] updateDataStateArr = {updateDataState, updateDataState2};
        $VALUES = updateDataStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(updateDataStateArr);
    }

    public static UpdateDataState valueOf(String str) {
        return (UpdateDataState) Enum.valueOf(UpdateDataState.class, str);
    }

    public UpdateDataState(String str, int i, int i2) {
        this.type = i2;
    }
}
