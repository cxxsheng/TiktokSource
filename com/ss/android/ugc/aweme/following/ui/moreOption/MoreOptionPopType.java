package com.ss.android.ugc.aweme.following.ui.moreOption;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class MoreOptionPopType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MoreOptionPopType[] $VALUES;
    public static final MoreOptionPopType DIALOG;

    public static EnumEntries<MoreOptionPopType> getEntries() {
        return $ENTRIES;
    }

    public static MoreOptionPopType[] values() {
        return (MoreOptionPopType[]) $VALUES.clone();
    }

    static {
        MoreOptionPopType moreOptionPopType = new MoreOptionPopType();
        DIALOG = moreOptionPopType;
        MoreOptionPopType[] moreOptionPopTypeArr = {moreOptionPopType};
        $VALUES = moreOptionPopTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(moreOptionPopTypeArr);
    }

    public static MoreOptionPopType valueOf(String str) {
        return (MoreOptionPopType) Enum.valueOf(MoreOptionPopType.class, str);
    }
}
