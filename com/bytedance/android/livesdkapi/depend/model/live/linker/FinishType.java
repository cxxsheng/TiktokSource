package com.bytedance.android.livesdkapi.depend.model.live.linker;

import X.C08H6;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class FinishType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FinishType[] $VALUES;
    public static final C08H6 Companion;
    public static final FinishType FINISH_NORMAL;
    public static final FinishType FINISH_WITH_SWITCH_SCENE;
    public static final FinishType UNKNOWN;
    public final int value;

    public static EnumEntries<FinishType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static FinishType[] values() {
        return (FinishType[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.08H6] */
    static {
        FinishType finishType = new FinishType("UNKNOWN", 0, 0);
        UNKNOWN = finishType;
        FinishType finishType2 = new FinishType("FINISH_WITH_SWITCH_SCENE", 1, 1);
        FINISH_WITH_SWITCH_SCENE = finishType2;
        FinishType finishType3 = new FinishType("FINISH_NORMAL", 2, 2);
        FINISH_NORMAL = finishType3;
        FinishType[] finishTypeArr = {finishType, finishType2, finishType3};
        $VALUES = finishTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(finishTypeArr);
        Companion = new Object() { // from class: X.08H6
        };
    }

    public static FinishType valueOf(String str) {
        return (FinishType) Enum.valueOf(FinishType.class, str);
    }

    public FinishType(String str, int i, int i2) {
        this.value = i2;
    }
}
