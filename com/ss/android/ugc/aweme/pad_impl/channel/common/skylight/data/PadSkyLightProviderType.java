package com.ss.android.ugc.aweme.pad_impl.channel.common.skylight.data;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class PadSkyLightProviderType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PadSkyLightProviderType[] $VALUES;
    public static final PadSkyLightProviderType LYNX_SKYLIGHT;
    public static final PadSkyLightProviderType NATIVE_SKYLIGHT;
    public final int value;

    public static EnumEntries<PadSkyLightProviderType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static PadSkyLightProviderType[] values() {
        return (PadSkyLightProviderType[]) $VALUES.clone();
    }

    static {
        PadSkyLightProviderType padSkyLightProviderType = new PadSkyLightProviderType("NATIVE_SKYLIGHT", 0, 1);
        NATIVE_SKYLIGHT = padSkyLightProviderType;
        PadSkyLightProviderType padSkyLightProviderType2 = new PadSkyLightProviderType("LYNX_SKYLIGHT", 1, 2);
        LYNX_SKYLIGHT = padSkyLightProviderType2;
        PadSkyLightProviderType[] padSkyLightProviderTypeArr = {padSkyLightProviderType, padSkyLightProviderType2};
        $VALUES = padSkyLightProviderTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(padSkyLightProviderTypeArr);
    }

    public static PadSkyLightProviderType valueOf(String str) {
        return (PadSkyLightProviderType) Enum.valueOf(PadSkyLightProviderType.class, str);
    }

    public PadSkyLightProviderType(String str, int i, int i2) {
        this.value = i2;
    }
}
