package com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.common.state;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class Stage {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ Stage[] $VALUES;
    public static final Stage STAGE_CONTAINER_CREATE_END;
    public static final Stage STAGE_CONTAINER_CREATE_START;
    public static final Stage STAGE_CONTAINER_LOAD_END;
    public static final Stage STAGE_CONTAINER_LOAD_FAILED;
    public static final Stage STAGE_CONTAINER_LOAD_START;
    public static final Stage STAGE_CONTAINER_LOAD_TEMPLATE_START;
    public static final Stage STAGE_INIT;
    public final String desc;

    public static EnumEntries<Stage> getEntries() {
        return $ENTRIES;
    }

    public final String getDesc() {
        return this.desc;
    }

    public static Stage[] values() {
        return (Stage[]) $VALUES.clone();
    }

    static {
        Stage stage = new Stage("STAGE_INIT", 0, "stage_init");
        STAGE_INIT = stage;
        Stage stage2 = new Stage("STAGE_CONTAINER_CREATE_START", 1, "stage_container_create_start");
        STAGE_CONTAINER_CREATE_START = stage2;
        Stage stage3 = new Stage("STAGE_CONTAINER_CREATE_END", 2, "stage_container_create_end");
        STAGE_CONTAINER_CREATE_END = stage3;
        Stage stage4 = new Stage("STAGE_CONTAINER_LOAD_START", 3, "stage_container_load_start");
        STAGE_CONTAINER_LOAD_START = stage4;
        Stage stage5 = new Stage("STAGE_CONTAINER_LOAD_TEMPLATE_START", 4, "stage_container_load_template_start");
        STAGE_CONTAINER_LOAD_TEMPLATE_START = stage5;
        Stage stage6 = new Stage("STAGE_CONTAINER_LOAD_END", 5, "stage_container_load_end");
        STAGE_CONTAINER_LOAD_END = stage6;
        Stage stage7 = new Stage("STAGE_CONTAINER_LOAD_FAILED", 6, "stage_container_load_failed");
        STAGE_CONTAINER_LOAD_FAILED = stage7;
        Stage[] stageArr = {stage, stage2, stage3, stage4, stage5, stage6, stage7};
        $VALUES = stageArr;
        $ENTRIES = EnumEntriesKt.enumEntries(stageArr);
    }

    public static Stage valueOf(String str) {
        return (Stage) Enum.valueOf(Stage.class, str);
    }

    public Stage(String str, int i, String str2) {
        this.desc = str2;
    }
}
