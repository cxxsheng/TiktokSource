package com.bytedance.minigame.merge.appbase.service.protocol.verify;

import kotlin.jvm.JvmStatic;

/* loaded from: classes4.dex */
public final class FacialVerifyError {
    public static final FacialVerifyError INSTANCE = new FacialVerifyError();

    @JvmStatic
    public static final int wrapAiLabErrorCode(int i) {
        if (i == 0) {
            return 0;
        }
        if (i == -1) {
            return 4001;
        }
        if (i == -3002 || i == 1101 || i == 2001 || i == 3002 || i == 4001 || i == 4008 || i == 4101 || i == 4999) {
            return 3999;
        }
        switch (i) {
            case 4004:
            case 4005:
            case 4006:
                return 3999;
            default:
                if (1000 <= i && i < 2000) {
                    return 2001;
                }
                if (2000 <= i) {
                    if (i < 3000) {
                        return 2100;
                    }
                } else {
                    if (i == -1000) {
                        return 2100;
                    }
                    if (i == -3003 || i == -3000) {
                        return 2201;
                    }
                }
                if (i == 3000 || i == 3001) {
                    return 2201;
                }
                if (i == 4007) {
                    return 3001;
                }
                if (i == 4103) {
                    return 3100;
                }
                if (i == -1007 || i == -1006 || i == 4998) {
                    return 3200;
                }
                if (i == 1001003 || i == 1002021 || i == 3042010) {
                    return 1300;
                }
                if (i == 1001005 || i == 1002020 || i == 1003003) {
                    return 1400;
                }
                if (i == 1001001 || i == 1003115) {
                    return 1500;
                }
                switch (i) {
                    case 1002002:
                    case 1002003:
                        return 1600;
                    default:
                        if (i == 1002033 || i == 1003001 || i == 1003002) {
                            return 1700;
                        }
                        if (1003004 > i) {
                            return 1200;
                        }
                        if (i < 1003011) {
                            return 1700;
                        }
                        if (1003102 > i) {
                            return 1200;
                        }
                        if (i < 1003115) {
                            return 1800;
                        }
                        return (1003116 > i || i >= 1003122) ? 1200 : 1900;
                }
        }
    }

    @JvmStatic
    public static final String wrapErrMsg(int i) {
        return i != 1001 ? i != 1100 ? i != 2001 ? i != 2100 ? i != 2203 ? i != 3001 ? i != 3100 ? i != 3200 ? i != 3999 ? i != 4001 ? i != 2200 ? i != 2201 ? "service error" : "user denied camera permission" : "user deny" : "feature is not support in app" : "facial recognition failed" : "" : "user name or id card error" : "user action error" : "user cancel login" : "network error" : "invalid params" : "run out of credit" : "no permission";
    }

    @JvmStatic
    public static final int wrapServerErrorCode(int i) {
        if (i == 0) {
            return 0;
        }
        if (i == 1) {
            return 1100;
        }
        if (i != 2) {
            return i != 3 ? 1200 : 1001;
        }
        return 3100;
    }
}
