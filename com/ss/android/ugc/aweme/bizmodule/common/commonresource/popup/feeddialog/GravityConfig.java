package com.ss.android.ugc.aweme.bizmodule.common.commonresource.popup.feeddialog;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class GravityConfig {

    @SerializedName("bottom")
    public final Boolean bottom;

    @SerializedName("center")
    public final Boolean center;

    @SerializedName("left")
    public final Boolean left;

    @SerializedName("right")
    public final Boolean right;

    @SerializedName("top")
    public final Boolean top;

    public final GravityConfig copy(Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5) {
        return new GravityConfig(bool, bool2, bool3, bool4, bool5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GravityConfig)) {
            return false;
        }
        GravityConfig gravityConfig = (GravityConfig) obj;
        return Intrinsics.areEqual(this.center, gravityConfig.center) && Intrinsics.areEqual(this.left, gravityConfig.left) && Intrinsics.areEqual(this.right, gravityConfig.right) && Intrinsics.areEqual(this.top, gravityConfig.top) && Intrinsics.areEqual(this.bottom, gravityConfig.bottom);
    }

    public int hashCode() {
        Boolean bool = this.center;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.left;
        int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.right;
        int iHashCode3 = (iHashCode2 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.top;
        int iHashCode4 = (iHashCode3 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        Boolean bool5 = this.bottom;
        return iHashCode4 + (bool5 != null ? bool5.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GravityConfig(center=");
        sb.append(this.center);
        sb.append(", left=");
        sb.append(this.left);
        sb.append(", right=");
        sb.append(this.right);
        sb.append(", top=");
        sb.append(this.top);
        sb.append(", bottom=");
        sb.append(this.bottom);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean getBottom() {
        return this.bottom;
    }

    public final Boolean getCenter() {
        return this.center;
    }

    public final Boolean getLeft() {
        return this.left;
    }

    public final Boolean getRight() {
        return this.right;
    }

    public final Boolean getTop() {
        return this.top;
    }

    public GravityConfig() {
        this(null, null, null, null, null);
    }

    public GravityConfig(Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5) {
        this.center = bool;
        this.left = bool2;
        this.right = bool3;
        this.top = bool4;
        this.bottom = bool5;
    }
}
