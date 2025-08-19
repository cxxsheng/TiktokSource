package com.ss.android.ugc.aweme.vh;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes31.dex */
public final class UpdateStateFrom {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ UpdateStateFrom[] $VALUES;
    public static final UpdateStateFrom BIND;
    public static final UpdateStateFrom REFRESH;
    public final String from;

    public static EnumEntries<UpdateStateFrom> getEntries() {
        return $ENTRIES;
    }

    public final String getFrom() {
        return this.from;
    }

    public static UpdateStateFrom[] values() {
        return (UpdateStateFrom[]) $VALUES.clone();
    }

    static {
        UpdateStateFrom updateStateFrom = new UpdateStateFrom("BIND", 0, "bind");
        BIND = updateStateFrom;
        UpdateStateFrom updateStateFrom2 = new UpdateStateFrom("REFRESH", 1, "refresh");
        REFRESH = updateStateFrom2;
        UpdateStateFrom[] updateStateFromArr = {updateStateFrom, updateStateFrom2};
        $VALUES = updateStateFromArr;
        $ENTRIES = EnumEntriesKt.enumEntries(updateStateFromArr);
    }

    public static UpdateStateFrom valueOf(String str) {
        return (UpdateStateFrom) Enum.valueOf(UpdateStateFrom.class, str);
    }

    public UpdateStateFrom(String str, int i, String str2) {
        this.from = str2;
    }
}
