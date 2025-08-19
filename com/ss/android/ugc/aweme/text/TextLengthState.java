package com.ss.android.ugc.aweme.text;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class TextLengthState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TextLengthState[] $VALUES;
    public static final TextLengthState Exceed;
    public static final TextLengthState Large;
    public static final TextLengthState Normal;

    public static EnumEntries<TextLengthState> getEntries() {
        return $ENTRIES;
    }

    public static TextLengthState[] values() {
        return (TextLengthState[]) $VALUES.clone();
    }

    static {
        TextLengthState textLengthState = new TextLengthState("Normal", 0);
        Normal = textLengthState;
        TextLengthState textLengthState2 = new TextLengthState("Large", 1);
        Large = textLengthState2;
        TextLengthState textLengthState3 = new TextLengthState("Exceed", 2);
        Exceed = textLengthState3;
        TextLengthState[] textLengthStateArr = {textLengthState, textLengthState2, textLengthState3};
        $VALUES = textLengthStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(textLengthStateArr);
    }

    public static TextLengthState valueOf(String str) {
        return (TextLengthState) Enum.valueOf(TextLengthState.class, str);
    }

    public TextLengthState(String str, int i) {
    }
}
