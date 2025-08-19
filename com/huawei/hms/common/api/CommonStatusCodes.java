package com.huawei.hms.common.api;

import androidx.core.view.MotionEventCompat;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes3.dex */
public class CommonStatusCodes {
    public static final int SERVICE_DISABLED = 3;
    public static final int SERVICE_VERSION_UPDATE_REQUIRED = 2;

    public static String getStatusCodeString(int i) {
        if (i != -1) {
            if (i != 0) {
                if (i != 10) {
                    if (i != 9004) {
                        switch (i) {
                            case 2:
                                return "SERVICE_VERSION_UPDATE_REQUIRED";
                            case 3:
                                return "SERVICE_DISABLED";
                            case 4:
                                return "SIGN_IN_REQUIRED";
                            case 5:
                                return "INVALID_ACCOUNT";
                            case 6:
                                return "RESOLUTION_REQUIRED";
                            case 7:
                                return "NETWORK_ERROR";
                            case 8:
                                return "INTERNAL_ERROR";
                            default:
                                switch (i) {
                                    case 13:
                                        return "ERROR";
                                    case 14:
                                        return "INTERRUPTED";
                                    case 15:
                                        return "TIMEOUT";
                                    case 16:
                                        return "CANCELED";
                                    case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                                        return "API_NOT_CONNECTED";
                                    default:
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("unknown status code: ");
                                        sb.append(i);
                                        return StringBuilderCache.release(sb);
                                }
                        }
                    }
                    return "DEAD_CLIENT";
                }
                return "DEVELOPER_ERROR";
            }
            return "SUCCESS";
        }
        return "SUCCESS_CACHE";
    }
}
