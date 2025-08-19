package com.ss.android.ugc.aweme.ml.video.channel.service.monitor;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes50.dex */
public final class MonitorError {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MonitorError[] $VALUES;
    public static final MonitorError CASH_DESK_PARAMS_IS_NULL;
    public static final MonitorError CONNECT_TIMEOUT_EXCEPTION;
    public static final MonitorError COVER_PLAY_ERROR;
    public static final MonitorError COVER_URL_EMPTY_ERROR;
    public static final MonitorError DATA_PROCESSING_ERROR;
    public static final MonitorError DEMOTION_ERROR;
    public static final MonitorError EMPTY_LIST_ERROR;
    public static final MonitorError LONG_VIDEO_HAS_MORE_IS_ZERO_ERROR;
    public static final MonitorError LONG_VIDEO_ILLEGAL_WIDTH_OR_HEIGHT;
    public static final MonitorError LONG_VIDEO_NULL_DRM_TOKEN_AUTH;
    public static final MonitorError LONG_VIDEO_PROJECTION_SCREEN_CANCEL_ERROR;
    public static final MonitorError LONG_VIDEO_PROJECTION_SCREEN_PLAY_ERROR;
    public static final MonitorError LONG_VIDEO_PROJECTION_SCREEN_PLUGIN_ERROR;
    public static final MonitorError LONG_VIDEO_PROJECTION_SCREEN_SCAN_ERROR;
    public static final MonitorError NETWORK_NOT_AVAILABLE;
    public static final MonitorError ORDER_STATUS_IS_PAID_BUT_PURCHASE_STATUS_IS_NOT_VALID;
    public static final MonitorError ORDER_STATUS_NOT_WAIT_PAY;
    public static final MonitorError RESPONSE_ERROR;
    public static final MonitorError RESPONSE_HTTP_CODE_ERROR;
    public static final MonitorError RESPONSE_IO_EXCEPTION;
    public static final MonitorError RESPONSE_IS_NULL;
    public static final MonitorError RESPONSE_UNKNOWN_ERROR;
    public static final MonitorError RETRY_MORE_THAN_3_TIMES;
    public static final MonitorError STATUS_CODE_ERROR;
    public static final MonitorError SUCCESS;
    public static final MonitorError VIDEO_PLAY_ERROR;
    public static final MonitorError VIDEO_URL_EMPTY_ERROR;
    public final int code;
    public final String message;

    public static EnumEntries<MonitorError> getEntries() {
        return $ENTRIES;
    }

    public final int getCode() {
        return this.code;
    }

    public final String getMessage() {
        return this.message;
    }

    public static MonitorError[] values() {
        return (MonitorError[]) $VALUES.clone();
    }

