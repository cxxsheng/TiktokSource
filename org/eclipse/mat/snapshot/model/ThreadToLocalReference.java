package org.eclipse.mat.snapshot.model;

import org.eclipse.mat.snapshot.ISnapshot;

/* loaded from: classes49.dex */
public class ThreadToLocalReference extends PseudoReference {
    public static final long serialVersionUID = 1;
    public GCRootInfo[] gcRootInfo;
    public int localObjectId;

    public GCRootInfo[] getGcRootInfo() {
        return this.gcRootInfo;
    }

    @Override // org.eclipse.mat.snapshot.model.ObjectReference
    public int getObjectId() {
        return this.localObjectId;
    }

    public ThreadToLocalReference(ISnapshot iSnapshot, long j, String str, int i, GCRootInfo[] gCRootInfoArr) {
        super(iSnapshot, j, str);
        this.localObjectId = i;
        this.gcRootInfo = gCRootInfoArr;
    }
}
