package com.bytedance.bdp.appbase.service.protocol.share.constant;

/* loaded from: classes30.dex */
public enum ShareAppMsgError {
    SHARE_CHANNEL_BLOCK(1, "D"),
    FILE_NOT_EXIST(3, "D"),
    FILE_INVALID(4, "D"),
    VIDEO_DURATION_TOO_SHORT(5, "D"),
    AUTH_DENY(6, "U"),
    STICKER_ID_AND_CUT_TEMPLATE_ID_BOTH_EXIST(8, "D"),
    STICKER_ID_UNAVAILABLE(9, "D"),
    CUT_TEMPLATE_ID_UNAVAILABLE(10, "D"),
    USE_CUT_TEMPLATE_FAIL(11, "D"),
    PERMISSION_DENIED(12, "D"),
    GET_USERINFO_FAILED(13, "D"),
    USER_HAS_NO_PERMISSION(14, "U"),
    VIDEO_SHARE_PATH_VERIFY_FAIL(15, "D"),
    POI_SPU_ID_REQUIRED(16, "D"),
    POI_SPU_ID_INVALID(17, "D"),
    POI_NOT_LOCATION_PERMISSION(18, "U"),
    UN_SUPPORT_ANCHOR_TYPE(19, "D"),
    POI_AUTH_DENY(20, "D"),
    POI_INFO_LOST(21, "D"),
    POI_INFO_SUPERFLUOUS(22, "D");

    public final String errType;
    public final int value;

    public final String getErrType() {
        return this.errType;
    }

    public final int getValue() {
        return this.value;
    }

    ShareAppMsgError(int i, String str) {
        this.value = i;
        this.errType = str;
    }
}
