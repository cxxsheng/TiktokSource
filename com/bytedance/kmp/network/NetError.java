package com.bytedance.kmp.network;

import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class NetError extends RuntimeException {
    public int cronetInternalError;
    public byte[] errorRespBody;
    public int ttnetStatusCode;
    public String cronetRequestLog = "";
    public String errorMessage = "";
    public List<Header> errorRespHeader = CollectionsKt__CollectionsKt.emptyList();
    public String ttnetErrorOriginalCause = "";

    public final int getCronetInternalError() {
        return this.cronetInternalError;
    }

    public final String getCronetRequestLog() {
        return this.cronetRequestLog;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final byte[] getErrorRespBody() {
        return this.errorRespBody;
    }

    public final List<Header> getErrorRespHeader() {
        return this.errorRespHeader;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.errorMessage;
    }

    public final String getTtnetErrorOriginalCause() {
        return this.ttnetErrorOriginalCause;
    }

    public final int getTtnetStatusCode() {
        return this.ttnetStatusCode;
    }

    public final void setCronetInternalError(int i) {
        this.cronetInternalError = i;
    }

    public final void setErrorRespBody(byte[] bArr) {
        this.errorRespBody = bArr;
    }

    public final void setTtnetStatusCode(int i) {
        this.ttnetStatusCode = i;
    }

    public final void setCronetRequestLog(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.cronetRequestLog = str;
    }

    public final void setErrorMessage(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.errorMessage = str;
    }

    public final void setErrorRespHeader(List<Header> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.errorRespHeader = list;
    }

    public final void setTtnetErrorOriginalCause(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.ttnetErrorOriginalCause = str;
    }
}
