package com.bytedance.kmp.livesdk.gift.platform.aio.model.containermodel;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class ComboStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ComboStatus[] $VALUES;
    public static final ComboStatus COMBO;
    public static final ComboStatus IDLE;

    public static EnumEntries<ComboStatus> getEntries() {
        return $ENTRIES;
    }

    public static ComboStatus[] values() {
        return (ComboStatus[]) $VALUES.clone();
    }

    static {
        ComboStatus comboStatus = new ComboStatus("IDLE", 0);
        IDLE = comboStatus;
        ComboStatus comboStatus2 = new ComboStatus("COMBO", 1);
        COMBO = comboStatus2;
        ComboStatus[] comboStatusArr = {comboStatus, comboStatus2};
        $VALUES = comboStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(comboStatusArr);
    }

    public static ComboStatus valueOf(String str) {
        return (ComboStatus) Enum.valueOf(ComboStatus.class, str);
    }

    public ComboStatus(String str, int i) {
    }
}
