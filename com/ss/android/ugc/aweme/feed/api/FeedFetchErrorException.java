package com.ss.android.ugc.aweme.feed.api;

import X.C1146530fpg;
import com.bytedance.retrofit2.RetrofitMetrics;
import com.ss.android.ugc.aweme.consumption.MonitorError;

/* loaded from: classes17.dex */
public class FeedFetchErrorException extends Exception {
    public int errorCode;
    public String errorMsg;
    public String errorType;
    public String traceLogID;

    public static Throwable wrapExceptionIfNeed(RetrofitMetrics retrofitMetrics, Throwable th) {
        if ((th instanceof IllegalStateException) && C1146530fpg.LIZ(th.getMessage(), "Unexpected call to beginMessage()")) {
            MonitorError monitorError = MonitorError.DATA_PROCESSING_ERROR;
            return new FeedFetchErrorException(monitorError.getCode(), monitorError.getMessage(), retrofitMetrics.traceCode, th.getMessage(), th);
        }
        return th;
    }

    public FeedFetchErrorException(int i, String str, String str2, String str3, Throwable th) {
        super(str3, th);
        this.traceLogID = str2;
        this.errorCode = i;
        this.errorMsg = str;
        this.errorType = "error_type_resp";
    }
}
