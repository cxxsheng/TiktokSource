package com.ss.android.ugc.aweme.horizon.horizonplayer;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class PreRenderType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PreRenderType[] $VALUES;
    public static final PreRenderType FIRST_FRAME;
    public static final PreRenderType SURFACE_AVAILABLE;
    public static final PreRenderType SURFACE_VALID;
    public static final PreRenderType UNKNOWN;
    public final int type;

    public static EnumEntries<PreRenderType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static PreRenderType[] values() {
        return (PreRenderType[]) $VALUES.clone();
    }

    static {
        PreRenderType preRenderType = new PreRenderType("UNKNOWN", 0, -1);
        UNKNOWN = preRenderType;
        PreRenderType preRenderType2 = new PreRenderType("FIRST_FRAME", 1, 2);
        FIRST_FRAME = preRenderType2;
        PreRenderType preRenderType3 = new PreRenderType("SURFACE_AVAILABLE", 2, 6);
        SURFACE_AVAILABLE = preRenderType3;
        PreRenderType preRenderType4 = new PreRenderType("SURFACE_VALID", 3, 7);
        SURFACE_VALID = preRenderType4;
        PreRenderType[] preRenderTypeArr = {preRenderType, preRenderType2, preRenderType3, preRenderType4};
        $VALUES = preRenderTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(preRenderTypeArr);
    }

    public static PreRenderType valueOf(String str) {
        return (PreRenderType) Enum.valueOf(PreRenderType.class, str);
    }

    public PreRenderType(String str, int i, int i2) {
        this.type = i2;
    }
}
