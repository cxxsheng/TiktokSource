package com.bytedance.android.shopping.anchorv4.components;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class Timing implements Serializable {

    @SerializedName("move_distance")
    public final Float moveDistance;

    @SerializedName("only_show_once")
    public final Boolean onlyShowOnce;

    public final Timing copy(Float f, Boolean bool) {
        return new Timing(f, bool);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Timing)) {
            return false;
        }
        Timing timing = (Timing) obj;
        return Intrinsics.areEqual((Object) this.moveDistance, (Object) timing.moveDistance) && Intrinsics.areEqual(this.onlyShowOnce, timing.onlyShowOnce);
    }

    public int hashCode() {
        Float f = this.moveDistance;
        int iHashCode = (f == null ? 0 : f.hashCode()) * 31;
        Boolean bool = this.onlyShowOnce;
        return iHashCode + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Timing(moveDistance=");
        sb.append(this.moveDistance);
        sb.append(", onlyShowOnce=");
        sb.append(this.onlyShowOnce);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Float getMoveDistance() {
        return this.moveDistance;
    }

    public final Boolean getOnlyShowOnce() {
        return this.onlyShowOnce;
    }

    public Timing() {
        this(null, null);
    }

    public Timing(Float f, Boolean bool) {
        this.moveDistance = f;
        this.onlyShowOnce = bool;
    }
}
