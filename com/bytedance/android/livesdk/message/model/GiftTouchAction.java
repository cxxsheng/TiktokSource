package com.bytedance.android.livesdk.message.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class GiftTouchAction {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GiftTouchAction[] $VALUES;
    public static final GiftTouchAction Display;
    public static final GiftTouchAction Hide;
    public static final GiftTouchAction UnusedTouch;
    public final int value;

    public static EnumEntries<GiftTouchAction> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static GiftTouchAction[] values() {
        return (GiftTouchAction[]) $VALUES.clone();
    }

    static {
        GiftTouchAction giftTouchAction = new GiftTouchAction("UnusedTouch", 0, 0);
        UnusedTouch = giftTouchAction;
        GiftTouchAction giftTouchAction2 = new GiftTouchAction("Display", 1, 1);
        Display = giftTouchAction2;
        GiftTouchAction giftTouchAction3 = new GiftTouchAction("Hide", 2, 2);
        Hide = giftTouchAction3;
        GiftTouchAction[] giftTouchActionArr = {giftTouchAction, giftTouchAction2, giftTouchAction3};
        $VALUES = giftTouchActionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(giftTouchActionArr);
    }

    public static GiftTouchAction valueOf(String str) {
        return (GiftTouchAction) Enum.valueOf(GiftTouchAction.class, str);
    }

    public GiftTouchAction(String str, int i, int i2) {
        this.value = i2;
    }
}
