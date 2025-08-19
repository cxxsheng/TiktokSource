package com.ss.android.ugc.aweme.specact.f2.utils;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes47.dex */
public final class MainState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MainState[] $VALUES;
    public static final MainState APP_IN_BACKGROUND;
    public static final MainState CONTEXT_FINISHING;
    public static final MainState GLOBAL_CHECK_FAILED;
    public static final MainState GLOBAL_POPUP_IS_SHOWING;
    public static final MainState HAS_PLAYED;
    public static final MainState HAS_SHOWED;
    public static final MainState IN_CD_LIMIT;
    public static final MainState IN_DND_LIMIT;
    public static final MainState IN_TEEM_MODE;
    public static final MainState IN_XY_LIMIT;
    public static final MainState LYNX_POPUP_SHOW_FAILED;
    public static final MainState LYNX_POPUP_SHOW_SUCCESS;
    public static final MainState NOT_IN_IDLE;
    public static final MainState NOT_IN_PORTRAIT;
    public static final MainState NOT_LOGIN;
    public static final MainState NOT_PROPER_SCENE;
    public static final MainState NO_ACTIVITY_SETTINGS;
    public static final MainState NO_AWEME_IN_FEED;
    public static final MainState OTHER_POPUP_IS_SHOWING;
    public static final MainState PAGE_NOT_READY;
    public static final MainState PAGE_READY_TIME_OUT;
    public static final MainState PRERENDER_ERROR_CONTEXT_NULL;
    public static final MainState PRERENDER_ERROR_SERVICE_NULL;
    public static final MainState PRERENDER_FAILED;
    public static final MainState SCHEMA_IS_WRONG;
    public static final MainState WRONG_PAGE_NOT_READY;
    public static final MainState WRONG_PAGE_READY;
    public static final MainState WRONG_TIME;
    public String desc;
    public final int id;

    public static EnumEntries<MainState> getEntries() {
        return $ENTRIES;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final int getId() {
        return this.id;
    }

    public static MainState[] values() {
        return (MainState[]) $VALUES.clone();
    }

    static {
        MainState mainState = new MainState("NO_ACTIVITY_SETTINGS", 0, 0, "没有活动配置，请检查活动setting配置");
        NO_ACTIVITY_SETTINGS = mainState;
        MainState mainState2 = new MainState("NOT_IN_IDLE", 1, 1, "不能展示 - 正在滑动屏幕");
        NOT_IN_IDLE = mainState2;
        MainState mainState3 = new MainState("GLOBAL_CHECK_FAILED", 2, 2, "不能展示 - 全局检测不满足展示");
        GLOBAL_CHECK_FAILED = mainState3;
        MainState mainState4 = new MainState("NO_AWEME_IN_FEED", 3, 3, "不能展示 - 冷启feed上没有视频切换");
        NO_AWEME_IN_FEED = mainState4;
        MainState mainState5 = new MainState("APP_IN_BACKGROUND", 4, 4, "不能展示 - 抖音app在后台");
        APP_IN_BACKGROUND = mainState5;
        MainState mainState6 = new MainState("NOT_LOGIN", 5, 5, "不能展示 - 用户没有登录");
        NOT_LOGIN = mainState6;
        MainState mainState7 = new MainState("IN_TEEM_MODE", 6, 6, "不能展示 - 处于未成年人模式中");
        IN_TEEM_MODE = mainState7;
        MainState mainState8 = new MainState("GLOBAL_POPUP_IS_SHOWING", 7, 7, "不能展示 - 全局弹窗正在展示");
        GLOBAL_POPUP_IS_SHOWING = mainState8;
        MainState mainState9 = new MainState("OTHER_POPUP_IS_SHOWING", 8, 8, "不能展示 - 别的弹窗正在展示");
        OTHER_POPUP_IS_SHOWING = mainState9;
        MainState mainState10 = new MainState("NOT_IN_PORTRAIT", 9, 9, "不能展示 - app不处于竖屏");
        NOT_IN_PORTRAIT = mainState10;
        MainState mainState11 = new MainState("HAS_SHOWED", 10, 10, "不能展示 - 该弹窗已经弹过");
        HAS_SHOWED = mainState11;
        MainState mainState12 = new MainState("WRONG_TIME", 11, 11, "不能展示 - 不在该弹窗时间范围");
        WRONG_TIME = mainState12;
        MainState mainState13 = new MainState("HAS_PLAYED", 12, 12, "不能展示 - 该活动已经玩过");
        HAS_PLAYED = mainState13;
        MainState mainState14 = new MainState("NOT_PROPER_SCENE", 13, 13, "不能展示 - 当前tab或者视频类型不满足弹窗条件");
        NOT_PROPER_SCENE = mainState14;
        MainState mainState15 = new MainState("IN_DND_LIMIT", 14, 14, "不能展示 - 设置了不再提醒");
        IN_DND_LIMIT = mainState15;
        MainState mainState16 = new MainState("IN_CD_LIMIT", 15, 15, "不能展示 - 命中了CD频控");
        IN_CD_LIMIT = mainState16;
        MainState mainState17 = new MainState("IN_XY_LIMIT", 16, 15, "不能展示 - 命中了XY频控");
        IN_XY_LIMIT = mainState17;
        MainState mainState18 = new MainState("SCHEMA_IS_WRONG", 17, 16, "前端弹窗失败 - 配置schema错误");
        SCHEMA_IS_WRONG = mainState18;
        MainState mainState19 = new MainState("PRERENDER_ERROR_SERVICE_NULL", 18, 17, "前端弹窗失败 - 预渲染服务获取失败");
        PRERENDER_ERROR_SERVICE_NULL = mainState19;
        MainState mainState20 = new MainState("PRERENDER_ERROR_CONTEXT_NULL", 19, 18, "前端弹窗失败 - 预渲染环境获取失败");
        PRERENDER_ERROR_CONTEXT_NULL = mainState20;
        MainState mainState21 = new MainState("CONTEXT_FINISHING", 20, 19, "前端弹窗失败 - 弹窗时页面退出了");
        CONTEXT_FINISHING = mainState21;
        MainState mainState22 = new MainState("PRERENDER_FAILED", 21, 20, "前端弹窗失败 - 预渲染失败");
        PRERENDER_FAILED = mainState22;
        MainState mainState23 = new MainState("WRONG_PAGE_READY", 22, 21, "前端弹窗失败 - pageReady事件code!=1，重试");
        WRONG_PAGE_READY = mainState23;
        MainState mainState24 = new MainState("WRONG_PAGE_NOT_READY", 23, 22, "前端弹窗失败 - pageNotReady事件code!=1，丢弃");
        WRONG_PAGE_NOT_READY = mainState24;
        MainState mainState25 = new MainState("PAGE_NOT_READY", 24, 23, "前端弹窗失败 - pageNotReady事件code=1，重试");
        PAGE_NOT_READY = mainState25;
        MainState mainState26 = new MainState("PAGE_READY_TIME_OUT", 25, 24, "前端弹窗失败 - pageReady事件超时");
        PAGE_READY_TIME_OUT = mainState26;
        MainState mainState27 = new MainState("LYNX_POPUP_SHOW_FAILED", 26, 25, "前端弹窗失败 - 前端弹窗load失败");
        LYNX_POPUP_SHOW_FAILED = mainState27;
        MainState mainState28 = new MainState("LYNX_POPUP_SHOW_SUCCESS", 27, 26, "前端弹窗成功");
        LYNX_POPUP_SHOW_SUCCESS = mainState28;
        MainState[] mainStateArr = {mainState, mainState2, mainState3, mainState4, mainState5, mainState6, mainState7, mainState8, mainState9, mainState10, mainState11, mainState12, mainState13, mainState14, mainState15, mainState16, mainState17, mainState18, mainState19, mainState20, mainState21, mainState22, mainState23, mainState24, mainState25, mainState26, mainState27, mainState28};
        $VALUES = mainStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(mainStateArr);
    }

    public final void setDesc(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.desc = str;
    }

    public static MainState valueOf(String str) {
        return (MainState) Enum.valueOf(MainState.class, str);
    }

    public MainState(String str, int i, int i2, String str2) {
        this.id = i2;
        this.desc = str2;
    }
}
