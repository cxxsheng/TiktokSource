package com.ss.android.ugc.aweme.note;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class TemplateStage {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TemplateStage[] $VALUES;
    public static final TemplateStage APPLY_FINISH;
    public static final TemplateStage CANCEL;
    public static final TemplateStage CHOOSE;
    public static final TemplateStage DOWNLOAD_TEMPLATE_FINISH;
    public static final TemplateStage LOAD_COVER_FINISH;
    public static final TemplateStage PREPROCESS_FINISH;
    public static final TemplateStage START_APPLY;
    public static final TemplateStage START_DOWNLOAD_TEMPLATE;
    public static final TemplateStage START_LOAD_COVER;
    public static final TemplateStage START_PREPROCESS;

    public static EnumEntries<TemplateStage> getEntries() {
        return $ENTRIES;
    }

    public static TemplateStage[] values() {
        return (TemplateStage[]) $VALUES.clone();
    }

    static {
        TemplateStage templateStage = new TemplateStage("START_LOAD_COVER", 0);
        START_LOAD_COVER = templateStage;
        TemplateStage templateStage2 = new TemplateStage("LOAD_COVER_FINISH", 1);
        LOAD_COVER_FINISH = templateStage2;
        TemplateStage templateStage3 = new TemplateStage("START_DOWNLOAD_TEMPLATE", 2);
        START_DOWNLOAD_TEMPLATE = templateStage3;
        TemplateStage templateStage4 = new TemplateStage("DOWNLOAD_TEMPLATE_FINISH", 3);
        DOWNLOAD_TEMPLATE_FINISH = templateStage4;
        TemplateStage templateStage5 = new TemplateStage("START_PREPROCESS", 4);
        START_PREPROCESS = templateStage5;
        TemplateStage templateStage6 = new TemplateStage("PREPROCESS_FINISH", 5);
        PREPROCESS_FINISH = templateStage6;
        TemplateStage templateStage7 = new TemplateStage("START_APPLY", 6);
        START_APPLY = templateStage7;
        TemplateStage templateStage8 = new TemplateStage("APPLY_FINISH", 7);
        APPLY_FINISH = templateStage8;
        TemplateStage templateStage9 = new TemplateStage("CANCEL", 8);
        CANCEL = templateStage9;
        TemplateStage templateStage10 = new TemplateStage("CHOOSE", 9);
        CHOOSE = templateStage10;
        TemplateStage[] templateStageArr = {templateStage, templateStage2, templateStage3, templateStage4, templateStage5, templateStage6, templateStage7, templateStage8, templateStage9, templateStage10};
        $VALUES = templateStageArr;
        $ENTRIES = EnumEntriesKt.enumEntries(templateStageArr);
    }

    public static TemplateStage valueOf(String str) {
        return (TemplateStage) Enum.valueOf(TemplateStage.class, str);
    }

    public TemplateStage(String str, int i) {
    }
}
