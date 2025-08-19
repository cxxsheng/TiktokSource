package com.ss.android.excitingvideo.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class LiveCoreSdkData {

    @SerializedName("pull_data")
    public final PullData pullData;

    public final LiveCoreSdkData copy(PullData pullData) {
        return new LiveCoreSdkData(pullData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LiveCoreSdkData) && Intrinsics.areEqual(this.pullData, ((LiveCoreSdkData) obj).pullData);
    }

    public int hashCode() {
        PullData pullData = this.pullData;
        if (pullData == null) {
            return 0;
        }
        return pullData.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveCoreSdkData(pullData=");
        sb.append(this.pullData);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final PullData getPullData() {
        return this.pullData;
    }

    public LiveCoreSdkData() {
        this(null);
    }

    public LiveCoreSdkData(PullData pullData) {
        this.pullData = pullData;
    }
}
