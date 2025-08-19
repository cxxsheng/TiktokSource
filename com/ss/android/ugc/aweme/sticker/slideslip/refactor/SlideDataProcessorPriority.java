package com.ss.android.ugc.aweme.sticker.slideslip.refactor;

import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class SlideDataProcessorPriority {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SlideDataProcessorPriority[] $VALUES;
    public static final SlideDataProcessorPriority AIGC_UGC_FUSION_INSERT_PRIORITY;
    public static final SlideDataProcessorPriority CANCEL_PRIORITY;
    public static final SlideDataProcessorPriority DEFAULT_PRIORITY;
    public static final SlideDataProcessorPriority DEFAULT_SELECTED_PRIORITY;
    public static final SlideDataProcessorPriority FORCE_INSERT_PRIORITY;
    public static final SlideDataProcessorPriority UNUSABLE_INSERT_PRIORITY;
    public final int priority;

    public static EnumEntries<SlideDataProcessorPriority> getEntries() {
        return $ENTRIES;
    }

    public final int getPriority() {
        return this.priority;
    }

    public static SlideDataProcessorPriority[] values() {
        return (SlideDataProcessorPriority[]) $VALUES.clone();
    }

    static {
        SlideDataProcessorPriority slideDataProcessorPriority = new SlideDataProcessorPriority("DEFAULT_PRIORITY", 0, 0);
        DEFAULT_PRIORITY = slideDataProcessorPriority;
        SlideDataProcessorPriority slideDataProcessorPriority2 = new SlideDataProcessorPriority("UNUSABLE_INSERT_PRIORITY", 1, 50);
        UNUSABLE_INSERT_PRIORITY = slideDataProcessorPriority2;
        SlideDataProcessorPriority slideDataProcessorPriority3 = new SlideDataProcessorPriority("CANCEL_PRIORITY", 2, 100);
        CANCEL_PRIORITY = slideDataProcessorPriority3;
        SlideDataProcessorPriority slideDataProcessorPriority4 = new SlideDataProcessorPriority("FORCE_INSERT_PRIORITY", 3, 150);
        FORCE_INSERT_PRIORITY = slideDataProcessorPriority4;
        SlideDataProcessorPriority slideDataProcessorPriority5 = new SlideDataProcessorPriority("AIGC_UGC_FUSION_INSERT_PRIORITY", 4, 300);
        AIGC_UGC_FUSION_INSERT_PRIORITY = slideDataProcessorPriority5;
        SlideDataProcessorPriority slideDataProcessorPriority6 = new SlideDataProcessorPriority("DEFAULT_SELECTED_PRIORITY", 5, LivePhotoEditExperiments.DEFAULT);
        DEFAULT_SELECTED_PRIORITY = slideDataProcessorPriority6;
        SlideDataProcessorPriority[] slideDataProcessorPriorityArr = {slideDataProcessorPriority, slideDataProcessorPriority2, slideDataProcessorPriority3, slideDataProcessorPriority4, slideDataProcessorPriority5, slideDataProcessorPriority6};
        $VALUES = slideDataProcessorPriorityArr;
        $ENTRIES = EnumEntriesKt.enumEntries(slideDataProcessorPriorityArr);
    }

    public static SlideDataProcessorPriority valueOf(String str) {
        return (SlideDataProcessorPriority) Enum.valueOf(SlideDataProcessorPriority.class, str);
    }

    public SlideDataProcessorPriority(String str, int i, int i2) {
        this.priority = i2;
    }
}
