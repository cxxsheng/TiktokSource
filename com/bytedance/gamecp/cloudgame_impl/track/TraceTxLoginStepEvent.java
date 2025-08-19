package com.bytedance.gamecp.cloudgame_impl.track;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes35.dex */
public final class TraceTxLoginStepEvent {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TraceTxLoginStepEvent[] $VALUES;
    public static final TraceTxLoginStepEvent GP_AUTH_FAIL;
    public static final TraceTxLoginStepEvent LOGIN_JUMP_MINI_APP;
    public static final TraceTxLoginStepEvent LOGIN_PAGE_DISMISS;
    public static final TraceTxLoginStepEvent LOGIN_PAGE_SHOW;
    public static final TraceTxLoginStepEvent LOGIN_REFRESH;
    public static final TraceTxLoginStepEvent LOGIN_REFRESH_FAIL;
    public static final TraceTxLoginStepEvent LOGIN_STATUS_REQ;
    public static final TraceTxLoginStepEvent START_OP_AUTH;
    public static final TraceTxLoginStepEvent START_OP_AUTH_RESULT;
    public final String desc;
    public final int eventType;

    public static EnumEntries<TraceTxLoginStepEvent> getEntries() {
        return $ENTRIES;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final int getEventType() {
        return this.eventType;
    }

    public static TraceTxLoginStepEvent[] values() {
        return (TraceTxLoginStepEvent[]) $VALUES.clone();
    }

    static {
        TraceTxLoginStepEvent traceTxLoginStepEvent = new TraceTxLoginStepEvent("START_OP_AUTH", 0, 1001, "拉起开平授权");
        START_OP_AUTH = traceTxLoginStepEvent;
        TraceTxLoginStepEvent traceTxLoginStepEvent2 = new TraceTxLoginStepEvent("START_OP_AUTH_RESULT", 1, 1002, "授权结果");
        START_OP_AUTH_RESULT = traceTxLoginStepEvent2;
        TraceTxLoginStepEvent traceTxLoginStepEvent3 = new TraceTxLoginStepEvent("LOGIN_STATUS_REQ", 2, 1003, "处理登录状态结果");
        LOGIN_STATUS_REQ = traceTxLoginStepEvent3;
        TraceTxLoginStepEvent traceTxLoginStepEvent4 = new TraceTxLoginStepEvent("LOGIN_PAGE_SHOW", 3, 1004, "登录页面真正展示");
        LOGIN_PAGE_SHOW = traceTxLoginStepEvent4;
        TraceTxLoginStepEvent traceTxLoginStepEvent5 = new TraceTxLoginStepEvent("LOGIN_PAGE_DISMISS", 4, 1005, "登录页面消失");
        LOGIN_PAGE_DISMISS = traceTxLoginStepEvent5;
        TraceTxLoginStepEvent traceTxLoginStepEvent6 = new TraceTxLoginStepEvent("LOGIN_JUMP_MINI_APP", 5, 1006, "跳转小程序");
        LOGIN_JUMP_MINI_APP = traceTxLoginStepEvent6;
        TraceTxLoginStepEvent traceTxLoginStepEvent7 = new TraceTxLoginStepEvent("LOGIN_REFRESH", 6, 1007, "回到页面重新刷新登录态");
        LOGIN_REFRESH = traceTxLoginStepEvent7;
        TraceTxLoginStepEvent traceTxLoginStepEvent8 = new TraceTxLoginStepEvent("LOGIN_REFRESH_FAIL", 7, 1008, "请求刷新登录态失败");
        LOGIN_REFRESH_FAIL = traceTxLoginStepEvent8;
        TraceTxLoginStepEvent traceTxLoginStepEvent9 = new TraceTxLoginStepEvent("GP_AUTH_FAIL", 8, 1009, "GP流程授权失败");
        GP_AUTH_FAIL = traceTxLoginStepEvent9;
        TraceTxLoginStepEvent[] traceTxLoginStepEventArr = {traceTxLoginStepEvent, traceTxLoginStepEvent2, traceTxLoginStepEvent3, traceTxLoginStepEvent4, traceTxLoginStepEvent5, traceTxLoginStepEvent6, traceTxLoginStepEvent7, traceTxLoginStepEvent8, traceTxLoginStepEvent9};
        $VALUES = traceTxLoginStepEventArr;
        $ENTRIES = EnumEntriesKt.enumEntries(traceTxLoginStepEventArr);
    }

    public static TraceTxLoginStepEvent valueOf(String str) {
        return (TraceTxLoginStepEvent) Enum.valueOf(TraceTxLoginStepEvent.class, str);
    }

    public TraceTxLoginStepEvent(String str, int i, int i2, String str2) {
        this.eventType = i2;
        this.desc = str2;
    }
}
