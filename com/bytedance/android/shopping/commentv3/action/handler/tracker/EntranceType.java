package com.bytedance.android.shopping.commentv3.action.handler.tracker;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes38.dex */
public final class EntranceType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EntranceType[] $VALUES;
    public static final EntranceType COMMENT_PAGE;
    public static final EntranceType FETCH_COMMENT_LIST;
    public static final EntranceType LIST_IMAGE_PREVIEW;
    public static final EntranceType LIST_IMAGE_PREVIEW_ALBUM;
    public static final EntranceType LIST_IMAGE_PREVIEW_EXIT;
    public static final EntranceType LIST_IMAGE_PREVIEW_EXPAND;
    public static final EntranceType LIST_IMAGE_PREVIEW_LIKE;
    public static final EntranceType LIST_IMAGE_PREVIEW_SCROLL;
    public static final EntranceType LIST_IMAGE_SCROLL_TOP;
    public static final EntranceType LIST_PIC_MODE_SWITCH;
    public static final EntranceType SKU_CLOSE;
    public static final EntranceType SKU_CONFIRM;
    public static final EntranceType SKU_PANEL;
    public static final EntranceType SKU_RESET;
    public static final EntranceType SLICE_ACTION_HANDLE;
    public static final EntranceType SLICE_BIND_DATA;
    public final String type;

    public static EnumEntries<EntranceType> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }

    public static EntranceType[] values() {
        return (EntranceType[]) $VALUES.clone();
    }

    static {
        EntranceType entranceType = new EntranceType("COMMENT_PAGE", 0, "comment_page");
        COMMENT_PAGE = entranceType;
        EntranceType entranceType2 = new EntranceType("SKU_PANEL", 1, "list_sku_view");
        SKU_PANEL = entranceType2;
        EntranceType entranceType3 = new EntranceType("SKU_CONFIRM", 2, "list_sku_view_confirm");
        SKU_CONFIRM = entranceType3;
        EntranceType entranceType4 = new EntranceType("SKU_RESET", 3, "list_sku_view_reset");
        SKU_RESET = entranceType4;
        EntranceType entranceType5 = new EntranceType("SKU_CLOSE", 4, "list_sku_view_close");
        SKU_CLOSE = entranceType5;
        EntranceType entranceType6 = new EntranceType("LIST_PIC_MODE_SWITCH", 5, "list_pic_mode_switch");
        LIST_PIC_MODE_SWITCH = entranceType6;
        EntranceType entranceType7 = new EntranceType("LIST_IMAGE_SCROLL_TOP", 6, "list_image_scroll_top");
        LIST_IMAGE_SCROLL_TOP = entranceType7;
        EntranceType entranceType8 = new EntranceType("LIST_IMAGE_PREVIEW", 7, "list_image_preview");
        LIST_IMAGE_PREVIEW = entranceType8;
        EntranceType entranceType9 = new EntranceType("LIST_IMAGE_PREVIEW_LIKE", 8, "list_image_preview_like");
        LIST_IMAGE_PREVIEW_LIKE = entranceType9;
        EntranceType entranceType10 = new EntranceType("LIST_IMAGE_PREVIEW_EXIT", 9, "list_image_preview_exit");
        LIST_IMAGE_PREVIEW_EXIT = entranceType10;
        EntranceType entranceType11 = new EntranceType("LIST_IMAGE_PREVIEW_SCROLL", 10, "list_image_preview_scroll");
        LIST_IMAGE_PREVIEW_SCROLL = entranceType11;
        EntranceType entranceType12 = new EntranceType("LIST_IMAGE_PREVIEW_ALBUM", 11, "list_image_preview_album");
        LIST_IMAGE_PREVIEW_ALBUM = entranceType12;
        EntranceType entranceType13 = new EntranceType("LIST_IMAGE_PREVIEW_EXPAND", 12, "list_image_preview_expand");
        LIST_IMAGE_PREVIEW_EXPAND = entranceType13;
        EntranceType entranceType14 = new EntranceType("FETCH_COMMENT_LIST", 13, "fetch_comment_list");
        FETCH_COMMENT_LIST = entranceType14;
        EntranceType entranceType15 = new EntranceType("SLICE_BIND_DATA", 14, "slice_bind_data");
        SLICE_BIND_DATA = entranceType15;
        EntranceType entranceType16 = new EntranceType("SLICE_ACTION_HANDLE", 15, "slice_action_handle");
        SLICE_ACTION_HANDLE = entranceType16;
        EntranceType[] entranceTypeArr = {entranceType, entranceType2, entranceType3, entranceType4, entranceType5, entranceType6, entranceType7, entranceType8, entranceType9, entranceType10, entranceType11, entranceType12, entranceType13, entranceType14, entranceType15, entranceType16};
        $VALUES = entranceTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(entranceTypeArr);
    }

    public static EntranceType valueOf(String str) {
        return (EntranceType) Enum.valueOf(EntranceType.class, str);
    }

    public EntranceType(String str, int i, String str2) {
        this.type = str2;
    }
}
