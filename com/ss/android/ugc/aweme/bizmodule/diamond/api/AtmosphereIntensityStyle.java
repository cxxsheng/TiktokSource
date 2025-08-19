package com.ss.android.ugc.aweme.bizmodule.diamond.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class AtmosphereIntensityStyle {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AtmosphereIntensityStyle[] $VALUES;
    public static final AtmosphereIntensityStyle STRONG_ATMOSPHERE;
    public static final AtmosphereIntensityStyle WEAK_ATMOSPHERE;
    public final int value;

    public static EnumEntries<AtmosphereIntensityStyle> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static AtmosphereIntensityStyle[] values() {
        return (AtmosphereIntensityStyle[]) $VALUES.clone();
    }

    static {
        AtmosphereIntensityStyle atmosphereIntensityStyle = new AtmosphereIntensityStyle("WEAK_ATMOSPHERE", 0, 0);
        WEAK_ATMOSPHERE = atmosphereIntensityStyle;
        AtmosphereIntensityStyle atmosphereIntensityStyle2 = new AtmosphereIntensityStyle("STRONG_ATMOSPHERE", 1, 1);
        STRONG_ATMOSPHERE = atmosphereIntensityStyle2;
        AtmosphereIntensityStyle[] atmosphereIntensityStyleArr = {atmosphereIntensityStyle, atmosphereIntensityStyle2};
        $VALUES = atmosphereIntensityStyleArr;
        $ENTRIES = EnumEntriesKt.enumEntries(atmosphereIntensityStyleArr);
    }

    public static AtmosphereIntensityStyle valueOf(String str) {
        return (AtmosphereIntensityStyle) Enum.valueOf(AtmosphereIntensityStyle.class, str);
    }

    public AtmosphereIntensityStyle(String str, int i, int i2) {
        this.value = i2;
    }
}
