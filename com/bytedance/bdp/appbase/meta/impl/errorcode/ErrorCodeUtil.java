package com.bytedance.bdp.appbase.meta.impl.errorcode;

import com.bytedance.bdp.appbase.errorcode.ErrorCode;
import com.bytedance.bdp.appbase.errorcode.Flow;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;

/* loaded from: classes4.dex */
public class ErrorCodeUtil {
    public static ErrorCode getNetCode(final Flow flow, final String str) {
        return new ErrorCode() { // from class: X.0IrB
            @Override // com.bytedance.bdp.appbase.errorcode.ErrorCode
            public final String getDesc() {
                return "Network error";
            }

            @Override // com.bytedance.bdp.appbase.errorcode.ErrorCode
            public final int getLoadErrorCode() {
                return 0;
            }

            @Override // com.bytedance.bdp.appbase.errorcode.ErrorCode
            public final String getLoadFailedTypeName() {
                return "";
            }

            @Override // com.bytedance.bdp.appbase.errorcode.ErrorCode
            public final int getMonitorStatus() {
                return 6070;
            }

            @Override // com.bytedance.bdp.appbase.errorcode.ErrorCode
            public final String getCode() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(flow.getCode());
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                sb.append(str);
                return StringBuilderCache.release(sb);
            }
        };
    }
}
