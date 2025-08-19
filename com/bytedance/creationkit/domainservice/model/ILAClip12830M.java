package com.bytedance.creationkit.domainservice.model;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class ILAClip12830M {
    public final List<Float> feature;
    public final String modelVersion;
    public final long timestamp;

    public final ILAClip12830M copy(List<Float> list, long j, String str) {
        return new ILAClip12830M(list, j, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ILAClip12830M)) {
            return false;
        }
        ILAClip12830M iLAClip12830M = (ILAClip12830M) obj;
        return Intrinsics.areEqual(this.feature, iLAClip12830M.feature) && this.timestamp == iLAClip12830M.timestamp && Intrinsics.areEqual(this.modelVersion, iLAClip12830M.modelVersion);
    }

    public int hashCode() {
        List<Float> list = this.feature;
        int iHashCode = list == null ? 0 : list.hashCode();
        long j = this.timestamp;
        int i = ((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        String str = this.modelVersion;
        return i + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ILAClip12830M(feature=");
        sb.append(this.feature);
        sb.append(", timestamp=");
        sb.append(this.timestamp);
        sb.append(", modelVersion=");
        sb.append((Object) this.modelVersion);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<Float> getFeature() {
        return this.feature;
    }

    public final String getModelVersion() {
        return this.modelVersion;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public ILAClip12830M() {
        this(null, 0L, null);
    }

    public ILAClip12830M(List<Float> list, long j, String str) {
        this.feature = list;
        this.timestamp = j;
        this.modelVersion = str;
    }
}
