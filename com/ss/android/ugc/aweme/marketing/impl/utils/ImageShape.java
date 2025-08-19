package com.ss.android.ugc.aweme.marketing.impl.utils;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class ImageShape {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ImageShape[] $VALUES;
    public static final ImageShape CIRCLE;
    public static final ImageShape ROUNDRECTANGLE;

    public static EnumEntries<ImageShape> getEntries() {
        return $ENTRIES;
    }

    public static ImageShape[] values() {
        return (ImageShape[]) $VALUES.clone();
    }

    static {
        ImageShape imageShape = new ImageShape("CIRCLE", 0);
        CIRCLE = imageShape;
        ImageShape imageShape2 = new ImageShape("ROUNDRECTANGLE", 1);
        ROUNDRECTANGLE = imageShape2;
        ImageShape[] imageShapeArr = {imageShape, imageShape2};
        $VALUES = imageShapeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(imageShapeArr);
    }

    public static ImageShape valueOf(String str) {
        return (ImageShape) Enum.valueOf(ImageShape.class, str);
    }

    public ImageShape(String str, int i) {
    }
}
