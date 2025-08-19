package com.ss.android.ugc.im.fps;

import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes29.dex */
public final class ActionType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ActionType[] $VALUES;
    public static final ActionType ADD_VIEW_HOLDER;
    public static final ActionType ANIMATION_DRAW;
    public static final ActionType BEFORE_BIND;
    public static final ActionType BEFORE_BIND_CELL_STATE;
    public static final ActionType BIND_CELL_STATE;
    public static final ActionType BIND_COLLECT_STATE;
    public static final ActionType BIND_PAY_LOAD_STATE;
    public static final ActionType BIND_STATE;
    public static final ActionType BIND_VIEW_HOLDER;
    public static final ActionType BULLET_BIND;
    public static final ActionType CELL_FILL_STATES;
    public static final ActionType CHAT_LIST_SCROLL_OBSERVE;
    public static final ActionType CONFIG_BG;
    public static final ActionType CREATE_CELL_HOLDER;
    public static final ActionType CREATE_CELL_VIEW;
    public static final ActionType CREATE_VIEW_HOLDER;
    public static final ActionType FLUENT_MODE;
    public static final ActionType FLUENT_TASK;
    public static final ActionType INFLATE_STUB_VIEW;
    public static final ActionType LAYOUT_VIEW_HOLDER;
    public static final ActionType MEASURE_VIEW_HOLDER;
    public static final ActionType NONE;
    public static final ActionType REMOVE_VIEW_HOLDER;
    public static final ActionType TAB_BIND_ACTIVE_STATUS;
    public static final ActionType TAB_BIND_AVATAR;
    public static final ActionType TAB_BIND_AVATAR_HIERARCHY;
    public static final ActionType TAB_BIND_BASE;
    public static final ActionType TAB_BIND_COLOR_RING;
    public static final ActionType TAB_BIND_FAST_MEDIA;
    public static final ActionType TAB_BIND_FORMAT;
    public static final ActionType TAB_BIND_FORMAT_ACQ_ID;
    public static final ActionType TAB_BIND_HINT;
    public static final ActionType TAB_BIND_HOLDER;
    public static final ActionType TAB_BIND_INCENTIVE_CHAT;
    public static final ActionType TAB_BIND_LIVE_STATUS;
    public static final ActionType TAB_BIND_MUTES_TATUS;
    public static final ActionType TAB_BIND_NOTICE_HOLDER;
    public static final ActionType TAB_BIND_READ_STATUS;
    public static final ActionType TAB_BIND_ROLE_TAG;
    public static final ActionType TAB_BIND_STICKY_STYLE;
    public static final ActionType TAB_BIND_STREAK;
    public static final ActionType TAB_BIND_TAG;
    public static final ActionType TAB_BIND_TIME;
    public static final ActionType TAB_BIND_TITLE;
    public static final ActionType TAB_BIND_UNREAD;
    public static final ActionType TAB_BUILD_IM_UI_STATE;
    public static final ActionType TAB_BUILD_INTERACT;
    public static final ActionType TAB_CREATE_HOLDER;
    public static final ActionType TAB_CREATE_HOLDER_FROM_CACHE;
    public static final ActionType TAB_CREATE_HOLDER_FROM_NEW;
    public static final ActionType TAB_UPDATE_REFRESH_LIVE_STATE_TASK;
    public static final ActionType TAB_UPDATE_REFRESH_TASK;
    public static final ActionType TAB_UPDATE_SET_STATE;
    public final int value;

    public static EnumEntries<ActionType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static ActionType[] values() {
        return (ActionType[]) $VALUES.clone();
    }

    static {
        ActionType actionType = new ActionType("NONE", 0, 0);
        NONE = actionType;
        ActionType actionType2 = new ActionType("TAB_CREATE_HOLDER", 1, 1);
        TAB_CREATE_HOLDER = actionType2;
        ActionType actionType3 = new ActionType("TAB_CREATE_HOLDER_FROM_NEW", 2, 2);
        TAB_CREATE_HOLDER_FROM_NEW = actionType3;
        ActionType actionType4 = new ActionType("TAB_CREATE_HOLDER_FROM_CACHE", 3, 3);
        TAB_CREATE_HOLDER_FROM_CACHE = actionType4;
        ActionType actionType5 = new ActionType("TAB_BIND_HOLDER", 4, 1000);
        TAB_BIND_HOLDER = actionType5;
        ActionType actionType6 = new ActionType("TAB_BIND_INCENTIVE_CHAT", 5, 1010);
        TAB_BIND_INCENTIVE_CHAT = actionType6;
        ActionType actionType7 = new ActionType("TAB_BIND_TAG", 6, 1020);
        TAB_BIND_TAG = actionType7;
        ActionType actionType8 = new ActionType("TAB_BIND_ROLE_TAG", 7, 1030);
        TAB_BIND_ROLE_TAG = actionType8;
        ActionType actionType9 = new ActionType("TAB_BIND_FAST_MEDIA", 8, 1040);
        TAB_BIND_FAST_MEDIA = actionType9;
        ActionType actionType10 = new ActionType("TAB_BIND_STICKY_STYLE", 9, 1050);
        TAB_BIND_STICKY_STYLE = actionType10;
        ActionType actionType11 = new ActionType("TAB_BIND_MUTES_TATUS", 10, 1060);
        TAB_BIND_MUTES_TATUS = actionType11;
        ActionType actionType12 = new ActionType("TAB_BIND_AVATAR_HIERARCHY", 11, 1070);
        TAB_BIND_AVATAR_HIERARCHY = actionType12;
        ActionType actionType13 = new ActionType("TAB_BIND_TIME", 12, 1080);
        TAB_BIND_TIME = actionType13;
        ActionType actionType14 = new ActionType("TAB_BIND_NOTICE_HOLDER", 13, 1090);
        TAB_BIND_NOTICE_HOLDER = actionType14;
        ActionType actionType15 = new ActionType("TAB_BIND_AVATAR", 14, 1100);
        TAB_BIND_AVATAR = actionType15;
        ActionType actionType16 = new ActionType("TAB_BIND_FORMAT", 15, 1110);
        TAB_BIND_FORMAT = actionType16;
        ActionType actionType17 = new ActionType("TAB_BIND_FORMAT_ACQ_ID", 16, 1111);
        TAB_BIND_FORMAT_ACQ_ID = actionType17;
        ActionType actionType18 = new ActionType("TAB_BIND_UNREAD", 17, 1200);
        TAB_BIND_UNREAD = actionType18;
        ActionType actionType19 = new ActionType("TAB_BIND_STREAK", 18, 1300);
        TAB_BIND_STREAK = actionType19;
        ActionType actionType20 = new ActionType("TAB_BIND_COLOR_RING", 19, 1400);
        TAB_BIND_COLOR_RING = actionType20;
        ActionType actionType21 = new ActionType("TAB_BIND_TITLE", 20, 1500);
        TAB_BIND_TITLE = actionType21;
        ActionType actionType22 = new ActionType("TAB_BIND_HINT", 21, 1600);
        TAB_BIND_HINT = actionType22;
        ActionType actionType23 = new ActionType("TAB_BIND_BASE", 22, 1700);
        TAB_BIND_BASE = actionType23;
        ActionType actionType24 = new ActionType("TAB_BIND_ACTIVE_STATUS", 23, 1800);
        TAB_BIND_ACTIVE_STATUS = actionType24;
        ActionType actionType25 = new ActionType("TAB_BIND_LIVE_STATUS", 24, 1900);
        TAB_BIND_LIVE_STATUS = actionType25;
        ActionType actionType26 = new ActionType("TAB_BIND_READ_STATUS", 25, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL);
        TAB_BIND_READ_STATUS = actionType26;
        ActionType actionType27 = new ActionType("TAB_BUILD_IM_UI_STATE", 26, 3000);
        TAB_BUILD_IM_UI_STATE = actionType27;
        ActionType actionType28 = new ActionType("TAB_BUILD_INTERACT", 27, ReportExperiment.REPORT_RANDOM_MAX);
        TAB_BUILD_INTERACT = actionType28;
        ActionType actionType29 = new ActionType("TAB_UPDATE_REFRESH_TASK", 28, 5000);
        TAB_UPDATE_REFRESH_TASK = actionType29;
        ActionType actionType30 = new ActionType("TAB_UPDATE_REFRESH_LIVE_STATE_TASK", 29, 5001);
        TAB_UPDATE_REFRESH_LIVE_STATE_TASK = actionType30;
        ActionType actionType31 = new ActionType("TAB_UPDATE_SET_STATE", 30, 6000);
        TAB_UPDATE_SET_STATE = actionType31;
        ActionType actionType32 = new ActionType("BIND_VIEW_HOLDER", 31, 20001);
        BIND_VIEW_HOLDER = actionType32;
        ActionType actionType33 = new ActionType("CREATE_VIEW_HOLDER", 32, 20002);
        CREATE_VIEW_HOLDER = actionType33;
        ActionType actionType34 = new ActionType("ANIMATION_DRAW", 33, 20003);
        ANIMATION_DRAW = actionType34;
        ActionType actionType35 = new ActionType("BEFORE_BIND_CELL_STATE", 34, 20004);
        BEFORE_BIND_CELL_STATE = actionType35;
        ActionType actionType36 = new ActionType("CREATE_CELL_HOLDER", 35, 20005);
        CREATE_CELL_HOLDER = actionType36;
        ActionType actionType37 = new ActionType("CHAT_LIST_SCROLL_OBSERVE", 36, 20006);
        CHAT_LIST_SCROLL_OBSERVE = actionType37;
        ActionType actionType38 = new ActionType("REMOVE_VIEW_HOLDER", 37, 20007);
        REMOVE_VIEW_HOLDER = actionType38;
        ActionType actionType39 = new ActionType("MEASURE_VIEW_HOLDER", 38, 20008);
        MEASURE_VIEW_HOLDER = actionType39;
        ActionType actionType40 = new ActionType("ADD_VIEW_HOLDER", 39, 20009);
        ADD_VIEW_HOLDER = actionType40;
        ActionType actionType41 = new ActionType("LAYOUT_VIEW_HOLDER", 40, 20010);
        LAYOUT_VIEW_HOLDER = actionType41;
        ActionType actionType42 = new ActionType("BEFORE_BIND", 41, 20011);
        BEFORE_BIND = actionType42;
        ActionType actionType43 = new ActionType("CELL_FILL_STATES", 42, 20012);
        CELL_FILL_STATES = actionType43;
        ActionType actionType44 = new ActionType("CREATE_CELL_VIEW", 43, 20013);
        CREATE_CELL_VIEW = actionType44;
        ActionType actionType45 = new ActionType("FLUENT_TASK", 44, 20014);
        FLUENT_TASK = actionType45;
        ActionType actionType46 = new ActionType("FLUENT_MODE", 45, 20015);
        FLUENT_MODE = actionType46;
        ActionType actionType47 = new ActionType("INFLATE_STUB_VIEW", 46, 20016);
        INFLATE_STUB_VIEW = actionType47;
        ActionType actionType48 = new ActionType("BIND_CELL_STATE", 47, 20017);
        BIND_CELL_STATE = actionType48;
        ActionType actionType49 = new ActionType("BIND_COLLECT_STATE", 48, 20018);
        BIND_COLLECT_STATE = actionType49;
        ActionType actionType50 = new ActionType("BIND_PAY_LOAD_STATE", 49, 20019);
        BIND_PAY_LOAD_STATE = actionType50;
        ActionType actionType51 = new ActionType("BIND_STATE", 50, 20020);
        BIND_STATE = actionType51;
        ActionType actionType52 = new ActionType("CONFIG_BG", 51, 20021);
        CONFIG_BG = actionType52;
        ActionType actionType53 = new ActionType("BULLET_BIND", 52, 20022);
        BULLET_BIND = actionType53;
        ActionType[] actionTypeArr = {actionType, actionType2, actionType3, actionType4, actionType5, actionType6, actionType7, actionType8, actionType9, actionType10, actionType11, actionType12, actionType13, actionType14, actionType15, actionType16, actionType17, actionType18, actionType19, actionType20, actionType21, actionType22, actionType23, actionType24, actionType25, actionType26, actionType27, actionType28, actionType29, actionType30, actionType31, actionType32, actionType33, actionType34, actionType35, actionType36, actionType37, actionType38, actionType39, actionType40, actionType41, actionType42, actionType43, actionType44, actionType45, actionType46, actionType47, actionType48, actionType49, actionType50, actionType51, actionType52, actionType53};
        $VALUES = actionTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(actionTypeArr);
    }

    public static ActionType valueOf(String str) {
        return (ActionType) Enum.valueOf(ActionType.class, str);
    }

    public ActionType(String str, int i, int i2) {
        this.value = i2;
    }
}
