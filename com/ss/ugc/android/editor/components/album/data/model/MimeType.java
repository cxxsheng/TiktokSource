package com.ss.ugc.android.editor.components.album.data.model;

import X.C2376101Ht7;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes49.dex */
public final class MimeType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MimeType[] $VALUES;
    public static final MimeType AVI;
    public static final MimeType BMP;
    public static final C2376101Ht7 Companion;
    public static final MimeType GIF;
    public static final MimeType HEIC;
    public static final MimeType HEIF;
    public static final MimeType JPEG;
    public static final MimeType JPG;
    public static final MimeType MKV;
    public static final MimeType MP4;
    public static final MimeType MPEG;
    public static final MimeType PNG;
    public static final MimeType QUICKTIME;
    public static final MimeType THREEGPP;
    public static final MimeType THREEGPP2;
    public static final MimeType TS;
    public static final MimeType WEBM;
    public static final MimeType WEBP;
    public final String mimeType;

    public static EnumEntries<MimeType> getEntries() {
        return $ENTRIES;
    }

    public final String getMimeType() {
        return this.mimeType;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.mimeType;
    }

    public static MimeType[] values() {
        return (MimeType[]) $VALUES.clone();
    }

    static {
        MimeType mimeType = new MimeType("JPG", 0, "image/jpg");
        JPG = mimeType;
        MimeType mimeType2 = new MimeType("JPEG", 1, "image/jpeg");
        JPEG = mimeType2;
        MimeType mimeType3 = new MimeType("PNG", 2, "image/png");
        PNG = mimeType3;
        MimeType mimeType4 = new MimeType("GIF", 3, "image/gif");
        GIF = mimeType4;
        MimeType mimeType5 = new MimeType("WEBP", 4, "image/webp");
        WEBP = mimeType5;
        MimeType mimeType6 = new MimeType("HEIC", 5, "image/heic");
        HEIC = mimeType6;
        MimeType mimeType7 = new MimeType("HEIF", 6, "image/heif");
        HEIF = mimeType7;
        MimeType mimeType8 = new MimeType("BMP", 7, "image/x-ms-bmp");
        BMP = mimeType8;
        MimeType mimeType9 = new MimeType("MP4", 8, "video/mp4");
        MP4 = mimeType9;
        MimeType mimeType10 = new MimeType("MKV", 9, "video/x-matroska");
        MKV = mimeType10;
        MimeType mimeType11 = new MimeType("TS", 10, "video/mp2ts");
        TS = mimeType11;
        MimeType mimeType12 = new MimeType("AVI", 11, "video/avi");
        AVI = mimeType12;
        MimeType mimeType13 = new MimeType("MPEG", 12, "video/mpeg");
        MPEG = mimeType13;
        MimeType mimeType14 = new MimeType("THREEGPP", 13, "video/3gpp");
        THREEGPP = mimeType14;
        MimeType mimeType15 = new MimeType("THREEGPP2", 14, "video/3gpp2");
        THREEGPP2 = mimeType15;
        MimeType mimeType16 = new MimeType("QUICKTIME", 15, "video/quicktime");
        QUICKTIME = mimeType16;
        MimeType mimeType17 = new MimeType("WEBM", 16, "video/webm");
        WEBM = mimeType17;
        MimeType[] mimeTypeArr = {mimeType, mimeType2, mimeType3, mimeType4, mimeType5, mimeType6, mimeType7, mimeType8, mimeType9, mimeType10, mimeType11, mimeType12, mimeType13, mimeType14, mimeType15, mimeType16, mimeType17};
        $VALUES = mimeTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(mimeTypeArr);
        Companion = new C2376101Ht7();
    }

    public static MimeType valueOf(String str) {
        return (MimeType) Enum.valueOf(MimeType.class, str);
    }

    public MimeType(String str, int i, String str2) {
        this.mimeType = str2;
    }
}
