package org.eclipse.mat.util;

import org.eclipse.mat.util.IProgressListener;

/* loaded from: classes49.dex */
public class VoidProgressListener implements IProgressListener {
    public boolean cancelled;

    @Override // org.eclipse.mat.util.IProgressListener
    public void beginTask(String str, int i) {
    }

    @Override // org.eclipse.mat.util.IProgressListener
    public void done() {
    }

    @Override // org.eclipse.mat.util.IProgressListener
    public void sendUserMessage(IProgressListener.Severity severity, String str, Throwable th) {
    }

    @Override // org.eclipse.mat.util.IProgressListener
    public void subTask(String str) {
    }

    @Override // org.eclipse.mat.util.IProgressListener
    public void worked(int i) {
    }

    @Override // org.eclipse.mat.util.IProgressListener
    public boolean isCanceled() {
        return this.cancelled;
    }

    @Override // org.eclipse.mat.util.IProgressListener
    public void setCanceled(boolean z) {
        this.cancelled = z;
    }
}
