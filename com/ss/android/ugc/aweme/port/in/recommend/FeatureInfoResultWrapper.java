package com.ss.android.ugc.aweme.port.in.recommend;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class FeatureInfoResultWrapper {
    public final String material_info;
    public final Boolean success;

    public final FeatureInfoResultWrapper copy(Boolean bool, String str) {
        return new FeatureInfoResultWrapper(bool, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FeatureInfoResultWrapper)) {
            return false;
        }
        FeatureInfoResultWrapper featureInfoResultWrapper = (FeatureInfoResultWrapper) obj;
        return Intrinsics.areEqual(this.success, featureInfoResultWrapper.success) && Intrinsics.areEqual(this.material_info, featureInfoResultWrapper.material_info);
    }

    public int hashCode() {
        Boolean bool = this.success;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        String str = this.material_info;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeatureInfoResultWrapper(success=");
        sb.append(this.success);
        sb.append(", material_info=");
        sb.append(this.material_info);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getMaterial_info() {
        return this.material_info;
    }

    public final Boolean getSuccess() {
        return this.success;
    }

    public FeatureInfoResultWrapper(Boolean bool, String str) {
        this.success = bool;
        this.material_info = str;
    }
}
