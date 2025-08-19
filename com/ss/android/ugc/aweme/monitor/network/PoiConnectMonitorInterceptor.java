package com.ss.android.ugc.aweme.monitor.network;

import com.bytedance.retrofit2.intercept.Interceptor;

/* loaded from: classes32.dex */
public final class PoiConnectMonitorInterceptor implements Interceptor {
    public final boolean LIZ(Long l) {
        if (l != null) {
            if (l.longValue() != 0 && l.longValue() == -1) {
                return false;
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00c0  */
    @Override // com.bytedance.retrofit2.intercept.Interceptor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.retrofit2.SsResponse<?> intercept(com.bytedance.retrofit2.intercept.Interceptor.Chain r21) {
        /*
            Method dump skipped, instructions count: 411
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.monitor.network.PoiConnectMonitorInterceptor.intercept(com.bytedance.retrofit2.intercept.Interceptor$Chain):com.bytedance.retrofit2.SsResponse");
    }
}
