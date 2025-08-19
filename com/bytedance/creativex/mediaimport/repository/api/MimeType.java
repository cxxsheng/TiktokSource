package com.bytedance.creativex.mediaimport.repository.api;

import X.AnonymousClass1828;
import X.C2376091Ht6;
import androidx.collection.RenamedArraySet;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import java.util.Set;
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
    public static final C2376091Ht6 Companion;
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
    public final Set<String> extensions;
    public final String mimeType;

    public static EnumEntries<MimeType> getEntries() {
        return $ENTRIES;
    }

    public final Set<String> getExtensions() {
        return this.extensions;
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
        MimeType mimeType = new MimeType(0, "JPG", "image/jpg", AnonymousClass1828.LIZ("jpg"));
        JPG = mimeType;
        MimeType mimeType2 = new MimeType(1, "JPEG", "image/jpeg", AnonymousClass1828.LIZ("jpeg"));
        JPEG = mimeType2;
        MimeType mimeType3 = new MimeType(2, "PNG", "image/png", AnonymousClass1828.LIZ("png"));
        PNG = mimeType3;
        MimeType mimeType4 = new MimeType(3, "GIF", "image/gif", AnonymousClass1828.LIZ("gif"));
        GIF = mimeType4;
        MimeType mimeType5 = new MimeType(4, "WEBP", "image/webp", AnonymousClass1828.LIZ(LiveAudienceAvatarConfig.V2));
        WEBP = mimeType5;
        MimeType mimeType6 = new MimeType(5, "HEIC", "image/heic", AnonymousClass1828.LIZ(LiveAudienceAvatarConfig.V1));
        HEIC = mimeType6;
        MimeType mimeType7 = new MimeType(6, "HEIF", "image/heif", AnonymousClass1828.LIZ("heif"));
        HEIF = mimeType7;
        MimeType mimeType8 = new MimeType(7, "BMP", "image/x-ms-bmp", AnonymousClass1828.LIZ("bmp"));
        BMP = mimeType8;
        MimeType mimeType9 = new MimeType(8, "MP4", "video/mp4", AnonymousClass1828.LIZ("mp4", "m4v"));
        MP4 = mimeType9;
        MimeType mimeType10 = new MimeType(9, "MKV", "video/x-matroska", AnonymousClass1828.LIZ("mkv"));
        MKV = mimeType10;
        MimeType mimeType11 = new MimeType(10, "TS", "video/mp2ts", AnonymousClass1828.LIZ("ts"));
        TS = mimeType11;
        MimeType mimeType12 = new MimeType(11, "AVI", "video/avi", AnonymousClass1828.LIZ("avi"));
        AVI = mimeType12;
        MimeType mimeType13 = new MimeType(12, "MPEG", "video/mpeg", AnonymousClass1828.LIZ("mpeg", "mpg"));
        MPEG = mimeType13;
        MimeType mimeType14 = new MimeType(13, "THREEGPP", "video/3gpp", AnonymousClass1828.LIZ("3gp", "3gpp"));
        THREEGPP = mimeType14;
        MimeType mimeType15 = new MimeType(14, "THREEGPP2", "video/3gpp2", AnonymousClass1828.LIZ("3g2", "3gpp2"));
        THREEGPP2 = mimeType15;
        MimeType mimeType16 = new MimeType(15, "QUICKTIME", "video/quicktime", AnonymousClass1828.LIZ("mov"));
        QUICKTIME = mimeType16;
        MimeType mimeType17 = new MimeType(16, "WEBM", "video/webm", AnonymousClass1828.LIZ("webm"));
        WEBM = mimeType17;
        MimeType[] mimeTypeArr = {mimeType, mimeType2, mimeType3, mimeType4, mimeType5, mimeType6, mimeType7, mimeType8, mimeType9, mimeType10, mimeType11, mimeType12, mimeType13, mimeType14, mimeType15, mimeType16, mimeType17};
        $VALUES = mimeTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(mimeTypeArr);
        Companion = new C2376091Ht6();
    }

    public static MimeType valueOf(String str) {
        return (MimeType) Enum.valueOf(MimeType.class, str);
    }

    public MimeType(int i, String str, String str2, RenamedArraySet renamedArraySet) {
        this.mimeType = str2;
        this.extensions = renamedArraySet;
    }
}
