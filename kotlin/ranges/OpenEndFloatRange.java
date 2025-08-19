package kotlin.ranges;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes19.dex */
public final class OpenEndFloatRange implements OpenEndRange<Float> {
    public final float _endExclusive;
    public final float _start;

    private final boolean lessThanOrEquals(float f, float f2) {
        return f <= f2;
    }

    @Override // kotlin.ranges.OpenEndRange
    public Float getEndExclusive() {
        return Float.valueOf(this._endExclusive);
    }

    @Override // kotlin.ranges.OpenEndRange
    public Float getStart() {
        return Float.valueOf(this._start);
    }

    @Override // kotlin.ranges.OpenEndRange
    public boolean isEmpty() {
        if (this._start >= this._endExclusive) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (Float.floatToIntBits(this._start) * 31) + Float.floatToIntBits(this._endExclusive);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this._start);
        sb.append("..<");
        sb.append(this._endExclusive);
        return StringBuilderCache.release(sb);
    }

    public boolean contains(float f) {
        if (f >= this._start && f < this._endExclusive) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.ranges.OpenEndRange
    public /* bridge */ /* synthetic */ boolean contains(Comparable comparable) {
        return contains(((Number) comparable).floatValue());
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof OpenEndFloatRange)) {
            return false;
        }
        if (!isEmpty() || !((OpenEndFloatRange) obj).isEmpty()) {
            OpenEndFloatRange openEndFloatRange = (OpenEndFloatRange) obj;
            if (this._start != openEndFloatRange._start || this._endExclusive != openEndFloatRange._endExclusive) {
                return false;
            }
        }
        return true;
    }

    public OpenEndFloatRange(float f, float f2) {
        this._start = f;
        this._endExclusive = f2;
    }
}
