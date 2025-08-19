package com.bytedance.ies.ugc.aweme.photos.service;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class PhotosDetailInterceptorPriority {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PhotosDetailInterceptorPriority[] $VALUES;
    public static final PhotosDetailInterceptorPriority None;
    public static final PhotosDetailInterceptorPriority SearchC2AutoPlay;
    public static final PhotosDetailInterceptorPriority SearchC2MuteBGM;
    public final int value;

    public static EnumEntries<PhotosDetailInterceptorPriority> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static PhotosDetailInterceptorPriority[] values() {
        return (PhotosDetailInterceptorPriority[]) $VALUES.clone();
    }

    static {
        PhotosDetailInterceptorPriority photosDetailInterceptorPriority = new PhotosDetailInterceptorPriority("None", 0, -1);
        None = photosDetailInterceptorPriority;
        PhotosDetailInterceptorPriority photosDetailInterceptorPriority2 = new PhotosDetailInterceptorPriority("SearchC2MuteBGM", 1, 1);
        SearchC2MuteBGM = photosDetailInterceptorPriority2;
        PhotosDetailInterceptorPriority photosDetailInterceptorPriority3 = new PhotosDetailInterceptorPriority("SearchC2AutoPlay", 2, 2);
        SearchC2AutoPlay = photosDetailInterceptorPriority3;
        PhotosDetailInterceptorPriority[] photosDetailInterceptorPriorityArr = {photosDetailInterceptorPriority, photosDetailInterceptorPriority2, photosDetailInterceptorPriority3};
        $VALUES = photosDetailInterceptorPriorityArr;
        $ENTRIES = EnumEntriesKt.enumEntries(photosDetailInterceptorPriorityArr);
    }

    public static PhotosDetailInterceptorPriority valueOf(String str) {
        return (PhotosDetailInterceptorPriority) Enum.valueOf(PhotosDetailInterceptorPriority.class, str);
    }

    public PhotosDetailInterceptorPriority(String str, int i, int i2) {
        this.value = i2;
    }
}
