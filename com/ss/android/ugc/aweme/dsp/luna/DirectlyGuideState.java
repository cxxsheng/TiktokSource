package com.ss.android.ugc.aweme.dsp.luna;

import X.C1362130lRQ;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes24.dex */
public final class DirectlyGuideState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DirectlyGuideState[] $VALUES;
    public static final C1362130lRQ Companion;
    public static final DirectlyGuideState DEFAULT;
    public static final DirectlyGuideState DISABLE_AND_CHECKED;
    public static final DirectlyGuideState DISABLE_AND_UNCHECKED;
    public static final DirectlyGuideState ENABLE;
    public static final DirectlyGuideState UNUSED;
    public static Boolean hasShownDirectlyGuideRadioButton;

    public static EnumEntries<DirectlyGuideState> getEntries() {
        return $ENTRIES;
    }

    public static DirectlyGuideState[] values() {
        return (DirectlyGuideState[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.0lRQ] */
    static {
        DirectlyGuideState directlyGuideState = new DirectlyGuideState("UNUSED", 0);
        UNUSED = directlyGuideState;
        DirectlyGuideState directlyGuideState2 = new DirectlyGuideState("DEFAULT", 1);
        DEFAULT = directlyGuideState2;
        DirectlyGuideState directlyGuideState3 = new DirectlyGuideState("DISABLE_AND_CHECKED", 2);
        DISABLE_AND_CHECKED = directlyGuideState3;
        DirectlyGuideState directlyGuideState4 = new DirectlyGuideState("DISABLE_AND_UNCHECKED", 3);
        DISABLE_AND_UNCHECKED = directlyGuideState4;
        DirectlyGuideState directlyGuideState5 = new DirectlyGuideState("ENABLE", 4);
        ENABLE = directlyGuideState5;
        DirectlyGuideState[] directlyGuideStateArr = {directlyGuideState, directlyGuideState2, directlyGuideState3, directlyGuideState4, directlyGuideState5};
        $VALUES = directlyGuideStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(directlyGuideStateArr);
        Companion = new Object() { // from class: X.0lRQ
        };
    }

    public static DirectlyGuideState valueOf(String str) {
        return (DirectlyGuideState) Enum.valueOf(DirectlyGuideState.class, str);
    }

    public DirectlyGuideState(String str, int i) {
    }
}
