package com.ss.android.ugc.aweme.homepage.edit.mob;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class Bottom2TabReplaceCheckHelper {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes42.dex */
    public static final class Error {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Error[] $VALUES;
        public static final Error ERROR_BOTTOM_2_TAB_ID_NOT_CHANGE;
        public static final Error ERROR_BOTTOM_2_TAB_ID_POSITION_INVALID;
        public static final Error ERROR_BOTTOM_2_TAB_NOT_IN_REPLACEABLE;
        public static final Error ERROR_BOTTOM_2_TAB_REPLACEABLE_EMPTY;
        public static final Error ERROR_BOTTOM_2_TAB_REPLACED_ID_IS_NULL;
        public static final Error ERROR_BOTTOM_2_TAB_REPLACED_ID_NOT_IN_REPLACEABLE;
        public static final Error ERROR_BOTTOM_2_TAB_REPLACE_SUCCESS;
        public static final Error ERROR_BOTTOM_2_TAB_TAB_ITEM_NULL;
        public static final Error ERROR_BOTTOM_2_TOP_TAB_INSERT_FAIL;
        public static final Error ERROR_BOTTOM_2_TOP_TAB_REMOVE_FAIL;
        public static final Error ERROR_BUBBLE_SHOW_FAIL;
        public static final Error ERROR_BUBBLE_SHOW_SUCCESS;
        public final int code;
        public String message;

        public static EnumEntries<Error> getEntries() {
            return $ENTRIES;
        }

        public final int getCode() {
            return this.code;
        }

        public final String getMessage() {
            return this.message;
        }

        public static Error[] values() {
            return (Error[]) $VALUES.clone();
        }

        static {
            Error error = new Error("ERROR_BOTTOM_2_TAB_REPLACE_SUCCESS", 0, 0, "");
            ERROR_BOTTOM_2_TAB_REPLACE_SUCCESS = error;
            Error error2 = new Error("ERROR_BOTTOM_2_TAB_REPLACEABLE_EMPTY", 1, 1, "bottom2ReplaceTabIdSet is null or empty");
            ERROR_BOTTOM_2_TAB_REPLACEABLE_EMPTY = error2;
            Error error3 = new Error("ERROR_BOTTOM_2_TAB_NOT_IN_REPLACEABLE", 2, 2, "tabid not in bottom2ReplaceTabIdSet");
            ERROR_BOTTOM_2_TAB_NOT_IN_REPLACEABLE = error3;
            Error error4 = new Error("ERROR_BOTTOM_2_TAB_REPLACED_ID_IS_NULL", 3, 3, "bottom 2 tab is empty");
            ERROR_BOTTOM_2_TAB_REPLACED_ID_IS_NULL = error4;
            Error error5 = new Error("ERROR_BOTTOM_2_TAB_ID_NOT_CHANGE", 4, 4, "replacedBottomTabId == tabId");
            ERROR_BOTTOM_2_TAB_ID_NOT_CHANGE = error5;
            Error error6 = new Error("ERROR_BOTTOM_2_TAB_ID_POSITION_INVALID", 5, 5, "tabId position invalid");
            ERROR_BOTTOM_2_TAB_ID_POSITION_INVALID = error6;
            Error error7 = new Error("ERROR_BOTTOM_2_TAB_REPLACED_ID_NOT_IN_REPLACEABLE", 6, 6, "replacedBottomTabId not in bottom2ReplaceTabIdSet");
            ERROR_BOTTOM_2_TAB_REPLACED_ID_NOT_IN_REPLACEABLE = error7;
            Error error8 = new Error("ERROR_BOTTOM_2_TAB_TAB_ITEM_NULL", 7, 7, "replace item is null");
            ERROR_BOTTOM_2_TAB_TAB_ITEM_NULL = error8;
            Error error9 = new Error("ERROR_BOTTOM_2_TOP_TAB_REMOVE_FAIL", 8, 8, "old top tab remove fail");
            ERROR_BOTTOM_2_TOP_TAB_REMOVE_FAIL = error9;
            Error error10 = new Error("ERROR_BOTTOM_2_TOP_TAB_INSERT_FAIL", 9, 9, "new top tab insert fail");
            ERROR_BOTTOM_2_TOP_TAB_INSERT_FAIL = error10;
            Error error11 = new Error("ERROR_BUBBLE_SHOW_SUCCESS", 10, 0, "");
            ERROR_BUBBLE_SHOW_SUCCESS = error11;
            Error error12 = new Error("ERROR_BUBBLE_SHOW_FAIL", 11, 1, "bubble show fail ");
            ERROR_BUBBLE_SHOW_FAIL = error12;
            Error[] errorArr = {error, error2, error3, error4, error5, error6, error7, error8, error9, error10, error11, error12};
            $VALUES = errorArr;
            $ENTRIES = EnumEntriesKt.enumEntries(errorArr);
        }

        public final void setMessage(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.message = str;
        }

        public static Error valueOf(String str) {
            return (Error) Enum.valueOf(Error.class, str);
        }

        public Error(String str, int i, int i2, String str2) {
            this.code = i2;
            this.message = str2;
        }
    }

    @JvmStatic
    public static final void LIZ(int i, String repeatTabs, String lostTabs, String increaseTabs) {
        Intrinsics.checkNotNullParameter(repeatTabs, "repeatTabs");
        Intrinsics.checkNotNullParameter(lostTabs, "lostTabs");
        Intrinsics.checkNotNullParameter(increaseTabs, "increaseTabs");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("error_code", i);
        eventMapBuilderNewBuilder.appendParam("repeat_tabs", repeatTabs);
        eventMapBuilderNewBuilder.appendParam("lost_tabs", lostTabs);
        eventMapBuilderNewBuilder.appendParam("increase_tabs", increaseTabs);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("hp_after_bottom_edit_tab_check_error", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.homepage.edit.mob.Bottom2TabReplaceCheckHelper", "com.ss.android.ugc.aweme.homepage.edit.mob.Bottom2TabReplaceCheckHelper", "checkAfterBottom2TabReplaceTabData", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
    }

    @JvmStatic
    public static final void LIZJ(int i, int i2, String tabId, String enterFrom, String errDes) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(errDes, "errDes");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("status", i);
        eventMapBuilderNewBuilder.appendParam("tab_id", tabId);
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilderNewBuilder.appendParam("error_code", i2);
        eventMapBuilderNewBuilder.appendParam("error_des", errDes);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("hp_show_bottom_edit_panel_check", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.homepage.edit.mob.Bottom2TabReplaceCheckHelper", "com.ss.android.ugc.aweme.homepage.edit.mob.Bottom2TabReplaceCheckHelper", "checkBottom2TabReplacePanelShow", "(ILjava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", ProfileManager.VERSION);
    }

    @JvmStatic
    public static final void LIZIZ(int i, int i2, String tabId, String position, String componentId, String errDes) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(position, "position");
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(errDes, "errDes");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("status", i);
        eventMapBuilderNewBuilder.appendParam("tab_id", tabId);
        eventMapBuilderNewBuilder.appendParam("position", position);
        eventMapBuilderNewBuilder.appendParam("component_id", componentId);
        eventMapBuilderNewBuilder.appendParam("error_code", i2);
        eventMapBuilderNewBuilder.appendParam("error_des", errDes);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("hp_bottom_edit_bubble_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.homepage.edit.mob.Bottom2TabReplaceCheckHelper", "com.ss.android.ugc.aweme.homepage.edit.mob.Bottom2TabReplaceCheckHelper", "checkBottom2TabReplaceBubbleShow", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", ProfileManager.VERSION);
    }

    @JvmStatic
    public static final void LIZLLL(int i, int i2, String preTabId, String targetTab, String enterFrom, String errDes) {
        Intrinsics.checkNotNullParameter(preTabId, "preTabId");
        Intrinsics.checkNotNullParameter(targetTab, "targetTab");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(errDes, "errDes");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("status", i);
        eventMapBuilderNewBuilder.appendParam("pre_tab", preTabId);
        eventMapBuilderNewBuilder.appendParam("target_tab", targetTab);
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilderNewBuilder.appendParam("error_code", i2);
        eventMapBuilderNewBuilder.appendParam("error_des", errDes);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("hp_bottom_edit_replace_tab_execute", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.homepage.edit.mob.Bottom2TabReplaceCheckHelper", "com.ss.android.ugc.aweme.homepage.edit.mob.Bottom2TabReplaceCheckHelper", "checkBottom2TabReplaceProgress", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", ProfileManager.VERSION);
    }
}
