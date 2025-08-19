package com.ss.android.ugc.aweme.shortvideo.record;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class OpenCameraStage {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ OpenCameraStage[] $VALUES;
    public static final OpenCameraStage STAGE_CONSTRUCT;
    public static final OpenCameraStage STAGE_ON_CREATE;

    public static EnumEntries<OpenCameraStage> getEntries() {
        return $ENTRIES;
    }

    public static OpenCameraStage[] values() {
        return (OpenCameraStage[]) $VALUES.clone();
    }

    static {
        OpenCameraStage openCameraStage = new OpenCameraStage("STAGE_CONSTRUCT", 0);
        STAGE_CONSTRUCT = openCameraStage;
        OpenCameraStage openCameraStage2 = new OpenCameraStage("STAGE_ON_CREATE", 1);
        STAGE_ON_CREATE = openCameraStage2;
        OpenCameraStage[] openCameraStageArr = {openCameraStage, openCameraStage2};
        $VALUES = openCameraStageArr;
        $ENTRIES = EnumEntriesKt.enumEntries(openCameraStageArr);
    }

    public static OpenCameraStage valueOf(String str) {
        return (OpenCameraStage) Enum.valueOf(OpenCameraStage.class, str);
    }

    public OpenCameraStage(String str, int i) {
    }
}
