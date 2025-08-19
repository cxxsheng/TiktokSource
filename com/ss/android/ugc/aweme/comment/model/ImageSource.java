package com.ss.android.ugc.aweme.comment.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes18.dex */
public final class ImageSource {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ImageSource[] $VALUES;
    public static final ImageSource CAMERA;
    public static final ImageSource DEFAULT;
    public static final ImageSource NET;
    public static final ImageSource PICTURE;
    public static final ImageSource SCREENSHOT;
    public final String value;

    public static EnumEntries<ImageSource> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static ImageSource[] values() {
        return (ImageSource[]) $VALUES.clone();
    }

    static {
        ImageSource imageSource = new ImageSource("DEFAULT", 0, "");
        DEFAULT = imageSource;
        ImageSource imageSource2 = new ImageSource("CAMERA", 1, "camera");
        CAMERA = imageSource2;
        ImageSource imageSource3 = new ImageSource("PICTURE", 2, "picture");
        PICTURE = imageSource3;
        ImageSource imageSource4 = new ImageSource("SCREENSHOT", 3, "screenshot");
        SCREENSHOT = imageSource4;
        ImageSource imageSource5 = new ImageSource("NET", 4, "net");
        NET = imageSource5;
        ImageSource[] imageSourceArr = {imageSource, imageSource2, imageSource3, imageSource4, imageSource5};
        $VALUES = imageSourceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(imageSourceArr);
    }

    public static ImageSource valueOf(String str) {
        return (ImageSource) Enum.valueOf(ImageSource.class, str);
    }

    public ImageSource(String str, int i, String str2) {
        this.value = str2;
    }
}
