package com.ss.android.ugc.route_monitor.api;

import X.C1253140ibd;
import com.byted.mgl.merge.local.BuildConfig;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;

/* loaded from: classes21.dex */
public enum RouteResult {
    UNDEFINED(901, "默认的初始结果，一般为用户杀进程"),
    SUCCEED(CameraPositionSearchWaitTime.DEFAULT, "链路成功触达落地页"),
    FAIL_TIMEOUT(10001, "链路超时"),
    FAIL_TIMEOUT_BY_UNKNOWN_UNDERTAKE_PAGE(BuildConfig.VERSION_CODE, "没有明确的落地页导致链路超时"),
    FAIL_TIMEOUT_BY_USER_ALWAYS_BACKGROUND(10003, "用户一直处于后台导致链路超时"),
    FAIL_TIMEOUT_BY_USER_ENTER_BACKGROUND(10004, "用户退后台导致链路超时"),
    FAIL_TIMEOUT_BY_SESSION_INTERRUPTION(10005, "session中断导致链路超时"),
    FAIL_TIMEOUT_BY_UNMET_BUSINESS_CONDITION(10006, "到达落地页但不满足业务条件导致链路超时"),
    FAIL_TIMEOUT_BY_MISS_UNDERTAKE_PAGE_VIEW_SHOW(10007, "到达落地页但缺少落地页viewShow导致链路超时"),
    FAIL_TIMEOUT_BY_NOT_REACHED_UNDERTAKE_PAGE(10008, "未到达落地页导致链路超时"),
    FAIL_TIMEOUT_BY_NOT_CALL_DEEPLINK_END(10009, "未调用deeplinkEnd方法"),
    FAIL_BUSINESS_ERROR(LivePhotoEditExperiments.DEFAULT, "业务侧数据出错");

    public static final C1253140ibd Companion = new Object() { // from class: X.0ibd
    };
    public final int errorCode;
    public final String errorMsg;

    public final int getErrorCode() {
        return this.errorCode;
    }

    public final String getErrorMsg() {
        return this.errorMsg;
    }

    public final boolean isSucceed() {
        if (this.errorCode == 200) {
            return true;
        }
        return false;
    }

    public final boolean isTimeout() {
        C1253140ibd c1253140ibd = Companion;
        int i = this.errorCode;
        c1253140ibd.getClass();
        if (10001 <= i && 10009 >= i) {
            return true;
        }
        return false;
    }

    RouteResult(int i, String str) {
        this.errorCode = i;
        this.errorMsg = str;
    }
}
