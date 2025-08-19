package com.dragon.reader.lib.marking.model;

import X.C1AAF;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;

/* loaded from: classes42.dex */
public final class MarkingInterval implements Serializable {
    public static final C1AAF Companion = new Object() { // from class: X.1AAF
    };
    public static final long serialVersionUID = -1660877376649L;
    public final int endContainerId;
    public final int endElementIndex;
    public final int endElementOffset;
    public final int endElementOrder;
    public final int startContainerId;
    public final int startElementIndex;
    public final int startElementOffset;
    public final int startElementOrder;

    public final int getEndContainerId() {
        return this.endContainerId;
    }

    public final int getEndElementIndex() {
        return this.endElementIndex;
    }

    public final int getEndElementOffset() {
        return this.endElementOffset;
    }

    public final int getEndElementOrder() {
        return this.endElementOrder;
    }

    public final int getStartContainerId() {
        return this.startContainerId;
    }

    public final int getStartElementIndex() {
        return this.startElementIndex;
    }

    public final int getStartElementOffset() {
        return this.startElementOffset;
    }

    public final int getStartElementOrder() {
        return this.startElementOrder;
    }

    public int hashCode() {
        return (((((((((this.startContainerId * 31) + this.startElementIndex) * 31) + this.startElementOffset) * 31) + this.endContainerId) * 31) + this.endElementIndex) * 31) + this.endElementOffset;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(this.startContainerId);
        sb.append(',');
        sb.append(this.startElementIndex);
        sb.append(',');
        sb.append(this.startElementOffset);
        sb.append(", ");
        sb.append(this.endContainerId);
        sb.append(',');
        sb.append(this.endElementIndex);
        sb.append(',');
        sb.append(this.endElementOffset);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MarkingInterval)) {
            return false;
        }
        MarkingInterval markingInterval = (MarkingInterval) obj;
        if (this.startContainerId == markingInterval.startContainerId && this.startElementIndex == markingInterval.startElementIndex && this.startElementOffset == markingInterval.startElementOffset && this.endContainerId == markingInterval.endContainerId && this.endElementIndex == markingInterval.endElementIndex && this.endElementOffset == markingInterval.endElementOffset) {
            return true;
        }
        return false;
    }

    public MarkingInterval(int i, int i2, int i3, int i4, int i5, int i6) {
        this(i, i2, i3, i4, i5, i6, 0, 0);
    }

    public MarkingInterval(int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        this(i, i2, i3, i4, i5, i6, i7, 0);
    }

    public MarkingInterval(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        this.startContainerId = i;
        this.startElementIndex = i2;
        this.startElementOffset = i3;
        this.endContainerId = i4;
        this.endElementIndex = i5;
        this.endElementOffset = i6;
        this.startElementOrder = i7;
        this.endElementOrder = i8;
    }
}
