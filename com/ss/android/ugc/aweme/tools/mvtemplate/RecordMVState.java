package com.ss.android.ugc.aweme.tools.mvtemplate;

import com.bytedance.jedi.arch.State;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class RecordMVState implements State {
    public final Boolean relayout;
    public final Boolean topMargin;

    public final RecordMVState copy(Boolean bool, Boolean bool2) {
        return new RecordMVState(bool, bool2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RecordMVState)) {
            return false;
        }
        RecordMVState recordMVState = (RecordMVState) obj;
        return Intrinsics.areEqual(this.relayout, recordMVState.relayout) && Intrinsics.areEqual(this.topMargin, recordMVState.topMargin);
    }

    public int hashCode() {
        Boolean bool = this.relayout;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.topMargin;
        return iHashCode + (bool2 != null ? bool2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecordMVState(relayout=");
        sb.append(this.relayout);
        sb.append(", topMargin=");
        sb.append(this.topMargin);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean getRelayout() {
        return this.relayout;
    }

    public final Boolean getTopMargin() {
        return this.topMargin;
    }

    public RecordMVState() {
        this(null, null);
    }

    public RecordMVState(Boolean bool, Boolean bool2) {
        this.relayout = bool;
        this.topMargin = bool2;
    }
}
