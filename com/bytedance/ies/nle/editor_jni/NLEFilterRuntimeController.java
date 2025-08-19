package com.bytedance.ies.nle.editor_jni;

import java.util.ArrayList;

/* loaded from: classes19.dex */
public class NLEFilterRuntimeController {
    public transient boolean LIZ;
    public transient long swigCPtr;

    public final void finalize() {
        LIZIZ();
    }

    public final int LIZJ() {
        return NLEMediaPublicJniJNI.NLEFilterRuntimeController_doLensOneKeyDetect(this.swigCPtr, this);
    }

    public final synchronized void LIZIZ() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.LIZ) {
                this.LIZ = false;
                NLEMediaPublicJniJNI.delete_NLEFilterRuntimeController(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public final float LIZLLL(String str) {
        return NLEMediaPublicJniJNI.NLEFilterRuntimeController_getColorFilterIntensity(this.swigCPtr, this, str);
    }

    public NLEFilterRuntimeController(long j, boolean z) {
        this.LIZ = z;
        this.swigCPtr = j;
    }

    public final ArrayList LIZ(String str, String str2) {
        return NLEMediaPublicJniJNI.NLEFilterRuntimeController_checkComposerNodeExclusion(this.swigCPtr, this, str, null, str2);
    }

    public final int LJ(String str, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        return NLEMediaPublicJniJNI.NLEFilterRuntimeController_updateMultiComposerNodes(this.swigCPtr, this, arrayList, arrayList2, arrayList3, str);
    }

    public final int LJFF(String str, double d, double d2, double d3, double d4, double d5) {
        return NLEMediaPublicJniJNI.NLEFilterRuntimeController_updatePreMvp(this.swigCPtr, this, str, d, d2, d3, d4, d5);
    }
}
