package com.ss.android.ugc.aweme.feed.quick.component.digg;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class DiggAction {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DiggAction[] $VALUES;
    public static final DiggAction DIGG;
    public static final DiggAction UNDIGG;

    public static EnumEntries<DiggAction> getEntries() {
        return $ENTRIES;
    }

    public static DiggAction[] values() {
        return (DiggAction[]) $VALUES.clone();
    }

    static {
        DiggAction diggAction = new DiggAction("DIGG", 0);
        DIGG = diggAction;
        DiggAction diggAction2 = new DiggAction("UNDIGG", 1);
        UNDIGG = diggAction2;
        DiggAction[] diggActionArr = {diggAction, diggAction2};
        $VALUES = diggActionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(diggActionArr);
    }

    public static DiggAction valueOf(String str) {
        return (DiggAction) Enum.valueOf(DiggAction.class, str);
    }

    public DiggAction(String str, int i) {
    }
}
