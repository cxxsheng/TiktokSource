package com.ss.android.ugc.aweme.shortvideo.ar.gesture;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class StickerGesture {

    @SerializedName("priority")
    public final int priority;

    @SerializedName("type")
    public final String type;

    public final StickerGesture copy(String str, int i) {
        return new StickerGesture(str, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StickerGesture)) {
            return false;
        }
        StickerGesture stickerGesture = (StickerGesture) obj;
        return Intrinsics.areEqual(this.type, stickerGesture.type) && this.priority == stickerGesture.priority;
    }

    public int hashCode() {
        String str = this.type;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.priority;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StickerGesture(type=");
        sb.append(this.type);
        sb.append(", priority=");
        sb.append(this.priority);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getPriority() {
        return this.priority;
    }

    public final String getType() {
        return this.type;
    }

    public StickerGesture() {
        this("", 3000);
    }

    public StickerGesture(String str, int i) {
        this.type = str;
        this.priority = i;
    }
}
