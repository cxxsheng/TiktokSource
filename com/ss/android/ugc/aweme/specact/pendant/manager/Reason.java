package com.ss.android.ugc.aweme.specact.pendant.manager;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes47.dex */
public final class Reason {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ Reason[] $VALUES;
    public static final Reason ACTIVITY_SETTINGS_REQUEST_FAILED;
    public static final Reason ACTIVITY_SETTINGS_VERSION_EXCEPTION;
    public static final Reason ALPHA_VIDEO_CONTROLLER_NULL;
    public static final Reason ALPHA_VIDEO_DS_NULL;
    public static final Reason ALPHA_VIDEO_FILE_EXCEPTION;
    public static final Reason BIG_PENDANT_CLOSE_COUNT;
    public static final Reason CRASH_DRILL;
    public static final Reason CRASH_IN_SHOW_RESOURCE;
    public static final Reason CURRENT_DAY_SHOW_TIME_LIMIT;
    public static final Reason DO_ALPHA_SHOW;
    public static final Reason DO_SHOW;
    public static final Reason GUEST_MODE_ON;
    public static final Reason LOTTIE_FILE_LOAD_EXCEPTION;
    public static final Reason LOTTIE_JSON_EXCEPTION;
    public static final Reason MD5_OR_ZIP_URL_NULL;
    public static final Reason MULTI_RESOURCE_LIST_EMPTY;
    public static final Reason NOT_WITHIN_THE_ACTIVITY_TIME;
    public static final Reason NO_ACTIVITY_SETTINGS;
    public static final Reason NO_CLICK_LIMIT;
    public static final Reason NO_OVERALL_SWITCH;
    public static final Reason NO_PENDANT_TYPE;
    public static final Reason OVERALL_SWITCH_OFF;
    public static final Reason PENDANT_CLOSE_COUNT_TYPE_1;
    public static final Reason PENDANT_CLOSE_COUNT_TYPE_2;
    public static final Reason PENDANT_GLOBAL_CLOSE_COUNT_TYPE_4;
    public static final Reason PENDANT_HIDE;
    public static final Reason PENDANT_VIEW_SHOWED;
    public static final Reason PLAYABLE_DATA_INVALIDATE;
    public static final Reason PLAYABLE_FILE_LOAD_EXCEPTION;
    public static final Reason PLAYABLE_FILE_MANAGER_NULL;
    public static final Reason PLAYABLE_RESOURCE_DOWNLOADING;
    public static final Reason PLAYABLE_RESOURCE_DOWNLOAD_SUCCESS;
    public static final Reason PLAYABLE_RESOURCE_INIT_EXCEPTION;
    public static final Reason POLLING_SETTINGS_FP;
    public static final Reason SHOULD_SHOW;
    public static final Reason TEEN_MODE_ON;
    public final String desc;
    public final int id;

