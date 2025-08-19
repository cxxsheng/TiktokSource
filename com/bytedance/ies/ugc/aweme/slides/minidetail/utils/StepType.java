package com.bytedance.ies.ugc.aweme.slides.minidetail.utils;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes18.dex */
public final class StepType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ StepType[] $VALUES;
    public static final StepType ACTIVITY_CREATE;
    public static final StepType AFTER_BIND_DATE;
    public static final StepType BEFORE_BIND_DATE;
    public static final StepType COMMENT_NETWORK_FINISHED;
    public static final StepType FIRST_PHOTO_LOAD;
    public static final StepType PRE_DRAW;
    public static final StepType WINDOW_FOCUS;
    public final String stepName;

    public static EnumEntries<StepType> getEntries() {
        return $ENTRIES;
    }

    public final String getStepName() {
        return this.stepName;
    }

    public static StepType[] values() {
        return (StepType[]) $VALUES.clone();
    }

    static {
        StepType stepType = new StepType("ACTIVITY_CREATE", 0, "activity_create");
        ACTIVITY_CREATE = stepType;
        StepType stepType2 = new StepType("BEFORE_BIND_DATE", 1, "before_bind_date");
        BEFORE_BIND_DATE = stepType2;
        StepType stepType3 = new StepType("AFTER_BIND_DATE", 2, "after_bind_date");
        AFTER_BIND_DATE = stepType3;
        StepType stepType4 = new StepType("PRE_DRAW", 3, "pre_draw");
        PRE_DRAW = stepType4;
        StepType stepType5 = new StepType("FIRST_PHOTO_LOAD", 4, "first_photo_load");
        FIRST_PHOTO_LOAD = stepType5;
        StepType stepType6 = new StepType("WINDOW_FOCUS", 5, "window_focus");
        WINDOW_FOCUS = stepType6;
        StepType stepType7 = new StepType("COMMENT_NETWORK_FINISHED", 6, "comment_network_finished");
        COMMENT_NETWORK_FINISHED = stepType7;
        StepType[] stepTypeArr = {stepType, stepType2, stepType3, stepType4, stepType5, stepType6, stepType7};
        $VALUES = stepTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(stepTypeArr);
    }

    public static StepType valueOf(String str) {
        return (StepType) Enum.valueOf(StepType.class, str);
    }

    public StepType(String str, int i, String str2) {
        this.stepName = str2;
    }
}
