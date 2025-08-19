package com.bytedance.ies.nle.editor_jni;

import java.util.AbstractList;
import java.util.RandomAccess;

/* loaded from: classes19.dex */
public class VectorOfVideoMaterial extends AbstractList<VideoMaterial> implements RandomAccess {
    public transient boolean a;
    public transient long swigCPtr;

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        CutSameJNI.VectorOfVideoMaterial_clear(this.swigCPtr, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return CutSameJNI.VectorOfVideoMaterial_isEmpty(this.swigCPtr, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return CutSameJNI.VectorOfVideoMaterial_doSize(this.swigCPtr, this);
    }

    public VectorOfVideoMaterial() {
        this(CutSameJNI.new_VectorOfVideoMaterial__SWIG_0(), true);
    }

    public final void finalize() {
        synchronized (this) {
            long j = this.swigCPtr;
            if (j != 0) {
                if (this.a) {
                    this.a = false;
                    CutSameJNI.delete_VectorOfVideoMaterial(j);
                }
                this.swigCPtr = 0L;
            }
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        return new VideoMaterial(CutSameJNI.VectorOfVideoMaterial_doGet(this.swigCPtr, this, i), false);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        VideoMaterial videoMaterial = (VideoMaterial) obj;
        ((AbstractList) this).modCount++;
        CutSameJNI.VectorOfVideoMaterial_doAdd__SWIG_0(this.swigCPtr, this, VideoMaterial.LIZ(videoMaterial), videoMaterial);
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        ((AbstractList) this).modCount++;
        return new VideoMaterial(CutSameJNI.VectorOfVideoMaterial_doRemove(this.swigCPtr, this, i), true);
    }

    public VectorOfVideoMaterial(long j, boolean z) {
        this.a = z;
        this.swigCPtr = j;
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i, int i2) {
        ((AbstractList) this).modCount++;
        CutSameJNI.VectorOfVideoMaterial_doRemoveRange(this.swigCPtr, this, i, i2);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        VideoMaterial videoMaterial = (VideoMaterial) obj;
        return new VideoMaterial(CutSameJNI.VectorOfVideoMaterial_doSet(this.swigCPtr, this, i, VideoMaterial.LIZ(videoMaterial), videoMaterial), true);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        VideoMaterial videoMaterial = (VideoMaterial) obj;
        ((AbstractList) this).modCount++;
        CutSameJNI.VectorOfVideoMaterial_doAdd__SWIG_1(this.swigCPtr, this, i, VideoMaterial.LIZ(videoMaterial), videoMaterial);
    }
}
