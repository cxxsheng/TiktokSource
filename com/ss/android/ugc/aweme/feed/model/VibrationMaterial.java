package com.ss.android.ugc.aweme.feed.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class VibrationMaterial {

    @SerializedName("material")
    public final UrlModel material;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof VibrationMaterial) && Intrinsics.areEqual(this.material, ((VibrationMaterial) obj).material);
    }

    public final int hashCode() {
        UrlModel urlModel = this.material;
        if (urlModel == null) {
            return 0;
        }
        return urlModel.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VibrationMaterial(material=");
        sb.append(this.material);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final UrlModel LIZ() {
        return this.material;
    }

    public VibrationMaterial() {
        this(null);
    }

    public VibrationMaterial(UrlModel urlModel) {
        this.material = urlModel;
    }
}
