package com.bytedance.creativex.camerakit.camera.bytebench;

import X.C705710RfS;
import X.InterfaceC1377400lq3;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class PreviewRatioFactor implements InterfaceC1377400lq3 {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PreviewRatioFactor[] $VALUES;
    public static final PreviewRatioFactor RATIO_1_1;
    public static final PreviewRatioFactor RATIO_3_4;
    public static final PreviewRatioFactor RATIO_9_16;
    public final String desc;

    public static EnumEntries<PreviewRatioFactor> getEntries() {
        return $ENTRIES;
    }

    @Override // X.InterfaceC1377400lq3
    public String getBtcUniqueId() {
        return "preview_ratio";
    }

    public final String getDesc() {
        return this.desc;
    }

    @Override // X.InterfaceC1377400lq3
    public DynamicFactorType getType() {
        return DynamicFactorType.FLOAT;
    }

    public static PreviewRatioFactor[] values() {
        return (PreviewRatioFactor[]) $VALUES.clone();
    }

    @Override // X.InterfaceC1377400lq3
    public Object getBtcValue() {
        int i = C705710RfS.LIZ[ordinal()];
        int i2 = 1;
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    i2 = 2;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            }
        } else {
            i2 = 0;
        }
        return Integer.valueOf(i2);
    }

    static {
        PreviewRatioFactor previewRatioFactor = new PreviewRatioFactor("RATIO_9_16", 0, "9:16");
        RATIO_9_16 = previewRatioFactor;
        PreviewRatioFactor previewRatioFactor2 = new PreviewRatioFactor("RATIO_1_1", 1, "1:1");
        RATIO_1_1 = previewRatioFactor2;
        PreviewRatioFactor previewRatioFactor3 = new PreviewRatioFactor("RATIO_3_4", 2, "3:4");
        RATIO_3_4 = previewRatioFactor3;
        PreviewRatioFactor[] previewRatioFactorArr = {previewRatioFactor, previewRatioFactor2, previewRatioFactor3};
        $VALUES = previewRatioFactorArr;
        $ENTRIES = EnumEntriesKt.enumEntries(previewRatioFactorArr);
    }

    public static PreviewRatioFactor valueOf(String str) {
        return (PreviewRatioFactor) Enum.valueOf(PreviewRatioFactor.class, str);
    }

    public PreviewRatioFactor(String str, int i, String str2) {
        this.desc = str2;
    }
}
