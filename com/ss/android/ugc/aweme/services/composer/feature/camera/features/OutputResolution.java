package com.ss.android.ugc.aweme.services.composer.feature.camera.features;

import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class OutputResolution {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ OutputResolution[] $VALUES;
    public final int value;
    public static final OutputResolution Resolution_720P = new OutputResolution("Resolution_720P", 0, OpenOptimizeTakePhotoMaxW.OPTION_W);
    public static final OutputResolution Resolution_1080P = new OutputResolution("Resolution_1080P", 1, 1080);

    public static final /* synthetic */ OutputResolution[] $values() {
        return new OutputResolution[]{Resolution_720P, Resolution_1080P};
    }

    public static EnumEntries<OutputResolution> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static OutputResolution[] values() {
        return (OutputResolution[]) $VALUES.clone();
    }

    static {
        OutputResolution[] outputResolutionArr$values = $values();
        $VALUES = outputResolutionArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(outputResolutionArr$values);
    }

    public static OutputResolution valueOf(String str) {
        return (OutputResolution) Enum.valueOf(OutputResolution.class, str);
    }

    public OutputResolution(String str, int i, int i2) {
        this.value = i2;
    }
}