    public static EnumEntries<Reason> getEntries() {
        return $ENTRIES;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final int getId() {
        return this.id;
    }

    public static Reason[] values() {
        return (Reason[]) $VALUES.clone();
    }

    static {
        Reason reason = new Reason("SHOULD_SHOW", 0, -1, "挂件判断盖亚数据通过检查，应该展示");
        SHOULD_SHOW = reason;
        Reason reason2 = new Reason("NO_ACTIVITY_SETTINGS", 1, 0, "没有挂件数据，请检查实验配置或盖亚配置");
        NO_ACTIVITY_SETTINGS = reason2;
        Reason reason3 = new Reason("GUEST_MODE_ON", 2, 1, "基本模式开启");
        GUEST_MODE_ON = reason3;
        Reason reason4 = new Reason("POLLING_SETTINGS_FP", 3, 2, "轮询settings fp或ap为1");
        POLLING_SETTINGS_FP = reason4;
        Reason reason5 = new Reason("PENDANT_VIEW_SHOWED", 4, 3, "挂件View已经在展示了");
        PENDANT_VIEW_SHOWED = reason5;
        Reason reason6 = new Reason("OVERALL_SWITCH_OFF", 5, 4, "服务端下发开关关闭");
        OVERALL_SWITCH_OFF = reason6;
        Reason reason7 = new Reason("NO_OVERALL_SWITCH", 6, 5, "没有下发活动开关，不显示");
        NO_OVERALL_SWITCH = reason7;
        Reason reason8 = new Reason("NO_PENDANT_TYPE", 7, 6, "没有获取到挂件类型，不展示挂件");
        NO_PENDANT_TYPE = reason8;
        Reason reason9 = new Reason("TEEN_MODE_ON", 8, 7, "未成年人模式开启");
        TEEN_MODE_ON = reason9;
        Reason reason10 = new Reason("BIG_PENDANT_CLOSE_COUNT", 9, 8, "命中关闭大挂件频控");
        BIG_PENDANT_CLOSE_COUNT = reason10;
        Reason reason11 = new Reason("NO_CLICK_LIMIT", 10, 9, "命中连续N天不点击频控");
        NO_CLICK_LIMIT = reason11;
        Reason reason12 = new Reason("MULTI_RESOURCE_LIST_EMPTY", 11, 10, "多阶段数据列表为空");
        MULTI_RESOURCE_LIST_EMPTY = reason12;
        Reason reason13 = new Reason("NOT_WITHIN_THE_ACTIVITY_TIME", 12, 11, "当前时间不在活动范围内，请检查iMock时间配置");
        NOT_WITHIN_THE_ACTIVITY_TIME = reason13;
        Reason reason14 = new Reason("CURRENT_DAY_SHOW_TIME_LIMIT", 13, 12, "当天展示次数超过限制");
        CURRENT_DAY_SHOW_TIME_LIMIT = reason14;
        Reason reason15 = new Reason("PLAYABLE_DATA_INVALIDATE", 14, 13, "playable数据不合法");
        PLAYABLE_DATA_INVALIDATE = reason15;
        Reason reason16 = new Reason("CRASH_DRILL", 15, 14, "熔断降级演练");
        CRASH_DRILL = reason16;
        Reason reason17 = new Reason("CRASH_IN_SHOW_RESOURCE", 16, 15, "执行showResource期间遇到崩溃");
        CRASH_IN_SHOW_RESOURCE = reason17;
        Reason reason18 = new Reason("MD5_OR_ZIP_URL_NULL", 17, 16, "md5或lottie下载链接为空");
        MD5_OR_ZIP_URL_NULL = reason18;
        Reason reason19 = new Reason("PLAYABLE_RESOURCE_INIT_EXCEPTION", 18, 17, "playable资源未初始化或初始化异常");
        PLAYABLE_RESOURCE_INIT_EXCEPTION = reason19;
        Reason reason20 = new Reason("PLAYABLE_FILE_MANAGER_NULL", 19, 18, "playable资源下载器为空");
        PLAYABLE_FILE_MANAGER_NULL = reason20;
        Reason reason21 = new Reason("LOTTIE_JSON_EXCEPTION", 20, 19, "获取lottie json文件异常");
        LOTTIE_JSON_EXCEPTION = reason21;
        Reason reason22 = new Reason("LOTTIE_FILE_LOAD_EXCEPTION", 21, 20, "lottie资源加载出错");
        LOTTIE_FILE_LOAD_EXCEPTION = reason22;
        Reason reason23 = new Reason("ACTIVITY_SETTINGS_VERSION_EXCEPTION", 22, 21, "挂件version异常");
        ACTIVITY_SETTINGS_VERSION_EXCEPTION = reason23;
        Reason reason24 = new Reason("ACTIVITY_SETTINGS_REQUEST_FAILED", 23, 22, "settings接口请求异常");
        ACTIVITY_SETTINGS_REQUEST_FAILED = reason24;
        Reason reason25 = new Reason("DO_ALPHA_SHOW", 24, 23, "AlphaVideo挂件正常展示");
        DO_ALPHA_SHOW = reason25;
        Reason reason26 = new Reason("DO_SHOW", 25, 24, "挂件正常显示");
        DO_SHOW = reason26;
        Reason reason27 = new Reason("ALPHA_VIDEO_FILE_EXCEPTION", 26, 25, "获取AlphaVideo文件异常");
        ALPHA_VIDEO_FILE_EXCEPTION = reason27;
        Reason reason28 = new Reason("PLAYABLE_RESOURCE_DOWNLOADING", 27, 26, "资源正在下载中");
        PLAYABLE_RESOURCE_DOWNLOADING = reason28;
        Reason reason29 = new Reason("PLAYABLE_RESOURCE_DOWNLOAD_SUCCESS", 28, 27, "资源下载成功");
        PLAYABLE_RESOURCE_DOWNLOAD_SUCCESS = reason29;
        Reason reason30 = new Reason("PLAYABLE_FILE_LOAD_EXCEPTION", 29, 28, "playable资源加载出错");
        PLAYABLE_FILE_LOAD_EXCEPTION = reason30;
        Reason reason31 = new Reason("ALPHA_VIDEO_DS_NULL", 30, 29, "AlphaVideo的DataSource为空");
        ALPHA_VIDEO_DS_NULL = reason31;
        Reason reason32 = new Reason("ALPHA_VIDEO_CONTROLLER_NULL", 31, 30, "AlphaVideo播放器为空");
        ALPHA_VIDEO_CONTROLLER_NULL = reason32;
        Reason reason33 = new Reason("PENDANT_HIDE", 32, 31, "挂件被隐藏了");
        PENDANT_HIDE = reason33;
        Reason reason34 = new Reason("PENDANT_CLOSE_COUNT_TYPE_1", 33, 32, "命中关闭挂件单个活动频控Type=1");
        PENDANT_CLOSE_COUNT_TYPE_1 = reason34;
        Reason reason35 = new Reason("PENDANT_CLOSE_COUNT_TYPE_2", 34, 33, "命中关闭挂件单个活动频控Type=2");
        PENDANT_CLOSE_COUNT_TYPE_2 = reason35;
        Reason reason36 = new Reason("PENDANT_GLOBAL_CLOSE_COUNT_TYPE_4", 35, 34, "命中关闭挂件全局频控Type=4");
        PENDANT_GLOBAL_CLOSE_COUNT_TYPE_4 = reason36;
        Reason[] reasonArr = {reason, reason2, reason3, reason4, reason5, reason6, reason7, reason8, reason9, reason10, reason11, reason12, reason13, reason14, reason15, reason16, reason17, reason18, reason19, reason20, reason21, reason22, reason23, reason24, reason25, reason26, reason27, reason28, reason29, reason30, reason31, reason32, reason33, reason34, reason35, reason36};
        $VALUES = reasonArr;
        $ENTRIES = EnumEntriesKt.enumEntries(reasonArr);
    }

    public static Reason valueOf(String str) {
        return (Reason) Enum.valueOf(Reason.class, str);
    }

    public Reason(String str, int i, int i2, String str2) {
        this.id = i2;
        this.desc = str2;
    }
}
