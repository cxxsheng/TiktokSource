package com.ss.android.ugc.aweme.routemonitorapi;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes21.dex */
public final class PresetRouteStage {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PresetRouteStage[] $VALUES;
    public static final PresetRouteStage APPLICATION_ON_CREATE;
    public static final PresetRouteStage DEEPLINK_HANDLER_ACTIVITY_ON_CREATE;
    public static final PresetRouteStage DEEP_LINK_IMPL;
    public static final PresetRouteStage DEEP_LINK_IMPL_END;
    public static final PresetRouteStage DLI_BUILD_ADSCOMMANDS;
    public static final PresetRouteStage DLI_BUILD_INTENT;
    public static final PresetRouteStage DLI_CHECK_SECURITY_RESULT;
    public static final PresetRouteStage DLI_HANDLE_URI;
    public static final PresetRouteStage DLI_RESOLVE_VENDOR_BACK;
    public static final PresetRouteStage DLI_START_ACTIVITY;
    public static final PresetRouteStage DLI_START_APP_ACTIVITY;
    public static final PresetRouteStage PUSH_ACTIVITY_ON_CREATE;
    public static final PresetRouteStage UNDERTAKE_PAGE_ON_CREATE;
    public static final PresetRouteStage UNDERTAKE_PAGE_ON_RESUME;
    public static final PresetRouteStage UNDERTAKE_PAGE_ON_VIEW_SHOW;
    public final int stageCode;
    public final String stageName;

    public static EnumEntries<PresetRouteStage> getEntries() {
        return $ENTRIES;
    }

    public final int getStageCode() {
        return this.stageCode;
    }

    public final String getStageName() {
        return this.stageName;
    }

    public static PresetRouteStage[] values() {
        return (PresetRouteStage[]) $VALUES.clone();
    }

    public final boolean canBeRouteBegin() {
        if (this != APPLICATION_ON_CREATE && this != PUSH_ACTIVITY_ON_CREATE && this != DEEPLINK_HANDLER_ACTIVITY_ON_CREATE && this != DEEP_LINK_IMPL && this != UNDERTAKE_PAGE_ON_CREATE) {
            return false;
        }
        return true;
    }

    static {
        PresetRouteStage presetRouteStage = new PresetRouteStage("APPLICATION_ON_CREATE", 0, "Application_onCreate", 1);
        APPLICATION_ON_CREATE = presetRouteStage;
        PresetRouteStage presetRouteStage2 = new PresetRouteStage("PUSH_ACTIVITY_ON_CREATE", 1, "PushActivity_onCreate", 2);
        PUSH_ACTIVITY_ON_CREATE = presetRouteStage2;
        PresetRouteStage presetRouteStage3 = new PresetRouteStage("DEEPLINK_HANDLER_ACTIVITY_ON_CREATE", 2, "DeepLinkHandlerActivity_onCreate", 10);
        DEEPLINK_HANDLER_ACTIVITY_ON_CREATE = presetRouteStage3;
        PresetRouteStage presetRouteStage4 = new PresetRouteStage("DEEP_LINK_IMPL", 3, "DeepLink_impl", 11);
        DEEP_LINK_IMPL = presetRouteStage4;
        PresetRouteStage presetRouteStage5 = new PresetRouteStage("DLI_START_APP_ACTIVITY", 4, "dpl_start_app_activity", 12);
        DLI_START_APP_ACTIVITY = presetRouteStage5;
        PresetRouteStage presetRouteStage6 = new PresetRouteStage("DLI_CHECK_SECURITY_RESULT", 5, "dpl_check_security_result", 13);
        DLI_CHECK_SECURITY_RESULT = presetRouteStage6;
        PresetRouteStage presetRouteStage7 = new PresetRouteStage("DLI_BUILD_ADSCOMMANDS", 6, "dpl_build_adscommands", 14);
        DLI_BUILD_ADSCOMMANDS = presetRouteStage7;
        PresetRouteStage presetRouteStage8 = new PresetRouteStage("DLI_BUILD_INTENT", 7, "dpl_build_intent", 15);
        DLI_BUILD_INTENT = presetRouteStage8;
        PresetRouteStage presetRouteStage9 = new PresetRouteStage("DLI_HANDLE_URI", 8, "dpl_handle_uri", 16);
        DLI_HANDLE_URI = presetRouteStage9;
        PresetRouteStage presetRouteStage10 = new PresetRouteStage("DLI_RESOLVE_VENDOR_BACK", 9, "dpl_resolve_vendor_back", 17);
        DLI_RESOLVE_VENDOR_BACK = presetRouteStage10;
        PresetRouteStage presetRouteStage11 = new PresetRouteStage("DLI_START_ACTIVITY", 10, "dpl_start_activity", 18);
        DLI_START_ACTIVITY = presetRouteStage11;
        PresetRouteStage presetRouteStage12 = new PresetRouteStage("DEEP_LINK_IMPL_END", 11, "DeepLink_impl_end", 19);
        DEEP_LINK_IMPL_END = presetRouteStage12;
        PresetRouteStage presetRouteStage13 = new PresetRouteStage("UNDERTAKE_PAGE_ON_CREATE", 12, "UndertakePage_onCreate", 20);
        UNDERTAKE_PAGE_ON_CREATE = presetRouteStage13;
        PresetRouteStage presetRouteStage14 = new PresetRouteStage("UNDERTAKE_PAGE_ON_RESUME", 13, "UndertakePage_onResume", 21);
        UNDERTAKE_PAGE_ON_RESUME = presetRouteStage14;
        PresetRouteStage presetRouteStage15 = new PresetRouteStage("UNDERTAKE_PAGE_ON_VIEW_SHOW", 14, "UndertakePage_onViewShow", 22);
        UNDERTAKE_PAGE_ON_VIEW_SHOW = presetRouteStage15;
        PresetRouteStage[] presetRouteStageArr = {presetRouteStage, presetRouteStage2, presetRouteStage3, presetRouteStage4, presetRouteStage5, presetRouteStage6, presetRouteStage7, presetRouteStage8, presetRouteStage9, presetRouteStage10, presetRouteStage11, presetRouteStage12, presetRouteStage13, presetRouteStage14, presetRouteStage15};
        $VALUES = presetRouteStageArr;
        $ENTRIES = EnumEntriesKt.enumEntries(presetRouteStageArr);
    }

    public static PresetRouteStage valueOf(String str) {
        return (PresetRouteStage) Enum.valueOf(PresetRouteStage.class, str);
    }

    public PresetRouteStage(String str, int i, String str2, int i2) {
        this.stageName = str2;
        this.stageCode = i2;
    }
}
