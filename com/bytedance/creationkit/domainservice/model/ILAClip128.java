package com.bytedance.creationkit.domainservice.model;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class ILAClip128 {
    public final List<Double> feature;
    public final String modelVersion;
    public final long timestamp;

    public final ILAClip128 copy(List<Double> list, long j, String str) {
        return new ILAClip128(list, j, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ILAClip128)) {
            return false;
        }
        ILAClip128 iLAClip128 = (ILAClip128) obj;
        return Intrinsics.areEqual(this.feature, iLAClip128.feature) && this.timestamp == iLAClip128.timestamp && Intrinsics.areEqual(this.modelVersion, iLAClip128.modelVersion);
    }

    public int hashCode() {
        List<Double> list = this.feature;
        int iHashCode = list == null ? 0 : list.hashCode();
        long j = this.timestamp;
        int i = ((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        String str = this.modelVersion;
        return i + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ILAClip128(feature=");
        sb.append(this.feature);
        sb.append(", timestamp=");
        sb.append(this.timestamp);
        sb.append(", modelVersion=");
        sb.append((Object) this.modelVersion);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<Double> getFeature() {
        return this.feature;
    }

    public final String getModelVersion() {
        return this.modelVersion;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public ILAClip128() {
        this(null, 0L, null);
    }

    public ILAClip128(List<Double> list, long j, String str) {
        this.feature = list;
        this.timestamp = j;
        this.modelVersion = str;
    }
}
