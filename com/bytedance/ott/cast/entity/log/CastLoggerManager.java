package com.bytedance.ott.cast.entity.log;

import kotlin.jvm.internal.ALambdaS50S2000000_53;

/* loaded from: classes50.dex */
public final class CastLoggerManager implements ILogger {
    public static boolean LIZ;
    public static final CastLoggerManager INSTANCE = new CastLoggerManager();
    public static ILogger LIZIZ = new AndroidLogger();

    public final void enable() {
        LIZ = true;
    }

    public final void setLogger(ILogger iLogger) {
        LIZIZ = iLogger;
    }

    @Override // com.bytedance.ott.cast.entity.log.ILogger
    public void d(String str, String str2) {
        ALambdaS50S2000000_53 aLambdaS50S2000000_53 = new ALambdaS50S2000000_53(str, str2, 0);
        if (LIZ) {
            aLambdaS50S2000000_53.invoke();
        }
    }

    @Override // com.bytedance.ott.cast.entity.log.ILogger
    public void e(String str, String str2) {
        ALambdaS50S2000000_53 aLambdaS50S2000000_53 = new ALambdaS50S2000000_53(str, str2, 1);
        if (LIZ) {
            aLambdaS50S2000000_53.invoke();
        }
    }

    @Override // com.bytedance.ott.cast.entity.log.ILogger
    public void i(String str, String str2) {
        ALambdaS50S2000000_53 aLambdaS50S2000000_53 = new ALambdaS50S2000000_53(str, str2, 2);
        if (LIZ) {
            aLambdaS50S2000000_53.invoke();
        }
    }

    @Override // com.bytedance.ott.cast.entity.log.ILogger
    public void v(String str, String str2) {
        ALambdaS50S2000000_53 aLambdaS50S2000000_53 = new ALambdaS50S2000000_53(str, str2, 3);
        if (LIZ) {
            aLambdaS50S2000000_53.invoke();
        }
    }

    @Override // com.bytedance.ott.cast.entity.log.ILogger
    public void w(String str, String str2) {
        ALambdaS50S2000000_53 aLambdaS50S2000000_53 = new ALambdaS50S2000000_53(str, str2, 4);
        if (LIZ) {
            aLambdaS50S2000000_53.invoke();
        }
    }
}
