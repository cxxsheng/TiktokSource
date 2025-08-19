package com.bytedance.ies.ugc.aweme.evil.node;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class Content {
    public final String animationTimingFunction;
    public final String backgroundColor;
    public final double keyTime;
    public final double opacity;
    public final List<Transform> transforms;

    public final Content copy(String str, String str2, double d, double d2, List<Transform> list) {
        return new Content(str, str2, d, d2, list);
    }

    public int hashCode() {
        String str = this.backgroundColor;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.animationTimingFunction;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        long jDoubleToLongBits = Double.doubleToLongBits(this.keyTime);
        int i = (iHashCode2 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)))) * 31;
        long jDoubleToLongBits2 = Double.doubleToLongBits(this.opacity);
        int i2 = (i + ((int) (jDoubleToLongBits2 ^ (jDoubleToLongBits2 >>> 32)))) * 31;
        List<Transform> list = this.transforms;
        return i2 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Content(backgroundColor=");
        sb.append(this.backgroundColor);
        sb.append(", animationTimingFunction=");
        sb.append(this.animationTimingFunction);
        sb.append(", keyTime=");
        sb.append(this.keyTime);
        sb.append(", opacity=");
        sb.append(this.opacity);
        sb.append(", transforms=");
        sb.append(this.transforms);
        sb.append(")");
        return StringBuilderCache.release(sb);
    }

    public final String getAnimationTimingFunction() {
        return this.animationTimingFunction;
    }

    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    public final double getKeyTime() {
        return this.keyTime;
    }

    public final double getOpacity() {
        return this.opacity;
    }

    public final List<Transform> getTransforms() {
        return this.transforms;
    }

    public Content() {
        this(null, null, Double.NaN, Double.NaN, null);
    }

    public boolean equals(Object obj) {
        boolean z;
        boolean z2;
        if (!(obj instanceof Content)) {
            return false;
        }
        Content content = (Content) obj;
        if ((Double.isNaN(content.opacity) && Double.isNaN(this.opacity)) || content.opacity == this.opacity) {
            z = true;
        } else {
            z = false;
        }
        if ((Double.isNaN(content.keyTime) && Double.isNaN(this.keyTime)) || content.keyTime == this.keyTime) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!Intrinsics.areEqual(content.backgroundColor, this.backgroundColor) || !Intrinsics.areEqual(this.animationTimingFunction, content.animationTimingFunction) || !z2 || !z || !Intrinsics.areEqual(this.transforms, content.transforms)) {
            return false;
        }
        return true;
    }

    public Content(String str, String str2, double d, double d2, List<Transform> list) {
        this.backgroundColor = str;
        this.animationTimingFunction = str2;
        this.keyTime = d;
        this.opacity = d2;
        this.transforms = list;
    }
}
