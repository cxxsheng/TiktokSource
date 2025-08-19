package com.ss.android.ugc.aweme.services.camera;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class CanvasBgMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CanvasBgMode[] $VALUES;
    public static final CanvasBgMode BRUSH = new CanvasBgMode("BRUSH", 0);
    public static final CanvasBgMode TEXT = new CanvasBgMode("TEXT", 1);

    public static final /* synthetic */ CanvasBgMode[] $values() {
        return new CanvasBgMode[]{BRUSH, TEXT};
    }

    public static EnumEntries<CanvasBgMode> getEntries() {
        return $ENTRIES;
    }

    public static CanvasBgMode[] values() {
        return (CanvasBgMode[]) $VALUES.clone();
    }

    static {
        CanvasBgMode[] canvasBgModeArr$values = $values();
        $VALUES = canvasBgModeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(canvasBgModeArr$values);
    }

    public static CanvasBgMode valueOf(String str) {
        return (CanvasBgMode) Enum.valueOf(CanvasBgMode.class, str);
    }

    public CanvasBgMode(String str, int i) {
    }
}
