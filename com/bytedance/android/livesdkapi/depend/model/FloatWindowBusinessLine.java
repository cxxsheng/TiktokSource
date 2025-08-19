package com.bytedance.android.livesdkapi.depend.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes16.dex */
public final class FloatWindowBusinessLine {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FloatWindowBusinessLine[] $VALUES;
    public final String value;
    public static final FloatWindowBusinessLine Ecom = new FloatWindowBusinessLine("Ecom", 0, "ecom");
    public static final FloatWindowBusinessLine Game = new FloatWindowBusinessLine("Game", 1, "game");
    public static final FloatWindowBusinessLine Life = new FloatWindowBusinessLine("Life", 2, "life");
    public static final FloatWindowBusinessLine Applet = new FloatWindowBusinessLine("Applet", 3, "applet");
    public static final FloatWindowBusinessLine MoreAnchor = new FloatWindowBusinessLine("MoreAnchor", 4, "MoreAnchor");
    public static final FloatWindowBusinessLine PaidLive = new FloatWindowBusinessLine("PaidLive", 5, "Paidlive");
    public static final FloatWindowBusinessLine Windmill = new FloatWindowBusinessLine("Windmill", 6, "Windmill");

    public static final /* synthetic */ FloatWindowBusinessLine[] $values() {
        return new FloatWindowBusinessLine[]{Ecom, Game, Life, Applet, MoreAnchor, PaidLive, Windmill};
    }

    public static EnumEntries<FloatWindowBusinessLine> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static FloatWindowBusinessLine[] values() {
        return (FloatWindowBusinessLine[]) $VALUES.clone();
    }

    static {
        FloatWindowBusinessLine[] floatWindowBusinessLineArr$values = $values();
        $VALUES = floatWindowBusinessLineArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(floatWindowBusinessLineArr$values);
    }

    public static FloatWindowBusinessLine valueOf(String str) {
        return (FloatWindowBusinessLine) Enum.valueOf(FloatWindowBusinessLine.class, str);
    }

    public FloatWindowBusinessLine(String str, int i, String str2) {
        this.value = str2;
    }
}
