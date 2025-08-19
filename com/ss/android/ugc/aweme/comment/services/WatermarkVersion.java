package com.ss.android.ugc.aweme.comment.services;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class WatermarkVersion {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ WatermarkVersion[] $VALUES;
    public static final WatermarkVersion smooth_watermark = new WatermarkVersion("smooth_watermark", 0);
    public static final WatermarkVersion texture_watermark = new WatermarkVersion("texture_watermark", 1);

    public static final /* synthetic */ WatermarkVersion[] $values() {
        return new WatermarkVersion[]{smooth_watermark, texture_watermark};
    }

    public static EnumEntries<WatermarkVersion> getEntries() {
        return $ENTRIES;
    }

    public static WatermarkVersion[] values() {
        return (WatermarkVersion[]) $VALUES.clone();
    }

    static {
        WatermarkVersion[] watermarkVersionArr$values = $values();
        $VALUES = watermarkVersionArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(watermarkVersionArr$values);
    }

    public static WatermarkVersion valueOf(String str) {
        return (WatermarkVersion) Enum.valueOf(WatermarkVersion.class, str);
    }

    public WatermarkVersion(String str, int i) {
    }
}
