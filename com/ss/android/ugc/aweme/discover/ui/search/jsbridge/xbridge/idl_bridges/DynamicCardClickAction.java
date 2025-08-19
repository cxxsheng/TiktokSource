package com.ss.android.ugc.aweme.discover.ui.search.jsbridge.xbridge.idl_bridges;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes5.dex */
public final class DynamicCardClickAction {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DynamicCardClickAction[] $VALUES;
    public static final DynamicCardClickAction PLAYLET_RECOMMEND;
    public final String action = "playlet_recommend";

    public static EnumEntries<DynamicCardClickAction> getEntries() {
        return $ENTRIES;
    }

    public final String getAction() {
        return this.action;
    }

    public static DynamicCardClickAction[] values() {
        return (DynamicCardClickAction[]) $VALUES.clone();
    }

    static {
        DynamicCardClickAction dynamicCardClickAction = new DynamicCardClickAction();
        PLAYLET_RECOMMEND = dynamicCardClickAction;
        DynamicCardClickAction[] dynamicCardClickActionArr = {dynamicCardClickAction};
        $VALUES = dynamicCardClickActionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(dynamicCardClickActionArr);
    }

    public static DynamicCardClickAction valueOf(String str) {
        return (DynamicCardClickAction) Enum.valueOf(DynamicCardClickAction.class, str);
    }
}