    static {
        MonitorError monitorError = new MonitorError("SUCCESS", 0, "success", 1);
        SUCCESS = monitorError;
        MonitorError monitorError2 = new MonitorError("STATUS_CODE_ERROR", 1, "status code error", 2);
        STATUS_CODE_ERROR = monitorError2;
        MonitorError monitorError3 = new MonitorError("EMPTY_LIST_ERROR", 2, "Empty List Error", 100001);
        EMPTY_LIST_ERROR = monitorError3;
        MonitorError monitorError4 = new MonitorError("CASH_DESK_PARAMS_IS_NULL", 3, "Cash Desk Params is null", 100002);
        CASH_DESK_PARAMS_IS_NULL = monitorError4;
        MonitorError monitorError5 = new MonitorError("RETRY_MORE_THAN_3_TIMES", 4, "Retry more than 3 times", 100003);
        RETRY_MORE_THAN_3_TIMES = monitorError5;
        MonitorError monitorError6 = new MonitorError("ORDER_STATUS_NOT_WAIT_PAY", 5, "Order status != 1 or != 2", 100004);
        ORDER_STATUS_NOT_WAIT_PAY = monitorError6;
        MonitorError monitorError7 = new MonitorError("ORDER_STATUS_IS_PAID_BUT_PURCHASE_STATUS_IS_NOT_VALID", 6, "Order Status is paid but purchase status is not valid", 100005);
        ORDER_STATUS_IS_PAID_BUT_PURCHASE_STATUS_IS_NOT_VALID = monitorError7;
        MonitorError monitorError8 = new MonitorError("LONG_VIDEO_NULL_DRM_TOKEN_AUTH", 7, "Long Video Null DrmTokenAuth", 100006);
        LONG_VIDEO_NULL_DRM_TOKEN_AUTH = monitorError8;
        MonitorError monitorError9 = new MonitorError("LONG_VIDEO_ILLEGAL_WIDTH_OR_HEIGHT", 8, "Long Video Illegal Width or Height", 100007);
        LONG_VIDEO_ILLEGAL_WIDTH_OR_HEIGHT = monitorError9;
        MonitorError monitorError10 = new MonitorError("RESPONSE_IS_NULL", 9, "Response is null", 100008);
        RESPONSE_IS_NULL = monitorError10;
        MonitorError monitorError11 = new MonitorError("RESPONSE_ERROR", 10, "Response Is error", 100009);
        RESPONSE_ERROR = monitorError11;
        MonitorError monitorError12 = new MonitorError("RESPONSE_HTTP_CODE_ERROR", 11, "Response Http Code Error", 100013);
        RESPONSE_HTTP_CODE_ERROR = monitorError12;
        MonitorError monitorError13 = new MonitorError("VIDEO_URL_EMPTY_ERROR", 12, "Video Url Empty Error", 100014);
        VIDEO_URL_EMPTY_ERROR = monitorError13;
        MonitorError monitorError14 = new MonitorError("COVER_URL_EMPTY_ERROR", 13, "Cover Url Empty Error", 100015);
        COVER_URL_EMPTY_ERROR = monitorError14;
        MonitorError monitorError15 = new MonitorError("COVER_PLAY_ERROR", 14, "Cover Play Error", 100016);
        COVER_PLAY_ERROR = monitorError15;
        MonitorError monitorError16 = new MonitorError("VIDEO_PLAY_ERROR", 15, "Video Play Error", 100017);
        VIDEO_PLAY_ERROR = monitorError16;
        MonitorError monitorError17 = new MonitorError("DATA_PROCESSING_ERROR", 16, "Data Processing Error", 100018);
        DATA_PROCESSING_ERROR = monitorError17;
        MonitorError monitorError18 = new MonitorError("RESPONSE_IO_EXCEPTION", 17, "Response IO Exception", 100019);
        RESPONSE_IO_EXCEPTION = monitorError18;
        MonitorError monitorError19 = new MonitorError("LONG_VIDEO_PROJECTION_SCREEN_PLUGIN_ERROR", 18, "Fail to find projection screen plugin", 100020);
        LONG_VIDEO_PROJECTION_SCREEN_PLUGIN_ERROR = monitorError19;
        MonitorError monitorError20 = new MonitorError("LONG_VIDEO_PROJECTION_SCREEN_SCAN_ERROR", 19, "Fail to find device", 100021);
        LONG_VIDEO_PROJECTION_SCREEN_SCAN_ERROR = monitorError20;
        MonitorError monitorError21 = new MonitorError("LONG_VIDEO_PROJECTION_SCREEN_PLAY_ERROR", 20, "Fail to play video", 100022);
        LONG_VIDEO_PROJECTION_SCREEN_PLAY_ERROR = monitorError21;
        MonitorError monitorError22 = new MonitorError("LONG_VIDEO_PROJECTION_SCREEN_CANCEL_ERROR", 21, "Cancel to play video", 100023);
        LONG_VIDEO_PROJECTION_SCREEN_CANCEL_ERROR = monitorError22;
        MonitorError monitorError23 = new MonitorError("NETWORK_NOT_AVAILABLE", 22, "network not available", 100024);
        NETWORK_NOT_AVAILABLE = monitorError23;
        MonitorError monitorError24 = new MonitorError("CONNECT_TIMEOUT_EXCEPTION", 23, "ConnectTimeoutException", 100025);
        CONNECT_TIMEOUT_EXCEPTION = monitorError24;
        MonitorError monitorError25 = new MonitorError("LONG_VIDEO_HAS_MORE_IS_ZERO_ERROR", 24, "Hasmore is zero", 100030);
        LONG_VIDEO_HAS_MORE_IS_ZERO_ERROR = monitorError25;
        MonitorError monitorError26 = new MonitorError("RESPONSE_UNKNOWN_ERROR", 25, "Response Unknown Error", 100031);
        RESPONSE_UNKNOWN_ERROR = monitorError26;
        MonitorError monitorError27 = new MonitorError("DEMOTION_ERROR", 26, "demotion_error_no_error", 666666);
        DEMOTION_ERROR = monitorError27;
        MonitorError[] monitorErrorArr = {monitorError, monitorError2, monitorError3, monitorError4, monitorError5, monitorError6, monitorError7, monitorError8, monitorError9, monitorError10, monitorError11, monitorError12, monitorError13, monitorError14, monitorError15, monitorError16, monitorError17, monitorError18, monitorError19, monitorError20, monitorError21, monitorError22, monitorError23, monitorError24, monitorError25, monitorError26, monitorError27};
        $VALUES = monitorErrorArr;
        $ENTRIES = EnumEntriesKt.enumEntries(monitorErrorArr);
    }

    public static MonitorError valueOf(String str) {
        return (MonitorError) Enum.valueOf(MonitorError.class, str);
    }

    public MonitorError(String str, int i, String str2, int i2) {
        this.message = str2;
        this.code = i2;
    }
}
