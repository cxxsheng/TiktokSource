package com.taobao.accs;

/* loaded from: classes50.dex */
public class ErrorCode {

    public enum INIT_ERROR {
        NO_NETWORK,
        APPKEY_NULL,
        APPSECRET_NULL,
        APPRECEIVER_NULL,
        REQ_TIME_OUT,
        CONN_INVALID,
        NO_CONNECTTION,
        UNKNOWN_ERROR,
        SERVER_TAIR_ERROR,
        SERVER_DEVICEID_INVALID,
        SERVER_APPKEY_INVALID,
        SERVER_PACKAGENAME_INVALID,
        SUCCESS;

        public int getErrorCode() {
            return ordinal() + 1000;
        }
    }

    public static INIT_ERROR convertError(int i) {
        INIT_ERROR init_error = INIT_ERROR.UNKNOWN_ERROR;
        if (i != -11) {
            if (i != 102) {
                if (i != 200) {
                    if (i != -9) {
                        if (i != -8) {
                            switch (i) {
                                case -16:
                                    return INIT_ERROR.APPRECEIVER_NULL;
                                case -15:
                                    return INIT_ERROR.APPSECRET_NULL;
                                case -14:
                                    return INIT_ERROR.APPKEY_NULL;
                                case -13:
                                    return INIT_ERROR.NO_NETWORK;
                                default:
                                    switch (i) {
                                        case 302:
                                            return INIT_ERROR.SERVER_DEVICEID_INVALID;
                                        case 303:
                                            return INIT_ERROR.SERVER_APPKEY_INVALID;
                                        case 304:
                                            return INIT_ERROR.SERVER_PACKAGENAME_INVALID;
                                    }
                            }
                        }
                        return init_error;
                    }
                    return INIT_ERROR.REQ_TIME_OUT;
                }
                return INIT_ERROR.SUCCESS;
            }
            return INIT_ERROR.SERVER_TAIR_ERROR;
        }
        return INIT_ERROR.NO_CONNECTTION;
    }
}
