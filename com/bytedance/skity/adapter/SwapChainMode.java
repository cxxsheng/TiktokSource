package com.bytedance.skity.adapter;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class SwapChainMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SwapChainMode[] $VALUES;
    public static final SwapChainMode Block;
    public static final SwapChainMode NoBlock;
    public final int value;

    public static EnumEntries<SwapChainMode> getEntries() {
        return $ENTRIES;
    }

    public final int getValue$graphics_release() {
        return this.value;
    }

    public static SwapChainMode[] values() {
        return (SwapChainMode[]) $VALUES.clone();
    }

    static {
        SwapChainMode swapChainMode = new SwapChainMode("Block", 0, 0);
        Block = swapChainMode;
        SwapChainMode swapChainMode2 = new SwapChainMode("NoBlock", 1, 1);
        NoBlock = swapChainMode2;
        SwapChainMode[] swapChainModeArr = {swapChainMode, swapChainMode2};
        $VALUES = swapChainModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(swapChainModeArr);
    }

    public static SwapChainMode valueOf(String str) {
        return (SwapChainMode) Enum.valueOf(SwapChainMode.class, str);
    }

    public SwapChainMode(String str, int i, int i2) {
        this.value = i2;
    }
}
