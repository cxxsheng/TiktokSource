package com.bytedance.unisus.uniservice.logger;

import com.bytedance.unisus.proto.logging.Log;
import com.bytedance.unisus.uniservice.IUnisusService;

/* loaded from: classes4.dex */
public abstract class UnisusLoggerService implements IUnisusService {

    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Log.LogLevel.values().length];
            $EnumSwitchMapping$0 = iArr;
            iArr[Log.LogLevel.LOG_DEBUG.ordinal()] = 1;
            iArr[Log.LogLevel.LOG_INFO.ordinal()] = 2;
            iArr[Log.LogLevel.LOG_WARN.ordinal()] = 3;
            iArr[Log.LogLevel.LOG_ERROR.ordinal()] = 4;
            iArr[Log.LogLevel.LOG_FATAL.ordinal()] = 5;
        }
    }

    private final native void initLoggerNative();

    public final native long getLoggerFuncPtr(long j);

    public abstract void logDebug(String str, Object... objArr);

    public abstract void logError(String str, Object... objArr);

    public abstract void logFatal(String str, Object... objArr);

    public abstract void logInfo(String str, Object... objArr);

    public abstract void logWarn(String str, Object... objArr);

    public UnisusLoggerService() {
        initLoggerNative();
    }

    public final void nativeError(Throwable th) {
        logFatal("UNISUS_NATIVE", th);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00da  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void logFlush(java.nio.ByteBuffer r17) {
        /*
            Method dump skipped, instructions count: 302
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.unisus.uniservice.logger.UnisusLoggerService.logFlush(java.nio.ByteBuffer):void");
    }
}
