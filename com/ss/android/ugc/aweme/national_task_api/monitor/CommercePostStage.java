package com.ss.android.ugc.aweme.national_task_api.monitor;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class CommercePostStage {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CommercePostStage[] $VALUES;
    public static final CommercePostStage EDIT;
    public static final CommercePostStage ENTRANCE;
    public static final CommercePostStage PUBLISH;
    public static final CommercePostStage PUBLISH_START;
    public static final CommercePostStage RECORD;
    public final String value;

    public static EnumEntries<CommercePostStage> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static CommercePostStage[] values() {
        return (CommercePostStage[]) $VALUES.clone();
    }

    static {
        CommercePostStage commercePostStage = new CommercePostStage("ENTRANCE", 0, "entrance");
        ENTRANCE = commercePostStage;
        CommercePostStage commercePostStage2 = new CommercePostStage("RECORD", 1, "record");
        RECORD = commercePostStage2;
        CommercePostStage commercePostStage3 = new CommercePostStage("EDIT", 2, "edit");
        EDIT = commercePostStage3;
        CommercePostStage commercePostStage4 = new CommercePostStage("PUBLISH", 3, "publish");
        PUBLISH = commercePostStage4;
        CommercePostStage commercePostStage5 = new CommercePostStage("PUBLISH_START", 4, "publish_start");
        PUBLISH_START = commercePostStage5;
        CommercePostStage[] commercePostStageArr = {commercePostStage, commercePostStage2, commercePostStage3, commercePostStage4, commercePostStage5};
        $VALUES = commercePostStageArr;
        $ENTRIES = EnumEntriesKt.enumEntries(commercePostStageArr);
    }

    public static CommercePostStage valueOf(String str) {
        return (CommercePostStage) Enum.valueOf(CommercePostStage.class, str);
    }

    public CommercePostStage(String str, int i, String str2) {
        this.value = str2;
    }
}
