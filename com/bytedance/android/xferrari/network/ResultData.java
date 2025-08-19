package com.bytedance.android.xferrari.network;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.SsResponse;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class ResultData<T> {
    public String check_msg;
    public T data;
    public int err_no;
    public String err_tips;
    public String message;
    public SsResponse<ResultData<T>> rawResponse;
    public String schema;
    public String toast_message;

    public final ResultData<T> copy(int i, String message, String schema, String err_tips, T t2, SsResponse<ResultData<T>> rawResponse, String str, String str2) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(err_tips, "err_tips");
        Intrinsics.checkNotNullParameter(rawResponse, "rawResponse");
        return new ResultData<>(i, message, schema, err_tips, t2, rawResponse, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ResultData)) {
            return false;
        }
        ResultData resultData = (ResultData) obj;
        return this.err_no == resultData.err_no && Intrinsics.areEqual(this.message, resultData.message) && Intrinsics.areEqual(this.schema, resultData.schema) && Intrinsics.areEqual(this.err_tips, resultData.err_tips) && Intrinsics.areEqual(this.data, resultData.data) && Intrinsics.areEqual(this.rawResponse, resultData.rawResponse) && Intrinsics.areEqual(this.toast_message, resultData.toast_message) && Intrinsics.areEqual(this.check_msg, resultData.check_msg);
    }

    public int hashCode() {
        int iHashCode = ((((((this.err_no * 31) + this.message.hashCode()) * 31) + this.schema.hashCode()) * 31) + this.err_tips.hashCode()) * 31;
        T t2 = this.data;
        int iHashCode2 = (((iHashCode + (t2 == null ? 0 : t2.hashCode())) * 31) + this.rawResponse.hashCode()) * 31;
        String str = this.toast_message;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.check_msg;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ResultData(err_no=");
        sb.append(this.err_no);
        sb.append(", message=");
        sb.append(this.message);
        sb.append(", schema=");
        sb.append(this.schema);
        sb.append(", err_tips=");
        sb.append(this.err_tips);
        sb.append(", data=");
        sb.append(this.data);
        sb.append(", rawResponse=");
        sb.append(this.rawResponse);
        sb.append(", toast_message=");
        sb.append(this.toast_message);
        sb.append(", check_msg=");
        sb.append(this.check_msg);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getCheck_msg() {
        return this.check_msg;
    }

    public final T getData() {
        return this.data;
    }

    public final int getErr_no() {
        return this.err_no;
    }

    public final String getErr_tips() {
        return this.err_tips;
    }

    public final String getMessage() {
        return this.message;
    }

    public final SsResponse<ResultData<T>> getRawResponse() {
        return this.rawResponse;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final String getToast_message() {
        return this.toast_message;
    }

    public final void setCheck_msg(String str) {
        this.check_msg = str;
    }

    public final void setData(T t2) {
        this.data = t2;
    }

    public final void setErr_no(int i) {
        this.err_no = i;
    }

    public final void setToast_message(String str) {
        this.toast_message = str;
    }

    public final void setErr_tips(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.err_tips = str;
    }

    public final void setMessage(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.message = str;
    }

    public final void setRawResponse(SsResponse<ResultData<T>> ssResponse) {
        Intrinsics.checkNotNullParameter(ssResponse, "<set-?>");
        this.rawResponse = ssResponse;
    }

    public final void setSchema(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.schema = str;
    }

    public ResultData(int i, String message, String schema, String err_tips, T t2, SsResponse<ResultData<T>> rawResponse, String str, String str2) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(err_tips, "err_tips");
        Intrinsics.checkNotNullParameter(rawResponse, "rawResponse");
        this.err_no = i;
        this.message = message;
        this.schema = schema;
        this.err_tips = err_tips;
        this.data = t2;
        this.rawResponse = rawResponse;
        this.toast_message = str;
        this.check_msg = str2;
    }
}
