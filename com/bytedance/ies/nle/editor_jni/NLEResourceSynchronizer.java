package com.bytedance.ies.nle.editor_jni;

/* loaded from: classes19.dex */
public class NLEResourceSynchronizer {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public void swigDirectorDisconnect() {
        swigSetCMemOwn(false);
        delete();
    }

    public NLEResourceSynchronizer() {
        this(NLEEditorJniJNI.new_NLEResourceSynchronizer(), true);
        NLEEditorJniJNI.NLEResourceSynchronizer_director_connect(this, this.swigCPtr, true, true);
    }

    public void swigReleaseOwnership() {
        swigSetCMemOwn(false);
        NLEEditorJniJNI.NLEResourceSynchronizer_change_ownership(this, this.swigCPtr, false);
    }

    public void swigTakeOwnership() {
        swigSetCMemOwn(true);
        NLEEditorJniJNI.NLEResourceSynchronizer_change_ownership(this, this.swigCPtr, true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                NLEEditorJniJNI.delete_NLEResourceSynchronizer(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(NLEResourceSynchronizer nLEResourceSynchronizer) {
        if (nLEResourceSynchronizer == null) {
            return 0L;
        }
        return nLEResourceSynchronizer.swigCPtr;
    }

    public NLEResourceSynchronizer(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public int fetch(String str, NLEResourceFetchCallback nLEResourceFetchCallback) {
        return NLEEditorJniJNI.NLEResourceSynchronizer_fetch(this.swigCPtr, this, str, NLEResourceFetchCallback.getCPtr(nLEResourceFetchCallback), nLEResourceFetchCallback);
    }

    public int push(String str, NLEResourceFetchCallback nLEResourceFetchCallback) {
        return NLEEditorJniJNI.NLEResourceSynchronizer_push(this.swigCPtr, this, str, NLEResourceFetchCallback.getCPtr(nLEResourceFetchCallback), nLEResourceFetchCallback);
    }
}
