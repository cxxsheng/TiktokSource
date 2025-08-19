package com.ss.android.ugc.aweme.im.group.api.exp;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class JumpOrder {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ JumpOrder[] $VALUES;
    public static final JumpOrder THREAD_LAST_REMIND_TIME;
    public static final JumpOrder THREAD_ROOT_MESSAGE_INDEX;
    public final int value;

    public static EnumEntries<JumpOrder> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static JumpOrder[] values() {
        return (JumpOrder[]) $VALUES.clone();
    }

    static {
        JumpOrder jumpOrder = new JumpOrder("THREAD_ROOT_MESSAGE_INDEX", 0, 0);
        THREAD_ROOT_MESSAGE_INDEX = jumpOrder;
        JumpOrder jumpOrder2 = new JumpOrder("THREAD_LAST_REMIND_TIME", 1, 1);
        THREAD_LAST_REMIND_TIME = jumpOrder2;
        JumpOrder[] jumpOrderArr = {jumpOrder, jumpOrder2};
        $VALUES = jumpOrderArr;
        $ENTRIES = EnumEntriesKt.enumEntries(jumpOrderArr);
    }

    public static JumpOrder valueOf(String str) {
        return (JumpOrder) Enum.valueOf(JumpOrder.class, str);
    }

    public JumpOrder(String str, int i, int i2) {
        this.value = i2;
    }
}
