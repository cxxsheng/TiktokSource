package com.ss.android.ugc.aweme.im.sdk.chat.shoottogether.flow.base;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class FlowModuleTag {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FlowModuleTag[] $VALUES;
    public static final FlowModuleTag CAMERA_SERVICE_LOAD;
    public static final FlowModuleTag CHECK_CONFIG;
    public static final FlowModuleTag CHECK_CONFIG_REFLOW;
    public static final FlowModuleTag CHECK_CONVERSATION;
    public static final FlowModuleTag CHECK_PERMISSION;
    public static final FlowModuleTag JOIN_SHOOT_TOGETHER;
    public static final FlowModuleTag MODEL_LIST_PANEL;
    public static final FlowModuleTag REFLOW_API;
    public static final FlowModuleTag REFLOW_JOIN_PANEL;
    public static final FlowModuleTag REFLOW_MARK_JOINED;
    public static final FlowModuleTag REFLOW_PARSE;
    public static final FlowModuleTag RESOURCE;
    public static final FlowModuleTag SELECT_PANEL;
    public static final FlowModuleTag SEND_ST_MSG;
    public static final FlowModuleTag SHARE_SEND_ST_MSG_TOAST;
    public static final FlowModuleTag START_SHOOT_TOGETHER;
    public static final FlowModuleTag TASK_DONE_UPLOAD;
    public final String value;

    public static EnumEntries<FlowModuleTag> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static FlowModuleTag[] values() {
        return (FlowModuleTag[]) $VALUES.clone();
    }

    static {
        FlowModuleTag flowModuleTag = new FlowModuleTag("MODEL_LIST_PANEL", 0, "model_list_panel");
        MODEL_LIST_PANEL = flowModuleTag;
        FlowModuleTag flowModuleTag2 = new FlowModuleTag("CAMERA_SERVICE_LOAD", 1, "camera_service_load");
        CAMERA_SERVICE_LOAD = flowModuleTag2;
        FlowModuleTag flowModuleTag3 = new FlowModuleTag("RESOURCE", 2, "resource");
        RESOURCE = flowModuleTag3;
        FlowModuleTag flowModuleTag4 = new FlowModuleTag("START_SHOOT_TOGETHER", 3, "start_shoot_together");
        START_SHOOT_TOGETHER = flowModuleTag4;
        FlowModuleTag flowModuleTag5 = new FlowModuleTag("REFLOW_API", 4, "reflow_api");
        REFLOW_API = flowModuleTag5;
        FlowModuleTag flowModuleTag6 = new FlowModuleTag("JOIN_SHOOT_TOGETHER", 5, "join_shoot_together");
        JOIN_SHOOT_TOGETHER = flowModuleTag6;
        FlowModuleTag flowModuleTag7 = new FlowModuleTag("SELECT_PANEL", 6, "select_panel");
        SELECT_PANEL = flowModuleTag7;
        FlowModuleTag flowModuleTag8 = new FlowModuleTag("CHECK_CONVERSATION", 7, "check_conversation");
        CHECK_CONVERSATION = flowModuleTag8;
        FlowModuleTag flowModuleTag9 = new FlowModuleTag("CHECK_PERMISSION", 8, "check_permission");
        CHECK_PERMISSION = flowModuleTag9;
        FlowModuleTag flowModuleTag10 = new FlowModuleTag("SEND_ST_MSG", 9, "send_st_msg");
        SEND_ST_MSG = flowModuleTag10;
        FlowModuleTag flowModuleTag11 = new FlowModuleTag("SHARE_SEND_ST_MSG_TOAST", 10, "send_st_msg_toast");
        SHARE_SEND_ST_MSG_TOAST = flowModuleTag11;
        FlowModuleTag flowModuleTag12 = new FlowModuleTag("REFLOW_PARSE", 11, "reflow_parse");
        REFLOW_PARSE = flowModuleTag12;
        FlowModuleTag flowModuleTag13 = new FlowModuleTag("REFLOW_JOIN_PANEL", 12, "reflow_join_panel");
        REFLOW_JOIN_PANEL = flowModuleTag13;
        FlowModuleTag flowModuleTag14 = new FlowModuleTag("TASK_DONE_UPLOAD", 13, "task_done_upload");
        TASK_DONE_UPLOAD = flowModuleTag14;
        FlowModuleTag flowModuleTag15 = new FlowModuleTag("REFLOW_MARK_JOINED", 14, "reflow_mark_joined");
        REFLOW_MARK_JOINED = flowModuleTag15;
        FlowModuleTag flowModuleTag16 = new FlowModuleTag("CHECK_CONFIG", 15, "check_config");
        CHECK_CONFIG = flowModuleTag16;
        FlowModuleTag flowModuleTag17 = new FlowModuleTag("CHECK_CONFIG_REFLOW", 16, "check_config_reflow");
        CHECK_CONFIG_REFLOW = flowModuleTag17;
        FlowModuleTag[] flowModuleTagArr = {flowModuleTag, flowModuleTag2, flowModuleTag3, flowModuleTag4, flowModuleTag5, flowModuleTag6, flowModuleTag7, flowModuleTag8, flowModuleTag9, flowModuleTag10, flowModuleTag11, flowModuleTag12, flowModuleTag13, flowModuleTag14, flowModuleTag15, flowModuleTag16, flowModuleTag17};
        $VALUES = flowModuleTagArr;
        $ENTRIES = EnumEntriesKt.enumEntries(flowModuleTagArr);
    }

    public static FlowModuleTag valueOf(String str) {
        return (FlowModuleTag) Enum.valueOf(FlowModuleTag.class, str);
    }

    public FlowModuleTag(String str, int i, String str2) {
        this.value = str2;
    }
}
