package com.bytedance.ies.mediaprocessors.delegates_jni;

/* loaded from: classes50.dex */
public class IThreadDelegate {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public void cancelAll() {
        MediaDelegatesJNI.IThreadDelegate_cancelAll(this.swigCPtr, this);
    }

    public void swigDirectorDisconnect() {
        swigSetCMemOwn(false);
        delete();
    }

    public IThreadDelegate() {
        this(MediaDelegatesJNI.new_IThreadDelegate(), true);
        MediaDelegatesJNI.IThreadDelegate_director_connect(this, this.swigCPtr, true, true);
    }

    public void swigReleaseOwnership() {
        swigSetCMemOwn(false);
        MediaDelegatesJNI.IThreadDelegate_change_ownership(this, this.swigCPtr, false);
    }

    public void swigTakeOwnership() {
        swigSetCMemOwn(true);
        MediaDelegatesJNI.IThreadDelegate_change_ownership(this, this.swigCPtr, true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                MediaDelegatesJNI.delete_IThreadDelegate(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(IThreadDelegate iThreadDelegate) {
        if (iThreadDelegate == null) {
            return 0L;
        }
        return iThreadDelegate.swigCPtr;
    }

    public void cancel(long j) {
        MediaDelegatesJNI.IThreadDelegate_cancel(this.swigCPtr, this, j);
    }

    public long commit(VoidVoidFunc voidVoidFunc) {
        return MediaDelegatesJNI.IThreadDelegate_commit(this.swigCPtr, this, VoidVoidFunc.getCPtr(voidVoidFunc), voidVoidFunc);
    }

    public IThreadDelegate(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public long postDelayed(VoidVoidFunc voidVoidFunc, long j) {
        return MediaDelegatesJNI.IThreadDelegate_postDelayed(this.swigCPtr, this, VoidVoidFunc.getCPtr(voidVoidFunc), voidVoidFunc, j);
    }

    public long commitGroupTask(GroupTaskList groupTaskList, VoidVoidFunc voidVoidFunc) {
        long j;
        long j2 = this.swigCPtr;
        if (groupTaskList == null) {
            j = 0;
        } else {
            j = groupTaskList.a;
        }
        return MediaDelegatesJNI.IThreadDelegate_commitGroupTask__SWIG_0(j2, this, j, groupTaskList, VoidVoidFunc.getCPtr(voidVoidFunc), voidVoidFunc);
    }

    public long commitGroupTask(GroupTaskList groupTaskList, GroupTaskType groupTaskType, VoidVoidFunc voidVoidFunc) {
        long j;
        long j2 = this.swigCPtr;
        if (groupTaskList == null) {
            j = 0;
        } else {
            j = groupTaskList.a;
        }
        return MediaDelegatesJNI.IThreadDelegate_commitGroupTask__SWIG_1(j2, this, j, groupTaskList, groupTaskType.swigValue(), VoidVoidFunc.getCPtr(voidVoidFunc), voidVoidFunc);
    }
}
