package com.ss.android.ugc.aweme.feed.pad.framework;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class VerticalScale {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ VerticalScale[] $VALUES;
    public static final VerticalScale HUGE;
    public static final VerticalScale LARGE;
    public static final VerticalScale NORMAL;
    public static final VerticalScale SMALL;
    public final float scale;

    public static EnumEntries<VerticalScale> getEntries() {
        return $ENTRIES;
    }

    public final float getScale() {
        return this.scale;
    }

    public static VerticalScale[] values() {
        return (VerticalScale[]) $VALUES.clone();
    }

    static {
        VerticalScale verticalScale = new VerticalScale("SMALL", 0, 0.85f);
        SMALL = verticalScale;
        VerticalScale verticalScale2 = new VerticalScale("NORMAL", 1, 1.0f);
        NORMAL = verticalScale2;
        VerticalScale verticalScale3 = new VerticalScale("LARGE", 2, 1.2f);
        LARGE = verticalScale3;
        VerticalScale verticalScale4 = new VerticalScale("HUGE", 3, 1.3f);
        HUGE = verticalScale4;
        VerticalScale[] verticalScaleArr = {verticalScale, verticalScale2, verticalScale3, verticalScale4};
        $VALUES = verticalScaleArr;
        $ENTRIES = EnumEntriesKt.enumEntries(verticalScaleArr);
    }

    public static VerticalScale valueOf(String str) {
        return (VerticalScale) Enum.valueOf(VerticalScale.class, str);
    }

    public VerticalScale(String str, int i, float f) {
        this.scale = f;
    }
}
