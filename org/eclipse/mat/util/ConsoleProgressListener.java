package org.eclipse.mat.util;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.OutputStream;
import java.io.PrintWriter;
import org.eclipse.mat.report.internal.Messages;
import org.eclipse.mat.util.IProgressListener;

/* loaded from: classes43.dex */
public class ConsoleProgressListener implements IProgressListener {
    public int dotsPrinted;
    public boolean isDone;
    public PrintWriter out;
    public int workAccumulated;
    public int workPerDot;

    @Override // org.eclipse.mat.util.IProgressListener
    public boolean isCanceled() {
        return false;
    }

    @Override // org.eclipse.mat.util.IProgressListener
    public void done() {
        if (!this.isDone) {
            this.out.write("]\n");
            this.out.flush();
            this.isDone = true;
        }
    }

    /* renamed from: org.eclipse.mat.util.ConsoleProgressListener$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$org$eclipse$mat$util$IProgressListener$Severity;

        static {
            int[] iArr = new int[IProgressListener.Severity.values().length];
            $SwitchMap$org$eclipse$mat$util$IProgressListener$Severity = iArr;
            try {
                iArr[IProgressListener.Severity.INFO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$org$eclipse$mat$util$IProgressListener$Severity[IProgressListener.Severity.WARNING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$org$eclipse$mat$util$IProgressListener$Severity[IProgressListener.Severity.ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public ConsoleProgressListener(PrintWriter printWriter) {
        this.out = printWriter;
    }

    @Override // org.eclipse.mat.util.IProgressListener
    public void setCanceled(boolean z) {
        throw new UnsupportedOperationException();
    }

    public ConsoleProgressListener(OutputStream outputStream) {
        this(new PrintWriter(outputStream));
    }

    @Override // org.eclipse.mat.util.IProgressListener
    public void worked(int i) {
        int i2 = this.workAccumulated + i;
        this.workAccumulated = i2;
        int i3 = i2 / this.workPerDot;
        if (i3 > 0) {
            this.dotsPrinted += i3;
            int i4 = 0;
            do {
                this.out.write(".");
                i4++;
            } while (i4 < i3);
            this.workAccumulated -= i3 * this.workPerDot;
            this.out.flush();
        }
    }

    @Override // org.eclipse.mat.util.IProgressListener
    public void subTask(String str) {
        PrintWriter printWriter = this.out;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("\n");
        sb.append(MessageUtil.format(Messages.ConsoleProgressListener_Label_Subtask, new Object[0]));
        sb.append(" ");
        sb.append(MessageUtil.format(str, new Object[0]));
        sb.append("\n[");
        printWriter.write(StringBuilderCache.release(sb));
        for (int i = 0; i < this.dotsPrinted; i++) {
            this.out.write(".");
        }
        this.out.flush();
    }

    @Override // org.eclipse.mat.util.IProgressListener
    public void beginTask(String str, int i) {
        int i2;
        PrintWriter printWriter = this.out;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(MessageUtil.format(Messages.ConsoleProgressListener_Label_Task, new Object[0]));
        sb.append(" ");
        sb.append(MessageUtil.format(str, new Object[0]));
        sb.append("\n");
        printWriter.write(StringBuilderCache.release(sb));
        this.out.write("[");
        if (i > 80) {
            i2 = i / 80;
        } else {
            i2 = 1;
        }
        this.workPerDot = i2;
        this.workAccumulated = 0;
        this.dotsPrinted = 0;
        this.out.flush();
    }

    @Override // org.eclipse.mat.util.IProgressListener
    public void sendUserMessage(IProgressListener.Severity severity, String str, Throwable th) {
        this.out.write("\n");
        int i = AnonymousClass1.$SwitchMap$org$eclipse$mat$util$IProgressListener$Severity[severity.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    this.out.write("[UNKNOWN] ");
                } else {
                    this.out.write("[ERROR] ");
                }
            } else {
                this.out.write("[WARNING] ");
            }
        } else {
            this.out.write("[INFO] ");
        }
        this.out.write(str);
        if (th != null) {
            this.out.write("\n");
            th.printStackTrace(this.out);
        }
        this.out.write("\n[");
        for (int i2 = 0; i2 < this.dotsPrinted; i2++) {
            this.out.write(".");
        }
    }
}
