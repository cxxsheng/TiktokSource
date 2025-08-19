package com.bytedance.ilasdk.jni;

/* loaded from: classes32.dex */
public class Logger {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public static Logger instance() {
        return new Logger(ILAMaterialSDKJNI.Logger_instance(), false);
    }

    public synchronized void delete() {
        if (this.swigCPtr != 0) {
            if (!this.swigCMemOwn) {
                this.swigCPtr = 0L;
            } else {
                this.swigCMemOwn = false;
                throw new UnsupportedOperationException("C++ destructor does not have public access");
            }
        }
    }

    public static long getCPtr(Logger logger) {
        if (logger == null) {
            return 0L;
        }
        return logger.swigCPtr;
    }

    public static String LogSeverityTo_String(LogSeverity logSeverity) {
        return ILAMaterialSDKJNI.Logger_LogSeverityTo_String(logSeverity.swigValue());
    }

    public void UpdateLogLevel(LogSeverity logSeverity) {
        ILAMaterialSDKJNI.Logger_UpdateLogLevel(this.swigCPtr, this, logSeverity.swigValue());
    }

    public void function_log(LoggerDelegate loggerDelegate) {
        ILAMaterialSDKJNI.Logger_function_log(this.swigCPtr, this, LoggerDelegate.getCPtr(loggerDelegate), loggerDelegate);
    }

    public void ila_function_log(LoggerDelegate loggerDelegate) {
        ILAMaterialSDKJNI.Logger_ila_function_log(this.swigCPtr, this, LoggerDelegate.getCPtr(loggerDelegate), loggerDelegate);
    }

    public static long swigRelease(Logger logger) {
        if (logger != null) {
            if (logger.swigCMemOwn) {
                long j = logger.swigCPtr;
                logger.swigCMemOwn = false;
                logger.delete();
                return j;
            }
            throw new RuntimeException("Cannot release ownership as memory is not owned");
        }
        return 0L;
    }

    public Logger(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public static void Log(LogSeverity logSeverity, String str, String str2) {
        ILAMaterialSDKJNI.Logger_Log(logSeverity.swigValue(), str, str2);
    }
}
