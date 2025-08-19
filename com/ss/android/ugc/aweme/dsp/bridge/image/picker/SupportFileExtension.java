package com.ss.android.ugc.aweme.dsp.bridge.image.picker;

import android.graphics.Bitmap;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes5.dex */
public final class SupportFileExtension {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SupportFileExtension[] $VALUES;
    public static final SupportFileExtension JPEG;
    public static final SupportFileExtension JPG;
    public static final SupportFileExtension PNG;
    public final String ext;
    public final Bitmap.CompressFormat format;

    public static EnumEntries<SupportFileExtension> getEntries() {
        return $ENTRIES;
    }

    public final String getExt() {
        return this.ext;
    }

    public final Bitmap.CompressFormat getFormat() {
        return this.format;
    }

    public static SupportFileExtension[] values() {
        return (SupportFileExtension[]) $VALUES.clone();
    }

    static {
        Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.JPEG;
        SupportFileExtension supportFileExtension = new SupportFileExtension(0, compressFormat, "JPG", "jpg");
        JPG = supportFileExtension;
        SupportFileExtension supportFileExtension2 = new SupportFileExtension(1, compressFormat, "JPEG", "jpeg");
        JPEG = supportFileExtension2;
        SupportFileExtension supportFileExtension3 = new SupportFileExtension(2, Bitmap.CompressFormat.PNG, "PNG", "png");
        PNG = supportFileExtension3;
        SupportFileExtension[] supportFileExtensionArr = {supportFileExtension, supportFileExtension2, supportFileExtension3};
        $VALUES = supportFileExtensionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(supportFileExtensionArr);
    }

    public static SupportFileExtension valueOf(String str) {
        return (SupportFileExtension) Enum.valueOf(SupportFileExtension.class, str);
    }

    public SupportFileExtension(int i, Bitmap.CompressFormat compressFormat, String str, String str2) {
        this.ext = str2;
        this.format = compressFormat;
    }
}
