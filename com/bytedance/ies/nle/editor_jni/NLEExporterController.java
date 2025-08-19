package com.bytedance.ies.nle.editor_jni;

/* loaded from: classes19.dex */
public class NLEExporterController {
    public transient boolean LIZ;
    public transient long swigCPtr;

    public final void finalize() {
        LJ();
    }

    public final int LIZ() {
        return NLEMediaPublicJniJNI.NLEExporterController_cancelCompile(this.swigCPtr, this);
    }

    public final int LJFF() {
        return NLEMediaPublicJniJNI.NLEExporterController_destroyCompiler(this.swigCPtr, this);
    }

    public final NLECompileResult LJI() {
        return new NLECompileResult(NLEMediaPublicJniJNI.NLEExporterController_getCompileResult(this.swigCPtr, this), true);
    }

    public final synchronized void LJ() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.LIZ) {
                this.LIZ = false;
                NLEMediaPublicJniJNI.delete_NLEExporterController(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public final void LJIIIZ(String str) {
        NLEMediaPublicJniJNI.NLEExporterController_setCompileDumpFilePath(this.swigCPtr, this, str);
    }

    public final int LJII(NLEVideoEncodeSettings nLEVideoEncodeSettings) {
        return NLEMediaPublicJniJNI.NLEExporterController_getRemuxErrorCode(this.swigCPtr, this, NLEVideoEncodeSettings.LIZJ(nLEVideoEncodeSettings), nLEVideoEncodeSettings);
    }

    public final boolean LJIIIIZZ(NLEVideoEncodeSettings nLEVideoEncodeSettings) {
        return NLEMediaPublicJniJNI.NLEExporterController_isEnableRemuxVideo(this.swigCPtr, this, NLEVideoEncodeSettings.LIZJ(nLEVideoEncodeSettings), nLEVideoEncodeSettings);
    }

    public NLEExporterController(long j, boolean z) {
        this.LIZ = z;
        this.swigCPtr = j;
    }

    public final boolean LIZIZ(String str, NLEVideoEncodeSettings nLEVideoEncodeSettings) {
        return NLEMediaPublicJniJNI.NLEExporterController_compile__SWIG_0(this.swigCPtr, this, str, NLEVideoEncodeSettings.LIZJ(nLEVideoEncodeSettings), nLEVideoEncodeSettings);
    }

    public final boolean LIZLLL(String str, NLEAudioCompileEncodeSettings nLEAudioCompileEncodeSettings) {
        return NLEMediaPublicJniJNI.NLEExporterController_compileOnlyAudio(this.swigCPtr, this, str, NLEAudioCompileEncodeSettings.LIZ(nLEAudioCompileEncodeSettings), nLEAudioCompileEncodeSettings);
    }

    public final boolean LIZJ(String str, String str2, NLEVideoEncodeSettings nLEVideoEncodeSettings) {
        return NLEMediaPublicJniJNI.NLEExporterController_compile__SWIG_1(this.swigCPtr, this, str, str2, NLEVideoEncodeSettings.LIZJ(nLEVideoEncodeSettings), nLEVideoEncodeSettings);
    }
}
