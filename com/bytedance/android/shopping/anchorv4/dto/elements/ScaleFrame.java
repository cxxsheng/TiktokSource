package com.bytedance.android.shopping.anchorv4.dto.elements;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ScaleFrame implements Serializable {

    @SerializedName("scale_height")
    public final Float scaleHeight;

    @SerializedName("scale_width")
    public final Float scaleWidth;

    @SerializedName("scale_x")
    public final Float scaleX;

    @SerializedName("scale_y")
    public final Float scaleY;

    public final ScaleFrame copy(Float f, Float f2, Float f3, Float f4) {
        return new ScaleFrame(f, f2, f3, f4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ScaleFrame)) {
            return false;
        }
        ScaleFrame scaleFrame = (ScaleFrame) obj;
        return Intrinsics.areEqual((Object) this.scaleWidth, (Object) scaleFrame.scaleWidth) && Intrinsics.areEqual((Object) this.scaleHeight, (Object) scaleFrame.scaleHeight) && Intrinsics.areEqual((Object) this.scaleX, (Object) scaleFrame.scaleX) && Intrinsics.areEqual((Object) this.scaleY, (Object) scaleFrame.scaleY);
    }

    public int hashCode() {
        Float f = this.scaleWidth;
        int iHashCode = (f == null ? 0 : f.hashCode()) * 31;
        Float f2 = this.scaleHeight;
        int iHashCode2 = (iHashCode + (f2 == null ? 0 : f2.hashCode())) * 31;
        Float f3 = this.scaleX;
        int iHashCode3 = (iHashCode2 + (f3 == null ? 0 : f3.hashCode())) * 31;
        Float f4 = this.scaleY;
        return iHashCode3 + (f4 != null ? f4.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ScaleFrame(scaleWidth=");
        sb.append(this.scaleWidth);
        sb.append(", scaleHeight=");
        sb.append(this.scaleHeight);
        sb.append(", scaleX=");
        sb.append(this.scaleX);
        sb.append(", scaleY=");
        sb.append(this.scaleY);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Float getScaleHeight() {
        return this.scaleHeight;
    }

    public final Float getScaleWidth() {
        return this.scaleWidth;
    }

    public final Float getScaleX() {
        return this.scaleX;
    }

    public final Float getScaleY() {
        return this.scaleY;
    }

    public ScaleFrame() {
        this(null, null, null, null);
    }

    public ScaleFrame(Float f, Float f2, Float f3, Float f4) {
        this.scaleWidth = f;
        this.scaleHeight = f2;
        this.scaleX = f3;
        this.scaleY = f4;
    }
}
