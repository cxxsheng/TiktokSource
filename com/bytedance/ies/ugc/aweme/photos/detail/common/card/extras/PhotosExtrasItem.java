package com.bytedance.ies.ugc.aweme.photos.detail.common.card.extras;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes18.dex */
public final class PhotosExtrasItem {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PhotosExtrasItem[] $VALUES;
    public static final PhotosExtrasItem AD_CTA_BAR;
    public static final PhotosExtrasItem AD_CTA_CARD_ABOVE;
    public static final PhotosExtrasItem AD_CTA_CARD_BELOW;
    public static final PhotosExtrasItem ANCHOR_LIST;
    public static final PhotosExtrasItem CAPTION;
    public static final PhotosExtrasItem COMMON_BAR_UNDER_PIC;
    public static final PhotosExtrasItem COMMON_BAR_UNDER_PIC_LARGE_PAGE;
    public static final PhotosExtrasItem COMMON_BAR_UNDER_TIME;
    public static final PhotosExtrasItem CREATION_BAR;
    public static final PhotosExtrasItem CREATION_BAR_LARGE_SCREEN;
    public static final PhotosExtrasItem DEBUG_BAR;
    public static final PhotosExtrasItem INDICATOR;
    public static final PhotosExtrasItem PHOTO_RELATED_SEARCH_BAR;
    public static final PhotosExtrasItem PHOTO_RELATED_SEARCH_BAR_LARGE_PAGE;
    public static final PhotosExtrasItem POI_INFO;
    public static final PhotosExtrasItem POI_RATE_SCORE;
    public static final PhotosExtrasItem RELATED_SEARCH_BAR;
    public static final PhotosExtrasItem TIMESTAMP;
    public final String desc;
    public final int priority;

    public static EnumEntries<PhotosExtrasItem> getEntries() {
        return $ENTRIES;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final int getPriority() {
        return this.priority;
    }

    public static PhotosExtrasItem[] values() {
        return (PhotosExtrasItem[]) $VALUES.clone();
    }

    static {
        PhotosExtrasItem photosExtrasItem = new PhotosExtrasItem("AD_CTA_BAR", 0, 10, "广告 cta bar");
        AD_CTA_BAR = photosExtrasItem;
        PhotosExtrasItem photosExtrasItem2 = new PhotosExtrasItem("DEBUG_BAR", 1, 15, "召回 debug bar");
        DEBUG_BAR = photosExtrasItem2;
        PhotosExtrasItem photosExtrasItem3 = new PhotosExtrasItem("CREATION_BAR", 2, 20, "促投稿 bar");
        CREATION_BAR = photosExtrasItem3;
        PhotosExtrasItem photosExtrasItem4 = new PhotosExtrasItem("PHOTO_RELATED_SEARCH_BAR", 3, 25, "图片相关搜索 bar");
        PHOTO_RELATED_SEARCH_BAR = photosExtrasItem4;
        PhotosExtrasItem photosExtrasItem5 = new PhotosExtrasItem("COMMON_BAR_UNDER_PIC", 4, 28, "图片下方common bar");
        COMMON_BAR_UNDER_PIC = photosExtrasItem5;
        PhotosExtrasItem photosExtrasItem6 = new PhotosExtrasItem("INDICATOR", 5, 30, "进度指示器");
        INDICATOR = photosExtrasItem6;
        PhotosExtrasItem photosExtrasItem7 = new PhotosExtrasItem("AD_CTA_CARD_ABOVE", 6, 60, "广告 cta 卡片");
        AD_CTA_CARD_ABOVE = photosExtrasItem7;
        PhotosExtrasItem photosExtrasItem8 = new PhotosExtrasItem("POI_RATE_SCORE", 7, 65, "POI评分区");
        POI_RATE_SCORE = photosExtrasItem8;
        PhotosExtrasItem photosExtrasItem9 = new PhotosExtrasItem("CAPTION", 8, 70, "标题描述区");
        CAPTION = photosExtrasItem9;
        PhotosExtrasItem photosExtrasItem10 = new PhotosExtrasItem("AD_CTA_CARD_BELOW", 9, 80, "广告 cta 卡片");
        AD_CTA_CARD_BELOW = photosExtrasItem10;
        PhotosExtrasItem photosExtrasItem11 = new PhotosExtrasItem("CREATION_BAR_LARGE_SCREEN", 10, 85, "Pad促投稿 bar");
        CREATION_BAR_LARGE_SCREEN = photosExtrasItem11;
        PhotosExtrasItem photosExtrasItem12 = new PhotosExtrasItem("RELATED_SEARCH_BAR", 11, 90, "图文详情页相关搜索 bar");
        RELATED_SEARCH_BAR = photosExtrasItem12;
        PhotosExtrasItem photosExtrasItem13 = new PhotosExtrasItem("ANCHOR_LIST", 12, 100, "锚点列表区");
        ANCHOR_LIST = photosExtrasItem13;
        PhotosExtrasItem photosExtrasItem14 = new PhotosExtrasItem("POI_INFO", 13, 105, "POI信息区");
        POI_INFO = photosExtrasItem14;
        PhotosExtrasItem photosExtrasItem15 = new PhotosExtrasItem("TIMESTAMP", 14, 110, "时间信息区");
        TIMESTAMP = photosExtrasItem15;
        PhotosExtrasItem photosExtrasItem16 = new PhotosExtrasItem("PHOTO_RELATED_SEARCH_BAR_LARGE_PAGE", 15, 120, "相关搜索 bar");
        PHOTO_RELATED_SEARCH_BAR_LARGE_PAGE = photosExtrasItem16;
        PhotosExtrasItem photosExtrasItem17 = new PhotosExtrasItem("COMMON_BAR_UNDER_TIME", 16, 125, "竖屏时间下方common bar");
        COMMON_BAR_UNDER_TIME = photosExtrasItem17;
        PhotosExtrasItem photosExtrasItem18 = new PhotosExtrasItem("COMMON_BAR_UNDER_PIC_LARGE_PAGE", 17, 128, "横屏时间下方common bar");
        COMMON_BAR_UNDER_PIC_LARGE_PAGE = photosExtrasItem18;
        PhotosExtrasItem[] photosExtrasItemArr = {photosExtrasItem, photosExtrasItem2, photosExtrasItem3, photosExtrasItem4, photosExtrasItem5, photosExtrasItem6, photosExtrasItem7, photosExtrasItem8, photosExtrasItem9, photosExtrasItem10, photosExtrasItem11, photosExtrasItem12, photosExtrasItem13, photosExtrasItem14, photosExtrasItem15, photosExtrasItem16, photosExtrasItem17, photosExtrasItem18};
        $VALUES = photosExtrasItemArr;
        $ENTRIES = EnumEntriesKt.enumEntries(photosExtrasItemArr);
    }

    public static PhotosExtrasItem valueOf(String str) {
        return (PhotosExtrasItem) Enum.valueOf(PhotosExtrasItem.class, str);
    }

    public PhotosExtrasItem(String str, int i, int i2, String str2) {
        this.priority = i2;
        this.desc = str2;
    }
}
