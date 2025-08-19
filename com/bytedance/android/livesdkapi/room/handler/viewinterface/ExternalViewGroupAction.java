package com.bytedance.android.livesdkapi.room.handler.viewinterface;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes25.dex */
public final class ExternalViewGroupAction {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ExternalViewGroupAction[] $VALUES;
    public static final ExternalViewGroupAction Add;
    public static final ExternalViewGroupAction Remove;

    public static EnumEntries<ExternalViewGroupAction> getEntries() {
        return $ENTRIES;
    }

    public static ExternalViewGroupAction[] values() {
        return (ExternalViewGroupAction[]) $VALUES.clone();
    }

    static {
        ExternalViewGroupAction externalViewGroupAction = new ExternalViewGroupAction("Add", 0);
        Add = externalViewGroupAction;
        ExternalViewGroupAction externalViewGroupAction2 = new ExternalViewGroupAction("Remove", 1);
        Remove = externalViewGroupAction2;
        ExternalViewGroupAction[] externalViewGroupActionArr = {externalViewGroupAction, externalViewGroupAction2};
        $VALUES = externalViewGroupActionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(externalViewGroupActionArr);
    }

    public static ExternalViewGroupAction valueOf(String str) {
        return (ExternalViewGroupAction) Enum.valueOf(ExternalViewGroupAction.class, str);
    }

    public ExternalViewGroupAction(String str, int i) {
    }
}
