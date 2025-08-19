package com.xiaomi.push;

import java.io.PrintStream;
import java.io.PrintWriter;

/* loaded from: classes3.dex */
public class fh extends Exception {
    public fq a;

    /* renamed from: a, reason: collision with other field name */
    public fr f552a;

    /* renamed from: a, reason: collision with other field name */
    public Throwable f553a;

    public Throwable a() {
        return this.f553a;
    }

    public fh() {
    }

    @Override // java.lang.Throwable
    public void printStackTrace() {
        printStackTrace(System.err);
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        String message = super.getMessage();
        if (message == null) {
            fr frVar = this.f552a;
            if (frVar != null) {
                return frVar.toString();
            }
            fq fqVar = this.a;
            if (fqVar != null) {
                return fqVar.toString();
            }
            return message;
        }
        return message;
    }

    @Override // java.lang.Throwable
    public String toString() {
        StringBuilder sb = new StringBuilder();
        String message = super.getMessage();
        if (message != null) {
            sb.append(message);
            sb.append(": ");
        }
        fr frVar = this.f552a;
        if (frVar != null) {
            sb.append(frVar);
        }
        fq fqVar = this.a;
        if (fqVar != null) {
            sb.append(fqVar);
        }
        if (this.f553a != null) {
            sb.append("\n  -- caused by: ");
            sb.append(this.f553a);
        }
        return sb.toString();
    }

    public fh(String str) {
        super(str);
    }

    public fh(Throwable th) {
        this.f553a = th;
    }

    public fh(fq fqVar) {
        this.a = fqVar;
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintWriter printWriter) {
        super.printStackTrace(printWriter);
        if (this.f553a != null) {
            printWriter.println("Nested Exception: ");
            this.f553a.printStackTrace(printWriter);
        }
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintStream printStream) {
        super.printStackTrace(printStream);
        if (this.f553a != null) {
            printStream.println("Nested Exception: ");
            this.f553a.printStackTrace(printStream);
        }
    }

    public fh(String str, Throwable th) {
        super(str);
        this.f553a = th;
    }
}
