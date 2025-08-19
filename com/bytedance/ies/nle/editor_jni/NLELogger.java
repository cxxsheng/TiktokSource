package com.bytedance.ies.nle.editor_jni;

/* loaded from: classes19.dex */
public class NLELogger {
    public transient boolean LIZ;
    public transient long swigCPtr;

    public NLELogger() {
        this(NLEEditorJniJNI.new_NLELogger(), true);
    }

    public static NLELogger LIZ() {
        long jNLELogger_obtain = NLEEditorJniJNI.NLELogger_obtain();
        if (jNLELogger_obtain == 0) {
            return null;
        }
        return new NLELogger(jNLELogger_obtain, false);
    }

    public final void finalize() {
        synchronized (this) {
            long j = this.swigCPtr;
            if (j != 0) {
                if (this.LIZ) {
                    this.LIZ = false;
                    NLEEditorJniJNI.delete_NLELogger(j);
                }
                this.swigCPtr = 0L;
            }
        }
    }

    public final void LIZIZ(NLELoggerFunc nLELoggerFunc) {
        NLEEditorJniJNI.NLELogger_setDelegate(this.swigCPtr, this, NLELoggerFunc.getCPtr(nLELoggerFunc), nLELoggerFunc);
    }

    public final void LIZJ(LogLevel logLevel) {
        NLEEditorJniJNI.NLELogger_setLogLevel(this.swigCPtr, this, logLevel.swigValue());
    }

    public NLELogger(long j, boolean z) {
        this.LIZ = z;
        this.swigCPtr = j;
    }
}
