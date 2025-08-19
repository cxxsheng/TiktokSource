package com.tt.miniapp.guide;

/* loaded from: classes13.dex */
public final class RevisitGuideConstant {
    public static final RevisitGuideConstant INSTANCE = new RevisitGuideConstant();

    public static final class ClickAction {
        public static final ClickAction INSTANCE = new ClickAction();
    }

    public static final class ConditionStatus {
        public static final ConditionStatus INSTANCE = new ConditionStatus();
    }

    public static final class ConditionType {
        public static final ConditionType INSTANCE = new ConditionType();
    }

    public static final class DialogStatus {
        public static final DialogStatus INSTANCE = new DialogStatus();
    }

    public static final class Request {
        public static final Request INSTANCE = new Request();
    }

    public enum WindowType {
        credit_scene_exit
    }

    /* loaded from: classes43.dex */
    public enum UpdateWindowError {
        WINDOW_TYPE_NOT_SUPPORT("windowType is invalid", 20000, 99, "D"),
        WINDOW_INFO_INVALID("info is invalid", 21100, 1, "D"),
        CENSOR_SERVER_ERROR("censor server error", 21101, 2, "F"),
        NETWORK_NOT_AVAILABLE("network unavailable", 10103, 85, "U"),
        INTERNAL_ERROR("Internal error: ", 10401, 91, "F"),
        SERVER_ERROR("Internal error server error ", 10401, 91, "F");

        public final int errCode;
        public final String errMsg;
        public final int errNo;
        public final String errType;

        public final int getErrCode() {
            return this.errCode;
        }

        public final String getErrMsg() {
            return this.errMsg;
        }

        public final int getErrNo() {
            return this.errNo;
        }

        public final String getErrType() {
            return this.errType;
        }

        UpdateWindowError(String str, int i, int i2, String str2) {
            this.errMsg = str;
            this.errNo = i;
            this.errCode = i2;
            this.errType = str2;
        }
    }
}
