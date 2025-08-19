package com.bytedance.creationkit.jni;

import java.util.ArrayList;

/* loaded from: classes32.dex */
public class NPRecommendAlgorithmPrefetchTask {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public void cancel() {
        NLEPresetJNI.NPRecommendAlgorithmPrefetchTask_cancel(this.swigCPtr, this);
    }

    public String getName() {
        return NLEPresetJNI.NPRecommendAlgorithmPrefetchTask_getName(this.swigCPtr, this);
    }

    public void run() {
        NLEPresetJNI.NPRecommendAlgorithmPrefetchTask_run(this.swigCPtr, this);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                NLEPresetJNI.delete_NPRecommendAlgorithmPrefetchTask(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public static long getCPtr(NPRecommendAlgorithmPrefetchTask nPRecommendAlgorithmPrefetchTask) {
        if (nPRecommendAlgorithmPrefetchTask == null) {
            return 0L;
        }
        return nPRecommendAlgorithmPrefetchTask.swigCPtr;
    }

    public NPRecommendAlgorithmPrefetchTask(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public NPRecommendAlgorithmPrefetchTask(NPConfig nPConfig, ArrayList<String> arrayList) {
        this(NLEPresetJNI.new_NPRecommendAlgorithmPrefetchTask__SWIG_1(NPConfig.getCPtr(nPConfig), nPConfig, arrayList), true);
    }

    public NPRecommendAlgorithmPrefetchTask(NPConfig nPConfig, ArrayList<String> arrayList, NPRecommendAlgorithmFetchCallback nPRecommendAlgorithmFetchCallback) {
        this(NLEPresetJNI.new_NPRecommendAlgorithmPrefetchTask__SWIG_0(NPConfig.getCPtr(nPConfig), nPConfig, arrayList, NPRecommendAlgorithmFetchCallback.getCPtr(nPRecommendAlgorithmFetchCallback), nPRecommendAlgorithmFetchCallback), true);
    }
}
