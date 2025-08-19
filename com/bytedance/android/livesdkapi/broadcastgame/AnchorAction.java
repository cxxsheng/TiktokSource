package com.bytedance.android.livesdkapi.broadcastgame;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class AnchorAction {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AnchorAction[] $VALUES;
    public static final AnchorAction NONE;
    public static final AnchorAction PAUSE;
    public static final AnchorAction RESUME;

    public static EnumEntries<AnchorAction> getEntries() {
        return $ENTRIES;
    }

    public static AnchorAction[] values() {
        return (AnchorAction[]) $VALUES.clone();
    }

    static {
        AnchorAction anchorAction = new AnchorAction("NONE", 0);
        NONE = anchorAction;
        AnchorAction anchorAction2 = new AnchorAction("RESUME", 1);
        RESUME = anchorAction2;
        AnchorAction anchorAction3 = new AnchorAction("PAUSE", 2);
        PAUSE = anchorAction3;
        AnchorAction[] anchorActionArr = {anchorAction, anchorAction2, anchorAction3};
        $VALUES = anchorActionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(anchorActionArr);
    }

    public static AnchorAction valueOf(String str) {
        return (AnchorAction) Enum.valueOf(AnchorAction.class, str);
    }

    public AnchorAction(String str, int i) {
    }
}
