package com.bytedance.common.ultra.danmaku.empty;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class EError {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EError[] $VALUES;
    public final int level;
    public static final EError VSYNC = new EError("VSYNC", 0, 1);
    public static final EError DATA_SOURCE = new EError("DATA_SOURCE", 1, 2);
    public static final EError EVENT = new EError("EVENT", 2, 4);
    public static final EError INIT = new EError("INIT", 3, 8);

    public static final /* synthetic */ EError[] $values() {
        return new EError[]{VSYNC, DATA_SOURCE, EVENT, INIT};
    }

    public static EnumEntries<EError> getEntries() {
        return $ENTRIES;
    }

    public final int getLevel() {
        return this.level;
    }

    public static EError[] values() {
        return (EError[]) $VALUES.clone();
    }

    static {
        EError[] eErrorArr$values = $values();
        $VALUES = eErrorArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(eErrorArr$values);
    }

    public static EError valueOf(String str) {
        return (EError) Enum.valueOf(EError.class, str);
    }

    public EError(String str, int i, int i2) {
        this.level = i2;
    }
}
