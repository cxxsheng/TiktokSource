package com.bytedance.bdp.appbase.service.protocol.share.constant;

/* loaded from: classes30.dex */
public enum ShareErr {
    SUCCESS(0, "", ""),
    SHARE_APP_PERMISSION_DENIED(135712, "D", "share app no permission"),
    SHARE_REQUEST_ERROR(135713, "F", "share request error: "),
    SHARE_REQUEST_USER_ERROR(135713, "U", "share request error: "),
    ADD_ANCHOR_FAIL(135714, "F", "add anchor fail: "),
    SHARE_FAIL(135715, "F", "share fail: "),
    SHARE_CANCEL(135716, "U", "share cancel"),
    NO_CHANNEL_PERMISSION(135701, "D", "permission denied, channel = "),
    UPLOAD_IMAGE_FAIL(135706, "F", "upload image fail: "),
    FETCH_USERINFO_FAIL(135712, "U", "get userInfo fail"),
    USER_NO_PERMISSION(135713, "D", "user has no permission"),
    SHARE_PAGE_VERIFY_FAIL(135714, "D", "path check fail, path:"),
    UPLOAD_USER_INFO(135726, "F", "upload user info fail: ");

    public final int errCode;
    public final String errorMsg;
    public final String errorType;

    public final int getErrCode() {
        return this.errCode;
    }

    public final String getErrorMsg() {
        return this.errorMsg;
    }

    public final String getErrorType() {
        return this.errorType;
    }

    ShareErr(int i, String str, String str2) {
        this.errCode = i;
        this.errorType = str;
        this.errorMsg = str2;
    }
}
