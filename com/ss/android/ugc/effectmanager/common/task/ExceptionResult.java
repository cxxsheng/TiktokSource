package com.ss.android.ugc.effectmanager.common.task;

import android.accounts.NetworkErrorException;
import com.byted.mgl.merge.local.BuildConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.effectmanager.common.ErrorConstants;
import com.ss.android.ugc.effectmanager.common.exception.MD5Exception;
import com.ss.android.ugc.effectmanager.common.exception.NetException;
import com.ss.android.ugc.effectmanager.common.exception.StatusCodeException;
import com.ss.android.ugc.effectmanager.common.exception.UnzipException;
import com.ss.android.ugc.effectmanager.common.exception.UrlNotExistException;
import java.io.IOException;
import org.json.JSONException;

/* loaded from: classes47.dex */
public class ExceptionResult {
    public int errorCode;
    public Exception exception;
    public String logId;
    public String msg;
    public String remoteIp;
    public String requestUrl;
    public String selectedHost;

    public int getErrorCode() {
        return this.errorCode;
    }

    public Exception getException() {
        return this.exception;
    }

    public String getLogId() {
        return this.logId;
    }

    public String getMsg() {
        return this.msg;
    }

    public String toString() {
        if (this.exception != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ExceptionResult{errorCode=");
            sb.append(this.errorCode);
            sb.append(", msg='");
            sb.append(this.msg);
            sb.append('\'');
            sb.append(", requestUrl='");
            sb.append(this.requestUrl);
            sb.append('\'');
            sb.append(", selectedHost='");
            sb.append(this.selectedHost);
            sb.append('\'');
            sb.append(", remoteIp='");
            sb.append(this.remoteIp);
            sb.append('\'');
            sb.append(", logId='");
            sb.append(this.logId);
            sb.append('\'');
            sb.append(", exception=");
            sb.append(this.exception.getMessage());
            sb.append('}');
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("ExceptionResult{errorCode=");
        sb2.append(this.errorCode);
        sb2.append(", msg='");
        sb2.append(this.msg);
        sb2.append(", requestUrl='");
        sb2.append(this.requestUrl);
        sb2.append('\'');
        sb2.append(", selectedHost='");
        sb2.append(this.selectedHost);
        sb2.append('\'');
        sb2.append(", logId='");
        sb2.append(this.logId);
        sb2.append('\'');
        sb2.append(", remoteIp='");
        sb2.append(this.remoteIp);
        sb2.append('\'');
        sb2.append('}');
        return StringBuilderCache.release(sb2);
    }

    public void setErrorCode(int i) {
        this.errorCode = i;
    }

    public void setException(Exception exc) {
        this.exception = exc;
    }

    public void setLogId(String str) {
        this.logId = str;
    }

    public void setMsg(String str) {
        this.msg = str;
    }

    public ExceptionResult(Exception exc) {
        this(exc, null, null, null);
    }

    public ExceptionResult(int i) {
        this.errorCode = i;
        this.msg = ErrorConstants.APIErrorHandle(i);
        this.exception = null;
    }

    public ExceptionResult(int i, Exception exc) {
        this.errorCode = i;
        this.msg = ErrorConstants.APIErrorHandle(i);
        this.exception = exc;
    }

    public void setTrackParams(String str, String str2, String str3) {
        this.requestUrl = str;
        this.selectedHost = str2;
        this.remoteIp = str3;
    }

    public ExceptionResult(Exception exc, String str, String str2, String str3) {
        this.errorCode = -1;
        this.requestUrl = str;
        this.selectedHost = str2;
        this.remoteIp = str3;
        this.exception = exc;
        if (exc instanceof NetException) {
            this.errorCode = ((NetException) exc).getStatus_code();
            this.msg = exc.getMessage();
            return;
        }
        if (exc instanceof StatusCodeException) {
            this.errorCode = ((StatusCodeException) exc).getStatusCode();
            this.msg = exc.getMessage();
            return;
        }
        if (exc instanceof JSONException) {
            this.errorCode = 10008;
            this.msg = exc.getMessage();
            return;
        }
        if (exc instanceof NetworkErrorException) {
            this.errorCode = BuildConfig.VERSION_CODE;
            this.msg = exc.getMessage();
            return;
        }
        if (exc instanceof UrlNotExistException) {
            this.errorCode = 10015;
            this.msg = exc.getMessage();
            return;
        }
        if (exc instanceof UnzipException) {
            this.errorCode = 10013;
            this.msg = exc.getMessage();
            return;
        }
        if (exc instanceof MD5Exception) {
            this.errorCode = 10010;
            this.msg = exc.getMessage();
            return;
        }
        if (exc instanceof IOException) {
            this.errorCode = 10012;
            this.msg = exc.getMessage();
        } else {
            if (exc != null) {
                if ("network unavailable".equals(exc.getMessage())) {
                    this.errorCode = 10011;
                } else {
                    this.errorCode = 10005;
                }
                this.msg = exc.getMessage();
                return;
            }
            this.errorCode = 1;
            this.msg = ErrorConstants.APIErrorHandle(1);
        }
    }
}
