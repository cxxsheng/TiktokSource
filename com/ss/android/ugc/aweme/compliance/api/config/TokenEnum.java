package com.ss.android.ugc.aweme.compliance.api.config;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes22.dex */
public final class TokenEnum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TokenEnum[] $VALUES;
    public static final TokenEnum BASE_TEENAGER_PAGE_CLICK_CLOSE;
    public static final TokenEnum CACHE_AND_PROCESS_COMPLIANCE_SETTINGS;
    public static final TokenEnum CERTIFICATION_PAGE_CHECK_BLOCK_STATE_AFTER_TIME_OUT;
    public static final TokenEnum CERTIFICATION_PAGE_CHECK_BLOCK_STATE_AT_WARM_START;
    public static final TokenEnum CERTIFICATION_PAGE_CHECK_BLOCK_TIME_EXPIRE_AT_START;
    public static final TokenEnum CERTIFICATION_PAGE_DESTROY;
    public static final TokenEnum CERTIFICATION_PAGE_VERIFY_AGE;
    public static final TokenEnum CERTIFICATION_PAGE_VERIFY_GUARDIAN;
    public static final TokenEnum CLEAN_U14_TEENAGER_STATUS;
    public static final TokenEnum COLD_START_TFE_FAIL_AND_RETRY;
    public static final TokenEnum COLD_START_TFE_NO_NET_WORK_FAIL_AND_RETRY;
    public static final TokenEnum COMPLIANCE_PRESENTER_RETRY_V1;
    public static final TokenEnum COMPLIANCE_PRESENTER_RETRY_V2;
    public static final TokenEnum CONFIRM_PROTECTION_PASSWORD_SUCCESS_FROM_U14_GROW;
    public static final TokenEnum DEBUG_TOOLS_OPEN_TEEN_MODE;
    public static final TokenEnum DIALOG_QUICK_SWITCH_TEEN_MODE_STATE;
    public static final TokenEnum DID_EMPTY_CHANGED_AND_RETRY;
    public static final TokenEnum EXIT_TEENAGER_MODE_AFTER_OVER14;
    public static final TokenEnum GUARDIAN_PLATFORM_JS_BROADCAST_EVENT;
    public static final TokenEnum GUARDIAN_PLATFORM_STATE_CHANGED_ASYNC;
    public static final TokenEnum GUARDIAN_PLATFORM_STATE_CHANGED_SYNC;
    public static final TokenEnum HIGH_PRIORITY_DIALOG_STATE_CHANGED;
    public static final TokenEnum NEW_VERSION_SETTING_PAGE_CLICK_PROTECTION;
    public static final TokenEnum NEW_VERSION_SETTING_PAGE_UPDATE_SETTING_BEFORE_LOGOUT;
    public static final TokenEnum NORMAL_CLOSE_TEEN_MODE_THROUGH_DESC_PAGE;
    public static final TokenEnum OPEN_TEENAGER_MODE_DIRECT_BY_NEW_INTRO_PAGE;
    public static final TokenEnum OPEN_TEENAGER_MODE_DIRECT_BY_TEEN_DIALOG;
    public static final TokenEnum PAGE_COMPLIANCE_PROTECTION_DESC_UPDATE_STATE_SUCCESS;
    public static final TokenEnum PAGE_NEW_SET_TIME_LOCK_UPDATE_STATE_SUCCESS;
    public static final TokenEnum PAGE_NEW_USER_AGE_CONFIRM_CHECK_RESULT;
    public static final TokenEnum PAGE_PROFILE_QUICK_CLOSE_TEEN_MODE;
    public static final TokenEnum PAGE_PROFILE_QUICK_OPEN_TEEN_MODE;
    public static final TokenEnum PAGE_TEENAGER_PROFILE_EDIT_CLICK_BACK_BUTTON;
    public static final TokenEnum PAGE_TEENAGER_PROFILE_EDIT_CLICK_FINISH_BUTTON;
    public static final TokenEnum PAGE_TEENAGER_PROFILE_EDIT_CLICK_SYSTEM_BACK_BUTTON;
    public static final TokenEnum PARENT_PLATFORM_IM_SHARE_CHECK;
    public static final TokenEnum PROFILE_EDIT_PAGE_USER_BIRTHDAY_CHANGED;
    public static final TokenEnum REGET_SETTINGS_AFTER_LOGIN;
    public static final TokenEnum REGET_SETTINGS_AFTER_LOGOUT;
    public static final TokenEnum REGET_SETTINGS_AFTER_SWITCH_ACCOUNT;
    public static final TokenEnum REGET_SETTINGS_WHEN_RECEIVE_SERVER_STATUS_CHANGE;
    public static final TokenEnum REGET_SETTINGS_WITH_DID_UPDATE_AFTER_LOGOUT;
    public static final TokenEnum SET_PROTECTION_PASSWORD_SUCCESS;
    public static final TokenEnum SET_PROTECTION_PASSWORD_SUCCESS_AND_PROCESS_SETTING_STATUS;
    public static final TokenEnum SLIDE_SETTING_PAGE_CLICK_PROTECTION;
    public static final TokenEnum TEENAGER_DEVICE_MINOR_MODE_STATE_CHANGED_AND_RESTART;
    public static final TokenEnum TEENAGER_MAIN_PAGE_ON_CREATE;
    public static final TokenEnum TEENAGER_MODE_JS_BROADCAST_EVENT_CHANGED;
    public static final TokenEnum TEENAGER_MODE_STATE_CHANGED_AND_RESTART;
    public static final TokenEnum TEENAGER_NOTICE_PAGE_CLICK_CLOSE;
    public static final TokenEnum TEENAGER_SETTING_PAGE_UPDATE_SETTING_BEFORE_LOGOUT;
    public static final TokenEnum TEENAGER_SLIDE_SETTING_PAGE_CLICK_PROTECTION;
    public static final TokenEnum TEEN_MODE_INTRO_PAGE;
    public static final TokenEnum TEEN_NEW_USER_AGE_SELECT_PAGE;
    public static final TokenEnum TEEN_NEW_USER_PASSWORD_PAGE;
    public static final TokenEnum TEEN_NEW_USER_PHONE_PAGE;
    public static final TokenEnum TEEN_NEW_USER_VERIFY_SUCCESS_PAGE;
    public static final TokenEnum TEEN_STATE_CHANGE_IN_TFE_REQUEST;
    public final String value;

    public static EnumEntries<TokenEnum> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static TokenEnum[] values() {
        return (TokenEnum[]) $VALUES.clone();
    }

    static {
        TokenEnum tokenEnum = new TokenEnum("CERTIFICATION_PAGE_VERIFY_AGE", 0, "certification_page_verify_age");
        CERTIFICATION_PAGE_VERIFY_AGE = tokenEnum;
        TokenEnum tokenEnum2 = new TokenEnum("CERTIFICATION_PAGE_VERIFY_GUARDIAN", 1, "certification_page_verify_guardian");
        CERTIFICATION_PAGE_VERIFY_GUARDIAN = tokenEnum2;
        TokenEnum tokenEnum3 = new TokenEnum("TEENAGER_MODE_JS_BROADCAST_EVENT_CHANGED", 2, "teenager_mode_js_broadcast_event_changed");
        TEENAGER_MODE_JS_BROADCAST_EVENT_CHANGED = tokenEnum3;
        TokenEnum tokenEnum4 = new TokenEnum("DID_EMPTY_CHANGED_AND_RETRY", 3, "did_empty_changed_and_retry");
        DID_EMPTY_CHANGED_AND_RETRY = tokenEnum4;
        TokenEnum tokenEnum5 = new TokenEnum("EXIT_TEENAGER_MODE_AFTER_OVER14", 4, "exit_teenager_mode_after_over14");
        EXIT_TEENAGER_MODE_AFTER_OVER14 = tokenEnum5;
        TokenEnum tokenEnum6 = new TokenEnum("CLEAN_U14_TEENAGER_STATUS", 5, "clean_u14_teenager_status");
        CLEAN_U14_TEENAGER_STATUS = tokenEnum6;
        TokenEnum tokenEnum7 = new TokenEnum("CERTIFICATION_PAGE_CHECK_BLOCK_TIME_EXPIRE_AT_START", 6, "certification_page_check_block_time_expire_at_start");
        CERTIFICATION_PAGE_CHECK_BLOCK_TIME_EXPIRE_AT_START = tokenEnum7;
        TokenEnum tokenEnum8 = new TokenEnum("CERTIFICATION_PAGE_CHECK_BLOCK_STATE_AT_WARM_START", 7, "certification_page_check_block_state_at_warm_start");
        CERTIFICATION_PAGE_CHECK_BLOCK_STATE_AT_WARM_START = tokenEnum8;
        TokenEnum tokenEnum9 = new TokenEnum("CERTIFICATION_PAGE_CHECK_BLOCK_STATE_AFTER_TIME_OUT", 8, "certification_page_check_block_state_after_time_out");
        CERTIFICATION_PAGE_CHECK_BLOCK_STATE_AFTER_TIME_OUT = tokenEnum9;
        TokenEnum tokenEnum10 = new TokenEnum("CERTIFICATION_PAGE_DESTROY", 9, "certification_page_destroy");
        CERTIFICATION_PAGE_DESTROY = tokenEnum10;
        TokenEnum tokenEnum11 = new TokenEnum("PROFILE_EDIT_PAGE_USER_BIRTHDAY_CHANGED", 10, "profile_edit_page_user_birthday_changed");
        PROFILE_EDIT_PAGE_USER_BIRTHDAY_CHANGED = tokenEnum11;
        TokenEnum tokenEnum12 = new TokenEnum("TEENAGER_MAIN_PAGE_ON_CREATE", 11, "teenager_main_page_on_create");
        TEENAGER_MAIN_PAGE_ON_CREATE = tokenEnum12;
        TokenEnum tokenEnum13 = new TokenEnum("TEENAGER_MODE_STATE_CHANGED_AND_RESTART", 12, "teenager_mode_state_changed_and_restart");
        TEENAGER_MODE_STATE_CHANGED_AND_RESTART = tokenEnum13;
        TokenEnum tokenEnum14 = new TokenEnum("TEENAGER_DEVICE_MINOR_MODE_STATE_CHANGED_AND_RESTART", 13, "teenager_device_minor_mode_state_changed_and_restart");
        TEENAGER_DEVICE_MINOR_MODE_STATE_CHANGED_AND_RESTART = tokenEnum14;
        TokenEnum tokenEnum15 = new TokenEnum("REGET_SETTINGS_AFTER_LOGIN", 14, "reget_settings_after_login");
        REGET_SETTINGS_AFTER_LOGIN = tokenEnum15;
        TokenEnum tokenEnum16 = new TokenEnum("REGET_SETTINGS_AFTER_SWITCH_ACCOUNT", 15, "reget_settings_after_switch_account");
        REGET_SETTINGS_AFTER_SWITCH_ACCOUNT = tokenEnum16;
        TokenEnum tokenEnum17 = new TokenEnum("REGET_SETTINGS_AFTER_LOGOUT", 16, "reget_settings_after_logout");
        REGET_SETTINGS_AFTER_LOGOUT = tokenEnum17;
        TokenEnum tokenEnum18 = new TokenEnum("REGET_SETTINGS_WITH_DID_UPDATE_AFTER_LOGOUT", 17, "reget_settings_with_did_update_after_logout");
        REGET_SETTINGS_WITH_DID_UPDATE_AFTER_LOGOUT = tokenEnum18;
        TokenEnum tokenEnum19 = new TokenEnum("REGET_SETTINGS_WHEN_RECEIVE_SERVER_STATUS_CHANGE", 18, "reget_settings_when_receive_server_status_change");
        REGET_SETTINGS_WHEN_RECEIVE_SERVER_STATUS_CHANGE = tokenEnum19;
        TokenEnum tokenEnum20 = new TokenEnum("COLD_START_TFE_FAIL_AND_RETRY", 19, "cold_start_tfe_fail_and_retry");
        COLD_START_TFE_FAIL_AND_RETRY = tokenEnum20;
        TokenEnum tokenEnum21 = new TokenEnum("TEEN_STATE_CHANGE_IN_TFE_REQUEST", 20, "teen_state_change_in_tfe_request_fix");
        TEEN_STATE_CHANGE_IN_TFE_REQUEST = tokenEnum21;
        TokenEnum tokenEnum22 = new TokenEnum("COLD_START_TFE_NO_NET_WORK_FAIL_AND_RETRY", 21, "cold_start_tfe_no_net_work_fail_and_retry");
        COLD_START_TFE_NO_NET_WORK_FAIL_AND_RETRY = tokenEnum22;
        TokenEnum tokenEnum23 = new TokenEnum("PAGE_NEW_USER_AGE_CONFIRM_CHECK_RESULT", 22, "page_new_user_age_confirm_check_result");
        PAGE_NEW_USER_AGE_CONFIRM_CHECK_RESULT = tokenEnum23;
        TokenEnum tokenEnum24 = new TokenEnum("HIGH_PRIORITY_DIALOG_STATE_CHANGED", 23, "high_priority_dialog_state_changed");
        HIGH_PRIORITY_DIALOG_STATE_CHANGED = tokenEnum24;
        TokenEnum tokenEnum25 = new TokenEnum("PAGE_COMPLIANCE_PROTECTION_DESC_UPDATE_STATE_SUCCESS", 24, "page_compliance_protection_desc_update_state_success");
        PAGE_COMPLIANCE_PROTECTION_DESC_UPDATE_STATE_SUCCESS = tokenEnum25;
        TokenEnum tokenEnum26 = new TokenEnum("PAGE_NEW_SET_TIME_LOCK_UPDATE_STATE_SUCCESS", 25, "page_new_set_time_lock_update_state_success");
        PAGE_NEW_SET_TIME_LOCK_UPDATE_STATE_SUCCESS = tokenEnum26;
        TokenEnum tokenEnum27 = new TokenEnum("OPEN_TEENAGER_MODE_DIRECT_BY_TEEN_DIALOG", 26, "open_teenager_mode_direct_by_teen_dialog");
        OPEN_TEENAGER_MODE_DIRECT_BY_TEEN_DIALOG = tokenEnum27;
        TokenEnum tokenEnum28 = new TokenEnum("OPEN_TEENAGER_MODE_DIRECT_BY_NEW_INTRO_PAGE", 27, "open_teenager_mode_direct_by_new_intro_page");
        OPEN_TEENAGER_MODE_DIRECT_BY_NEW_INTRO_PAGE = tokenEnum28;
        TokenEnum tokenEnum29 = new TokenEnum("SET_PROTECTION_PASSWORD_SUCCESS", 28, "set_protection_password_success");
        SET_PROTECTION_PASSWORD_SUCCESS = tokenEnum29;
        TokenEnum tokenEnum30 = new TokenEnum("SET_PROTECTION_PASSWORD_SUCCESS_AND_PROCESS_SETTING_STATUS", 29, "set_time_lock_success_and_process_setting_status");
        SET_PROTECTION_PASSWORD_SUCCESS_AND_PROCESS_SETTING_STATUS = tokenEnum30;
        TokenEnum tokenEnum31 = new TokenEnum("CONFIRM_PROTECTION_PASSWORD_SUCCESS_FROM_U14_GROW", 30, "confirm_protection_password_success_from_u14_grow");
        CONFIRM_PROTECTION_PASSWORD_SUCCESS_FROM_U14_GROW = tokenEnum31;
        TokenEnum tokenEnum32 = new TokenEnum("TEEN_MODE_INTRO_PAGE", 31, "teen_mode_intro_page");
        TEEN_MODE_INTRO_PAGE = tokenEnum32;
        TokenEnum tokenEnum33 = new TokenEnum("DIALOG_QUICK_SWITCH_TEEN_MODE_STATE", 32, "dialog_quick_switch_teen_mode_state");
        DIALOG_QUICK_SWITCH_TEEN_MODE_STATE = tokenEnum33;
        TokenEnum tokenEnum34 = new TokenEnum("PAGE_PROFILE_QUICK_OPEN_TEEN_MODE", 33, "page_profile_quick_open_teen_mode");
        PAGE_PROFILE_QUICK_OPEN_TEEN_MODE = tokenEnum34;
        TokenEnum tokenEnum35 = new TokenEnum("PAGE_PROFILE_QUICK_CLOSE_TEEN_MODE", 34, "page_profile_quick_close_teen_mode");
        PAGE_PROFILE_QUICK_CLOSE_TEEN_MODE = tokenEnum35;
        TokenEnum tokenEnum36 = new TokenEnum("NORMAL_CLOSE_TEEN_MODE_THROUGH_DESC_PAGE", 35, "normal_close_teen_mode_through_desc_page");
        NORMAL_CLOSE_TEEN_MODE_THROUGH_DESC_PAGE = tokenEnum36;
        TokenEnum tokenEnum37 = new TokenEnum("TEEN_NEW_USER_VERIFY_SUCCESS_PAGE", 36, "teen_new_user_verify_success_page");
        TEEN_NEW_USER_VERIFY_SUCCESS_PAGE = tokenEnum37;
        TokenEnum tokenEnum38 = new TokenEnum("TEEN_NEW_USER_AGE_SELECT_PAGE", 37, "teen_new_user_age_select_page");
        TEEN_NEW_USER_AGE_SELECT_PAGE = tokenEnum38;
        TokenEnum tokenEnum39 = new TokenEnum("TEEN_NEW_USER_PHONE_PAGE", 38, "teen_new_user_phone_page");
        TEEN_NEW_USER_PHONE_PAGE = tokenEnum39;
        TokenEnum tokenEnum40 = new TokenEnum("TEEN_NEW_USER_PASSWORD_PAGE", 39, "teen_new_user_password_page");
        TEEN_NEW_USER_PASSWORD_PAGE = tokenEnum40;
        TokenEnum tokenEnum41 = new TokenEnum("PAGE_TEENAGER_PROFILE_EDIT_CLICK_BACK_BUTTON", 40, "page_teenager_profile_edit_click_back_button");
        PAGE_TEENAGER_PROFILE_EDIT_CLICK_BACK_BUTTON = tokenEnum41;
        TokenEnum tokenEnum42 = new TokenEnum("PAGE_TEENAGER_PROFILE_EDIT_CLICK_FINISH_BUTTON", 41, "page_teenager_profile_edit_click_finish_button");
        PAGE_TEENAGER_PROFILE_EDIT_CLICK_FINISH_BUTTON = tokenEnum42;
        TokenEnum tokenEnum43 = new TokenEnum("PAGE_TEENAGER_PROFILE_EDIT_CLICK_SYSTEM_BACK_BUTTON", 42, "page_teenager_profile_edit_click_system_back_button");
        PAGE_TEENAGER_PROFILE_EDIT_CLICK_SYSTEM_BACK_BUTTON = tokenEnum43;
        TokenEnum tokenEnum44 = new TokenEnum("DEBUG_TOOLS_OPEN_TEEN_MODE", 43, "debug_tools_open_teen_mode");
        DEBUG_TOOLS_OPEN_TEEN_MODE = tokenEnum44;
        TokenEnum tokenEnum45 = new TokenEnum("CACHE_AND_PROCESS_COMPLIANCE_SETTINGS", 44, "cache_and_process_compliance_settings");
        CACHE_AND_PROCESS_COMPLIANCE_SETTINGS = tokenEnum45;
        TokenEnum tokenEnum46 = new TokenEnum("COMPLIANCE_PRESENTER_RETRY_V1", 45, "compliance_presenter_retry_v1");
        COMPLIANCE_PRESENTER_RETRY_V1 = tokenEnum46;
        TokenEnum tokenEnum47 = new TokenEnum("COMPLIANCE_PRESENTER_RETRY_V2", 46, "compliance_presenter_retry_v2");
        COMPLIANCE_PRESENTER_RETRY_V2 = tokenEnum47;
        TokenEnum tokenEnum48 = new TokenEnum("GUARDIAN_PLATFORM_JS_BROADCAST_EVENT", 47, "guardian_platform_js_broadcast_event");
        GUARDIAN_PLATFORM_JS_BROADCAST_EVENT = tokenEnum48;
        TokenEnum tokenEnum49 = new TokenEnum("NEW_VERSION_SETTING_PAGE_CLICK_PROTECTION", 48, "new_version_page_click_protection");
        NEW_VERSION_SETTING_PAGE_CLICK_PROTECTION = tokenEnum49;
        TokenEnum tokenEnum50 = new TokenEnum("SLIDE_SETTING_PAGE_CLICK_PROTECTION", 49, "slide_setting_page_click_protection");
        SLIDE_SETTING_PAGE_CLICK_PROTECTION = tokenEnum50;
        TokenEnum tokenEnum51 = new TokenEnum("BASE_TEENAGER_PAGE_CLICK_CLOSE", 50, "base_teenager_page_click_close");
        BASE_TEENAGER_PAGE_CLICK_CLOSE = tokenEnum51;
        TokenEnum tokenEnum52 = new TokenEnum("TEENAGER_NOTICE_PAGE_CLICK_CLOSE", 51, "teenager_notice_page_click_close");
        TEENAGER_NOTICE_PAGE_CLICK_CLOSE = tokenEnum52;
        TokenEnum tokenEnum53 = new TokenEnum("TEENAGER_SLIDE_SETTING_PAGE_CLICK_PROTECTION", 52, "teenager_slide_setting_page_click_protection");
        TEENAGER_SLIDE_SETTING_PAGE_CLICK_PROTECTION = tokenEnum53;
        TokenEnum tokenEnum54 = new TokenEnum("GUARDIAN_PLATFORM_STATE_CHANGED_SYNC", 53, "guardian_platform_state_changed_sync");
        GUARDIAN_PLATFORM_STATE_CHANGED_SYNC = tokenEnum54;
        TokenEnum tokenEnum55 = new TokenEnum("GUARDIAN_PLATFORM_STATE_CHANGED_ASYNC", 54, "guardian_platform_state_changed_async");
        GUARDIAN_PLATFORM_STATE_CHANGED_ASYNC = tokenEnum55;
        TokenEnum tokenEnum56 = new TokenEnum("NEW_VERSION_SETTING_PAGE_UPDATE_SETTING_BEFORE_LOGOUT", 55, "new_version_setting_page_update_setting_before_logout");
        NEW_VERSION_SETTING_PAGE_UPDATE_SETTING_BEFORE_LOGOUT = tokenEnum56;
        TokenEnum tokenEnum57 = new TokenEnum("TEENAGER_SETTING_PAGE_UPDATE_SETTING_BEFORE_LOGOUT", 56, "teenager_setting_page_update_setting_before_logout");
        TEENAGER_SETTING_PAGE_UPDATE_SETTING_BEFORE_LOGOUT = tokenEnum57;
        TokenEnum tokenEnum58 = new TokenEnum("PARENT_PLATFORM_IM_SHARE_CHECK", 57, "parent_platform_im_share_check");
        PARENT_PLATFORM_IM_SHARE_CHECK = tokenEnum58;
        TokenEnum[] tokenEnumArr = {tokenEnum, tokenEnum2, tokenEnum3, tokenEnum4, tokenEnum5, tokenEnum6, tokenEnum7, tokenEnum8, tokenEnum9, tokenEnum10, tokenEnum11, tokenEnum12, tokenEnum13, tokenEnum14, tokenEnum15, tokenEnum16, tokenEnum17, tokenEnum18, tokenEnum19, tokenEnum20, tokenEnum21, tokenEnum22, tokenEnum23, tokenEnum24, tokenEnum25, tokenEnum26, tokenEnum27, tokenEnum28, tokenEnum29, tokenEnum30, tokenEnum31, tokenEnum32, tokenEnum33, tokenEnum34, tokenEnum35, tokenEnum36, tokenEnum37, tokenEnum38, tokenEnum39, tokenEnum40, tokenEnum41, tokenEnum42, tokenEnum43, tokenEnum44, tokenEnum45, tokenEnum46, tokenEnum47, tokenEnum48, tokenEnum49, tokenEnum50, tokenEnum51, tokenEnum52, tokenEnum53, tokenEnum54, tokenEnum55, tokenEnum56, tokenEnum57, tokenEnum58};
        $VALUES = tokenEnumArr;
        $ENTRIES = EnumEntriesKt.enumEntries(tokenEnumArr);
    }

    public static TokenEnum valueOf(String str) {
        return (TokenEnum) Enum.valueOf(TokenEnum.class, str);
    }

    public TokenEnum(String str, int i, String str2) {
        this.value = str2;
    }
}
