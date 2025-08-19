package com.ss.bytertc.engine.type;

/* loaded from: classes8.dex */
public enum RoomStateChangeReason {
    JOIN_ROOM(0),
    RECONNECT(1),
    LEAVE_ROOM(2),
    JOIN_ROOM_FAILED(-2001),
    INVALID_TOKEN(-1000),
    TOKEN_EXPIRED(-1009),
    UPDATE_TOKEN_WITH_INVALID_TOKEN(-1010),
    ROOM_FORBIDDEN(-1025),
    USER_FORBIDDEN(-1026),
    KICKED_OUT(-1006),
    ROOM_DISMISS(-1011),
    DUPLICATE_LOGIN(-1004),
    WITHOUT_LICENSE_AUTHENTICATE_SDK(-1012),
    SERVER_LICENSE_EXPIRED(-1017),
    EXCEEDS_THE_UPPER_LIMIT(-1018),
    LICENSE_PARAMETER_ERROR(-1019),
    LICENSE_FILE_PATH_ERROR(-1020),
    LICENSE_ILLEGAL(-1021),
    LICENSE_EXPIRED(-1022),
    LICENSE_INFORMATION_NOT_MATCH(-1023),
    LICENSE_NOT_MATCH_WITH_CACHE(-1024),
    LICENSE_FUNCTION_NOT_FOUND(-1027),
    STATE_ABNORMAL_SERVER_STATUS(-1084),
    UNKNOWN(-1001);

    public int value;

    public int value() {
        return this.value;
    }

    public static RoomStateChangeReason valueOf(int i) {
        if (i != -2001) {
            if (i != -1084) {
                if (i != -1006) {
                    if (i != -1004) {
                        if (i != -1001) {
                            if (i != -1000) {
                                if (i != 0) {
                                    if (i != 1) {
                                        if (i != 2) {
                                            switch (i) {
                                                case -1027:
                                                    return LICENSE_FUNCTION_NOT_FOUND;
                                                case -1026:
                                                    return USER_FORBIDDEN;
                                                case -1025:
                                                    return ROOM_FORBIDDEN;
                                                case -1024:
                                                    return LICENSE_NOT_MATCH_WITH_CACHE;
                                                case -1023:
                                                    return LICENSE_INFORMATION_NOT_MATCH;
                                                case -1022:
                                                    return LICENSE_EXPIRED;
                                                case -1021:
                                                    return LICENSE_ILLEGAL;
                                                case -1020:
                                                    return LICENSE_FILE_PATH_ERROR;
                                                case -1019:
                                                    return LICENSE_PARAMETER_ERROR;
                                                case -1018:
                                                    return EXCEEDS_THE_UPPER_LIMIT;
                                                case -1017:
                                                    return SERVER_LICENSE_EXPIRED;
                                                default:
                                                    switch (i) {
                                                        case -1012:
                                                            return WITHOUT_LICENSE_AUTHENTICATE_SDK;
                                                        case -1011:
                                                            return ROOM_DISMISS;
                                                        case -1010:
                                                            return UPDATE_TOKEN_WITH_INVALID_TOKEN;
                                                        case -1009:
                                                            return TOKEN_EXPIRED;
                                                        default:
                                                            return null;
                                                    }
                                            }
                                        }
                                        return LEAVE_ROOM;
                                    }
                                    return RECONNECT;
                                }
                                return JOIN_ROOM;
                            }
                            return INVALID_TOKEN;
                        }
                        return UNKNOWN;
                    }
                    return DUPLICATE_LOGIN;
                }
                return KICKED_OUT;
            }
            return STATE_ABNORMAL_SERVER_STATUS;
        }
        return JOIN_ROOM_FAILED;
    }

    RoomStateChangeReason(int i) {
        this.value = i;
    }
}
