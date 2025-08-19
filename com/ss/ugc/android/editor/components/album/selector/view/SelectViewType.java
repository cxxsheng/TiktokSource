package com.ss.ugc.android.editor.components.album.selector.view;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class SelectViewType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SelectViewType[] $VALUES;
    public static final SelectViewType ADD;
    public static final SelectViewType CONFIRM;

    public static EnumEntries<SelectViewType> getEntries() {
        return $ENTRIES;
    }

    public static SelectViewType[] values() {
        return (SelectViewType[]) $VALUES.clone();
    }

    static {
        SelectViewType selectViewType = new SelectViewType("CONFIRM", 0);
        CONFIRM = selectViewType;
        SelectViewType selectViewType2 = new SelectViewType("ADD", 1);
        ADD = selectViewType2;
        SelectViewType[] selectViewTypeArr = {selectViewType, selectViewType2};
        $VALUES = selectViewTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(selectViewTypeArr);
    }

    public static SelectViewType valueOf(String str) {
        return (SelectViewType) Enum.valueOf(SelectViewType.class, str);
    }

    public SelectViewType(String str, int i) {
    }
}
