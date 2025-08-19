package com.bytedance.bdp.appbase.netapi.base;

import kotlin.Deprecated;

@Deprecated(message = "TODO: 2023/02/05 融合 在小程序内早删了，小游戏还有AccountService和UserInfoRequester在用，后续合并好就干掉")
/* loaded from: classes4.dex */
public final class DefCallerErrorCode {
    public static final DefCallerErrorCode INSTANCE = new DefCallerErrorCode();
    public static final ErrorCode notSupportError = new ErrorCode(-11000, "not support reason:");
    public static final ErrorCode notLoginError = new ErrorCode(-11001, "not login");
    public static final ErrorCode userAuthDenyError = new ErrorCode(-11002, "auth deny");
}
