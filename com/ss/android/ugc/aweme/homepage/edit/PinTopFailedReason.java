package com.ss.android.ugc.aweme.homepage.edit;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class PinTopFailedReason {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PinTopFailedReason[] $VALUES;
    public static final PinTopFailedReason ALREADY_IN_RIGHT_POSITION;
    public static final PinTopFailedReason BUBBLE_TOO_LONG;
    public static final PinTopFailedReason BUSINESS_MODIFY_CONFIG_ERROR;
    public static final PinTopFailedReason CHANGE_TAB_FAILED;
    public static final PinTopFailedReason COMPONENT_ID_NOT_REGISTER;
    public static final PinTopFailedReason HIT_STRATEGY_CONTROL;
    public static final PinTopFailedReason INTERCEPT_BY_OTHER;
    public static final PinTopFailedReason IN_ELDER_MODE;
    public static final PinTopFailedReason IN_LARGE_FONT_MODE;
    public static final PinTopFailedReason NOT_IN_TAB;
    public static final PinTopFailedReason NO_EDIT_ABILITY;
    public static final PinTopFailedReason OTHER_POP_VIEW_SHOWING;
    public static final PinTopFailedReason PINTOP_CONFIG_BAN;
    public static final PinTopFailedReason PINTOP_CONFIG_COMMON_SNACKBAR;
    public static final PinTopFailedReason PINTOP_CONFIG_ERROR;
    public static final PinTopFailedReason PINTOP_STYLE_CONFIG_ERROR;
    public static final PinTopFailedReason PINTOP_STYLE_UNMATCHED;
    public static final PinTopFailedReason PROCESSING_RENDER;
    public static final PinTopFailedReason RICH_PIC_URL_DOWNLOAD_FAIL;
    public static final PinTopFailedReason SUCCESS;
    public static final PinTopFailedReason TAB_IS_HIDE;
    public static final PinTopFailedReason TAB_NOT_EXIST;
    public static final PinTopFailedReason TITLE_CONTAINER_NOT_SHOW;
    public static final PinTopFailedReason UNKNOWN;
    public static final PinTopFailedReason UNKNOWN_PINTOP_STYLE;
    public static final PinTopFailedReason USER_NOT_CLICK_GUIDE_BUBBLE;
    public static final PinTopFailedReason USER_NOT_CONFIRM_SECOND_CONFIRM_PANEL;
    public static final PinTopFailedReason USER_NOT_LOGIN;
    public final int errorCode;

    public static EnumEntries<PinTopFailedReason> getEntries() {
        return $ENTRIES;
    }

    public final int getErrorCode() {
        return this.errorCode;
    }

    public static PinTopFailedReason[] values() {
        return (PinTopFailedReason[]) $VALUES.clone();
    }

    static {
        PinTopFailedReason pinTopFailedReason = new PinTopFailedReason("SUCCESS", 0, 0);
        SUCCESS = pinTopFailedReason;
        PinTopFailedReason pinTopFailedReason2 = new PinTopFailedReason("UNKNOWN", 1, -1);
        UNKNOWN = pinTopFailedReason2;
        PinTopFailedReason pinTopFailedReason3 = new PinTopFailedReason("NO_EDIT_ABILITY", 2, 1);
        NO_EDIT_ABILITY = pinTopFailedReason3;
        PinTopFailedReason pinTopFailedReason4 = new PinTopFailedReason("COMPONENT_ID_NOT_REGISTER", 3, 2);
        COMPONENT_ID_NOT_REGISTER = pinTopFailedReason4;
        PinTopFailedReason pinTopFailedReason5 = new PinTopFailedReason("NOT_IN_TAB", 4, 3);
        NOT_IN_TAB = pinTopFailedReason5;
        PinTopFailedReason pinTopFailedReason6 = new PinTopFailedReason("ALREADY_IN_RIGHT_POSITION", 5, 4);
        ALREADY_IN_RIGHT_POSITION = pinTopFailedReason6;
        PinTopFailedReason pinTopFailedReason7 = new PinTopFailedReason("OTHER_POP_VIEW_SHOWING", 6, 5);
        OTHER_POP_VIEW_SHOWING = pinTopFailedReason7;
        PinTopFailedReason pinTopFailedReason8 = new PinTopFailedReason("TAB_IS_HIDE", 7, 6);
        TAB_IS_HIDE = pinTopFailedReason8;
        PinTopFailedReason pinTopFailedReason9 = new PinTopFailedReason("PROCESSING_RENDER", 8, 7);
        PROCESSING_RENDER = pinTopFailedReason9;
        PinTopFailedReason pinTopFailedReason10 = new PinTopFailedReason("USER_NOT_LOGIN", 9, 8);
        USER_NOT_LOGIN = pinTopFailedReason10;
        PinTopFailedReason pinTopFailedReason11 = new PinTopFailedReason("IN_ELDER_MODE", 10, 9);
        IN_ELDER_MODE = pinTopFailedReason11;
        PinTopFailedReason pinTopFailedReason12 = new PinTopFailedReason("IN_LARGE_FONT_MODE", 11, 10);
        IN_LARGE_FONT_MODE = pinTopFailedReason12;
        PinTopFailedReason pinTopFailedReason13 = new PinTopFailedReason("BUBBLE_TOO_LONG", 12, 11);
        BUBBLE_TOO_LONG = pinTopFailedReason13;
        PinTopFailedReason pinTopFailedReason14 = new PinTopFailedReason("TAB_NOT_EXIST", 13, 12);
        TAB_NOT_EXIST = pinTopFailedReason14;
        PinTopFailedReason pinTopFailedReason15 = new PinTopFailedReason("PINTOP_CONFIG_BAN", 14, 13);
        PINTOP_CONFIG_BAN = pinTopFailedReason15;
        PinTopFailedReason pinTopFailedReason16 = new PinTopFailedReason("PINTOP_CONFIG_COMMON_SNACKBAR", 15, 14);
        PINTOP_CONFIG_COMMON_SNACKBAR = pinTopFailedReason16;
        PinTopFailedReason pinTopFailedReason17 = new PinTopFailedReason("PINTOP_CONFIG_ERROR", 16, 15);
        PINTOP_CONFIG_ERROR = pinTopFailedReason17;
        PinTopFailedReason pinTopFailedReason18 = new PinTopFailedReason("TITLE_CONTAINER_NOT_SHOW", 17, 16);
        TITLE_CONTAINER_NOT_SHOW = pinTopFailedReason18;
        PinTopFailedReason pinTopFailedReason19 = new PinTopFailedReason("PINTOP_STYLE_UNMATCHED", 18, 17);
        PINTOP_STYLE_UNMATCHED = pinTopFailedReason19;
        PinTopFailedReason pinTopFailedReason20 = new PinTopFailedReason("UNKNOWN_PINTOP_STYLE", 19, 18);
        UNKNOWN_PINTOP_STYLE = pinTopFailedReason20;
        PinTopFailedReason pinTopFailedReason21 = new PinTopFailedReason("PINTOP_STYLE_CONFIG_ERROR", 20, 19);
        PINTOP_STYLE_CONFIG_ERROR = pinTopFailedReason21;
        PinTopFailedReason pinTopFailedReason22 = new PinTopFailedReason("RICH_PIC_URL_DOWNLOAD_FAIL", 21, 20);
        RICH_PIC_URL_DOWNLOAD_FAIL = pinTopFailedReason22;
        PinTopFailedReason pinTopFailedReason23 = new PinTopFailedReason("INTERCEPT_BY_OTHER", 22, 21);
        INTERCEPT_BY_OTHER = pinTopFailedReason23;
        PinTopFailedReason pinTopFailedReason24 = new PinTopFailedReason("BUSINESS_MODIFY_CONFIG_ERROR", 23, 22);
        BUSINESS_MODIFY_CONFIG_ERROR = pinTopFailedReason24;
        PinTopFailedReason pinTopFailedReason25 = new PinTopFailedReason("HIT_STRATEGY_CONTROL", 24, 99);
        HIT_STRATEGY_CONTROL = pinTopFailedReason25;
        PinTopFailedReason pinTopFailedReason26 = new PinTopFailedReason("USER_NOT_CLICK_GUIDE_BUBBLE", 25, 101);
        USER_NOT_CLICK_GUIDE_BUBBLE = pinTopFailedReason26;
        PinTopFailedReason pinTopFailedReason27 = new PinTopFailedReason("USER_NOT_CONFIRM_SECOND_CONFIRM_PANEL", 26, 201);
        USER_NOT_CONFIRM_SECOND_CONFIRM_PANEL = pinTopFailedReason27;
        PinTopFailedReason pinTopFailedReason28 = new PinTopFailedReason("CHANGE_TAB_FAILED", 27, 202);
        CHANGE_TAB_FAILED = pinTopFailedReason28;
        PinTopFailedReason[] pinTopFailedReasonArr = {pinTopFailedReason, pinTopFailedReason2, pinTopFailedReason3, pinTopFailedReason4, pinTopFailedReason5, pinTopFailedReason6, pinTopFailedReason7, pinTopFailedReason8, pinTopFailedReason9, pinTopFailedReason10, pinTopFailedReason11, pinTopFailedReason12, pinTopFailedReason13, pinTopFailedReason14, pinTopFailedReason15, pinTopFailedReason16, pinTopFailedReason17, pinTopFailedReason18, pinTopFailedReason19, pinTopFailedReason20, pinTopFailedReason21, pinTopFailedReason22, pinTopFailedReason23, pinTopFailedReason24, pinTopFailedReason25, pinTopFailedReason26, pinTopFailedReason27, pinTopFailedReason28};
        $VALUES = pinTopFailedReasonArr;
        $ENTRIES = EnumEntriesKt.enumEntries(pinTopFailedReasonArr);
    }

    public static PinTopFailedReason valueOf(String str) {
        return (PinTopFailedReason) Enum.valueOf(PinTopFailedReason.class, str);
    }

    public final FailRetryType getFailRetryType(String str) {
        int i = this.errorCode;
        if (i != NO_EDIT_ABILITY.errorCode && i != COMPONENT_ID_NOT_REGISTER.errorCode && i != BUBBLE_TOO_LONG.errorCode) {
            if (i != IN_ELDER_MODE.errorCode && i != IN_LARGE_FONT_MODE.errorCode) {
                if (i == USER_NOT_LOGIN.errorCode) {
                    return FailRetryType.NEED_CHANGE_ACCOUNT;
                }
                if (i != OTHER_POP_VIEW_SHOWING.errorCode && i != TAB_IS_HIDE.errorCode && i != PROCESSING_RENDER.errorCode && i != USER_NOT_CLICK_GUIDE_BUBBLE.errorCode && i != USER_NOT_CONFIRM_SECOND_CONFIRM_PANEL.errorCode && i != CHANGE_TAB_FAILED.errorCode) {
                    if (i == HIT_STRATEGY_CONTROL.errorCode) {
                        if (Intrinsics.areEqual(str, "pt_tab_stay_time_limit")) {
                            return FailRetryType.TRY_AGAIN_LATER;
                        }
                        return FailRetryType.AFFECTED_BY_FREQUENCY_CONTROL;
                    }
                    return FailRetryType.OTHER;
                }
                return FailRetryType.TRY_AGAIN_LATER;
            }
            return FailRetryType.NEED_COLD_LAUNCH;
        }
        return FailRetryType.NEED_COLD_LAUNCH_OR_CHANGE_ACCOUNT;
    }

    public PinTopFailedReason(String str, int i, int i2) {
        this.errorCode = i2;
    }
}
