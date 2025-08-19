package com.bytedance.ies.mediaprocessors.extractor_jni;

/* loaded from: classes50.dex */
public final class MultiResult extends IResult {
    public transient long LIZ;
    public transient boolean LIZIZ;

    @Override // com.bytedance.ies.mediaprocessors.extractor_jni.IResult
    public final void finalize() {
        delete();
    }

    public MultiResult() {
        this(MPFeatureExtractorJNI.new_MultiResult());
    }

    public static class ResultItem {
        public transient long LIZ;
        public transient boolean LIZIZ;

        public ResultItem() {
            long jNew_MultiResult_ResultItem__SWIG_0 = MPFeatureExtractorJNI.new_MultiResult_ResultItem__SWIG_0();
            this.LIZIZ = true;
            this.LIZ = jNew_MultiResult_ResultItem__SWIG_0;
        }

        public final void finalize() {
            synchronized (this) {
                long j = this.LIZ;
                if (j != 0) {
                    if (this.LIZIZ) {
                        this.LIZIZ = false;
                        MPFeatureExtractorJNI.delete_MultiResult_ResultItem(j);
                    }
                    this.LIZ = 0L;
                }
            }
        }
    }

    @Override // com.bytedance.ies.mediaprocessors.extractor_jni.IResult
    public final synchronized void delete() {
        long j = this.LIZ;
        if (j != 0) {
            if (this.LIZIZ) {
                this.LIZIZ = false;
                MPFeatureExtractorJNI.delete_MultiResult(j);
            }
            this.LIZ = 0L;
        }
        super.delete();
    }

    @Override // com.bytedance.ies.mediaprocessors.extractor_jni.IResult
    public final void swigSetCMemOwn(boolean z) {
        this.LIZIZ = z;
        super.swigSetCMemOwn(z);
    }

    public MultiResult(long j) {
        super(MPFeatureExtractorJNI.MultiResult_SWIGSmartPtrUpcast(j), true);
        this.LIZIZ = true;
        this.LIZ = j;
    }
}
