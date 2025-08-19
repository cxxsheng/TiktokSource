package com.bytedance.bdp.appbase.errorcode;

import android.content.Context;
import com.bytedance.bdp.appbase.errorcode.ErrorCode;
import com.bytedance.bdp.bdpbase.util.NetUtil;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes43.dex */
public class NetErrorUtil {
    public static final String[] LIZ = {"network not available", "network_not_available"};
    public static final String[] LIZIZ = {"network_changed", "network changed"};
    public static final String[] LIZJ = {"unknownhost", "no address associated with hostname", "unknownhostexception", "err_name_not_resolved"};
    public static final String[] LIZLLL = {"err_ttnet_app_timed_out", "err_address_unreachable", "err_connection_aborted", "err_connection_refused", "err_network_changed"};

    public static boolean isSuccessful(int i) {
        return i >= 200 && i < 300;
    }

    public static boolean validateWebSocketCloseCode(int i) {
        if (i < 1000 || i >= 5000) {
            return false;
        }
        return 0 == 0 && !(i >= 1004 && (i <= 1006 || (i >= 1012 && i <= 2999)));
    }

    public static String closeCodeExceptionMessage(int i) {
        if (i >= 1000 && i < 5000) {
            if (i >= 1004) {
                if (i <= 1006 || (i >= 1012 && i <= 2999)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Code ");
                    sb.append(i);
                    sb.append(" is reserved and may not be used.");
                    return StringBuilderCache.release(sb);
                }
                return null;
            }
            return null;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Code must be in range [1000,5000): ");
        sb2.append(i);
        return StringBuilderCache.release(sb2);
    }

    public static boolean LIZ(String[] strArr, String str) {
        for (String str2 : strArr) {
            if (str.toLowerCase().contains(str2)) {
                return true;
            }
        }
        return false;
    }

    public static boolean isNetworkDisable(Context context, String str) {
        if (!NetUtil.isNetworkAvailable(context)) {
            return true;
        }
        if (str != null && !str.isEmpty()) {
            return LIZ(LIZ, str);
        }
        return false;
    }

    public static String getHttpCode(Context context, int i, String str) {
        if (isSuccessful(i)) {
            return ErrorCode.NETWORK.SUCCESS.getCode();
        }
        if (str == null) {
            str = "";
        }
        if (isNetworkDisable(context, str)) {
            return ErrorCode.NETWORK.NETWORK_NOT_AVAILABLE.getCode();
        }
        if (LIZ(LIZIZ, str)) {
            return ErrorCode.NETWORK.NETWORK_CHANGED_ERROR.getCode();
        }
        if (LIZ(LIZJ, str)) {
            return ErrorCode.NETWORK.NETWORK_DNS_ERROR.getCode();
        }
        if (LIZ(LIZLLL, str)) {
            return ErrorCode.NETWORK.NETWORK_CONNECT_ERROR.getCode();
        }
        return ErrorCode.NETWORK.NETWORK_UNKNOWN_ERROR.getCode() + "(" + i + ")";
    }
}
