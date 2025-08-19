package com.ss.android.ugc.aweme.pad_impl.channel.game.skylight.mob;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class PadGameSLGameShowOrClick {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PadGameSLGameShowOrClick[] $VALUES;
    public static final PadGameSLGameShowOrClick MP_CLICK;
    public static final PadGameSLGameShowOrClick MP_SHOW;

    public static EnumEntries<PadGameSLGameShowOrClick> getEntries() {
        return $ENTRIES;
    }

    public static PadGameSLGameShowOrClick[] values() {
        return (PadGameSLGameShowOrClick[]) $VALUES.clone();
    }

    static {
        PadGameSLGameShowOrClick padGameSLGameShowOrClick = new PadGameSLGameShowOrClick("MP_SHOW", 0);
        MP_SHOW = padGameSLGameShowOrClick;
        PadGameSLGameShowOrClick padGameSLGameShowOrClick2 = new PadGameSLGameShowOrClick("MP_CLICK", 1);
        MP_CLICK = padGameSLGameShowOrClick2;
        PadGameSLGameShowOrClick[] padGameSLGameShowOrClickArr = {padGameSLGameShowOrClick, padGameSLGameShowOrClick2};
        $VALUES = padGameSLGameShowOrClickArr;
        $ENTRIES = EnumEntriesKt.enumEntries(padGameSLGameShowOrClickArr);
    }

    public static PadGameSLGameShowOrClick valueOf(String str) {
        return (PadGameSLGameShowOrClick) Enum.valueOf(PadGameSLGameShowOrClick.class, str);
    }

    public PadGameSLGameShowOrClick(String str, int i) {
    }
}
