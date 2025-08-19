package com.bytedance.locallife.aweme.groupon.basicmodule.task.constants;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class ThreadMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ThreadMode[] $VALUES;
    public static final ThreadMode BACKGROUND;
    public static final ThreadMode MAIN;
    public final int mode;

    public static EnumEntries<ThreadMode> getEntries() {
        return $ENTRIES;
    }

    public final int getMode() {
        return this.mode;
    }

    public static ThreadMode[] values() {
        return (ThreadMode[]) $VALUES.clone();
    }

    static {
        ThreadMode threadMode = new ThreadMode("MAIN", 0, 0);
        MAIN = threadMode;
        ThreadMode threadMode2 = new ThreadMode("BACKGROUND", 1, 1);
        BACKGROUND = threadMode2;
        ThreadMode[] threadModeArr = {threadMode, threadMode2};
        $VALUES = threadModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(threadModeArr);
    }

    public static ThreadMode valueOf(String str) {
        return (ThreadMode) Enum.valueOf(ThreadMode.class, str);
    }

    public ThreadMode(String str, int i, int i2) {
        this.mode = i2;
    }
}
