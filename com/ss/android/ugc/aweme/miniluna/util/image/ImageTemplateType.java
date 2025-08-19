package com.ss.android.ugc.aweme.miniluna.util.image;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes30.dex */
public final class ImageTemplateType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ImageTemplateType[] $VALUES;
    public static final ImageTemplateType BLUR;
    public static final ImageTemplateType CROP_CENTER;
    public static final ImageTemplateType CROP_LEFT;
    public static final ImageTemplateType CROP_RIGHT;
    public static final ImageTemplateType CROP_SMART;
    public static final ImageTemplateType CROP_TOP;
    public static final ImageTemplateType IMG_ORIGIN;
    public static final ImageTemplateType RESIZE;
    public final String value;

    public static EnumEntries<ImageTemplateType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.value;
    }

    public static ImageTemplateType[] values() {
        return (ImageTemplateType[]) $VALUES.clone();
    }

    static {
        ImageTemplateType imageTemplateType = new ImageTemplateType("CROP_TOP", 0, "crop-top");
        CROP_TOP = imageTemplateType;
        ImageTemplateType imageTemplateType2 = new ImageTemplateType("CROP_RIGHT", 1, "crop-right");
        CROP_RIGHT = imageTemplateType2;
        ImageTemplateType imageTemplateType3 = new ImageTemplateType("CROP_LEFT", 2, "crop-left");
        CROP_LEFT = imageTemplateType3;
        ImageTemplateType imageTemplateType4 = new ImageTemplateType("CROP_CENTER", 3, "crop-center");
        CROP_CENTER = imageTemplateType4;
        ImageTemplateType imageTemplateType5 = new ImageTemplateType("CROP_SMART", 4, "luna-cs");
        CROP_SMART = imageTemplateType5;
        ImageTemplateType imageTemplateType6 = new ImageTemplateType("BLUR", 5, "blur");
        BLUR = imageTemplateType6;
        ImageTemplateType imageTemplateType7 = new ImageTemplateType("RESIZE", 6, "resize");
        RESIZE = imageTemplateType7;
        ImageTemplateType imageTemplateType8 = new ImageTemplateType("IMG_ORIGIN", 7, "obj");
        IMG_ORIGIN = imageTemplateType8;
        ImageTemplateType[] imageTemplateTypeArr = {imageTemplateType, imageTemplateType2, imageTemplateType3, imageTemplateType4, imageTemplateType5, imageTemplateType6, imageTemplateType7, imageTemplateType8};
        $VALUES = imageTemplateTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(imageTemplateTypeArr);
    }

    public static ImageTemplateType valueOf(String str) {
        return (ImageTemplateType) Enum.valueOf(ImageTemplateType.class, str);
    }

    public ImageTemplateType(String str, int i, String str2) {
        this.value = str2;
    }
}
