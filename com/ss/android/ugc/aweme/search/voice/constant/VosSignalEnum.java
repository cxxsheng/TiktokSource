package com.ss.android.ugc.aweme.search.voice.constant;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes20.dex */
public final class VosSignalEnum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ VosSignalEnum[] $VALUES;
    public static final VosSignalEnum AVAILABLE_INPUT;
    public static final VosSignalEnum CLEAR;
    public static final VosSignalEnum CLICK_ENTRANCE;
    public static final VosSignalEnum CLICK_RESUME;
    public static final VosSignalEnum CLICK_RETRY;
    public static final VosSignalEnum CLOSE_PANEL;
    public static final VosSignalEnum DRAW_COMPLETION;
    public static final VosSignalEnum FIRST_VOICE_SEND;
    public static final VosSignalEnum INPUT_HINT;
    public static final VosSignalEnum INPUT_TIMEOUT;
    public static final VosSignalEnum MOVE_INSIDE;
    public static final VosSignalEnum MOVE_OUTSIDE;
    public static final VosSignalEnum NETWORK_FAIL;
    public static final VosSignalEnum NETWORK_NOT_AVAILABLE;
    public static final VosSignalEnum NOT_FOCUSABLE;
    public static final VosSignalEnum NULL_INPUT;
    public static final VosSignalEnum OPEN_PANEL;
    public static final VosSignalEnum PERMISSION_ALLOWED;
    public static final VosSignalEnum PERMISSION_DENIED;
    public static final VosSignalEnum READY;
    public static final VosSignalEnum RECOGNITION_COMPLETION;
    public static final VosSignalEnum RETRY_SUCCESS;
    public static final VosSignalEnum SILENCE_TIMEOUT;
    public static final VosSignalEnum SOFT_COMPLETION;
    public static final VosSignalEnum TOUCH_CANCEL;
    public static final VosSignalEnum TOUCH_DOWN;
    public static final VosSignalEnum TOUCH_FINISH;
    public static final VosSignalEnum TOUCH_UP;

    public static EnumEntries<VosSignalEnum> getEntries() {
        return $ENTRIES;
    }

    public static VosSignalEnum[] values() {
        return (VosSignalEnum[]) $VALUES.clone();
    }

    static {
        VosSignalEnum vosSignalEnum = new VosSignalEnum("TOUCH_DOWN", 0);
        TOUCH_DOWN = vosSignalEnum;
        VosSignalEnum vosSignalEnum2 = new VosSignalEnum("TOUCH_UP", 1);
        TOUCH_UP = vosSignalEnum2;
        VosSignalEnum vosSignalEnum3 = new VosSignalEnum("MOVE_INSIDE", 2);
        MOVE_INSIDE = vosSignalEnum3;
        VosSignalEnum vosSignalEnum4 = new VosSignalEnum("MOVE_OUTSIDE", 3);
        MOVE_OUTSIDE = vosSignalEnum4;
        VosSignalEnum vosSignalEnum5 = new VosSignalEnum("TOUCH_CANCEL", 4);
        TOUCH_CANCEL = vosSignalEnum5;
        VosSignalEnum vosSignalEnum6 = new VosSignalEnum("TOUCH_FINISH", 5);
        TOUCH_FINISH = vosSignalEnum6;
        VosSignalEnum vosSignalEnum7 = new VosSignalEnum("CLICK_RESUME", 6);
        CLICK_RESUME = vosSignalEnum7;
        VosSignalEnum vosSignalEnum8 = new VosSignalEnum("CLICK_RETRY", 7);
        CLICK_RETRY = vosSignalEnum8;
        VosSignalEnum vosSignalEnum9 = new VosSignalEnum("CLICK_ENTRANCE", 8);
        CLICK_ENTRANCE = vosSignalEnum9;
        VosSignalEnum vosSignalEnum10 = new VosSignalEnum("OPEN_PANEL", 9);
        OPEN_PANEL = vosSignalEnum10;
        VosSignalEnum vosSignalEnum11 = new VosSignalEnum("CLOSE_PANEL", 10);
        CLOSE_PANEL = vosSignalEnum11;
        VosSignalEnum vosSignalEnum12 = new VosSignalEnum("CLEAR", 11);
        CLEAR = vosSignalEnum12;
        VosSignalEnum vosSignalEnum13 = new VosSignalEnum("READY", 12);
        READY = vosSignalEnum13;
        VosSignalEnum vosSignalEnum14 = new VosSignalEnum("AVAILABLE_INPUT", 13);
        AVAILABLE_INPUT = vosSignalEnum14;
        VosSignalEnum vosSignalEnum15 = new VosSignalEnum("NULL_INPUT", 14);
        NULL_INPUT = vosSignalEnum15;
        VosSignalEnum vosSignalEnum16 = new VosSignalEnum("SOFT_COMPLETION", 15);
        SOFT_COMPLETION = vosSignalEnum16;
        VosSignalEnum vosSignalEnum17 = new VosSignalEnum("RECOGNITION_COMPLETION", 16);
        RECOGNITION_COMPLETION = vosSignalEnum17;
        VosSignalEnum vosSignalEnum18 = new VosSignalEnum("DRAW_COMPLETION", 17);
        DRAW_COMPLETION = vosSignalEnum18;
        VosSignalEnum vosSignalEnum19 = new VosSignalEnum("NOT_FOCUSABLE", 18);
        NOT_FOCUSABLE = vosSignalEnum19;
        VosSignalEnum vosSignalEnum20 = new VosSignalEnum("SILENCE_TIMEOUT", 19);
        SILENCE_TIMEOUT = vosSignalEnum20;
        VosSignalEnum vosSignalEnum21 = new VosSignalEnum("INPUT_HINT", 20);
        INPUT_HINT = vosSignalEnum21;
        VosSignalEnum vosSignalEnum22 = new VosSignalEnum("INPUT_TIMEOUT", 21);
        INPUT_TIMEOUT = vosSignalEnum22;
        VosSignalEnum vosSignalEnum23 = new VosSignalEnum("NETWORK_FAIL", 22);
        NETWORK_FAIL = vosSignalEnum23;
        VosSignalEnum vosSignalEnum24 = new VosSignalEnum("NETWORK_NOT_AVAILABLE", 23);
        NETWORK_NOT_AVAILABLE = vosSignalEnum24;
        VosSignalEnum vosSignalEnum25 = new VosSignalEnum("RETRY_SUCCESS", 24);
        RETRY_SUCCESS = vosSignalEnum25;
        VosSignalEnum vosSignalEnum26 = new VosSignalEnum("PERMISSION_ALLOWED", 25);
        PERMISSION_ALLOWED = vosSignalEnum26;
        VosSignalEnum vosSignalEnum27 = new VosSignalEnum("PERMISSION_DENIED", 26);
        PERMISSION_DENIED = vosSignalEnum27;
        VosSignalEnum vosSignalEnum28 = new VosSignalEnum("FIRST_VOICE_SEND", 27);
        FIRST_VOICE_SEND = vosSignalEnum28;
        VosSignalEnum[] vosSignalEnumArr = {vosSignalEnum, vosSignalEnum2, vosSignalEnum3, vosSignalEnum4, vosSignalEnum5, vosSignalEnum6, vosSignalEnum7, vosSignalEnum8, vosSignalEnum9, vosSignalEnum10, vosSignalEnum11, vosSignalEnum12, vosSignalEnum13, vosSignalEnum14, vosSignalEnum15, vosSignalEnum16, vosSignalEnum17, vosSignalEnum18, vosSignalEnum19, vosSignalEnum20, vosSignalEnum21, vosSignalEnum22, vosSignalEnum23, vosSignalEnum24, vosSignalEnum25, vosSignalEnum26, vosSignalEnum27, vosSignalEnum28};
        $VALUES = vosSignalEnumArr;
        $ENTRIES = EnumEntriesKt.enumEntries(vosSignalEnumArr);
    }

    public static VosSignalEnum valueOf(String str) {
        return (VosSignalEnum) Enum.valueOf(VosSignalEnum.class, str);
    }

    public VosSignalEnum(String str, int i) {
    }
}
