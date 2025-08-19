package com.ss.android.ugc.aweme.commerce.sdk.bubble;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class MallBadgeFailReason {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MallBadgeFailReason[] $VALUES;
    public static final MallBadgeFailReason STRATEGY_INTERCEPT;
    public static final MallBadgeFailReason TAB_INVISIBLE;
    public final String value;

    public static EnumEntries<MallBadgeFailReason> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static MallBadgeFailReason[] values() {
        return (MallBadgeFailReason[]) $VALUES.clone();
    }

    static {
        MallBadgeFailReason mallBadgeFailReason = new MallBadgeFailReason("STRATEGY_INTERCEPT", 0, "strategy_intercept");
        STRATEGY_INTERCEPT = mallBadgeFailReason;
        MallBadgeFailReason mallBadgeFailReason2 = new MallBadgeFailReason("TAB_INVISIBLE", 1, "tab_invisible");
        TAB_INVISIBLE = mallBadgeFailReason2;
        MallBadgeFailReason[] mallBadgeFailReasonArr = {mallBadgeFailReason, mallBadgeFailReason2};
        $VALUES = mallBadgeFailReasonArr;
        $ENTRIES = EnumEntriesKt.enumEntries(mallBadgeFailReasonArr);
    }

    public static MallBadgeFailReason valueOf(String str) {
        return (MallBadgeFailReason) Enum.valueOf(MallBadgeFailReason.class, str);
    }

    public MallBadgeFailReason(String str, int i, String str2) {
        this.value = str2;
    }
}
