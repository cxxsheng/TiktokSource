package com.bytedance.android.window.shop.repository.header.utils;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class WindowHeaderStrategy {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ WindowHeaderStrategy[] $VALUES;
    public static final WindowHeaderStrategy ALWAYS_SHOWING;
    public static final WindowHeaderStrategy ONLY_SHOW_IN_FULLSCREEN;
    public static final WindowHeaderStrategy ONLY_SHOW_IN_SPLIT;
    public final int strategy;

    public static EnumEntries<WindowHeaderStrategy> getEntries() {
        return $ENTRIES;
    }

    public final int getStrategy() {
        return this.strategy;
    }

    public static WindowHeaderStrategy[] values() {
        return (WindowHeaderStrategy[]) $VALUES.clone();
    }

    static {
        WindowHeaderStrategy windowHeaderStrategy = new WindowHeaderStrategy("ONLY_SHOW_IN_FULLSCREEN", 0, 0);
        ONLY_SHOW_IN_FULLSCREEN = windowHeaderStrategy;
        WindowHeaderStrategy windowHeaderStrategy2 = new WindowHeaderStrategy("ALWAYS_SHOWING", 1, 1);
        ALWAYS_SHOWING = windowHeaderStrategy2;
        WindowHeaderStrategy windowHeaderStrategy3 = new WindowHeaderStrategy("ONLY_SHOW_IN_SPLIT", 2, 2);
        ONLY_SHOW_IN_SPLIT = windowHeaderStrategy3;
        WindowHeaderStrategy[] windowHeaderStrategyArr = {windowHeaderStrategy, windowHeaderStrategy2, windowHeaderStrategy3};
        $VALUES = windowHeaderStrategyArr;
        $ENTRIES = EnumEntriesKt.enumEntries(windowHeaderStrategyArr);
    }

    public static WindowHeaderStrategy valueOf(String str) {
        return (WindowHeaderStrategy) Enum.valueOf(WindowHeaderStrategy.class, str);
    }

    public WindowHeaderStrategy(String str, int i, int i2) {
        this.strategy = i2;
    }
}
