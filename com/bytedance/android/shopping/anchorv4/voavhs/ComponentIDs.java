package com.bytedance.android.shopping.anchorv4.voavhs;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class ComponentIDs {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ComponentIDs[] $VALUES;
    public static final ComponentIDs ABOVE_GUL;
    public static final ComponentIDs AUCTION_FLOW;
    public static final ComponentIDs BASE_INFO;
    public static final ComponentIDs CAR_ADDRESS;
    public static final ComponentIDs COMBINE;
    public static final ComponentIDs COMMENTS;
    public static final ComponentIDs DELETED_PRODUCT_TIP;
    public static final ComponentIDs DETAIL_HEAD;
    public static final ComponentIDs EP_COURSES;
    public static final ComponentIDs EP_REGISTER;
    public static final ComponentIDs EP_TEACHER;
    public static final ComponentIDs HEAD_SLIDES;
    public static final ComponentIDs KOL_EVALUATION;
    public static final ComponentIDs LOGISTICS_AND_COUPON;
    public static final ComponentIDs OFFER_RECORDS;
    public static final ComponentIDs RECEIVING_NOTICE;
    public static final ComponentIDs SHOP_AND_STORE;
    public static final ComponentIDs SHOP_CONFIGURED_GOODS;
    public static final ComponentIDs SHOP_COUPONS;
    public final String id;

    public static EnumEntries<ComponentIDs> getEntries() {
        return $ENTRIES;
    }

    public final String getId() {
        return this.id;
    }

    public static ComponentIDs[] values() {
        return (ComponentIDs[]) $VALUES.clone();
    }

    static {
        ComponentIDs componentIDs = new ComponentIDs("HEAD_SLIDES", 0, "id_head_view");
        HEAD_SLIDES = componentIDs;
        ComponentIDs componentIDs2 = new ComponentIDs("BASE_INFO", 1, "id_base_info_view");
        BASE_INFO = componentIDs2;
        ComponentIDs componentIDs3 = new ComponentIDs("LOGISTICS_AND_COUPON", 2, "id_logistics_coupon_view");
        LOGISTICS_AND_COUPON = componentIDs3;
        ComponentIDs componentIDs4 = new ComponentIDs("DELETED_PRODUCT_TIP", 3, "id_deleted_product_tip");
        DELETED_PRODUCT_TIP = componentIDs4;
        ComponentIDs componentIDs5 = new ComponentIDs("COMMENTS", 4, "id_comments");
        COMMENTS = componentIDs5;
        ComponentIDs componentIDs6 = new ComponentIDs("SHOP_COUPONS", 5, "id_shop_coupons");
        SHOP_COUPONS = componentIDs6;
        ComponentIDs componentIDs7 = new ComponentIDs("CAR_ADDRESS", 6, "id_car_address");
        CAR_ADDRESS = componentIDs7;
        ComponentIDs componentIDs8 = new ComponentIDs("AUCTION_FLOW", 7, "id_process_flow");
        AUCTION_FLOW = componentIDs8;
        ComponentIDs componentIDs9 = new ComponentIDs("OFFER_RECORDS", 8, "id_offer_records");
        OFFER_RECORDS = componentIDs9;
        ComponentIDs componentIDs10 = new ComponentIDs("SHOP_AND_STORE", 9, "id_shop_and_store");
        SHOP_AND_STORE = componentIDs10;
        ComponentIDs componentIDs11 = new ComponentIDs("RECEIVING_NOTICE", 10, "id_hainan_tax");
        RECEIVING_NOTICE = componentIDs11;
        ComponentIDs componentIDs12 = new ComponentIDs("EP_COURSES", 11, "id_ep_courses");
        EP_COURSES = componentIDs12;
        ComponentIDs componentIDs13 = new ComponentIDs("EP_REGISTER", 12, "id_ep_register");
        EP_REGISTER = componentIDs13;
        ComponentIDs componentIDs14 = new ComponentIDs("EP_TEACHER", 13, "id_ep_teacher");
        EP_TEACHER = componentIDs14;
        ComponentIDs componentIDs15 = new ComponentIDs("SHOP_CONFIGURED_GOODS", 14, "id_shop_configured_goods");
        SHOP_CONFIGURED_GOODS = componentIDs15;
        ComponentIDs componentIDs16 = new ComponentIDs("ABOVE_GUL", 15, "id_above_gul");
        ABOVE_GUL = componentIDs16;
        ComponentIDs componentIDs17 = new ComponentIDs("KOL_EVALUATION", 16, "id_kol_evaluation");
        KOL_EVALUATION = componentIDs17;
        ComponentIDs componentIDs18 = new ComponentIDs("COMBINE", 17, "id_combine");
        COMBINE = componentIDs18;
        ComponentIDs componentIDs19 = new ComponentIDs("DETAIL_HEAD", 18, "id_detail_head");
        DETAIL_HEAD = componentIDs19;
        ComponentIDs[] componentIDsArr = {componentIDs, componentIDs2, componentIDs3, componentIDs4, componentIDs5, componentIDs6, componentIDs7, componentIDs8, componentIDs9, componentIDs10, componentIDs11, componentIDs12, componentIDs13, componentIDs14, componentIDs15, componentIDs16, componentIDs17, componentIDs18, componentIDs19};
        $VALUES = componentIDsArr;
        $ENTRIES = EnumEntriesKt.enumEntries(componentIDsArr);
    }

    public static ComponentIDs valueOf(String str) {
        return (ComponentIDs) Enum.valueOf(ComponentIDs.class, str);
    }

    public ComponentIDs(String str, int i, String str2) {
        this.id = str2;
    }
}
