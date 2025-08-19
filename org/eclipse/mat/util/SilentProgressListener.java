package org.eclipse.mat.util;

import org.eclipse.mat.util.IProgressListener;

/* loaded from: classes49.dex */
public class SilentProgressListener implements IProgressListener {
    public IProgressListener delegate;

    @Override // org.eclipse.mat.util.IProgressListener
    public void beginTask(String str, int i) {
    }

    @Override // org.eclipse.mat.util.IProgressListener
    public void done() {
    }

    @Override // org.eclipse.mat.util.IProgressListener
    public void subTask(String str) {
    }

    @Override // org.eclipse.mat.util.IProgressListener
    public void worked(int i) {
    }

    @Override // org.eclipse.mat.util.IProgressListener
    public boolean isCanceled() {
        return this.delegate.isCanceled();
    }

    public SilentProgressListener(IProgressListener iProgressListener) {
        this.delegate = iProgressListener;
    }

    @Override // org.eclipse.mat.util.IProgressListener
    public void setCanceled(boolean z) {
        this.delegate.setCanceled(z);
    }

    @Override // org.eclipse.mat.util.IProgressListener
    public void sendUserMessage(IProgressListener.Severity severity, String str, Throwable th) {
        this.delegate.sendUserMessage(severity, str, th);
    }
}
