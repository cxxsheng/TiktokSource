package com.bytedance.android.shopping.store.home.entity;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class ECShopModuleType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ECShopModuleType[] $VALUES;
    public static final ECShopModuleType ABNORMAL_SHOP_BASIC_INFO;
    public static final ECShopModuleType ABNORMAL_SHOP_HOME_CONFIG_INFO;
    public static final ECShopModuleType HOMECONFIGINFO;
    public static final ECShopModuleType SHOPACCOUNTINFO;
    public static final ECShopModuleType SHOPBASICINFO;
    public static final ECShopModuleType SHOPCARTINFO;
    public static final ECShopModuleType SHOPHEADERSTYLE;
    public static final ECShopModuleType SHOPINFOLYNX;
    public static final ECShopModuleType SHOPLISTINFO;
    public static final ECShopModuleType SHOPLOGEXTRA;
    public static final ECShopModuleType SHOPMEDIAINFO;
    public static final ECShopModuleType SHOP_BRAND_HEADER_STYLE;
    public static final ECShopModuleType SHOP_BRAND_MODULE_INFO;
    public static final ECShopModuleType SHOP_LIVE_TAB_INFO;
    public static final ECShopModuleType SHOP_SHARE_CARD_INFO;
    public static final ECShopModuleType SHOP_SHARE_INFO;
    public static final ECShopModuleType SHOP_TOOLS_INFO;
    public static final ECShopModuleType TOPSEARCHINFO;
    public final String type;

    public static EnumEntries<ECShopModuleType> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }

    public static ECShopModuleType[] values() {
        return (ECShopModuleType[]) $VALUES.clone();
    }

    static {
        ECShopModuleType eCShopModuleType = new ECShopModuleType("SHOPBASICINFO", 0, "shop_basic_info");
        SHOPBASICINFO = eCShopModuleType;
        ECShopModuleType eCShopModuleType2 = new ECShopModuleType("ABNORMAL_SHOP_BASIC_INFO", 1, "abnormal_shop_basic_info");
        ABNORMAL_SHOP_BASIC_INFO = eCShopModuleType2;
        ECShopModuleType eCShopModuleType3 = new ECShopModuleType("SHOPACCOUNTINFO", 2, "shop_account_info");
        SHOPACCOUNTINFO = eCShopModuleType3;
        ECShopModuleType eCShopModuleType4 = new ECShopModuleType("SHOPLISTINFO", 3, "shop_list_info");
        SHOPLISTINFO = eCShopModuleType4;
        ECShopModuleType eCShopModuleType5 = new ECShopModuleType("HOMECONFIGINFO", 4, "home_config_info");
        HOMECONFIGINFO = eCShopModuleType5;
        ECShopModuleType eCShopModuleType6 = new ECShopModuleType("ABNORMAL_SHOP_HOME_CONFIG_INFO", 5, "abnormal_shop_home_config_info");
        ABNORMAL_SHOP_HOME_CONFIG_INFO = eCShopModuleType6;
        ECShopModuleType eCShopModuleType7 = new ECShopModuleType("SHOPMEDIAINFO", 6, "home_media_info");
        SHOPMEDIAINFO = eCShopModuleType7;
        ECShopModuleType eCShopModuleType8 = new ECShopModuleType("SHOPHEADERSTYLE", 7, "shop_header_style");
        SHOPHEADERSTYLE = eCShopModuleType8;
        ECShopModuleType eCShopModuleType9 = new ECShopModuleType("SHOPLOGEXTRA", 8, "shop_log_extra");
        SHOPLOGEXTRA = eCShopModuleType9;
        ECShopModuleType eCShopModuleType10 = new ECShopModuleType("SHOPINFOLYNX", 9, "home_info_lynx");
        SHOPINFOLYNX = eCShopModuleType10;
        ECShopModuleType eCShopModuleType11 = new ECShopModuleType("TOPSEARCHINFO", 10, "top_search_info");
        TOPSEARCHINFO = eCShopModuleType11;
        ECShopModuleType eCShopModuleType12 = new ECShopModuleType("SHOP_LIVE_TAB_INFO", 11, "live_tab_home_info");
        SHOP_LIVE_TAB_INFO = eCShopModuleType12;
        ECShopModuleType eCShopModuleType13 = new ECShopModuleType("SHOPCARTINFO", 12, "shop_cart");
        SHOPCARTINFO = eCShopModuleType13;
        ECShopModuleType eCShopModuleType14 = new ECShopModuleType("SHOP_SHARE_INFO", 13, "shop_share_info");
        SHOP_SHARE_INFO = eCShopModuleType14;
        ECShopModuleType eCShopModuleType15 = new ECShopModuleType("SHOP_SHARE_CARD_INFO", 14, "shop_share_card_info");
        SHOP_SHARE_CARD_INFO = eCShopModuleType15;
        ECShopModuleType eCShopModuleType16 = new ECShopModuleType("SHOP_TOOLS_INFO", 15, "shop_tools_info");
        SHOP_TOOLS_INFO = eCShopModuleType16;
        ECShopModuleType eCShopModuleType17 = new ECShopModuleType("SHOP_BRAND_HEADER_STYLE", 16, "brand_header_style");
        SHOP_BRAND_HEADER_STYLE = eCShopModuleType17;
        ECShopModuleType eCShopModuleType18 = new ECShopModuleType("SHOP_BRAND_MODULE_INFO", 17, "brand_module_info");
        SHOP_BRAND_MODULE_INFO = eCShopModuleType18;
        ECShopModuleType[] eCShopModuleTypeArr = {eCShopModuleType, eCShopModuleType2, eCShopModuleType3, eCShopModuleType4, eCShopModuleType5, eCShopModuleType6, eCShopModuleType7, eCShopModuleType8, eCShopModuleType9, eCShopModuleType10, eCShopModuleType11, eCShopModuleType12, eCShopModuleType13, eCShopModuleType14, eCShopModuleType15, eCShopModuleType16, eCShopModuleType17, eCShopModuleType18};
        $VALUES = eCShopModuleTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(eCShopModuleTypeArr);
    }

    public static ECShopModuleType valueOf(String str) {
        return (ECShopModuleType) Enum.valueOf(ECShopModuleType.class, str);
    }

    public ECShopModuleType(String str, int i, String str2) {
        this.type = str2;
    }
}
