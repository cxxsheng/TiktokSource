package com.bytedance.ies.ugc.aweme.photos.detail.flow.page.extend;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes18.dex */
public final class PhotosPage {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PhotosPage[] $VALUES;
    public static final PhotosPage DETAIL_NEW;
    public static final PhotosPage DETAIL_OLD;

    public static EnumEntries<PhotosPage> getEntries() {
        return $ENTRIES;
    }

    public static PhotosPage[] values() {
        return (PhotosPage[]) $VALUES.clone();
    }

    static {
        PhotosPage photosPage = new PhotosPage("DETAIL_NEW", 0);
        DETAIL_NEW = photosPage;
        PhotosPage photosPage2 = new PhotosPage("DETAIL_OLD", 1);
        DETAIL_OLD = photosPage2;
        PhotosPage[] photosPageArr = {photosPage, photosPage2};
        $VALUES = photosPageArr;
        $ENTRIES = EnumEntriesKt.enumEntries(photosPageArr);
    }

    public static PhotosPage valueOf(String str) {
        return (PhotosPage) Enum.valueOf(PhotosPage.class, str);
    }

    public PhotosPage(String str, int i) {
    }
}
