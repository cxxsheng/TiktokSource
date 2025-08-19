package com.bytedance.gamecp.cloudgame_impl.providerv2.launch;

import X.C100Z;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes33.dex */
public final class CGPayType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CGPayType[] $VALUES;
    public static final C100Z Companion;
    public static final CGPayType RECEIVE_PAY_RESULT;
    public static final CGPayType START_PAY;
    public final int value;

    public static EnumEntries<CGPayType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static CGPayType[] values() {
        return (CGPayType[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.100Z] */
    static {
        CGPayType cGPayType = new CGPayType("START_PAY", 0, 0);
        START_PAY = cGPayType;
        CGPayType cGPayType2 = new CGPayType("RECEIVE_PAY_RESULT", 1, 1);
        RECEIVE_PAY_RESULT = cGPayType2;
        CGPayType[] cGPayTypeArr = {cGPayType, cGPayType2};
        $VALUES = cGPayTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(cGPayTypeArr);
        Companion = new Object() { // from class: X.100Z
        };
    }

    public static CGPayType valueOf(String str) {
        return (CGPayType) Enum.valueOf(CGPayType.class, str);
    }

    public CGPayType(String str, int i, int i2) {
        this.value = i2;
    }
}
