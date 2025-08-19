package com.bytedance.im.core.model;

import X.InterfaceC20452514tk;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;

/* loaded from: classes37.dex */
public class IMError {
    public int LIZ;
    public int LIZIZ;
    public String LIZJ;
    public long LIZLLL;
    public String LJ;
    public String LJFF;
    public String LJI;
    public Map<String, String> LJII;
    public Throwable LJIIIIZZ;
    public int LJIIIZ;

    public IMError() {
    }

    public long getCheck() {
        return this.LIZLLL;
    }

    public String getCheckMsg() {
        return this.LJ;
    }

    public int getCode() {
        return this.LIZ;
    }

    public String getLogId() {
        return this.LJFF;
    }

    public int getStatus() {
        return this.LIZIZ;
    }

    public String getStatusMsg() {
        return this.LIZJ;
    }

    public Throwable getThrowable() {
        return this.LJIIIIZZ;
    }

    public static Builder LIZIZ() {
        return new Builder();
    }

    public static class Builder {
        public final IMError LIZ;

        public Builder() {
            this.LIZ = new IMError();
        }
    }

    public String toString() {
        String strRelease;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMError{code=");
        sb.append(this.LIZ);
        sb.append(", status=");
        sb.append(this.LIZIZ);
        sb.append(", statusMsg=");
        sb.append(this.LIZJ);
        sb.append(", check");
        sb.append(this.LIZLLL);
        sb.append(", checkMsg=$");
        sb.append(this.LJ);
        sb.append(", logId=");
        sb.append(this.LJFF);
        sb.append(", ext=");
        sb.append(this.LJI);
        sb.append(", cronetInternalErrorCode=");
        sb.append(this.LJIIIZ);
        sb.append(", throwable=");
        if (this.LJIIIIZZ != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("{ cause: ");
            sb2.append(this.LJIIIIZZ.getCause());
            sb2.append(" message: ");
            sb2.append(this.LJIIIIZZ.getMessage());
            sb2.append(" }");
            strRelease = StringBuilderCache.release(sb2);
        } else {
            strRelease = null;
        }
        sb.append(strRelease);
        sb.append("}");
        return StringBuilderCache.release(sb);
    }

    public static IMError LIZ(InterfaceC20452514tk interfaceC20452514tk) {
        IMError iMError = new IMError();
        iMError.LIZ = interfaceC20452514tk.getCode();
        iMError.LIZIZ = interfaceC20452514tk.getStatus();
        iMError.LIZJ = interfaceC20452514tk.getExtraInfo();
        iMError.LIZLLL = interfaceC20452514tk.getCheckCode();
        iMError.LJ = interfaceC20452514tk.getCheckMsg();
        iMError.LJFF = interfaceC20452514tk.LJLLI();
        iMError.LJI = interfaceC20452514tk.getExt();
        return iMError;
    }
}
