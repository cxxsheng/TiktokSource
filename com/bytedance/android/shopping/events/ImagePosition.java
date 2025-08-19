package com.bytedance.android.shopping.events;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class ImagePosition {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ImagePosition[] $VALUES;
    public static final ImagePosition BUYERS_SHOW;
    public static final ImagePosition COMMENT_PAGE;
    public static final ImagePosition GOODS_COMMENT;
    public static final ImagePosition GOODS_CONTENT;
    public static final ImagePosition GOODS_HEADER;
    public static final ImagePosition GOODS_LARGE_COMMENT;
    public static final ImagePosition GOODS_RECOMMEND;
    public static final ImagePosition SHOP_AVATAR;
    public static final ImagePosition STORE_RECOMMEND_GOODS;
    public final String value;

    public static EnumEntries<ImagePosition> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static ImagePosition[] values() {
        return (ImagePosition[]) $VALUES.clone();
    }

    static {
        ImagePosition imagePosition = new ImagePosition("GOODS_HEADER", 0, "goods_header");
        GOODS_HEADER = imagePosition;
        ImagePosition imagePosition2 = new ImagePosition("SHOP_AVATAR", 1, "shop_avatar");
        SHOP_AVATAR = imagePosition2;
        ImagePosition imagePosition3 = new ImagePosition("GOODS_COMMENT", 2, "goods_comment");
        GOODS_COMMENT = imagePosition3;
        ImagePosition imagePosition4 = new ImagePosition("BUYERS_SHOW", 3, "buyers_show");
        BUYERS_SHOW = imagePosition4;
        ImagePosition imagePosition5 = new ImagePosition("GOODS_LARGE_COMMENT", 4, "goods_large_comment");
        GOODS_LARGE_COMMENT = imagePosition5;
        ImagePosition imagePosition6 = new ImagePosition("GOODS_CONTENT", 5, "goods_content");
        GOODS_CONTENT = imagePosition6;
        ImagePosition imagePosition7 = new ImagePosition("STORE_RECOMMEND_GOODS", 6, "store_recommend_goods");
        STORE_RECOMMEND_GOODS = imagePosition7;
        ImagePosition imagePosition8 = new ImagePosition("GOODS_RECOMMEND", 7, "goods_recommend");
        GOODS_RECOMMEND = imagePosition8;
        ImagePosition imagePosition9 = new ImagePosition("COMMENT_PAGE", 8, "comment_page");
        COMMENT_PAGE = imagePosition9;
        ImagePosition[] imagePositionArr = {imagePosition, imagePosition2, imagePosition3, imagePosition4, imagePosition5, imagePosition6, imagePosition7, imagePosition8, imagePosition9};
        $VALUES = imagePositionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(imagePositionArr);
    }

    public static ImagePosition valueOf(String str) {
        return (ImagePosition) Enum.valueOf(ImagePosition.class, str);
    }

    public ImagePosition(String str, int i, String str2) {
        this.value = str2;
    }
}
