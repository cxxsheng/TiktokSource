package com.bytedance.gamecp.cloudgame_impl.bussiness.txlogin;

import X.C12BT;
import com.byted.mgl.merge.local.BuildConfig;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes35.dex */
public final class LoginFailErrorType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LoginFailErrorType[] $VALUES;
    public static final LoginFailErrorType AUTH_CANCEL;
    public static final LoginFailErrorType AUTH_ERROR;
    public static final C12BT Companion;
    public static final LoginFailErrorType GP_AUTH_FAIL;
    public static final LoginFailErrorType JUMP_MICRO_APP_FAIL;
    public static final LoginFailErrorType LOGIN_PAGE_CANCEL;
    public static final LoginFailErrorType LOGIN_STATUS_CHECK_FAIL;
    public static final LoginFailErrorType LOGIN_STATUS_REQ_FAIL;
    public static final LoginFailErrorType MINOR_BLOCK;
    public static final LoginFailErrorType NO_LOGIN;
    public static final LoginFailErrorType NO_REAL_NAME;
    public static final LoginFailErrorType UNKNOW;
    public final int errorCode;
    public String errorMsg;

    public static EnumEntries<LoginFailErrorType> getEntries() {
        return $ENTRIES;
    }

    public final int getErrorCode() {
        return this.errorCode;
    }

    public final String getErrorMsg() {
        return this.errorMsg;
    }

    public static LoginFailErrorType[] values() {
        return (LoginFailErrorType[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v22, types: [X.12BT] */
    static {
        LoginFailErrorType loginFailErrorType = new LoginFailErrorType("UNKNOW", 0, -1, "未知错误");
        UNKNOW = loginFailErrorType;
        LoginFailErrorType loginFailErrorType2 = new LoginFailErrorType("NO_LOGIN", 1, 0, "未登录");
        NO_LOGIN = loginFailErrorType2;
        LoginFailErrorType loginFailErrorType3 = new LoginFailErrorType("AUTH_CANCEL", 2, 10001, "开平授权取消");
        AUTH_CANCEL = loginFailErrorType3;
        LoginFailErrorType loginFailErrorType4 = new LoginFailErrorType("AUTH_ERROR", 3, BuildConfig.VERSION_CODE, "开平授权错误");
        AUTH_ERROR = loginFailErrorType4;
        LoginFailErrorType loginFailErrorType5 = new LoginFailErrorType("NO_REAL_NAME", 4, 10003, "tx实名流程阻断");
        NO_REAL_NAME = loginFailErrorType5;
        LoginFailErrorType loginFailErrorType6 = new LoginFailErrorType("LOGIN_PAGE_CANCEL", 5, 10004, "主动关闭登录弹窗中断登录");
        LOGIN_PAGE_CANCEL = loginFailErrorType6;
        LoginFailErrorType loginFailErrorType7 = new LoginFailErrorType("MINOR_BLOCK", 6, 10005, "未成年人时段阻断启动");
        MINOR_BLOCK = loginFailErrorType7;
        LoginFailErrorType loginFailErrorType8 = new LoginFailErrorType("JUMP_MICRO_APP_FAIL", 7, 10006, "跳转小程序失败");
        JUMP_MICRO_APP_FAIL = loginFailErrorType8;
        LoginFailErrorType loginFailErrorType9 = new LoginFailErrorType("LOGIN_STATUS_REQ_FAIL", 8, 10007, "请求授权状态失败");
        LOGIN_STATUS_REQ_FAIL = loginFailErrorType9;
        LoginFailErrorType loginFailErrorType10 = new LoginFailErrorType("GP_AUTH_FAIL", 9, 10008, "gp实名流程失败");
        GP_AUTH_FAIL = loginFailErrorType10;
        LoginFailErrorType loginFailErrorType11 = new LoginFailErrorType("LOGIN_STATUS_CHECK_FAIL", 10, 10009, "刷新登录状态不一致失败");
        LOGIN_STATUS_CHECK_FAIL = loginFailErrorType11;
        LoginFailErrorType[] loginFailErrorTypeArr = {loginFailErrorType, loginFailErrorType2, loginFailErrorType3, loginFailErrorType4, loginFailErrorType5, loginFailErrorType6, loginFailErrorType7, loginFailErrorType8, loginFailErrorType9, loginFailErrorType10, loginFailErrorType11};
        $VALUES = loginFailErrorTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(loginFailErrorTypeArr);
        Companion = new Object() { // from class: X.12BT
        };
    }

    public final void setErrorMsg(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.errorMsg = str;
    }

    public static LoginFailErrorType valueOf(String str) {
        return (LoginFailErrorType) Enum.valueOf(LoginFailErrorType.class, str);
    }

    public LoginFailErrorType(String str, int i, int i2, String str2) {
        this.errorCode = i2;
        this.errorMsg = str2;
    }
}
