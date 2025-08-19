package com.ss.android.ugc.aweme.shortvideo.cut.scene;

import com.bytedance.jedi.arch.State;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class CutVideoMultiBottomState implements State {
    public final Boolean visible;

    public final CutVideoMultiBottomState copy(Boolean bool) {
        return new CutVideoMultiBottomState(bool);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof CutVideoMultiBottomState) && Intrinsics.areEqual(this.visible, ((CutVideoMultiBottomState) obj).visible);
    }

    public int hashCode() {
        Boolean bool = this.visible;
        if (bool == null) {
            return 0;
        }
        return bool.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CutVideoMultiBottomState(visible=");
        sb.append(this.visible);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean getVisible() {
        return this.visible;
    }

    public CutVideoMultiBottomState() {
        this(null);
    }

    public CutVideoMultiBottomState(Boolean bool) {
        this.visible = bool;
    }
}
