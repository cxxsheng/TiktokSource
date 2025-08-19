package com.bytedance.ilasdk.jni;

/* loaded from: classes32.dex */
public class MomentTagItem {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public MomentTagItem() {
        this(ILASDKDouyinJNI.new_MomentTagItem(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                ILASDKDouyinJNI.delete_MomentTagItem(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public IntVectorStringMap getExclude_tag_() {
        long jMomentTagItem_exclude_tag__get = ILASDKDouyinJNI.MomentTagItem_exclude_tag__get(this.swigCPtr, this);
        if (jMomentTagItem_exclude_tag__get == 0) {
            return null;
        }
        return new IntVectorStringMap(jMomentTagItem_exclude_tag__get, false);
    }

    public IntVectorStringMap getInclude_tag_() {
        long jMomentTagItem_include_tag__get = ILASDKDouyinJNI.MomentTagItem_include_tag__get(this.swigCPtr, this);
        if (jMomentTagItem_include_tag__get == 0) {
            return null;
        }
        return new IntVectorStringMap(jMomentTagItem_include_tag__get, false);
    }

    public static long getCPtr(MomentTagItem momentTagItem) {
        if (momentTagItem == null) {
            return 0L;
        }
        return momentTagItem.swigCPtr;
    }

    public void setExclude_tag_(IntVectorStringMap intVectorStringMap) {
        ILASDKDouyinJNI.MomentTagItem_exclude_tag__set(this.swigCPtr, this, IntVectorStringMap.getCPtr(intVectorStringMap), intVectorStringMap);
    }

    public void setInclude_tag_(IntVectorStringMap intVectorStringMap) {
        ILASDKDouyinJNI.MomentTagItem_include_tag__set(this.swigCPtr, this, IntVectorStringMap.getCPtr(intVectorStringMap), intVectorStringMap);
    }

    public static long swigRelease(MomentTagItem momentTagItem) {
        if (momentTagItem != null) {
            if (momentTagItem.swigCMemOwn) {
                long j = momentTagItem.swigCPtr;
                momentTagItem.swigCMemOwn = false;
                momentTagItem.delete();
                return j;
            }
            throw new RuntimeException("Cannot release ownership as memory is not owned");
        }
        return 0L;
    }

    public MomentTagItem(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
