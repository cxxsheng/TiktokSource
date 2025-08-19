package com.bytedance.android.livesdk.livecommerce.promotion.card;

import X.C0OJX;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class PromotionCardModuleName {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PromotionCardModuleName[] $VALUES;

    @SerializedName("add_cart_module")
    public static final PromotionCardModuleName AddCartModule;

    @SerializedName("bottom_module")
    public static final PromotionCardModuleName BottomModule;

    @SerializedName("button_area_module")
    public static final PromotionCardModuleName ButtonAreaModule;

    @SerializedName("buy_module")
    public static final PromotionCardModuleName BuyModule;

    @SerializedName("card_module")
    public static final PromotionCardModuleName CardModule;

    @SerializedName("close_module")
    public static final PromotionCardModuleName CloseModule;
    public static final C0OJX Companion;

    @SerializedName("desc_price_area_module")
    public static final PromotionCardModuleName DescPriceAreaModule;

    @SerializedName("hot_atmosphere")
    public static final PromotionCardModuleName HotAtmosphere;

    @SerializedName("image_area_bottom_tip")
    public static final PromotionCardModuleName ImageAreaBottomTip;

    @SerializedName("image_area_explaining_bar")
    public static final PromotionCardModuleName ImageAreaExplainingBar;

    @SerializedName("image_area_explaining_bar_anim")
    public static final PromotionCardModuleName ImageAreaExplainingBarAnim;

    @SerializedName("image_area_explaining_bar_tip")
    public static final PromotionCardModuleName ImageAreaExplainingBarTip;

    @SerializedName("image_flicker_icon")
    public static final PromotionCardModuleName ImageAreaFlickerIcon;

    @SerializedName("image_area_index")
    public static final PromotionCardModuleName ImageAreaIndex;

    @SerializedName("image_area_module")
    public static final PromotionCardModuleName ImageAreaModule;

    @SerializedName("image_area_status_tag")
    public static final PromotionCardModuleName ImageAreaStatusTag;

    @SerializedName("info_area_benefit_label_module")
    public static final PromotionCardModuleName InfoAreaBenefitLabelModule;

    @SerializedName("info_area_benefit_label_text_module")
    public static final PromotionCardModuleName InfoAreaBenefitLabelTextModule;

    @SerializedName("info_area_inner_module")
    public static final PromotionCardModuleName InfoAreaInnerModule;

    @SerializedName("info_area_module")
    public static final PromotionCardModuleName InfoAreaModule;

    @SerializedName("info_area_sale_point_module")
    public static final PromotionCardModuleName InfoAreaSalePointModule;

    @SerializedName("info_area_seckill_module")
    public static final PromotionCardModuleName InfoAreaSecKillModule;

    @SerializedName("info_area_seckill_text_module")
    public static final PromotionCardModuleName InfoAreaSecKillTextModule;

    @SerializedName("info_area_user_right_label_module")
    public static final PromotionCardModuleName InfoAreaUserRightLabelModule;

    @SerializedName("origin_price_area_decimal_module")
    public static final PromotionCardModuleName OriginPriceAreaDecimalModule;

    @SerializedName("origin_price_area_integer_module")
    public static final PromotionCardModuleName OriginPriceAreaIntegerModule;

    @SerializedName("origin_price_area_prefix_module")
    public static final PromotionCardModuleName OriginPriceAreaPrefixModule;

    @SerializedName("origin_price_area_suffix_module")
    public static final PromotionCardModuleName OriginPriceAreaSuffixModule;

    @SerializedName("origin_price_area_yuan_module")
    public static final PromotionCardModuleName OriginPriceAreaYuanModule;

    @SerializedName("parent")
    public static final PromotionCardModuleName Parent;

    @SerializedName("price_area_decimal_module")
    public static final PromotionCardModuleName PriceAreaDecimalModule;

    @SerializedName("price_area_integer_module")
    public static final PromotionCardModuleName PriceAreaIntegerModule;

    @SerializedName("price_area_integer_text_module")
    public static final PromotionCardModuleName PriceAreaIntegerTextModule;

    @SerializedName("price_area_module")
    public static final PromotionCardModuleName PriceAreaModule;

    @SerializedName("price_area_prefix_module")
    public static final PromotionCardModuleName PriceAreaPrefixModule;

    @SerializedName("price_area_suffix_module")
    public static final PromotionCardModuleName PriceAreaSuffixModule;

    @SerializedName("price_area_yuan_module")
    public static final PromotionCardModuleName PriceAreaYuanModule;

    @SerializedName("stepper_icon")
    public static final PromotionCardModuleName StepperIcon;

    @SerializedName("stepper_label")
    public static final PromotionCardModuleName StepperLabel;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public static final PromotionCardModuleName Title;

    @SerializedName("title_tag")
    public static final PromotionCardModuleName TitleTag;

    @SerializedName("top_module")
    public static final PromotionCardModuleName TopModule;
    public final String moduleName;

    public static EnumEntries<PromotionCardModuleName> getEntries() {
        return $ENTRIES;
    }

    public final String getModuleName() {
        return this.moduleName;
    }

    public static PromotionCardModuleName[] values() {
        return (PromotionCardModuleName[]) $VALUES.clone();
    }

    static {
        PromotionCardModuleName promotionCardModuleName = new PromotionCardModuleName("Title", 0, MiPushMessage.KEY_TITLE);
        Title = promotionCardModuleName;
        PromotionCardModuleName promotionCardModuleName2 = new PromotionCardModuleName("TitleTag", 1, "title_tag");
        TitleTag = promotionCardModuleName2;
        PromotionCardModuleName promotionCardModuleName3 = new PromotionCardModuleName("ImageAreaIndex", 2, "image_area_index");
        ImageAreaIndex = promotionCardModuleName3;
        PromotionCardModuleName promotionCardModuleName4 = new PromotionCardModuleName("ImageAreaBottomTip", 3, "image_area_bottom_tip");
        ImageAreaBottomTip = promotionCardModuleName4;
        PromotionCardModuleName promotionCardModuleName5 = new PromotionCardModuleName("ImageAreaStatusTag", 4, "image_area_status_tag");
        ImageAreaStatusTag = promotionCardModuleName5;
        PromotionCardModuleName promotionCardModuleName6 = new PromotionCardModuleName("ImageAreaFlickerIcon", 5, "image_flicker_icon");
        ImageAreaFlickerIcon = promotionCardModuleName6;
        PromotionCardModuleName promotionCardModuleName7 = new PromotionCardModuleName("ImageAreaExplainingBar", 6, "image_area_explaining_bar");
        ImageAreaExplainingBar = promotionCardModuleName7;
        PromotionCardModuleName promotionCardModuleName8 = new PromotionCardModuleName("ImageAreaExplainingBarTip", 7, "image_area_explaining_bar_tip");
        ImageAreaExplainingBarTip = promotionCardModuleName8;
        PromotionCardModuleName promotionCardModuleName9 = new PromotionCardModuleName("ImageAreaExplainingBarAnim", 8, "image_area_explaining_bar_anim");
        ImageAreaExplainingBarAnim = promotionCardModuleName9;
        PromotionCardModuleName promotionCardModuleName10 = new PromotionCardModuleName("ImageAreaModule", 9, "image_area_module");
        ImageAreaModule = promotionCardModuleName10;
        PromotionCardModuleName promotionCardModuleName11 = new PromotionCardModuleName("InfoAreaModule", 10, "info_area_module");
        InfoAreaModule = promotionCardModuleName11;
        PromotionCardModuleName promotionCardModuleName12 = new PromotionCardModuleName("InfoAreaInnerModule", 11, "info_area_inner_module");
        InfoAreaInnerModule = promotionCardModuleName12;
        PromotionCardModuleName promotionCardModuleName13 = new PromotionCardModuleName("InfoAreaSalePointModule", 12, "info_area_sale_point_module");
        InfoAreaSalePointModule = promotionCardModuleName13;
        PromotionCardModuleName promotionCardModuleName14 = new PromotionCardModuleName("InfoAreaUserRightLabelModule", 13, "info_area_user_right_label_module");
        InfoAreaUserRightLabelModule = promotionCardModuleName14;
        PromotionCardModuleName promotionCardModuleName15 = new PromotionCardModuleName("InfoAreaBenefitLabelModule", 14, "info_area_benefit_label_module");
        InfoAreaBenefitLabelModule = promotionCardModuleName15;
        PromotionCardModuleName promotionCardModuleName16 = new PromotionCardModuleName("InfoAreaBenefitLabelTextModule", 15, "info_area_benefit_label_text_module");
        InfoAreaBenefitLabelTextModule = promotionCardModuleName16;
        PromotionCardModuleName promotionCardModuleName17 = new PromotionCardModuleName("InfoAreaSecKillModule", 16, "info_area_seckill_module");
        InfoAreaSecKillModule = promotionCardModuleName17;
        PromotionCardModuleName promotionCardModuleName18 = new PromotionCardModuleName("InfoAreaSecKillTextModule", 17, "info_area_seckill_text_module");
        InfoAreaSecKillTextModule = promotionCardModuleName18;
        PromotionCardModuleName promotionCardModuleName19 = new PromotionCardModuleName("PriceAreaModule", 18, "price_area_module");
        PriceAreaModule = promotionCardModuleName19;
        PromotionCardModuleName promotionCardModuleName20 = new PromotionCardModuleName("PriceAreaIntegerTextModule", 19, "price_area_integer_text_module");
        PriceAreaIntegerTextModule = promotionCardModuleName20;
        PromotionCardModuleName promotionCardModuleName21 = new PromotionCardModuleName("PriceAreaIntegerModule", 20, "price_area_integer_module");
        PriceAreaIntegerModule = promotionCardModuleName21;
        PromotionCardModuleName promotionCardModuleName22 = new PromotionCardModuleName("PriceAreaDecimalModule", 21, "price_area_decimal_module");
        PriceAreaDecimalModule = promotionCardModuleName22;
        PromotionCardModuleName promotionCardModuleName23 = new PromotionCardModuleName("PriceAreaYuanModule", 22, "price_area_yuan_module");
        PriceAreaYuanModule = promotionCardModuleName23;
        PromotionCardModuleName promotionCardModuleName24 = new PromotionCardModuleName("PriceAreaPrefixModule", 23, "price_area_prefix_module");
        PriceAreaPrefixModule = promotionCardModuleName24;
        PromotionCardModuleName promotionCardModuleName25 = new PromotionCardModuleName("PriceAreaSuffixModule", 24, "price_area_suffix_module");
        PriceAreaSuffixModule = promotionCardModuleName25;
        PromotionCardModuleName promotionCardModuleName26 = new PromotionCardModuleName("OriginPriceAreaIntegerModule", 25, "origin_price_area_integer_module");
        OriginPriceAreaIntegerModule = promotionCardModuleName26;
        PromotionCardModuleName promotionCardModuleName27 = new PromotionCardModuleName("OriginPriceAreaDecimalModule", 26, "origin_price_area_decimal_module");
        OriginPriceAreaDecimalModule = promotionCardModuleName27;
        PromotionCardModuleName promotionCardModuleName28 = new PromotionCardModuleName("OriginPriceAreaYuanModule", 27, "origin_price_area_yuan_module");
        OriginPriceAreaYuanModule = promotionCardModuleName28;
        PromotionCardModuleName promotionCardModuleName29 = new PromotionCardModuleName("OriginPriceAreaPrefixModule", 28, "origin_price_area_prefix_module");
        OriginPriceAreaPrefixModule = promotionCardModuleName29;
        PromotionCardModuleName promotionCardModuleName30 = new PromotionCardModuleName("OriginPriceAreaSuffixModule", 29, "origin_price_area_suffix_module");
        OriginPriceAreaSuffixModule = promotionCardModuleName30;
        PromotionCardModuleName promotionCardModuleName31 = new PromotionCardModuleName("DescPriceAreaModule", 30, "desc_price_area_module");
        DescPriceAreaModule = promotionCardModuleName31;
        PromotionCardModuleName promotionCardModuleName32 = new PromotionCardModuleName("ButtonAreaModule", 31, "button_area_module");
        ButtonAreaModule = promotionCardModuleName32;
        PromotionCardModuleName promotionCardModuleName33 = new PromotionCardModuleName("AddCartModule", 32, "add_cart_module");
        AddCartModule = promotionCardModuleName33;
        PromotionCardModuleName promotionCardModuleName34 = new PromotionCardModuleName("BuyModule", 33, "buy_module");
        BuyModule = promotionCardModuleName34;
        PromotionCardModuleName promotionCardModuleName35 = new PromotionCardModuleName("BottomModule", 34, "bottom_module");
        BottomModule = promotionCardModuleName35;
        PromotionCardModuleName promotionCardModuleName36 = new PromotionCardModuleName("TopModule", 35, "top_module");
        TopModule = promotionCardModuleName36;
        PromotionCardModuleName promotionCardModuleName37 = new PromotionCardModuleName("CloseModule", 36, "close_module");
        CloseModule = promotionCardModuleName37;
        PromotionCardModuleName promotionCardModuleName38 = new PromotionCardModuleName("Parent", 37, "parent");
        Parent = promotionCardModuleName38;
        PromotionCardModuleName promotionCardModuleName39 = new PromotionCardModuleName("CardModule", 38, "card_module");
        CardModule = promotionCardModuleName39;
        PromotionCardModuleName promotionCardModuleName40 = new PromotionCardModuleName("StepperIcon", 39, "stepper_icon");
        StepperIcon = promotionCardModuleName40;
        PromotionCardModuleName promotionCardModuleName41 = new PromotionCardModuleName("StepperLabel", 40, "stepper_label");
        StepperLabel = promotionCardModuleName41;
        PromotionCardModuleName promotionCardModuleName42 = new PromotionCardModuleName("HotAtmosphere", 41, "hot_atmosphere");
        HotAtmosphere = promotionCardModuleName42;
        PromotionCardModuleName[] promotionCardModuleNameArr = {promotionCardModuleName, promotionCardModuleName2, promotionCardModuleName3, promotionCardModuleName4, promotionCardModuleName5, promotionCardModuleName6, promotionCardModuleName7, promotionCardModuleName8, promotionCardModuleName9, promotionCardModuleName10, promotionCardModuleName11, promotionCardModuleName12, promotionCardModuleName13, promotionCardModuleName14, promotionCardModuleName15, promotionCardModuleName16, promotionCardModuleName17, promotionCardModuleName18, promotionCardModuleName19, promotionCardModuleName20, promotionCardModuleName21, promotionCardModuleName22, promotionCardModuleName23, promotionCardModuleName24, promotionCardModuleName25, promotionCardModuleName26, promotionCardModuleName27, promotionCardModuleName28, promotionCardModuleName29, promotionCardModuleName30, promotionCardModuleName31, promotionCardModuleName32, promotionCardModuleName33, promotionCardModuleName34, promotionCardModuleName35, promotionCardModuleName36, promotionCardModuleName37, promotionCardModuleName38, promotionCardModuleName39, promotionCardModuleName40, promotionCardModuleName41, promotionCardModuleName42};
        $VALUES = promotionCardModuleNameArr;
        $ENTRIES = EnumEntriesKt.enumEntries(promotionCardModuleNameArr);
        Companion = new C0OJX();
    }

    public static PromotionCardModuleName valueOf(String str) {
        return (PromotionCardModuleName) Enum.valueOf(PromotionCardModuleName.class, str);
    }

    public PromotionCardModuleName(String str, int i, String str2) {
        this.moduleName = str2;
    }
}
