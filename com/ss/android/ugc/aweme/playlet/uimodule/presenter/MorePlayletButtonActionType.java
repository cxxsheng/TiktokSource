package com.ss.android.ugc.aweme.playlet.uimodule.presenter;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class MorePlayletButtonActionType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MorePlayletButtonActionType[] $VALUES;
    public static final MorePlayletButtonActionType CLICK;
    public static final MorePlayletButtonActionType SHOW;

    public static EnumEntries<MorePlayletButtonActionType> getEntries() {
        return $ENTRIES;
    }

    public static MorePlayletButtonActionType[] values() {
        return (MorePlayletButtonActionType[]) $VALUES.clone();
    }

    static {
        MorePlayletButtonActionType morePlayletButtonActionType = new MorePlayletButtonActionType("SHOW", 0);
        SHOW = morePlayletButtonActionType;
        MorePlayletButtonActionType morePlayletButtonActionType2 = new MorePlayletButtonActionType("CLICK", 1);
        CLICK = morePlayletButtonActionType2;
        MorePlayletButtonActionType[] morePlayletButtonActionTypeArr = {morePlayletButtonActionType, morePlayletButtonActionType2};
        $VALUES = morePlayletButtonActionTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(morePlayletButtonActionTypeArr);
    }

    public static MorePlayletButtonActionType valueOf(String str) {
        return (MorePlayletButtonActionType) Enum.valueOf(MorePlayletButtonActionType.class, str);
    }

    public MorePlayletButtonActionType(String str, int i) {
    }
}
