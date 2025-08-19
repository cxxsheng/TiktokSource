package com.ss.android.ugc.aweme.videoquality.watch;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class VQReportStage {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ VQReportStage[] $VALUES;
    public static final VQReportStage ENTER_EDIT;
    public static final VQReportStage ENTER_PUBLISH;
    public static final VQReportStage PUBLISH_FINISH;
    public static final VQReportStage SAVE_LOCAL;

    public static EnumEntries<VQReportStage> getEntries() {
        return $ENTRIES;
    }

    public static VQReportStage[] values() {
        return (VQReportStage[]) $VALUES.clone();
    }

    public final boolean beforeCompile() {
        if (ordinal() < PUBLISH_FINISH.ordinal()) {
            return true;
        }
        return false;
    }

    public final boolean beforeEdit() {
        if (ordinal() < ENTER_PUBLISH.ordinal()) {
            return true;
        }
        return false;
    }

    static {
        VQReportStage vQReportStage = new VQReportStage("ENTER_EDIT", 0);
        ENTER_EDIT = vQReportStage;
        VQReportStage vQReportStage2 = new VQReportStage("ENTER_PUBLISH", 1);
        ENTER_PUBLISH = vQReportStage2;
        VQReportStage vQReportStage3 = new VQReportStage("PUBLISH_FINISH", 2);
        PUBLISH_FINISH = vQReportStage3;
        VQReportStage vQReportStage4 = new VQReportStage("SAVE_LOCAL", 3);
        SAVE_LOCAL = vQReportStage4;
        VQReportStage[] vQReportStageArr = {vQReportStage, vQReportStage2, vQReportStage3, vQReportStage4};
        $VALUES = vQReportStageArr;
        $ENTRIES = EnumEntriesKt.enumEntries(vQReportStageArr);
    }

    public static VQReportStage valueOf(String str) {
        return (VQReportStage) Enum.valueOf(VQReportStage.class, str);
    }

    public VQReportStage(String str, int i) {
    }
}
