package com.huawei.hms.common.internal;

import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.huawei.hmf.tasks.CancellationToken;
import com.huawei.hmf.tasks.TaskCompletionSource;
import com.huawei.hms.common.internal.AnyClient;
import com.huawei.hms.support.log.HMSLog;

/* loaded from: classes3.dex */
public abstract class TaskApiCall<ClientT extends AnyClient, ResultT> {
    public int apiLevel;
    public final String mRequestJson;
    public final String mUri;
    public Parcelable parcelable;
    public CancellationToken token;
    public String transactionId;

    public abstract void doExecute(ClientT clientt, ResponseErrorCode responseErrorCode, String str, TaskCompletionSource<ResultT> taskCompletionSource);

    public int getMinApkVersion() {
        return 30000000;
    }

    public int getApiLevel() {
        return this.apiLevel;
    }

    public Parcelable getParcelable() {
        return this.parcelable;
    }

    public String getRequestJson() {
        return this.mRequestJson;
    }

    public CancellationToken getToken() {
        return this.token;
    }

    public String getTransactionId() {
        return this.transactionId;
    }

    public String getUri() {
        return this.mUri;
    }

    public void setApiLevel(int i) {
        this.apiLevel = i;
    }

    public void setParcelable(Parcelable parcelable) {
        this.parcelable = parcelable;
    }

    public void setToken(CancellationToken cancellationToken) {
        this.token = cancellationToken;
    }

    public void setTransactionId(String str) {
        this.transactionId = str;
    }

    public TaskApiCall(String str, String str2) {
        this.apiLevel = 1;
        this.mUri = str;
        this.mRequestJson = str2;
        this.parcelable = null;
        this.transactionId = null;
    }

    public TaskApiCall(String str, String str2, String str3) {
        this.apiLevel = 1;
        this.mUri = str;
        this.mRequestJson = str2;
        this.parcelable = null;
        this.transactionId = str3;
    }

    public TaskApiCall(String str, String str2, String str3, int i) {
        this.mUri = str;
        this.mRequestJson = str2;
        this.parcelable = null;
        this.transactionId = str3;
        this.apiLevel = i;
    }

    public final void onResponse(ClientT clientt, ResponseErrorCode responseErrorCode, String str, TaskCompletionSource<ResultT> taskCompletionSource) {
        CancellationToken cancellationToken = this.token;
        if (cancellationToken != null && cancellationToken.isCancellationRequested()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("This Task has been canceled, uri:");
            sb.append(this.mUri);
            sb.append(", transactionId:");
            sb.append(this.transactionId);
            HMSLog.i("TaskApiCall", StringBuilderCache.release(sb));
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("doExecute, uri:");
        sb2.append(this.mUri);
        sb2.append(", errorCode:");
        sb2.append(responseErrorCode.getErrorCode());
        sb2.append(", transactionId:");
        sb2.append(this.transactionId);
        HMSLog.i("TaskApiCall", StringBuilderCache.release(sb2));
        doExecute(clientt, responseErrorCode, str, taskCompletionSource);
    }
}
