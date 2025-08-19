package com.bytedance.android.ug.legacy.api.desktopguide.enums;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes19.dex */
public final class GuideStrategyEnum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GuideStrategyEnum[] $VALUES;
    public static final GuideStrategyEnum ALIEN_CARD;
    public static final GuideStrategyEnum BUSINESS_UI_GUIDE;
    public static final GuideStrategyEnum COUPON_HALF_SCREEN;
    public static final GuideStrategyEnum COUPON_RETAIN_POPUP;
    public static final GuideStrategyEnum HALF_SCREEN;
    public static final GuideStrategyEnum HOME_TAB_BUBBLE;
    public static final GuideStrategyEnum IMAGE_SNACKBAR;
    public static final GuideStrategyEnum INCENTIVE_HALF_SCREEN;
    public static final GuideStrategyEnum INCENTIVE_REWARD_POPUP;
    public static final GuideStrategyEnum INCENTIVE_REWARD_SCREEN;
    public static final GuideStrategyEnum MEDIA_HALF_SCREEN;
    public static final GuideStrategyEnum MEDIA_RETAIN_POPUP;
    public static final GuideStrategyEnum MID_SNACK_BAR;
    public static final GuideStrategyEnum NONE_GUIDE;
    public static final GuideStrategyEnum RETAIN_POPUP;
    public static final GuideStrategyEnum SNACKBAR;
    public final String type;

    public static EnumEntries<GuideStrategyEnum> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }

    public static GuideStrategyEnum[] values() {
        return (GuideStrategyEnum[]) $VALUES.clone();
    }

    static {
        GuideStrategyEnum guideStrategyEnum = new GuideStrategyEnum("IMAGE_SNACKBAR", 0, "image_snackbar");
        IMAGE_SNACKBAR = guideStrategyEnum;
        GuideStrategyEnum guideStrategyEnum2 = new GuideStrategyEnum("SNACKBAR", 1, "snackbar");
        SNACKBAR = guideStrategyEnum2;
        GuideStrategyEnum guideStrategyEnum3 = new GuideStrategyEnum("ALIEN_CARD", 2, "alien_card");
        ALIEN_CARD = guideStrategyEnum3;
        GuideStrategyEnum guideStrategyEnum4 = new GuideStrategyEnum("COUPON_HALF_SCREEN", 3, "coupon_half_screen");
        COUPON_HALF_SCREEN = guideStrategyEnum4;
        GuideStrategyEnum guideStrategyEnum5 = new GuideStrategyEnum("COUPON_RETAIN_POPUP", 4, "coupon_retain_popup");
        COUPON_RETAIN_POPUP = guideStrategyEnum5;
        GuideStrategyEnum guideStrategyEnum6 = new GuideStrategyEnum("INCENTIVE_HALF_SCREEN", 5, "incentive_half_screen");
        INCENTIVE_HALF_SCREEN = guideStrategyEnum6;
        GuideStrategyEnum guideStrategyEnum7 = new GuideStrategyEnum("INCENTIVE_REWARD_POPUP", 6, "incentive_reward_popup");
        INCENTIVE_REWARD_POPUP = guideStrategyEnum7;
        GuideStrategyEnum guideStrategyEnum8 = new GuideStrategyEnum("INCENTIVE_REWARD_SCREEN", 7, "incentive_reward_screen");
        INCENTIVE_REWARD_SCREEN = guideStrategyEnum8;
        GuideStrategyEnum guideStrategyEnum9 = new GuideStrategyEnum("HOME_TAB_BUBBLE", 8, "home_tab_bubble");
        HOME_TAB_BUBBLE = guideStrategyEnum9;
        GuideStrategyEnum guideStrategyEnum10 = new GuideStrategyEnum("HALF_SCREEN", 9, "half_screen");
        HALF_SCREEN = guideStrategyEnum10;
        GuideStrategyEnum guideStrategyEnum11 = new GuideStrategyEnum("RETAIN_POPUP", 10, "retain_popup");
        RETAIN_POPUP = guideStrategyEnum11;
        GuideStrategyEnum guideStrategyEnum12 = new GuideStrategyEnum("MEDIA_HALF_SCREEN", 11, "media_half_screen");
        MEDIA_HALF_SCREEN = guideStrategyEnum12;
        GuideStrategyEnum guideStrategyEnum13 = new GuideStrategyEnum("MEDIA_RETAIN_POPUP", 12, "media_retain_popup");
        MEDIA_RETAIN_POPUP = guideStrategyEnum13;
        GuideStrategyEnum guideStrategyEnum14 = new GuideStrategyEnum("NONE_GUIDE", 13, "none_guide");
        NONE_GUIDE = guideStrategyEnum14;
        GuideStrategyEnum guideStrategyEnum15 = new GuideStrategyEnum("MID_SNACK_BAR", 14, "mid_snack_bar");
        MID_SNACK_BAR = guideStrategyEnum15;
        GuideStrategyEnum guideStrategyEnum16 = new GuideStrategyEnum("BUSINESS_UI_GUIDE", 15, "business_ui_guide");
        BUSINESS_UI_GUIDE = guideStrategyEnum16;
        GuideStrategyEnum[] guideStrategyEnumArr = {guideStrategyEnum, guideStrategyEnum2, guideStrategyEnum3, guideStrategyEnum4, guideStrategyEnum5, guideStrategyEnum6, guideStrategyEnum7, guideStrategyEnum8, guideStrategyEnum9, guideStrategyEnum10, guideStrategyEnum11, guideStrategyEnum12, guideStrategyEnum13, guideStrategyEnum14, guideStrategyEnum15, guideStrategyEnum16};
        $VALUES = guideStrategyEnumArr;
        $ENTRIES = EnumEntriesKt.enumEntries(guideStrategyEnumArr);
    }

    public static GuideStrategyEnum valueOf(String str) {
        return (GuideStrategyEnum) Enum.valueOf(GuideStrategyEnum.class, str);
    }

    public GuideStrategyEnum(String str, int i, String str2) {
        this.type = str2;
    }
}
