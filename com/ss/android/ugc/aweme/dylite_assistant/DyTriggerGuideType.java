package com.ss.android.ugc.aweme.dylite_assistant;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class DyTriggerGuideType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DyTriggerGuideType[] $VALUES;
    public static final DyTriggerGuideType BACK_APP_DETAIN;
    public static final DyTriggerGuideType TIMING_PENDANT_GUIDE;
    public static final DyTriggerGuideType WATCH_VIDEO_STOP;
    public final String type;

    public static EnumEntries<DyTriggerGuideType> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }

    public static DyTriggerGuideType[] values() {
        return (DyTriggerGuideType[]) $VALUES.clone();
    }

    static {
        DyTriggerGuideType dyTriggerGuideType = new DyTriggerGuideType("WATCH_VIDEO_STOP", 0, "watch_video_stop");
        WATCH_VIDEO_STOP = dyTriggerGuideType;
        DyTriggerGuideType dyTriggerGuideType2 = new DyTriggerGuideType("BACK_APP_DETAIN", 1, "back_app_detain");
        BACK_APP_DETAIN = dyTriggerGuideType2;
        DyTriggerGuideType dyTriggerGuideType3 = new DyTriggerGuideType("TIMING_PENDANT_GUIDE", 2, "timing_pendant_guide");
        TIMING_PENDANT_GUIDE = dyTriggerGuideType3;
        DyTriggerGuideType[] dyTriggerGuideTypeArr = {dyTriggerGuideType, dyTriggerGuideType2, dyTriggerGuideType3};
        $VALUES = dyTriggerGuideTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(dyTriggerGuideTypeArr);
    }

    public static DyTriggerGuideType valueOf(String str) {
        return (DyTriggerGuideType) Enum.valueOf(DyTriggerGuideType.class, str);
    }

    public DyTriggerGuideType(String str, int i, String str2) {
        this.type = str2;
    }
}
