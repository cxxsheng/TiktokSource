package com.ss.ugc.android.editor.track.maintrack.data;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes46.dex */
public final class FrameType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FrameType[] $VALUES;
    public static final FrameType ADD;
    public static final FrameType COVER;
    public static final FrameType NORMAL;
    public static final FrameType PLACEHOLDER;

    public static EnumEntries<FrameType> getEntries() {
        return $ENTRIES;
    }

    public static FrameType[] values() {
        return (FrameType[]) $VALUES.clone();
    }

    static {
        FrameType frameType = new FrameType("COVER", 0);
        COVER = frameType;
        FrameType frameType2 = new FrameType("NORMAL", 1);
        NORMAL = frameType2;
        FrameType frameType3 = new FrameType("PLACEHOLDER", 2);
        PLACEHOLDER = frameType3;
        FrameType frameType4 = new FrameType("ADD", 3);
        ADD = frameType4;
        FrameType[] frameTypeArr = {frameType, frameType2, frameType3, frameType4};
        $VALUES = frameTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(frameTypeArr);
    }

    public static FrameType valueOf(String str) {
        return (FrameType) Enum.valueOf(FrameType.class, str);
    }

    public FrameType(String str, int i) {
    }
}
