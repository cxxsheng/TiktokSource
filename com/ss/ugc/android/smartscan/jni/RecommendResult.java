package com.ss.ugc.android.smartscan.jni;

/* loaded from: classes50.dex */
public class RecommendResult {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public String getMessage() {
        return SmartScanJNI.RecommendResult_message_get(this.swigCPtr, this);
    }

    public int getStatusCode() {
        return SmartScanJNI.RecommendResult_statusCode_get(this.swigCPtr, this);
    }

    public RecommendResult() {
        this(SmartScanJNI.new_RecommendResult(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                SmartScanJNI.delete_RecommendResult(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public RecommendData getData() {
        long jRecommendResult_data_get = SmartScanJNI.RecommendResult_data_get(this.swigCPtr, this);
        if (jRecommendResult_data_get == 0) {
            return null;
        }
        return new RecommendData(jRecommendResult_data_get, true);
    }

    public DataExtra getDataExtra() {
        long jRecommendResult_dataExtra_get = SmartScanJNI.RecommendResult_dataExtra_get(this.swigCPtr, this);
        if (jRecommendResult_dataExtra_get == 0) {
            return null;
        }
        return new DataExtra(jRecommendResult_dataExtra_get, true);
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(RecommendResult recommendResult) {
        if (recommendResult == null) {
            return 0L;
        }
        return recommendResult.swigCPtr;
    }

    public void setMessage(String str) {
        SmartScanJNI.RecommendResult_message_set(this.swigCPtr, this, str);
    }

    public void setStatusCode(int i) {
        SmartScanJNI.RecommendResult_statusCode_set(this.swigCPtr, this, i);
    }

    public void setData(RecommendData recommendData) {
        SmartScanJNI.RecommendResult_data_set(this.swigCPtr, this, RecommendData.getCPtr(recommendData), recommendData);
    }

    public void setDataExtra(DataExtra dataExtra) {
        SmartScanJNI.RecommendResult_dataExtra_set(this.swigCPtr, this, DataExtra.getCPtr(dataExtra), dataExtra);
    }

    public RecommendResult(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
