package com.bytedance.android.livesdk.wrds.syncdata.highlight;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes51.dex */
public final class HighlightDataType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ HighlightDataType[] $VALUES;
    public static final HighlightDataType Answer;
    public static final HighlightDataType Appointment;
    public static final HighlightDataType Comment;
    public static final HighlightDataType CommonPictureText;
    public static final HighlightDataType CommonText;
    public static final HighlightDataType Im;
    public static final HighlightDataType MicroApp;
    public static final HighlightDataType Unknown;
    public static final HighlightDataType Video;
    public final int dataType;

    public static EnumEntries<HighlightDataType> getEntries() {
        return $ENTRIES;
    }

    public final int getDataType() {
        return this.dataType;
    }

    public static HighlightDataType[] values() {
        return (HighlightDataType[]) $VALUES.clone();
    }

    static {
        HighlightDataType highlightDataType = new HighlightDataType("Unknown", 0, 0);
        Unknown = highlightDataType;
        HighlightDataType highlightDataType2 = new HighlightDataType("CommonText", 1, 1);
        CommonText = highlightDataType2;
        HighlightDataType highlightDataType3 = new HighlightDataType("Appointment", 2, 2);
        Appointment = highlightDataType3;
        HighlightDataType highlightDataType4 = new HighlightDataType("Answer", 3, 3);
        Answer = highlightDataType4;
        HighlightDataType highlightDataType5 = new HighlightDataType("Comment", 4, 4);
        Comment = highlightDataType5;
        HighlightDataType highlightDataType6 = new HighlightDataType("Video", 5, 5);
        Video = highlightDataType6;
        HighlightDataType highlightDataType7 = new HighlightDataType("MicroApp", 6, 6);
        MicroApp = highlightDataType7;
        HighlightDataType highlightDataType8 = new HighlightDataType("Im", 7, 7);
        Im = highlightDataType8;
        HighlightDataType highlightDataType9 = new HighlightDataType("CommonPictureText", 8, 8);
        CommonPictureText = highlightDataType9;
        HighlightDataType[] highlightDataTypeArr = {highlightDataType, highlightDataType2, highlightDataType3, highlightDataType4, highlightDataType5, highlightDataType6, highlightDataType7, highlightDataType8, highlightDataType9};
        $VALUES = highlightDataTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(highlightDataTypeArr);
    }

    public static HighlightDataType valueOf(String str) {
        return (HighlightDataType) Enum.valueOf(HighlightDataType.class, str);
    }

    public HighlightDataType(String str, int i, int i2) {
        this.dataType = i2;
    }
}
