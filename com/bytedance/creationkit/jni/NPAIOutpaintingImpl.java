package com.bytedance.creationkit.jni;

import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes32.dex */
public class NPAIOutpaintingImpl {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public NPAIOutpaintingImpl() {
        this(NLEPresetJNI.new_NPAIOutpaintingImpl(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                NLEPresetJNI.delete_NPAIOutpaintingImpl(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public static long getCPtr(NPAIOutpaintingImpl nPAIOutpaintingImpl) {
        if (nPAIOutpaintingImpl == null) {
            return 0L;
        }
        return nPAIOutpaintingImpl.swigCPtr;
    }

    public NPAIOutpaintingImpl(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public void preprocessPreset(NPTransformInfo nPTransformInfo, ArrayList<NPMaterial> arrayList, String str, NPGamePlayCallback nPGamePlayCallback, HashMap<String, String> map) {
        NLEPresetJNI.NPAIOutpaintingImpl_preprocessPreset(this.swigCPtr, this, NPTransformInfo.getCPtr(nPTransformInfo), nPTransformInfo, arrayList, str, NPGamePlayCallback.getCPtr(nPGamePlayCallback), nPGamePlayCallback, map);
    }
}
