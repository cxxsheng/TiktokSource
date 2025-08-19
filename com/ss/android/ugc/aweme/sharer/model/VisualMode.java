package com.ss.android.ugc.aweme.sharer.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes18.dex */
public final class VisualMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ VisualMode[] $VALUES;
    public static final VisualMode initial;
    public static final VisualMode light;
    public static final VisualMode night;
    public int key;
    public String suffix;

    public static EnumEntries<VisualMode> getEntries() {
        return $ENTRIES;
    }

    public final int getKey() {
        return this.key;
    }

    public final String getSuffix() {
        return this.suffix;
    }

    public static VisualMode[] values() {
        return (VisualMode[]) $VALUES.clone();
    }

    static {
        VisualMode visualMode = new VisualMode("light", 0, 1, "_light");
        light = visualMode;
        VisualMode visualMode2 = new VisualMode("night", 1, 2, "_dark");
        night = visualMode2;
        VisualMode visualMode3 = new VisualMode("initial", 2, 0, "_dark");
        initial = visualMode3;
        VisualMode[] visualModeArr = {visualMode, visualMode2, visualMode3};
        $VALUES = visualModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(visualModeArr);
    }

    public final void setKey(int i) {
        this.key = i;
    }

    public final void setSuffix(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.suffix = str;
    }

    public static VisualMode valueOf(String str) {
        return (VisualMode) Enum.valueOf(VisualMode.class, str);
    }

    public VisualMode(String str, int i, int i2, String str2) {
        this.key = i2;
        this.suffix = str2;
    }
}
