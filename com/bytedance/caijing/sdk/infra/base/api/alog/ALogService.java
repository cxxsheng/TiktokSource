package com.bytedance.caijing.sdk.infra.base.api.alog;

import com.bytedance.caijing.sdk.infra.base.core.di.ICJService;

/* loaded from: classes26.dex */
public interface ALogService extends ICJService {

    public static final class DefaultImpls {
        public static boolean isReady(ALogService aLogService) {
            return true;
        }
    }

    void asyncFlush();

    void d(String str, String str2);

    void e(String str, String str2);

    String getLogDirPath();

    void i(String str, String str2);

    boolean isReady();

    void w(String str, String str2);
}
