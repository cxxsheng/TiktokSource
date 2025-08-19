package com.ss.android.ugc.aweme.search.videonotes.customdatahandler;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes14.dex */
public final class ImageOrientation {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ImageOrientation[] $VALUES;
    public static final ImageOrientation HORIZONTAL;
    public static final ImageOrientation VERTICAL;
    public final int value;

    public static EnumEntries<ImageOrientation> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static ImageOrientation[] values() {
        return (ImageOrientation[]) $VALUES.clone();
    }

    static {
        ImageOrientation imageOrientation = new ImageOrientation("HORIZONTAL", 0, 0);
        HORIZONTAL = imageOrientation;
        ImageOrientation imageOrientation2 = new ImageOrientation("VERTICAL", 1, 1);
        VERTICAL = imageOrientation2;
        ImageOrientation[] imageOrientationArr = {imageOrientation, imageOrientation2};
        $VALUES = imageOrientationArr;
        $ENTRIES = EnumEntriesKt.enumEntries(imageOrientationArr);
    }

    public static ImageOrientation valueOf(String str) {
        return (ImageOrientation) Enum.valueOf(ImageOrientation.class, str);
    }

    public ImageOrientation(String str, int i, int i2) {
        this.value = i2;
    }
}
