package com.bytedance.ug.sdk.luckybird.incentive.component.pendant.delegate;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class UPDATE_TYPE {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ UPDATE_TYPE[] $VALUES;
    public static final UPDATE_TYPE UPDATE_TYPE_PENDANT_COLD_START;
    public static final UPDATE_TYPE UPDATE_TYPE_PENDANT_DONE_READ;
    public static final UPDATE_TYPE UPDATE_TYPE_PROGRESS;

    public static EnumEntries<UPDATE_TYPE> getEntries() {
        return $ENTRIES;
    }

    public static UPDATE_TYPE[] values() {
        return (UPDATE_TYPE[]) $VALUES.clone();
    }

    static {
        UPDATE_TYPE update_type = new UPDATE_TYPE("UPDATE_TYPE_PROGRESS", 0);
        UPDATE_TYPE_PROGRESS = update_type;
        UPDATE_TYPE update_type2 = new UPDATE_TYPE("UPDATE_TYPE_PENDANT_DONE_READ", 1);
        UPDATE_TYPE_PENDANT_DONE_READ = update_type2;
        UPDATE_TYPE update_type3 = new UPDATE_TYPE("UPDATE_TYPE_PENDANT_COLD_START", 2);
        UPDATE_TYPE_PENDANT_COLD_START = update_type3;
        UPDATE_TYPE[] update_typeArr = {update_type, update_type2, update_type3};
        $VALUES = update_typeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(update_typeArr);
    }

    public static UPDATE_TYPE valueOf(String str) {
        return (UPDATE_TYPE) Enum.valueOf(UPDATE_TYPE.class, str);
    }

    public UPDATE_TYPE(String str, int i) {
    }
}
