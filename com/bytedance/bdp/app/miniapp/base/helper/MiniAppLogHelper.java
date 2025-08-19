package com.bytedance.bdp.app.miniapp.base.helper;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.tt.miniapphost.AppBrandLogger;

/* loaded from: classes4.dex */
public final class MiniAppLogHelper {
    public static final MiniAppLogHelper INSTANCE = new MiniAppLogHelper();

    public final void initLogger() {
        AppBrandLogger.registerLogger(new AppBrandLogger.ILogger() { // from class: X.0IqY
            @Override // com.tt.miniapphost.AppBrandLogger.ILogger
            public final void flush() {
                BdpLogger.flush();
            }

            @Override // com.tt.miniapphost.AppBrandLogger.ILogger
            public final void logD(String str, String str2) {
                BdpLogger.d(str, str2);
            }

            @Override // com.tt.miniapphost.AppBrandLogger.ILogger
            public final void logI(String str, String str2) {
                BdpLogger.i(str, str2);
            }

            @Override // com.tt.miniapphost.AppBrandLogger.ILogger
            public final void logW(String str, String str2) {
                BdpLogger.w(str, str2);
            }

            @Override // com.tt.miniapphost.AppBrandLogger.ILogger
            public final void logE(String str, String str2) {
                BdpLogger.e(str, str2);
            }

            @Override // com.tt.miniapphost.AppBrandLogger.ILogger
            public final void logE(String str, String str2, Throwable th) {
                BdpLogger.e(str, str2, th);
            }
        });
    }
}
