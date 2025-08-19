package com.ss.ugc.android.davinciresource.jni;

/* loaded from: classes47.dex */
public class IRequirementsPeeker {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public void swigDirectorDisconnect() {
        swigSetCMemOwn(false);
        delete();
    }

    public IRequirementsPeeker() {
        this(DavinciResourceJniJNI.new_IRequirementsPeeker(), true);
        DavinciResourceJniJNI.IRequirementsPeeker_director_connect(this, this.swigCPtr, true, true);
    }

    public void swigReleaseOwnership() {
        swigSetCMemOwn(false);
        DavinciResourceJniJNI.IRequirementsPeeker_change_ownership(this, this.swigCPtr, false);
    }

    public void swigTakeOwnership() {
        swigSetCMemOwn(true);
        DavinciResourceJniJNI.IRequirementsPeeker_change_ownership(this, this.swigCPtr, true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                DavinciResourceJniJNI.delete_IRequirementsPeeker(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(IRequirementsPeeker iRequirementsPeeker) {
        if (iRequirementsPeeker == null) {
            return 0L;
        }
        return iRequirementsPeeker.swigCPtr;
    }

    public VecString peekRequirements(VecString vecString) {
        return new VecString(DavinciResourceJniJNI.IRequirementsPeeker_peekRequirements(this.swigCPtr, this, VecString.getCPtr(vecString), vecString), true);
    }

    public IRequirementsPeeker(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
