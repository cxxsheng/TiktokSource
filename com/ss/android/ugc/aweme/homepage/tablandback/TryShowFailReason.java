package com.ss.android.ugc.aweme.homepage.tablandback;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes32.dex */
public final class TryShowFailReason {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TryShowFailReason[] $VALUES;
    public static final TryShowFailReason AVOID;
    public static final TryShowFailReason CONTAINER_VIEW_ILLEGAL;
    public static final TryShowFailReason FRAGMENT_IS_NULL;
    public final String desc;

    public static EnumEntries<TryShowFailReason> getEntries() {
        return $ENTRIES;
    }

    public final String getDesc() {
        return this.desc;
    }

    public static TryShowFailReason[] values() {
        return (TryShowFailReason[]) $VALUES.clone();
    }

    static {
        TryShowFailReason tryShowFailReason = new TryShowFailReason("AVOID", 0, "avoid");
        AVOID = tryShowFailReason;
        TryShowFailReason tryShowFailReason2 = new TryShowFailReason("FRAGMENT_IS_NULL", 1, "fragment_is_null");
        FRAGMENT_IS_NULL = tryShowFailReason2;
        TryShowFailReason tryShowFailReason3 = new TryShowFailReason("CONTAINER_VIEW_ILLEGAL", 2, "container_view_illegal");
        CONTAINER_VIEW_ILLEGAL = tryShowFailReason3;
        TryShowFailReason[] tryShowFailReasonArr = {tryShowFailReason, tryShowFailReason2, tryShowFailReason3};
        $VALUES = tryShowFailReasonArr;
        $ENTRIES = EnumEntriesKt.enumEntries(tryShowFailReasonArr);
    }

    public static TryShowFailReason valueOf(String str) {
        return (TryShowFailReason) Enum.valueOf(TryShowFailReason.class, str);
    }

    public TryShowFailReason(String str, int i, String str2) {
        this.desc = str2;
    }
}
