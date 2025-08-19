package com.ss.android.ugc.aweme.commercialize.button.newbuttonlabel.controllers;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes33.dex */
public final class ButtonControllerPriority {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ButtonControllerPriority[] $VALUES;
    public static final ButtonControllerPriority AFTER_SECONDS_CHANGE_PRIORITY;
    public static final ButtonControllerPriority IMAGE_BUTTON_SHOW_PRIORITY;
    public static final ButtonControllerPriority PTY_CHANGE_SHOW_SECONDS_PRIORITY;
    public static final ButtonControllerPriority SLIDE_BACK_CHANGE_SHOW_SECONDS_PRIORITY;
    public static final ButtonControllerPriority VIDEO_BUTTON_SHOW_PRIORITY;
    public final int value;

    public static EnumEntries<ButtonControllerPriority> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static ButtonControllerPriority[] values() {
        return (ButtonControllerPriority[]) $VALUES.clone();
    }

    static {
        ButtonControllerPriority buttonControllerPriority = new ButtonControllerPriority("IMAGE_BUTTON_SHOW_PRIORITY", 0, 0);
        IMAGE_BUTTON_SHOW_PRIORITY = buttonControllerPriority;
        ButtonControllerPriority buttonControllerPriority2 = new ButtonControllerPriority("VIDEO_BUTTON_SHOW_PRIORITY", 1, 1);
        VIDEO_BUTTON_SHOW_PRIORITY = buttonControllerPriority2;
        ButtonControllerPriority buttonControllerPriority3 = new ButtonControllerPriority("PTY_CHANGE_SHOW_SECONDS_PRIORITY", 2, 2);
        PTY_CHANGE_SHOW_SECONDS_PRIORITY = buttonControllerPriority3;
        ButtonControllerPriority buttonControllerPriority4 = new ButtonControllerPriority("SLIDE_BACK_CHANGE_SHOW_SECONDS_PRIORITY", 3, 3);
        SLIDE_BACK_CHANGE_SHOW_SECONDS_PRIORITY = buttonControllerPriority4;
        ButtonControllerPriority buttonControllerPriority5 = new ButtonControllerPriority("AFTER_SECONDS_CHANGE_PRIORITY", 4, 100);
        AFTER_SECONDS_CHANGE_PRIORITY = buttonControllerPriority5;
        ButtonControllerPriority[] buttonControllerPriorityArr = {buttonControllerPriority, buttonControllerPriority2, buttonControllerPriority3, buttonControllerPriority4, buttonControllerPriority5};
        $VALUES = buttonControllerPriorityArr;
        $ENTRIES = EnumEntriesKt.enumEntries(buttonControllerPriorityArr);
    }

    public static ButtonControllerPriority valueOf(String str) {
        return (ButtonControllerPriority) Enum.valueOf(ButtonControllerPriority.class, str);
    }

    public ButtonControllerPriority(String str, int i, int i2) {
        this.value = i2;
    }
}
