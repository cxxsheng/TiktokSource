package com.bytedance.gamecp.cloudgame_impl.hybrid;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes35.dex */
public final class CGXplayLifeCycle {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CGXplayLifeCycle[] $VALUES;
    public static final CGXplayLifeCycle CREATE;
    public static final CGXplayLifeCycle DESTROY;
    public static final CGXplayLifeCycle ENGINE_INIT;
    public static final CGXplayLifeCycle FIRST_FRAME;
    public static final CGXplayLifeCycle INIT;
    public final int value;

    public static EnumEntries<CGXplayLifeCycle> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static CGXplayLifeCycle[] values() {
        return (CGXplayLifeCycle[]) $VALUES.clone();
    }

    static {
        CGXplayLifeCycle cGXplayLifeCycle = new CGXplayLifeCycle("CREATE", 0, 0);
        CREATE = cGXplayLifeCycle;
        CGXplayLifeCycle cGXplayLifeCycle2 = new CGXplayLifeCycle("INIT", 1, 1);
        INIT = cGXplayLifeCycle2;
        CGXplayLifeCycle cGXplayLifeCycle3 = new CGXplayLifeCycle("ENGINE_INIT", 2, 2);
        ENGINE_INIT = cGXplayLifeCycle3;
        CGXplayLifeCycle cGXplayLifeCycle4 = new CGXplayLifeCycle("FIRST_FRAME", 3, 3);
        FIRST_FRAME = cGXplayLifeCycle4;
        CGXplayLifeCycle cGXplayLifeCycle5 = new CGXplayLifeCycle("DESTROY", 4, 4);
        DESTROY = cGXplayLifeCycle5;
        CGXplayLifeCycle[] cGXplayLifeCycleArr = {cGXplayLifeCycle, cGXplayLifeCycle2, cGXplayLifeCycle3, cGXplayLifeCycle4, cGXplayLifeCycle5};
        $VALUES = cGXplayLifeCycleArr;
        $ENTRIES = EnumEntriesKt.enumEntries(cGXplayLifeCycleArr);
    }

    public static CGXplayLifeCycle valueOf(String str) {
        return (CGXplayLifeCycle) Enum.valueOf(CGXplayLifeCycle.class, str);
    }

    public CGXplayLifeCycle(String str, int i, int i2) {
        this.value = i2;
    }
}
