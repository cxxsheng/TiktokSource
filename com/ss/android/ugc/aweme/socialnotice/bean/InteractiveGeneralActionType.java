package com.ss.android.ugc.aweme.socialnotice.bean;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class InteractiveGeneralActionType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ InteractiveGeneralActionType[] $VALUES;
    public static final InteractiveGeneralActionType TYPE_COMMENT;
    public static final InteractiveGeneralActionType TYPE_DIGG;
    public static final InteractiveGeneralActionType TYPE_LIGHT_INTERACTION;
    public final int type;

    public static EnumEntries<InteractiveGeneralActionType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static InteractiveGeneralActionType[] values() {
        return (InteractiveGeneralActionType[]) $VALUES.clone();
    }

    static {
        InteractiveGeneralActionType interactiveGeneralActionType = new InteractiveGeneralActionType("TYPE_COMMENT", 0, 1);
        TYPE_COMMENT = interactiveGeneralActionType;
        InteractiveGeneralActionType interactiveGeneralActionType2 = new InteractiveGeneralActionType("TYPE_DIGG", 1, 2);
        TYPE_DIGG = interactiveGeneralActionType2;
        InteractiveGeneralActionType interactiveGeneralActionType3 = new InteractiveGeneralActionType("TYPE_LIGHT_INTERACTION", 2, 3);
        TYPE_LIGHT_INTERACTION = interactiveGeneralActionType3;
        InteractiveGeneralActionType[] interactiveGeneralActionTypeArr = {interactiveGeneralActionType, interactiveGeneralActionType2, interactiveGeneralActionType3};
        $VALUES = interactiveGeneralActionTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(interactiveGeneralActionTypeArr);
    }

    public static InteractiveGeneralActionType valueOf(String str) {
        return (InteractiveGeneralActionType) Enum.valueOf(InteractiveGeneralActionType.class, str);
    }

    public InteractiveGeneralActionType(String str, int i, int i2) {
        this.type = i2;
    }
}
