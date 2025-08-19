package org.eclipse.mat.util;

import org.eclipse.mat.util.IProgressListener;

/* loaded from: classes49.dex */
public class SimpleMonitor {
    public int currentMonitor;
    public IProgressListener delegate;
    public int[] percentages;
    public String task;

    public class Listener implements IProgressListener {
        public long counter;
        public boolean isSmaller;
        public int majorUnits;
        public int unitsReported;
        public long workDone;
        public long workPerUnit;

        public long getWorkDone() {
            return this.workDone;
        }

        @Override // org.eclipse.mat.util.IProgressListener
        public boolean isCanceled() {
            return SimpleMonitor.this.delegate.isCanceled();
        }

        @Override // org.eclipse.mat.util.IProgressListener
        public void done() {
            int i = this.majorUnits;
            int i2 = this.unitsReported;
            if (i - i2 > 0) {
                SimpleMonitor.this.delegate.worked(i - i2);
            }
        }

        public boolean isProbablyCanceled() {
            long j = this.counter;
            this.counter = 1 + j;
            if (j % 5000 == 0) {
                return isCanceled();
            }
            return false;
        }

        @Override // org.eclipse.mat.util.IProgressListener
        public void setCanceled(boolean z) {
            SimpleMonitor.this.delegate.setCanceled(z);
        }

        @Override // org.eclipse.mat.util.IProgressListener
        public void subTask(String str) {
            SimpleMonitor.this.delegate.subTask(str);
        }

        @Override // org.eclipse.mat.util.IProgressListener
        public void worked(int i) {
            totalWorkDone(this.workDone + i);
        }

        public void totalWorkDone(long j) {
            long j2;
            if (this.workDone == j) {
                return;
            }
            long j3 = this.workPerUnit;
            if (j3 == 0) {
                return;
            }
            this.workDone = j;
            if (this.isSmaller) {
                j2 = j * j3;
            } else {
                j2 = j / j3;
            }
            int i = ((int) j2) - this.unitsReported;
            if (i > 0) {
                SimpleMonitor.this.delegate.worked(i);
                this.unitsReported += i;
            }
        }

        public Listener(int i) {
            this.majorUnits = i;
        }

        @Override // org.eclipse.mat.util.IProgressListener
        public void beginTask(String str, int i) {
            boolean z;
            long j;
            if (str != null) {
                SimpleMonitor.this.delegate.subTask(str);
            }
            if (i == 0) {
                return;
            }
            int i2 = this.majorUnits;
            if (i < i2) {
                z = true;
            } else {
                z = false;
            }
            this.isSmaller = z;
            if (z) {
                j = i2 / i;
            } else {
                j = i / i2;
            }
            this.workPerUnit = j;
            this.unitsReported = 0;
        }

        @Override // org.eclipse.mat.util.IProgressListener
        public void sendUserMessage(IProgressListener.Severity severity, String str, Throwable th) {
            SimpleMonitor.this.delegate.sendUserMessage(severity, str, th);
        }
    }

    public IProgressListener nextMonitor() {
        if (this.currentMonitor == 0) {
            int i = 0;
            for (int i2 : this.percentages) {
                i += i2;
            }
            this.delegate.beginTask(this.task, i);
        }
        int[] iArr = this.percentages;
        int i3 = this.currentMonitor;
        this.currentMonitor = i3 + 1;
        return new Listener(iArr[i3]);
    }

    public SimpleMonitor(String str, IProgressListener iProgressListener, int[] iArr) {
        this.task = str;
        this.delegate = iProgressListener;
        this.percentages = iArr;
    }
}
