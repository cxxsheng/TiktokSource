package com.bytedance.ies.nle.editor_jni;

import java.util.AbstractList;
import java.util.RandomAccess;

/* loaded from: classes19.dex */
public class VectorOfTextMaterial extends AbstractList<TextMaterial> implements RandomAccess {
    public transient boolean a;
    public transient long swigCPtr;

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        CutSameJNI.VectorOfTextMaterial_clear(this.swigCPtr, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return CutSameJNI.VectorOfTextMaterial_isEmpty(this.swigCPtr, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return CutSameJNI.VectorOfTextMaterial_doSize(this.swigCPtr, this);
    }

    public VectorOfTextMaterial() {
        this(CutSameJNI.new_VectorOfTextMaterial__SWIG_0(), true);
    }

    public final void finalize() {
        synchronized (this) {
            long j = this.swigCPtr;
            if (j != 0) {
                if (this.a) {
                    this.a = false;
                    CutSameJNI.delete_VectorOfTextMaterial(j);
                }
                this.swigCPtr = 0L;
            }
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        return new TextMaterial(CutSameJNI.VectorOfTextMaterial_doGet(this.swigCPtr, this, i), false);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        TextMaterial textMaterial = (TextMaterial) obj;
        ((AbstractList) this).modCount++;
        CutSameJNI.VectorOfTextMaterial_doAdd__SWIG_0(this.swigCPtr, this, TextMaterial.LIZ(textMaterial), textMaterial);
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        ((AbstractList) this).modCount++;
        return new TextMaterial(CutSameJNI.VectorOfTextMaterial_doRemove(this.swigCPtr, this, i), true);
    }

    public VectorOfTextMaterial(long j, boolean z) {
        this.a = z;
        this.swigCPtr = j;
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i, int i2) {
        ((AbstractList) this).modCount++;
        CutSameJNI.VectorOfTextMaterial_doRemoveRange(this.swigCPtr, this, i, i2);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        TextMaterial textMaterial = (TextMaterial) obj;
        return new TextMaterial(CutSameJNI.VectorOfTextMaterial_doSet(this.swigCPtr, this, i, TextMaterial.LIZ(textMaterial), textMaterial), true);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        TextMaterial textMaterial = (TextMaterial) obj;
        ((AbstractList) this).modCount++;
        CutSameJNI.VectorOfTextMaterial_doAdd__SWIG_1(this.swigCPtr, this, i, TextMaterial.LIZ(textMaterial), textMaterial);
    }
}
