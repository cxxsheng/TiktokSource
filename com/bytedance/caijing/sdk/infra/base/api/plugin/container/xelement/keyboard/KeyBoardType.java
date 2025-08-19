package com.bytedance.caijing.sdk.infra.base.api.plugin.container.xelement.keyboard;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes51.dex */
public final class KeyBoardType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ KeyBoardType[] $VALUES;
    public final String type;
    public static final KeyBoardType NUM = new KeyBoardType("NUM", 0, "number");
    public static final KeyBoardType AMOUNT = new KeyBoardType("AMOUNT", 1, "amount");

    public static final /* synthetic */ KeyBoardType[] $values() {
        return new KeyBoardType[]{NUM, AMOUNT};
    }

    public static EnumEntries<KeyBoardType> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }

    public static KeyBoardType[] values() {
        return (KeyBoardType[]) $VALUES.clone();
    }

    static {
        KeyBoardType[] keyBoardTypeArr$values = $values();
        $VALUES = keyBoardTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(keyBoardTypeArr$values);
    }

    public static KeyBoardType valueOf(String str) {
        return (KeyBoardType) Enum.valueOf(KeyBoardType.class, str);
    }

    public KeyBoardType(String str, int i, String str2) {
        this.type = str2;
    }
}
