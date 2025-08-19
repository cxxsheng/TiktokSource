package com.ss.android.ugc.aweme.socialnotice.bean;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class InteractiveGeneralActionStyleType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ InteractiveGeneralActionStyleType[] $VALUES;
    public static final InteractiveGeneralActionStyleType TYPE_BACKGROUND_INPUT;
    public static final InteractiveGeneralActionStyleType TYPE_DEFAULT;
    public static final InteractiveGeneralActionStyleType TYPE_OUTLINE_INPUT;
    public static final InteractiveGeneralActionStyleType TYPE_TEXT_BOLD;
    public static final InteractiveGeneralActionStyleType TYPE_UNDER_COLOR;
    public final int type;

    public static EnumEntries<InteractiveGeneralActionStyleType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static InteractiveGeneralActionStyleType[] values() {
        return (InteractiveGeneralActionStyleType[]) $VALUES.clone();
    }

    static {
        InteractiveGeneralActionStyleType interactiveGeneralActionStyleType = new InteractiveGeneralActionStyleType("TYPE_DEFAULT", 0, 1);
        TYPE_DEFAULT = interactiveGeneralActionStyleType;
        InteractiveGeneralActionStyleType interactiveGeneralActionStyleType2 = new InteractiveGeneralActionStyleType("TYPE_TEXT_BOLD", 1, 2);
        TYPE_TEXT_BOLD = interactiveGeneralActionStyleType2;
        InteractiveGeneralActionStyleType interactiveGeneralActionStyleType3 = new InteractiveGeneralActionStyleType("TYPE_UNDER_COLOR", 2, 3);
        TYPE_UNDER_COLOR = interactiveGeneralActionStyleType3;
        InteractiveGeneralActionStyleType interactiveGeneralActionStyleType4 = new InteractiveGeneralActionStyleType("TYPE_BACKGROUND_INPUT", 3, 4);
        TYPE_BACKGROUND_INPUT = interactiveGeneralActionStyleType4;
        InteractiveGeneralActionStyleType interactiveGeneralActionStyleType5 = new InteractiveGeneralActionStyleType("TYPE_OUTLINE_INPUT", 4, 5);
        TYPE_OUTLINE_INPUT = interactiveGeneralActionStyleType5;
        InteractiveGeneralActionStyleType[] interactiveGeneralActionStyleTypeArr = {interactiveGeneralActionStyleType, interactiveGeneralActionStyleType2, interactiveGeneralActionStyleType3, interactiveGeneralActionStyleType4, interactiveGeneralActionStyleType5};
        $VALUES = interactiveGeneralActionStyleTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(interactiveGeneralActionStyleTypeArr);
    }

    public static InteractiveGeneralActionStyleType valueOf(String str) {
        return (InteractiveGeneralActionStyleType) Enum.valueOf(InteractiveGeneralActionStyleType.class, str);
    }

    public InteractiveGeneralActionStyleType(String str, int i, int i2) {
        this.type = i2;
    }
}
