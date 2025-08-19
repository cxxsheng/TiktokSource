package com.ss.android.ugc.aweme.album.model;

import com.bytedance.jedi.arch.State;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class PreviewNextBtnState implements State {
    public final int count;
    public final boolean isClickable;
    public final String text;

    public final PreviewNextBtnState copy(String str, boolean z, int i) {
        return new PreviewNextBtnState(str, z, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PreviewNextBtnState)) {
            return false;
        }
        PreviewNextBtnState previewNextBtnState = (PreviewNextBtnState) obj;
        return Intrinsics.areEqual(this.text, previewNextBtnState.text) && this.isClickable == previewNextBtnState.isClickable && this.count == previewNextBtnState.count;
    }

    public int hashCode() {
        String str = this.text;
        return ((((str == null ? 0 : str.hashCode()) * 31) + (this.isClickable ? 1231 : 1237)) * 31) + this.count;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreviewNextBtnState(text=");
        sb.append(this.text);
        sb.append(", isClickable=");
        sb.append(this.isClickable);
        sb.append(", count=");
        sb.append(this.count);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getCount() {
        return this.count;
    }

    public final String getText() {
        return this.text;
    }

    public final boolean isClickable() {
        return this.isClickable;
    }

    public PreviewNextBtnState() {
        this(null, false, 0);
    }

    public PreviewNextBtnState(String str, boolean z, int i) {
        this.text = str;
        this.isClickable = z;
        this.count = i;
    }
}
