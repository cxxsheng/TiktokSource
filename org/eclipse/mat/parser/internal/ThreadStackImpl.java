package org.eclipse.mat.parser.internal;

import org.eclipse.mat.snapshot.model.IStackFrame;
import org.eclipse.mat.snapshot.model.IThreadStack;

/* loaded from: classes49.dex */
public class ThreadStackImpl implements IThreadStack {
    public IStackFrame[] stackFrames;
    public int threadId;

    @Override // org.eclipse.mat.snapshot.model.IThreadStack
    public IStackFrame[] getStackFrames() {
        return this.stackFrames;
    }

    @Override // org.eclipse.mat.snapshot.model.IThreadStack
    public int getThreadId() {
        return this.threadId;
    }

    public ThreadStackImpl(int i, StackFrameImpl[] stackFrameImplArr) {
        this.threadId = i;
        this.stackFrames = stackFrameImplArr;
    }
}
