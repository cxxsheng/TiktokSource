package com.bytedance.unisus.uniservice.logger;

import com.bytedance.unisus.uniservice.IUnisusService;
import com.bytedance.unisus.uniservice.UnisusServiceManager;
import java.util.Arrays;
import kotlin.jvm.JvmStatic;

/* loaded from: classes4.dex */
public final class UnisusLogger {
    public static final UnisusLogger INSTANCE = new UnisusLogger();

    private final UnisusLoggerService getLogger() {
        IUnisusService iUnisusService = UnisusServiceManager.serviceInstanceMap.get(UnisusLoggerService.class);
        if (!(iUnisusService instanceof UnisusLoggerService)) {
            iUnisusService = null;
        }
        return (UnisusLoggerService) iUnisusService;
    }

    @JvmStatic
    public static final void d(String str, Object... objArr) {
        UnisusLoggerService logger = INSTANCE.getLogger();
        if (logger != null) {
            logger.logDebug(str, Arrays.copyOf(objArr, objArr.length));
        }
    }

    @JvmStatic
    public static final void e(String str, Object... objArr) {
        UnisusLoggerService logger = INSTANCE.getLogger();
        if (logger != null) {
            logger.logError(str, Arrays.copyOf(objArr, objArr.length));
        }
    }

    @JvmStatic
    public static final void i(String str, Object... objArr) {
        UnisusLoggerService logger = INSTANCE.getLogger();
        if (logger != null) {
            logger.logInfo(str, Arrays.copyOf(objArr, objArr.length));
        }
    }

    @JvmStatic
    public static final void logOrThrow(String str, Object... objArr) {
        UnisusLoggerService logger = INSTANCE.getLogger();
        if (logger != null) {
            logger.logInfo(str, Arrays.copyOf(objArr, objArr.length));
        } else {
            LoggerUtil.INSTANCE.createLog(objArr);
        }
    }

    @JvmStatic
    public static final void w(String str, Object... objArr) {
        UnisusLoggerService logger = INSTANCE.getLogger();
        if (logger != null) {
            logger.logWarn(str, Arrays.copyOf(objArr, objArr.length));
        }
    }
}
