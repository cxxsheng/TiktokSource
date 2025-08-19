package com.ss.android.ugc.aweme.comment.keyboard.refactor.groupchat.mention2group;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes18.dex */
public final class ButtonState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ButtonState[] $VALUES;
    public static final ButtonState CREATE_GROUP;
    public static final ButtonState HIDE;
    public static final ButtonState SHARE_GROUP;
    public final int value;

    public static EnumEntries<ButtonState> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static ButtonState[] values() {
        return (ButtonState[]) $VALUES.clone();
    }

    static {
        ButtonState buttonState = new ButtonState("HIDE", 0, 0);
        HIDE = buttonState;
        ButtonState buttonState2 = new ButtonState("CREATE_GROUP", 1, 1);
        CREATE_GROUP = buttonState2;
        ButtonState buttonState3 = new ButtonState("SHARE_GROUP", 2, 2);
        SHARE_GROUP = buttonState3;
        ButtonState[] buttonStateArr = {buttonState, buttonState2, buttonState3};
        $VALUES = buttonStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(buttonStateArr);
    }

    public static ButtonState valueOf(String str) {
        return (ButtonState) Enum.valueOf(ButtonState.class, str);
    }

    public ButtonState(String str, int i, int i2) {
        this.value = i2;
    }
}
