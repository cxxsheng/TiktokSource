package com.ss.android.ugc.aweme.basic.experiment.setting;

import X.C0LSU;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class UploadConfig {

    @SerializedName("max_cache_num")
    public final Integer maxCacheNum;

    @SerializedName("retry_delay")
    public final List<Long> retryDelay;

    public final UploadConfig copy(List<Long> list, Integer num) {
        return new UploadConfig(list, num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UploadConfig)) {
            return false;
        }
        UploadConfig uploadConfig = (UploadConfig) obj;
        return Intrinsics.areEqual(this.retryDelay, uploadConfig.retryDelay) && Intrinsics.areEqual(this.maxCacheNum, uploadConfig.maxCacheNum);
    }

    public int hashCode() {
        List<Long> list = this.retryDelay;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Integer num = this.maxCacheNum;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UploadConfig(retryDelay=");
        sb.append(this.retryDelay);
        sb.append(", maxCacheNum=");
        sb.append(this.maxCacheNum);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getMaxCacheNum() {
        return this.maxCacheNum;
    }

    public final List<Long> getRetryDelay() {
        return this.retryDelay;
    }

    public UploadConfig() {
        this(C0LSU.LIZ, Integer.valueOf(C0LSU.LIZIZ));
    }

    public UploadConfig(List<Long> list, Integer num) {
        this.retryDelay = list;
        this.maxCacheNum = num;
    }
}
