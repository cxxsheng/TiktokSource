package com.ss.android.ugc.gamora.editor.effectsticker.mob;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class OptionEventType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ OptionEventType[] $VALUES;
    public static final OptionEventType CANCEL;
    public static final OptionEventType FAILED;
    public static final OptionEventType START;
    public static final OptionEventType SUCCESS;
    public final String value;

    public static EnumEntries<OptionEventType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static OptionEventType[] values() {
        return (OptionEventType[]) $VALUES.clone();
    }

    static {
        OptionEventType optionEventType = new OptionEventType("START", 0, "start");
        START = optionEventType;
        OptionEventType optionEventType2 = new OptionEventType("SUCCESS", 1, "success");
        SUCCESS = optionEventType2;
        OptionEventType optionEventType3 = new OptionEventType("FAILED", 2, "failed");
        FAILED = optionEventType3;
        OptionEventType optionEventType4 = new OptionEventType("CANCEL", 3, "cancel");
        CANCEL = optionEventType4;
        OptionEventType[] optionEventTypeArr = {optionEventType, optionEventType2, optionEventType3, optionEventType4};
        $VALUES = optionEventTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(optionEventTypeArr);
    }

    public static OptionEventType valueOf(String str) {
        return (OptionEventType) Enum.valueOf(OptionEventType.class, str);
    }

    public OptionEventType(String str, int i, String str2) {
        this.value = str2;
    }
}
