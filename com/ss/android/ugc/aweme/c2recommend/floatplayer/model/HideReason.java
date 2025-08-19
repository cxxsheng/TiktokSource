package com.ss.android.ugc.aweme.c2recommend.floatplayer.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes36.dex */
public final class HideReason {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ HideReason[] $VALUES;
    public static final HideReason AnimOptExp;
    public static final HideReason FloatWindow;

    public static EnumEntries<HideReason> getEntries() {
        return $ENTRIES;
    }

    public static HideReason[] values() {
        return (HideReason[]) $VALUES.clone();
    }

    static {
        HideReason hideReason = new HideReason("FloatWindow", 0);
        FloatWindow = hideReason;
        HideReason hideReason2 = new HideReason("AnimOptExp", 1);
        AnimOptExp = hideReason2;
        HideReason[] hideReasonArr = {hideReason, hideReason2};
        $VALUES = hideReasonArr;
        $ENTRIES = EnumEntriesKt.enumEntries(hideReasonArr);
    }

    public static HideReason valueOf(String str) {
        return (HideReason) Enum.valueOf(HideReason.class, str);
    }

    public HideReason(String str, int i) {
    }
}
