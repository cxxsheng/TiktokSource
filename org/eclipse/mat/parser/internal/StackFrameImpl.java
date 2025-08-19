package org.eclipse.mat.parser.internal;

import org.eclipse.mat.snapshot.model.IStackFrame;

/* loaded from: classes43.dex */
public class StackFrameImpl implements IStackFrame {
    public int[] localObjectIds;
    public String text;

    @Override // org.eclipse.mat.snapshot.model.IStackFrame
    public String getText() {
        return this.text;
    }

    @Override // org.eclipse.mat.snapshot.model.IStackFrame
    public int[] getLocalObjectsIds() {
        int[] iArr = this.localObjectIds;
        if (iArr == null) {
            return new int[0];
        }
        return iArr;
    }

    public StackFrameImpl(String str, int[] iArr) {
        this.text = str;
        this.localObjectIds = iArr;
    }
}
