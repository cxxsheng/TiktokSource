package com.ss.android.ugc.aweme.shortvideo.ar.gesture;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class StickerExtraLabel {

    @SerializedName("label")
    public final StickerExtraTouchGes label;

    public final StickerExtraLabel copy(StickerExtraTouchGes stickerExtraTouchGes) {
        return new StickerExtraLabel(stickerExtraTouchGes);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof StickerExtraLabel) && Intrinsics.areEqual(this.label, ((StickerExtraLabel) obj).label);
    }

    public int hashCode() {
        StickerExtraTouchGes stickerExtraTouchGes = this.label;
        if (stickerExtraTouchGes == null) {
            return 0;
        }
        return stickerExtraTouchGes.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StickerExtraLabel(label=");
        sb.append(this.label);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final StickerExtraTouchGes getLabel() {
        return this.label;
    }

    public StickerExtraLabel() {
        this(null);
    }

    public StickerExtraLabel(StickerExtraTouchGes stickerExtraTouchGes) {
        this.label = stickerExtraTouchGes;
    }
}
