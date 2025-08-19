package com.ss.android.ugc.aweme.shortvideo.ar.gesture;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class StickerExtraTouchGes {

    @SerializedName("touch_ges")
    public final List<StickerGesture> ges;

    public final StickerExtraTouchGes copy(List<StickerGesture> list) {
        return new StickerExtraTouchGes(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof StickerExtraTouchGes) && Intrinsics.areEqual(this.ges, ((StickerExtraTouchGes) obj).ges);
    }

    public int hashCode() {
        List<StickerGesture> list = this.ges;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StickerExtraTouchGes(ges=");
        sb.append(this.ges);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<StickerGesture> getGes() {
        return this.ges;
    }

    public StickerExtraTouchGes() {
        this(null);
    }

    public StickerExtraTouchGes(List<StickerGesture> list) {
        this.ges = list;
    }
}
