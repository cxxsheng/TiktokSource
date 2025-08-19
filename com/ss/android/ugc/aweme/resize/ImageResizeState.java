package com.ss.android.ugc.aweme.resize;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes54.dex */
public final class ImageResizeState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ImageResizeState[] $VALUES;
    public static final ImageResizeState COMPLETE;
    public static final ImageResizeState ERROR;
    public static final ImageResizeState START;
    public static final ImageResizeState UNKNOWN;

    public static EnumEntries<ImageResizeState> getEntries() {
        return $ENTRIES;
    }

    public static ImageResizeState[] values() {
        return (ImageResizeState[]) $VALUES.clone();
    }

    static {
        ImageResizeState imageResizeState = new ImageResizeState("START", 0);
        START = imageResizeState;
        ImageResizeState imageResizeState2 = new ImageResizeState("COMPLETE", 1);
        COMPLETE = imageResizeState2;
        ImageResizeState imageResizeState3 = new ImageResizeState("ERROR", 2);
        ERROR = imageResizeState3;
        ImageResizeState imageResizeState4 = new ImageResizeState("UNKNOWN", 3);
        UNKNOWN = imageResizeState4;
        ImageResizeState[] imageResizeStateArr = {imageResizeState, imageResizeState2, imageResizeState3, imageResizeState4};
        $VALUES = imageResizeStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(imageResizeStateArr);
    }

    public static ImageResizeState valueOf(String str) {
        return (ImageResizeState) Enum.valueOf(ImageResizeState.class, str);
    }

    public ImageResizeState(String str, int i) {
    }
}
