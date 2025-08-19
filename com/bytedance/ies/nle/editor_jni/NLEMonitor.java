package com.bytedance.ies.nle.editor_jni;

/* loaded from: classes19.dex */
public class NLEMonitor {
    public transient boolean LIZ;
    public transient long swigCPtr;

    public NLEMonitor() {
        this(NLEEditorJniJNI.new_NLEMonitor(), true);
    }

    public static NLEMonitor LIZ() {
        long jNLEMonitor_obtain = NLEEditorJniJNI.NLEMonitor_obtain();
        if (jNLEMonitor_obtain == 0) {
            return null;
        }
        return new NLEMonitor(jNLEMonitor_obtain, false);
    }

    public final void finalize() {
        synchronized (this) {
            long j = this.swigCPtr;
            if (j != 0) {
                if (this.LIZ) {
                    this.LIZ = false;
                    NLEEditorJniJNI.delete_NLEMonitor(j);
                }
                this.swigCPtr = 0L;
            }
        }
    }

    public final void LIZIZ(INLEMonitor iNLEMonitor) {
        NLEEditorJniJNI.NLEMonitor_setListener(this.swigCPtr, this, INLEMonitor.getCPtr(iNLEMonitor), iNLEMonitor);
    }

    public NLEMonitor(long j, boolean z) {
        this.LIZ = z;
        this.swigCPtr = j;
    }

    public void onEvent(String str, int i, String str2) {
        NLEEditorJniJNI.NLEMonitor_onEvent__SWIG_1(this.swigCPtr, this, str, i, str2);
    }

    public void onEvent(String str, int i, String str2, long j) {
        NLEEditorJniJNI.NLEMonitor_onEvent__SWIG_0(this.swigCPtr, this, str, i, str2, j);
    }
}
