package com.huawei.hms.support.api.client;

import android.app.Activity;
import com.bytedance.memoryx.StringBuilderCache;
import com.huawei.hms.common.internal.Preconditions;
import com.huawei.hms.support.api.client.Result;
import com.huawei.hms.support.log.HMSLog;

/* loaded from: classes3.dex */
public abstract class ResolvingResultCallbacks<R extends Result> extends ResultCallbacks<R> {
    public final Activity a;
    public final int b;

    @Override // com.huawei.hms.support.api.client.ResultCallbacks
    public abstract void onSuccess(R r);

    public abstract void onUnresolvableFailure(Status status);

    @Override // com.huawei.hms.support.api.client.ResultCallbacks
    public final void onFailure(Status status) {
        try {
            if (status.hasResolution()) {
                status.startResolutionForResult(this.a, this.b);
            } else {
                onUnresolvableFailure(status);
            }
        } catch (Exception e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Failed to start resolution: ");
            sb.append(e);
            HMSLog.e("ResolvingResultCallbacks", StringBuilderCache.release(sb));
            onUnresolvableFailure(Status.RESULT_INTERNAL_ERROR);
        }
    }

    public ResolvingResultCallbacks(Activity activity, int i) {
        Preconditions.checkNotNull(activity, "Activity must not be null");
        this.a = activity;
        this.b = i;
    }
}
