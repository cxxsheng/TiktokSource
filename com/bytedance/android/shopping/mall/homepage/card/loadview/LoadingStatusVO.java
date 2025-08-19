package com.bytedance.android.shopping.mall.homepage.card.loadview;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class LoadingStatusVO {

    @SerializedName("loading_status")
    public final Integer loadingStatus;

    public final LoadingStatusVO copy(Integer num) {
        return new LoadingStatusVO(num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LoadingStatusVO) && Intrinsics.areEqual(this.loadingStatus, ((LoadingStatusVO) obj).loadingStatus);
    }

    public int hashCode() {
        Integer num = this.loadingStatus;
        if (num == null) {
            return 0;
        }
        return num.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LoadingStatusVO(loadingStatus=");
        sb.append(this.loadingStatus);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getLoadingStatus() {
        return this.loadingStatus;
    }

    public LoadingStatusVO() {
        this(null);
    }

    public LoadingStatusVO(Integer num) {
        this.loadingStatus = num;
    }
}
