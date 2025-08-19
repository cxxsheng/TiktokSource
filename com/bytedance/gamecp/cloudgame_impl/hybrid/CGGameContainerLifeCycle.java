package com.bytedance.gamecp.cloudgame_impl.hybrid;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes35.dex */
public final class CGGameContainerLifeCycle {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CGGameContainerLifeCycle[] $VALUES;
    public static final CGGameContainerLifeCycle CONTAINER_BACK_PRESSED;
    public static final CGGameContainerLifeCycle CONTAINER_CREATE;
    public static final CGGameContainerLifeCycle CONTAINER_DESTROY;
    public static final CGGameContainerLifeCycle CONTAINER_DID_APPEAR;
    public static final CGGameContainerLifeCycle CONTAINER_DID_DISAPPEAR;
    public final int value;

    public static EnumEntries<CGGameContainerLifeCycle> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static CGGameContainerLifeCycle[] values() {
        return (CGGameContainerLifeCycle[]) $VALUES.clone();
    }

    static {
        CGGameContainerLifeCycle cGGameContainerLifeCycle = new CGGameContainerLifeCycle("CONTAINER_DID_APPEAR", 0, 0);
        CONTAINER_DID_APPEAR = cGGameContainerLifeCycle;
        CGGameContainerLifeCycle cGGameContainerLifeCycle2 = new CGGameContainerLifeCycle("CONTAINER_DID_DISAPPEAR", 1, 1);
        CONTAINER_DID_DISAPPEAR = cGGameContainerLifeCycle2;
        CGGameContainerLifeCycle cGGameContainerLifeCycle3 = new CGGameContainerLifeCycle("CONTAINER_BACK_PRESSED", 2, 2);
        CONTAINER_BACK_PRESSED = cGGameContainerLifeCycle3;
        CGGameContainerLifeCycle cGGameContainerLifeCycle4 = new CGGameContainerLifeCycle("CONTAINER_CREATE", 3, 3);
        CONTAINER_CREATE = cGGameContainerLifeCycle4;
        CGGameContainerLifeCycle cGGameContainerLifeCycle5 = new CGGameContainerLifeCycle("CONTAINER_DESTROY", 4, 4);
        CONTAINER_DESTROY = cGGameContainerLifeCycle5;
        CGGameContainerLifeCycle[] cGGameContainerLifeCycleArr = {cGGameContainerLifeCycle, cGGameContainerLifeCycle2, cGGameContainerLifeCycle3, cGGameContainerLifeCycle4, cGGameContainerLifeCycle5};
        $VALUES = cGGameContainerLifeCycleArr;
        $ENTRIES = EnumEntriesKt.enumEntries(cGGameContainerLifeCycleArr);
    }

    public static CGGameContainerLifeCycle valueOf(String str) {
        return (CGGameContainerLifeCycle) Enum.valueOf(CGGameContainerLifeCycle.class, str);
    }

    public CGGameContainerLifeCycle(String str, int i, int i2) {
        this.value = i2;
    }
}
