package com.ss.android.ugc.aweme.profile.dot;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes14.dex */
public final class DotAction {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DotAction[] $VALUES;
    public static final DotAction Hide;
    public static final DotAction Show;

    public static EnumEntries<DotAction> getEntries() {
        return $ENTRIES;
    }

    public static DotAction[] values() {
        return (DotAction[]) $VALUES.clone();
    }

    static {
        DotAction dotAction = new DotAction("Show", 0);
        Show = dotAction;
        DotAction dotAction2 = new DotAction("Hide", 1);
        Hide = dotAction2;
        DotAction[] dotActionArr = {dotAction, dotAction2};
        $VALUES = dotActionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(dotActionArr);
    }

    public static DotAction valueOf(String str) {
        return (DotAction) Enum.valueOf(DotAction.class, str);
    }

    public DotAction(String str, int i) {
    }
}
