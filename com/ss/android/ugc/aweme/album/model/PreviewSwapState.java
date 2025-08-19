package com.ss.android.ugc.aweme.album.model;

import com.bytedance.jedi.arch.State;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class PreviewSwapState implements State {
    public final Integer from;
    public final Integer to;
    public final long value;

    public final PreviewSwapState copy(Integer num, Integer num2, long j) {
        return new PreviewSwapState(num, num2, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PreviewSwapState)) {
            return false;
        }
        PreviewSwapState previewSwapState = (PreviewSwapState) obj;
        return Intrinsics.areEqual(this.from, previewSwapState.from) && Intrinsics.areEqual(this.to, previewSwapState.to) && this.value == previewSwapState.value;
    }

    public int hashCode() {
        Integer num = this.from;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.to;
        int iHashCode2 = (iHashCode + (num2 != null ? num2.hashCode() : 0)) * 31;
        long j = this.value;
        return iHashCode2 + ((int) (j ^ (j >>> 32)));
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreviewSwapState(from=");
        sb.append(this.from);
        sb.append(", to=");
        sb.append(this.to);
        sb.append(", value=");
        sb.append(this.value);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getFrom() {
        return this.from;
    }

    public final Integer getTo() {
        return this.to;
    }

    public final long getValue() {
        return this.value;
    }

    public PreviewSwapState(Integer num, Integer num2, long j) {
        this.from = num;
        this.to = num2;
        this.value = j;
    }
}
