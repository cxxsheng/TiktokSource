package com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.refactor.queue;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;

/* loaded from: classes40.dex */
public final class QueueConfig {
    public static final Lazy<QueueConfig> LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(668));

    @SerializedName("queue_type")
    public final QueueType LIZ;

    @SerializedName("concurrent_count")
    public final int LIZIZ;

    @SerializedName("task_timeOut_seconds")
    public final int LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof QueueConfig)) {
            return false;
        }
        QueueConfig queueConfig = (QueueConfig) obj;
        return this.LIZ == queueConfig.LIZ && this.LIZIZ == queueConfig.LIZIZ && this.LIZJ == queueConfig.LIZJ;
    }

    public final int hashCode() {
        QueueType queueType = this.LIZ;
        return ((((queueType == null ? 0 : queueType.hashCode()) * 31) + this.LIZIZ) * 31) + this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("QueueConfig(queueType=");
        sb.append(this.LIZ);
        sb.append(", concurrentCount=");
        sb.append(this.LIZIZ);
        sb.append(", taskTimeOutSeconds=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final QueueType LIZIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZJ;
    }

    public QueueConfig() {
        this(QueueType.QUEUE_DEFAULT, 1, 60);
    }

    public QueueConfig(QueueType queueType, int i, int i2) {
        this.LIZ = queueType;
        this.LIZIZ = i;
        this.LIZJ = i2;
    }
}
