package com.ss.android.ugc.aweme.search.monitor;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes49.dex */
public final class JankBlameSegment {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ JankBlameSegment[] $VALUES;
    public static final JankBlameSegment ANIMATION_DURATION;
    public static final JankBlameSegment COMMAND_ISSUE_DURATION;
    public static final JankBlameSegment DRAW_DURATION;
    public static final JankBlameSegment FRAME_DELAY_DURATION;
    public static final JankBlameSegment INPUT_HANDLING_DURATION;
    public static final JankBlameSegment LAYOUT_MEASURE_DURATION;
    public static final JankBlameSegment SWAP_BUFFERS_DURATION;
    public static final JankBlameSegment SYNC_DURATION;
    public final String value;

    public static EnumEntries<JankBlameSegment> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static JankBlameSegment[] values() {
        return (JankBlameSegment[]) $VALUES.clone();
    }

    static {
        JankBlameSegment jankBlameSegment = new JankBlameSegment("FRAME_DELAY_DURATION", 0, "frame_delay_duration");
        FRAME_DELAY_DURATION = jankBlameSegment;
        JankBlameSegment jankBlameSegment2 = new JankBlameSegment("INPUT_HANDLING_DURATION", 1, "input_handling_duration");
        INPUT_HANDLING_DURATION = jankBlameSegment2;
        JankBlameSegment jankBlameSegment3 = new JankBlameSegment("ANIMATION_DURATION", 2, "animation_duration");
        ANIMATION_DURATION = jankBlameSegment3;
        JankBlameSegment jankBlameSegment4 = new JankBlameSegment("LAYOUT_MEASURE_DURATION", 3, "layout_measure_duration");
        LAYOUT_MEASURE_DURATION = jankBlameSegment4;
        JankBlameSegment jankBlameSegment5 = new JankBlameSegment("DRAW_DURATION", 4, "draw_duration");
        DRAW_DURATION = jankBlameSegment5;
        JankBlameSegment jankBlameSegment6 = new JankBlameSegment("SYNC_DURATION", 5, "sync_duration");
        SYNC_DURATION = jankBlameSegment6;
        JankBlameSegment jankBlameSegment7 = new JankBlameSegment("COMMAND_ISSUE_DURATION", 6, "command_issue_duration");
        COMMAND_ISSUE_DURATION = jankBlameSegment7;
        JankBlameSegment jankBlameSegment8 = new JankBlameSegment("SWAP_BUFFERS_DURATION", 7, "swap_buffers_duration");
        SWAP_BUFFERS_DURATION = jankBlameSegment8;
        JankBlameSegment[] jankBlameSegmentArr = {jankBlameSegment, jankBlameSegment2, jankBlameSegment3, jankBlameSegment4, jankBlameSegment5, jankBlameSegment6, jankBlameSegment7, jankBlameSegment8};
        $VALUES = jankBlameSegmentArr;
        $ENTRIES = EnumEntriesKt.enumEntries(jankBlameSegmentArr);
    }

    public static JankBlameSegment valueOf(String str) {
        return (JankBlameSegment) Enum.valueOf(JankBlameSegment.class, str);
    }

    public JankBlameSegment(String str, int i, String str2) {
        this.value = str2;
    }
}
