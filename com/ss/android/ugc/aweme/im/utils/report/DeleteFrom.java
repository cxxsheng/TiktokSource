package com.ss.android.ugc.aweme.im.utils.report;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class DeleteFrom {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DeleteFrom[] $VALUES;
    public static final DeleteFrom CLICK_DIRECT_DELETE;
    public static final DeleteFrom CLICK_MULTI_DELETE_MORE;
    public static final DeleteFrom CLICK_MULTI_DELETE_SINGLE;
    public final String value;

    public static EnumEntries<DeleteFrom> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static DeleteFrom[] values() {
        return (DeleteFrom[]) $VALUES.clone();
    }

    static {
        DeleteFrom deleteFrom = new DeleteFrom("CLICK_DIRECT_DELETE", 0, "click_direct_delete");
        CLICK_DIRECT_DELETE = deleteFrom;
        DeleteFrom deleteFrom2 = new DeleteFrom("CLICK_MULTI_DELETE_SINGLE", 1, "click_multi_delete_single");
        CLICK_MULTI_DELETE_SINGLE = deleteFrom2;
        DeleteFrom deleteFrom3 = new DeleteFrom("CLICK_MULTI_DELETE_MORE", 2, "click_multi_delete_more");
        CLICK_MULTI_DELETE_MORE = deleteFrom3;
        DeleteFrom[] deleteFromArr = {deleteFrom, deleteFrom2, deleteFrom3};
        $VALUES = deleteFromArr;
        $ENTRIES = EnumEntriesKt.enumEntries(deleteFromArr);
    }

    public static DeleteFrom valueOf(String str) {
        return (DeleteFrom) Enum.valueOf(DeleteFrom.class, str);
    }

    public DeleteFrom(String str, int i, String str2) {
        this.value = str2;
    }
}
