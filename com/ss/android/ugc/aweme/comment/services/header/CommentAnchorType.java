package com.ss.android.ugc.aweme.comment.services.header;

import com.byted.cast.common.CommonOptionConstants;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class CommentAnchorType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CommentAnchorType[] $VALUES;
    public static final CommentAnchorType AD_APPOINTMENT_ONLINE_ANCHOR_TYPE;
    public static final CommentAnchorType AD_LIFE_SERVICE_ANCHOR_TYPE;
    public static final CommentAnchorType AD_NET_SERVICE_ANCHOR_TYPE;
    public static final CommentAnchorType AD_PRIVATE_MESSAGE_ANCHOR_TYPE;
    public static final CommentAnchorType AD_SHOPPING_CART_ANCHOR_TYPE;
    public static final CommentAnchorType AD_STAR_ATLAS_GAME_ANCHOR_TYPE;
    public static final CommentAnchorType EC_INSTANT_ANCHOR;
    public static final CommentAnchorType EC_MARK_ANCHOR;
    public static final CommentAnchorType ENTERPRISE_BARBER_SHOP_ANCHOR_TYPE;
    public static final CommentAnchorType ENTERPRISE_CAR_ANCHOR_TYPE;
    public static final CommentAnchorType ENTERPRISE_COMMUNICATION_ANCHOR_TYPE;
    public static final CommentAnchorType ENTERPRISE_EDUCATION_ANCHOR_TYPE;
    public static final CommentAnchorType ENTERPRISE_E_COMMERCE_ANCHOR_TYPE;
    public static final CommentAnchorType ENTERPRISE_FURNISHING_ANCHOR_TYPE;
    public static final CommentAnchorType ENTERPRISE_HOUSE_ANCHOR_TYPE;
    public static final CommentAnchorType ENTERPRISE_INVESTMENT_PROMOTION_ANCHOR_TYPE;
    public static final CommentAnchorType ENTERPRISE_PHOTOGRAPHY_ANCHOR_TYPE;
    public static final CommentAnchorType ENTERPRISE_SHOP_ANCHOR_TYPE;
    public static final CommentAnchorType ENTERPRISE_TOURISM_ANCHOR_TYPE;
    public static final CommentAnchorType GAME_PROMOTE;
    public static final CommentAnchorType LUNA_ANCHOR_TYPE;
    public static final CommentAnchorType MICRO_APP;
    public static final CommentAnchorType MINI_GAME;
    public static final CommentAnchorType ORDER_SHOW_ANCHOR;
    public static final CommentAnchorType POI_ANCHOR_TYPE;
    public static final CommentAnchorType POI_CATEGORY_ANCHOR_TYPE;
    public static final CommentAnchorType POI_TRADE_GOODS_ANCHOR_TYPE;
    public static final CommentAnchorType SHOP;
    public static final CommentAnchorType YSZ_ANCHOR_TYPE;
    public final int anchorType;

    public static EnumEntries<CommentAnchorType> getEntries() {
        return $ENTRIES;
    }

    public final int getAnchorType() {
        return this.anchorType;
    }

    public static CommentAnchorType[] values() {
        return (CommentAnchorType[]) $VALUES.clone();
    }

    static {
        CommentAnchorType commentAnchorType = new CommentAnchorType("MINI_GAME", 0, 14);
        MINI_GAME = commentAnchorType;
        CommentAnchorType commentAnchorType2 = new CommentAnchorType("GAME_PROMOTE", 1, 13017);
        GAME_PROMOTE = commentAnchorType2;
        CommentAnchorType commentAnchorType3 = new CommentAnchorType("MICRO_APP", 2, 4);
        MICRO_APP = commentAnchorType3;
        CommentAnchorType commentAnchorType4 = new CommentAnchorType("POI_ANCHOR_TYPE", 3, 2);
        POI_ANCHOR_TYPE = commentAnchorType4;
        CommentAnchorType commentAnchorType5 = new CommentAnchorType("POI_TRADE_GOODS_ANCHOR_TYPE", 4, 13010);
        POI_TRADE_GOODS_ANCHOR_TYPE = commentAnchorType5;
        CommentAnchorType commentAnchorType6 = new CommentAnchorType("POI_CATEGORY_ANCHOR_TYPE", 5, 13012);
        POI_CATEGORY_ANCHOR_TYPE = commentAnchorType6;
        CommentAnchorType commentAnchorType7 = new CommentAnchorType("SHOP", 6, 3);
        SHOP = commentAnchorType7;
        CommentAnchorType commentAnchorType8 = new CommentAnchorType("ORDER_SHOW_ANCHOR", 7, 20002);
        ORDER_SHOW_ANCHOR = commentAnchorType8;
        CommentAnchorType commentAnchorType9 = new CommentAnchorType("EC_INSTANT_ANCHOR", 8, 13057);
        EC_INSTANT_ANCHOR = commentAnchorType9;
        CommentAnchorType commentAnchorType10 = new CommentAnchorType("EC_MARK_ANCHOR", 9, 13093);
        EC_MARK_ANCHOR = commentAnchorType10;
        CommentAnchorType commentAnchorType11 = new CommentAnchorType("LUNA_ANCHOR_TYPE", 10, 13006);
        LUNA_ANCHOR_TYPE = commentAnchorType11;
        CommentAnchorType commentAnchorType12 = new CommentAnchorType("YSZ_ANCHOR_TYPE", 11, 11);
        YSZ_ANCHOR_TYPE = commentAnchorType12;
        CommentAnchorType commentAnchorType13 = new CommentAnchorType("AD_LIFE_SERVICE_ANCHOR_TYPE", 12, 10009);
        AD_LIFE_SERVICE_ANCHOR_TYPE = commentAnchorType13;
        CommentAnchorType commentAnchorType14 = new CommentAnchorType("AD_STAR_ATLAS_GAME_ANCHOR_TYPE", 13, 10018);
        AD_STAR_ATLAS_GAME_ANCHOR_TYPE = commentAnchorType14;
        CommentAnchorType commentAnchorType15 = new CommentAnchorType("AD_NET_SERVICE_ANCHOR_TYPE", 14, 10021);
        AD_NET_SERVICE_ANCHOR_TYPE = commentAnchorType15;
        CommentAnchorType commentAnchorType16 = new CommentAnchorType("AD_APPOINTMENT_ONLINE_ANCHOR_TYPE", 15, 10024);
        AD_APPOINTMENT_ONLINE_ANCHOR_TYPE = commentAnchorType16;
        CommentAnchorType commentAnchorType17 = new CommentAnchorType("AD_PRIVATE_MESSAGE_ANCHOR_TYPE", 16, 10025);
        AD_PRIVATE_MESSAGE_ANCHOR_TYPE = commentAnchorType17;
        CommentAnchorType commentAnchorType18 = new CommentAnchorType("AD_SHOPPING_CART_ANCHOR_TYPE", 17, 10026);
        AD_SHOPPING_CART_ANCHOR_TYPE = commentAnchorType18;
        CommentAnchorType commentAnchorType19 = new CommentAnchorType("ENTERPRISE_PHOTOGRAPHY_ANCHOR_TYPE", 18, 10006);
        ENTERPRISE_PHOTOGRAPHY_ANCHOR_TYPE = commentAnchorType19;
        CommentAnchorType commentAnchorType20 = new CommentAnchorType("ENTERPRISE_BARBER_SHOP_ANCHOR_TYPE", 19, 10007);
        ENTERPRISE_BARBER_SHOP_ANCHOR_TYPE = commentAnchorType20;
        CommentAnchorType commentAnchorType21 = new CommentAnchorType("ENTERPRISE_FURNISHING_ANCHOR_TYPE", 20, 10008);
        ENTERPRISE_FURNISHING_ANCHOR_TYPE = commentAnchorType21;
        CommentAnchorType commentAnchorType22 = new CommentAnchorType("ENTERPRISE_EDUCATION_ANCHOR_TYPE", 21, 10010);
        ENTERPRISE_EDUCATION_ANCHOR_TYPE = commentAnchorType22;
        CommentAnchorType commentAnchorType23 = new CommentAnchorType("ENTERPRISE_TOURISM_ANCHOR_TYPE", 22, 10015);
        ENTERPRISE_TOURISM_ANCHOR_TYPE = commentAnchorType23;
        CommentAnchorType commentAnchorType24 = new CommentAnchorType("ENTERPRISE_INVESTMENT_PROMOTION_ANCHOR_TYPE", 23, 10016);
        ENTERPRISE_INVESTMENT_PROMOTION_ANCHOR_TYPE = commentAnchorType24;
        CommentAnchorType commentAnchorType25 = new CommentAnchorType("ENTERPRISE_CAR_ANCHOR_TYPE", 24, 10017);
        ENTERPRISE_CAR_ANCHOR_TYPE = commentAnchorType25;
        CommentAnchorType commentAnchorType26 = new CommentAnchorType("ENTERPRISE_COMMUNICATION_ANCHOR_TYPE", 25, 10019);
        ENTERPRISE_COMMUNICATION_ANCHOR_TYPE = commentAnchorType26;
        CommentAnchorType commentAnchorType27 = new CommentAnchorType("ENTERPRISE_E_COMMERCE_ANCHOR_TYPE", 26, CommonOptionConstants.OPTION_SET_FILE_LOG_ENABLED);
        ENTERPRISE_E_COMMERCE_ANCHOR_TYPE = commentAnchorType27;
        CommentAnchorType commentAnchorType28 = new CommentAnchorType("ENTERPRISE_HOUSE_ANCHOR_TYPE", 27, 10023);
        ENTERPRISE_HOUSE_ANCHOR_TYPE = commentAnchorType28;
        CommentAnchorType commentAnchorType29 = new CommentAnchorType("ENTERPRISE_SHOP_ANCHOR_TYPE", 28, 10028);
        ENTERPRISE_SHOP_ANCHOR_TYPE = commentAnchorType29;
        CommentAnchorType[] commentAnchorTypeArr = {commentAnchorType, commentAnchorType2, commentAnchorType3, commentAnchorType4, commentAnchorType5, commentAnchorType6, commentAnchorType7, commentAnchorType8, commentAnchorType9, commentAnchorType10, commentAnchorType11, commentAnchorType12, commentAnchorType13, commentAnchorType14, commentAnchorType15, commentAnchorType16, commentAnchorType17, commentAnchorType18, commentAnchorType19, commentAnchorType20, commentAnchorType21, commentAnchorType22, commentAnchorType23, commentAnchorType24, commentAnchorType25, commentAnchorType26, commentAnchorType27, commentAnchorType28, commentAnchorType29};
        $VALUES = commentAnchorTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(commentAnchorTypeArr);
    }

    public static CommentAnchorType valueOf(String str) {
        return (CommentAnchorType) Enum.valueOf(CommentAnchorType.class, str);
    }

    public CommentAnchorType(String str, int i, int i2) {
        this.anchorType = i2;
    }
}
