package com.bytedance.minigame.merge.appbase.service.protocol.share.constant;

/* loaded from: classes30.dex */
public enum ShareAppMsgError {
    SHARE_CHANNEL_BLOCK(1),
    CANNOT_AUTO_SHARE(2),
    FILE_NOT_EXIST(3),
    FILE_NOT_READABLE(4),
    VIDEO_FILE_TOO_SHORT(5),
    AUTH_DENY(6),
    NO_PERMISSION_SHARE_RECORD_SCREEN(7),
    STICKER_ID_AND_CUT_TEMPLATE_ID_BOTH_EXIST(8),
    STICKER_ID_UNAVAILABLE(9),
    CUT_TEMPLATE_ID_UNAVAILABLE(10),
    USE_CUT_TEMPLATE_FAIL(11),
    PERMISSION_DENIED(12),
    SHARE_IMG_NOT_SUPPORT(13);

    public final int value;

    public final int getValue() {
        return this.value;
    }

    ShareAppMsgError(int i) {
        this.value = i;
    }
}
