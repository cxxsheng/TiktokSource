package com.bytedance.creativex.camerakit.camera.session;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class PreviewRatio {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PreviewRatio[] $VALUES;
    public static final PreviewRatio RATIO_1_TO_1;
    public static final PreviewRatio RATIO_3_TO_4;
    public static final PreviewRatio RATIO_9_TO_16;
    public final String description;
    public final float ratio;

    public static EnumEntries<PreviewRatio> getEntries() {
        return $ENTRIES;
    }

    public final String getDescription() {
        return this.description;
    }

    public final float getRatio() {
        return this.ratio;
    }

    public static PreviewRatio[] values() {
        return (PreviewRatio[]) $VALUES.clone();
    }

    static {
        PreviewRatio previewRatio = new PreviewRatio("RATIO_1_TO_1", 0, 1.0f, "1:1");
        RATIO_1_TO_1 = previewRatio;
        PreviewRatio previewRatio2 = new PreviewRatio("RATIO_3_TO_4", 1, 0.75f, "3:4");
        RATIO_3_TO_4 = previewRatio2;
        PreviewRatio previewRatio3 = new PreviewRatio("RATIO_9_TO_16", 2, 0.5625f, "9:16");
        RATIO_9_TO_16 = previewRatio3;
        PreviewRatio[] previewRatioArr = {previewRatio, previewRatio2, previewRatio3};
        $VALUES = previewRatioArr;
        $ENTRIES = EnumEntriesKt.enumEntries(previewRatioArr);
    }

    public static PreviewRatio valueOf(String str) {
        return (PreviewRatio) Enum.valueOf(PreviewRatio.class, str);
    }

    public PreviewRatio(String str, int i, float f, String str2) {
        this.ratio = f;
        this.description = str2;
    }
}
