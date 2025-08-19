package com.ss.ugc.effectplatform.model;

import X.C2318741Fin;
import bytekn.foundation.io.file.IOException;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.effectplatform.exception.CurrentEditingException;
import com.ss.ugc.effectplatform.exception.JsonException;
import com.ss.ugc.effectplatform.exception.MD5Exception;
import com.ss.ugc.effectplatform.exception.NetException;
import com.ss.ugc.effectplatform.exception.StatusCodeException;
import com.ss.ugc.effectplatform.exception.UnzipException;
import com.ss.ugc.effectplatform.exception.UrlNotExistException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class ExceptionResult {
    public int LIZ;
    public String LIZIZ;
    public String LIZJ;
    public final Exception LIZLLL;
    public String LJ;
    public String LJFF;
    public String LJI;

    public final String toString() {
        if (this.LIZLLL != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ExceptionResult{errorCode=");
            sb.append(this.LIZ);
            sb.append(", msg='");
            sb.append((Object) this.LIZIZ);
            sb.append("', requestUrl='");
            sb.append((Object) this.LJ);
            sb.append("', selectedHost='");
            sb.append((Object) this.LJFF);
            sb.append("', remoteIp='");
            sb.append((Object) this.LJI);
            sb.append("', exception=");
            Exception exc = this.LIZLLL;
            Intrinsics.checkNotNull(exc);
            sb.append((Object) exc.getMessage());
            sb.append('}');
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("ExceptionResult{errorCode=");
        sb2.append(this.LIZ);
        sb2.append(", msg='");
        sb2.append((Object) this.LIZIZ);
        sb2.append(", requestUrl='");
        sb2.append((Object) this.LJ);
        sb2.append("', selectedHost='");
        sb2.append((Object) this.LJFF);
        sb2.append("', remoteIp='");
        sb2.append((Object) this.LJI);
        sb2.append("'}");
        return StringBuilderCache.release(sb2);
    }

    public ExceptionResult(int i) {
        this.LIZ = i;
        this.LIZIZ = C2318741Fin.LIZ(i);
        this.LIZLLL = null;
    }

    public ExceptionResult(String appendMsg) {
        Intrinsics.checkNotNullParameter(appendMsg, "appendMsg");
        this.LIZ = 10027;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C2318741Fin.LIZ(10027));
        sb.append(" : ");
        sb.append(appendMsg);
        this.LIZIZ = StringBuilderCache.release(sb);
        this.LIZLLL = null;
    }

    public ExceptionResult(Exception exc) {
        int i;
        this.LIZ = -1;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = null;
        this.LIZLLL = exc;
        if (exc instanceof NetException) {
            NetException netException = (NetException) exc;
            this.LIZ = netException.getStatus_code();
            this.LIZIZ = netException.getMessage();
            return;
        }
        if (exc instanceof StatusCodeException) {
            StatusCodeException statusCodeException = (StatusCodeException) exc;
            this.LIZ = statusCodeException.getStatusCode();
            this.LIZIZ = statusCodeException.getMessage();
            return;
        }
        if (exc instanceof JsonException) {
            this.LIZ = 10008;
            this.LIZIZ = exc.getMessage();
            return;
        }
        if (exc instanceof UrlNotExistException) {
            this.LIZ = 10015;
            this.LIZIZ = exc.getMessage();
            return;
        }
        if (exc instanceof UnzipException) {
            this.LIZ = 10013;
            this.LIZIZ = exc.getMessage();
            return;
        }
        if (exc instanceof MD5Exception) {
            this.LIZ = 10010;
            this.LIZIZ = exc.getMessage();
            return;
        }
        if (exc instanceof IOException) {
            this.LIZ = 10012;
            this.LIZIZ = exc.getMessage();
            return;
        }
        if (exc instanceof CurrentEditingException) {
            this.LIZ = 10021;
            this.LIZIZ = exc.getMessage();
            return;
        }
        if (exc != null) {
            if (Intrinsics.areEqual("network unavailable", exc.getMessage())) {
                i = 10011;
            } else {
                i = 10005;
            }
            this.LIZ = i;
            String message = exc.getMessage();
            this.LIZIZ = message;
            if (message != null && message.length() != 0) {
                return;
            }
            this.LIZIZ = exc.toString();
            return;
        }
        this.LIZ = 1;
        this.LIZIZ = C2318741Fin.LIZ(1);
    }

    public ExceptionResult(int i, Exception exc) {
        this.LIZ = i;
        this.LIZIZ = C2318741Fin.LIZ(i);
        this.LIZLLL = exc;
    }

    public final void LIZ(String str, String str2, String str3) {
        this.LJ = str;
        this.LJFF = str2;
        this.LJI = str3;
    }
}
