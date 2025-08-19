package com.bytedance.ies.mediaprocessors.extractor_jni;

/* loaded from: classes50.dex */
public class Result extends IResult {
    public transient boolean swigCMemOwnDerived;
    public transient long swigCPtr;

    @Override // com.bytedance.ies.mediaprocessors.extractor_jni.IResult
    public void finalize() {
        delete();
    }

    public void freeResult() {
        MPFeatureExtractorJNI.Result_freeResult(this.swigCPtr, this);
    }

    public boolean freeStringTypeResult() {
        return MPFeatureExtractorJNI.Result_freeStringTypeResult(this.swigCPtr, this);
    }

    public void freeStructResult() {
        MPFeatureExtractorJNI.Result_freeStructResult(this.swigCPtr, this);
    }

    public String getAlgorithmKey() {
        return MPFeatureExtractorJNI.Result_algorithmKey_get(this.swigCPtr, this);
    }

    public String getAlgorithmStringType() {
        return MPFeatureExtractorJNI.Result_algorithmStringType_get(this.swigCPtr, this);
    }

    public String getAssetId() {
        return MPFeatureExtractorJNI.Result_assetId_get(this.swigCPtr, this);
    }

    public long getResult() {
        return MPFeatureExtractorJNI.Result_result_get(this.swigCPtr, this);
    }

    public long getResultLength() {
        return MPFeatureExtractorJNI.Result_resultLength_get(this.swigCPtr, this);
    }

    public void resetData() {
        MPFeatureExtractorJNI.Result_resetData(this.swigCPtr, this);
    }

    public AlgorithmType getAlgorithmType() {
        return AlgorithmType.swigToEnum(MPFeatureExtractorJNI.Result_algorithmType_get(this.swigCPtr, this));
    }

    @Override // com.bytedance.ies.mediaprocessors.extractor_jni.IResult
    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwnDerived) {
                this.swigCMemOwnDerived = false;
                MPFeatureExtractorJNI.delete_Result(j);
            }
            this.swigCPtr = 0L;
        }
        super.delete();
    }

    public Result() {
        this(MPFeatureExtractorJNI.new_Result__SWIG_0(), true);
    }

    public static long getCPtr(Result result) {
        if (result == null) {
            return 0L;
        }
        return result.swigCPtr;
    }

    public void memcpyStructResult(byte[] bArr) {
        MPFeatureExtractorJNI.Result_memcpyStructResult(this.swigCPtr, this, bArr);
    }

    public void setAlgorithmKey(String str) {
        MPFeatureExtractorJNI.Result_algorithmKey_set(this.swigCPtr, this, str);
    }

    public void setAlgorithmStringType(String str) {
        MPFeatureExtractorJNI.Result_algorithmStringType_set(this.swigCPtr, this, str);
    }

    public void setAssetId(String str) {
        MPFeatureExtractorJNI.Result_assetId_set(this.swigCPtr, this, str);
    }

    public void setResult(long j) {
        MPFeatureExtractorJNI.Result_result_set(this.swigCPtr, this, j);
    }

    public void setResultLength(long j) {
        MPFeatureExtractorJNI.Result_resultLength_set(this.swigCPtr, this, j);
    }

    public void setResultNative(byte[] bArr) {
        MPFeatureExtractorJNI.Result_setResultNative(this.swigCPtr, this, bArr);
    }

    @Override // com.bytedance.ies.mediaprocessors.extractor_jni.IResult
    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwnDerived = z;
        super.swigSetCMemOwn(z);
    }

    public void setAlgorithmType(AlgorithmType algorithmType) {
        MPFeatureExtractorJNI.Result_algorithmType_set(this.swigCPtr, this, algorithmType.swigValue());
    }

    public Result(long j, boolean z) {
        super(MPFeatureExtractorJNI.Result_SWIGSmartPtrUpcast(j), true);
        this.swigCMemOwnDerived = z;
        this.swigCPtr = j;
    }

    public Result(String str, String str2, AlgorithmType algorithmType) {
        this(MPFeatureExtractorJNI.new_Result__SWIG_2(str, str2, algorithmType.swigValue()), true);
    }

    public Result(String str, String str2, AlgorithmType algorithmType, long j, int i) {
        this(MPFeatureExtractorJNI.new_Result__SWIG_3(str, str2, algorithmType.swigValue(), j, i), true);
    }

    public Result(String str, String str2, String str3, long j, int i) {
        this(MPFeatureExtractorJNI.new_Result__SWIG_1(str, str2, str3, j, i), true);
    }
}
