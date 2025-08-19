package com.bytedance.android.shopping.anchorv4.voavhs.headv2.gallery;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class GalleryFromType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GalleryFromType[] $VALUES;
    public static final GalleryFromType Head;
    public static final GalleryFromType MoreVideo;

    public static EnumEntries<GalleryFromType> getEntries() {
        return $ENTRIES;
    }

    public static GalleryFromType[] values() {
        return (GalleryFromType[]) $VALUES.clone();
    }

    static {
        GalleryFromType galleryFromType = new GalleryFromType("Head", 0);
        Head = galleryFromType;
        GalleryFromType galleryFromType2 = new GalleryFromType("MoreVideo", 1);
        MoreVideo = galleryFromType2;
        GalleryFromType[] galleryFromTypeArr = {galleryFromType, galleryFromType2};
        $VALUES = galleryFromTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(galleryFromTypeArr);
    }

    public static GalleryFromType valueOf(String str) {
        return (GalleryFromType) Enum.valueOf(GalleryFromType.class, str);
    }

    public GalleryFromType(String str, int i) {
    }
}
