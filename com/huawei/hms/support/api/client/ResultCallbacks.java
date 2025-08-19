package com.huawei.hms.support.api.client;

import com.bytedance.memoryx.StringBuilderCache;
import com.huawei.hms.common.api.Releasable;
import com.huawei.hms.support.api.client.Result;
import com.huawei.hms.support.log.HMSLog;

/* loaded from: classes3.dex */
public abstract class ResultCallbacks<R extends Result> implements ResultCallback<R> {
    public abstract void onFailure(Status status);

    public abstract void onSuccess(R r);

    @Override // com.huawei.hms.support.api.client.ResultCallback
    public final void onResult(R r) {
        try {
            Status status = r.getStatus();
            if (status.isSuccess()) {
                onSuccess(r);
                return;
            }
            onFailure(status);
            if (r instanceof Releasable) {
                ((Releasable) r).release();
            }
        } catch (Exception e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Failed to release ");
            sb.append(r);
            sb.append(", reason: ");
            sb.append(e);
            HMSLog.w("ResultCallbacks", StringBuilderCache.release(sb));
        }
    }
}
