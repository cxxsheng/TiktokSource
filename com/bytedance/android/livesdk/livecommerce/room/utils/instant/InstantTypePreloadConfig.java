package com.bytedance.android.livesdk.livecommerce.room.utils.instant;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class InstantTypePreloadConfig implements Serializable {

    @SerializedName("channels")
    public final List<String> channels;

    @SerializedName("instant_type")
    public final int instantType;

    public final InstantTypePreloadConfig copy(int i, List<String> list) {
        return new InstantTypePreloadConfig(i, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InstantTypePreloadConfig)) {
            return false;
        }
        InstantTypePreloadConfig instantTypePreloadConfig = (InstantTypePreloadConfig) obj;
        return this.instantType == instantTypePreloadConfig.instantType && Intrinsics.areEqual(this.channels, instantTypePreloadConfig.channels);
    }

    public int hashCode() {
        int i = this.instantType * 31;
        List<String> list = this.channels;
        return i + (list == null ? 0 : list.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InstantTypePreloadConfig(instantType=");
        sb.append(this.instantType);
        sb.append(", channels=");
        sb.append(this.channels);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> getChannels() {
        return this.channels;
    }

    public final int getInstantType() {
        return this.instantType;
    }

    public InstantTypePreloadConfig(int i, List<String> list) {
        this.instantType = i;
        this.channels = list;
    }
}
