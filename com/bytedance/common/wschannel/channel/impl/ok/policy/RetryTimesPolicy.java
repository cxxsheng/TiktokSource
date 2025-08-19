package com.bytedance.common.wschannel.channel.impl.ok.policy;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes21.dex */
public class RetryTimesPolicy extends RetryIntervalPolicy {
    public int mCurrRetryTime;
    public final int mMaxRetryTime;

    @Override // com.bytedance.common.wschannel.channel.impl.ok.policy.RetryIntervalPolicy, com.bytedance.common.wschannel.channel.impl.ok.policy.RetryPolicy
    public void reset() {
        super.reset();
        this.mCurrRetryTime = 0;
    }

    @Override // com.bytedance.common.wschannel.channel.impl.ok.policy.RetryIntervalPolicy
    public long getNextRetryInterval() {
        if (this.mCurrRetryTime < this.mMaxRetryTime) {
            long nextRetryInterval = super.getNextRetryInterval();
            if (nextRetryInterval != -1) {
                this.mCurrRetryTime++;
            }
            return nextRetryInterval;
        }
        return -1L;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RetryTimesPolicy{mMaxRetryTime=");
        sb.append(this.mMaxRetryTime);
        sb.append(", mCurrRetryTime=");
        sb.append(this.mCurrRetryTime);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public RetryTimesPolicy(Context context) {
        this(context, 4);
    }

    public RetryTimesPolicy(Context context, int i) {
        super(context);
        this.mMaxRetryTime = i < 0 ? 4 : i;
    }
}
