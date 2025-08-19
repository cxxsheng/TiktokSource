package com.ss.android.ugc.gamora.editor.effectsticker.mob;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class ApplyEndStage {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ApplyEndStage[] $VALUES;
    public static final ApplyEndStage APPLY;
    public static final ApplyEndStage DOWNLOAD;
    public static final ApplyEndStage OTHERS;
    public static final ApplyEndStage SUCCESS;
    public final String value;

    public static EnumEntries<ApplyEndStage> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static ApplyEndStage[] values() {
        return (ApplyEndStage[]) $VALUES.clone();
    }

    static {
        ApplyEndStage applyEndStage = new ApplyEndStage("SUCCESS", 0, "success");
        SUCCESS = applyEndStage;
        ApplyEndStage applyEndStage2 = new ApplyEndStage("DOWNLOAD", 1, "stage_resource_download");
        DOWNLOAD = applyEndStage2;
        ApplyEndStage applyEndStage3 = new ApplyEndStage("APPLY", 2, "stage_resource_apply");
        APPLY = applyEndStage3;
        ApplyEndStage applyEndStage4 = new ApplyEndStage("OTHERS", 3, "stage_others");
        OTHERS = applyEndStage4;
        ApplyEndStage[] applyEndStageArr = {applyEndStage, applyEndStage2, applyEndStage3, applyEndStage4};
        $VALUES = applyEndStageArr;
        $ENTRIES = EnumEntriesKt.enumEntries(applyEndStageArr);
    }

    public static ApplyEndStage valueOf(String str) {
        return (ApplyEndStage) Enum.valueOf(ApplyEndStage.class, str);
    }

    public ApplyEndStage(String str, int i, String str2) {
        this.value = str2;
    }
}
