package com.bytedance.gamecp.cloudgame_impl.hybrid;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class CGLynxContainerLifeCycle {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CGLynxContainerLifeCycle[] $VALUES;
    public static final CGLynxContainerLifeCycle ATTACH_LYNX;
    public static final CGLynxContainerLifeCycle CONTAINER_BACKPRESSED;
    public static final CGLynxContainerLifeCycle DETACH_LYNX;
    public final int value;

    public static EnumEntries<CGLynxContainerLifeCycle> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static CGLynxContainerLifeCycle[] values() {
        return (CGLynxContainerLifeCycle[]) $VALUES.clone();
    }

    static {
        CGLynxContainerLifeCycle cGLynxContainerLifeCycle = new CGLynxContainerLifeCycle("ATTACH_LYNX", 0, 0);
        ATTACH_LYNX = cGLynxContainerLifeCycle;
        CGLynxContainerLifeCycle cGLynxContainerLifeCycle2 = new CGLynxContainerLifeCycle("DETACH_LYNX", 1, 1);
        DETACH_LYNX = cGLynxContainerLifeCycle2;
        CGLynxContainerLifeCycle cGLynxContainerLifeCycle3 = new CGLynxContainerLifeCycle("CONTAINER_BACKPRESSED", 2, 2);
        CONTAINER_BACKPRESSED = cGLynxContainerLifeCycle3;
        CGLynxContainerLifeCycle[] cGLynxContainerLifeCycleArr = {cGLynxContainerLifeCycle, cGLynxContainerLifeCycle2, cGLynxContainerLifeCycle3};
        $VALUES = cGLynxContainerLifeCycleArr;
        $ENTRIES = EnumEntriesKt.enumEntries(cGLynxContainerLifeCycleArr);
    }

    public static CGLynxContainerLifeCycle valueOf(String str) {
        return (CGLynxContainerLifeCycle) Enum.valueOf(CGLynxContainerLifeCycle.class, str);
    }

    public CGLynxContainerLifeCycle(String str, int i, int i2) {
        this.value = i2;
    }
}
