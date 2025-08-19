package com.ss.android.ugc.aweme.feed.bottombtn.framework.constrant;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class BtnIconPosition {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BtnIconPosition[] $VALUES;
    public static final BtnIconPosition LEFT;
    public static final BtnIconPosition RIGHT;
    public final int value;

    public static EnumEntries<BtnIconPosition> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static BtnIconPosition[] values() {
        return (BtnIconPosition[]) $VALUES.clone();
    }

    static {
        BtnIconPosition btnIconPosition = new BtnIconPosition("LEFT", 0, 1);
        LEFT = btnIconPosition;
        BtnIconPosition btnIconPosition2 = new BtnIconPosition("RIGHT", 1, 2);
        RIGHT = btnIconPosition2;
        BtnIconPosition[] btnIconPositionArr = {btnIconPosition, btnIconPosition2};
        $VALUES = btnIconPositionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(btnIconPositionArr);
    }

    public static BtnIconPosition valueOf(String str) {
        return (BtnIconPosition) Enum.valueOf(BtnIconPosition.class, str);
    }

    public BtnIconPosition(String str, int i, int i2) {
        this.value = i2;
    }
}
