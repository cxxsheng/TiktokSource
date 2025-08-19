package com.bytedance.ies.nle.editor_jni;

/* loaded from: classes19.dex */
public class NLEGlobalABConfig {
    public transient long swigCPtr;

    public final boolean LIZ() {
        return NLEEditorJniJNI.NLEGlobalABConfig_enableNLEMainFuncWithLock_get(this.swigCPtr, this);
    }

    public static NLEGlobalABConfig LIZIZ() {
        return new NLEGlobalABConfig(NLEEditorJniJNI.NLEGlobalABConfig_getInstance(), false);
    }

    public final void LIZJ(boolean z) {
        NLEEditorJniJNI.NLEGlobalABConfig_enableLockStore_set(this.swigCPtr, this, z);
    }

    public NLEGlobalABConfig(long j, boolean z) {
        this.swigCPtr = j;
    }
}
