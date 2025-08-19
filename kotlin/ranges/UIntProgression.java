package kotlin.ranges;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import kotlin.UInt;
import kotlin.internal.UProgressionUtilKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.markers.KMappedMarker;

/* loaded from: classes49.dex */
public class UIntProgression implements Iterable<UInt>, KMappedMarker {
    public static final Companion Companion = new Companion(null);
    public final int first;
    public final int last;
    public final int step;

    public /* synthetic */ UIntProgression(int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, i3);
    }

    /* renamed from: getFirst-pVg5ArA, reason: not valid java name */
    public final int m3239getFirstpVg5ArA() {
        return this.first;
    }

    /* renamed from: getLast-pVg5ArA, reason: not valid java name */
    public final int m3240getLastpVg5ArA() {
        return this.last;
    }

    public final int getStep() {
        return this.step;
    }

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        /* renamed from: fromClosedRange-Nkh28Cs, reason: not valid java name */
        public final UIntProgression m3241fromClosedRangeNkh28Cs(int i, int i2, int i3) {
            return new UIntProgression(i, i2, i3, null);
        }
    }

    @Override // java.lang.Iterable
    public final Iterator<UInt> iterator() {
        return new UIntProgressionIterator(this.first, this.last, this.step, null);
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (((this.first * 31) + this.last) * 31) + this.step;
    }

    public boolean isEmpty() {
        if (this.step > 0) {
            if (Integer.compare(this.first ^ Integer.MIN_VALUE, Integer.MIN_VALUE ^ this.last) > 0) {
                return true;
            }
            return false;
        }
        if (Integer.compare(this.first ^ Integer.MIN_VALUE, Integer.MIN_VALUE ^ this.last) < 0) {
            return true;
        }
        return false;
    }

    public String toString() {
        StringBuilder sb;
        int i;
        if (this.step > 0) {
            sb = StringBuilderCache.get();
            sb.append((Object) UInt.m2007toStringimpl(this.first));
            sb.append("..");
            sb.append((Object) UInt.m2007toStringimpl(this.last));
            sb.append(" step ");
            i = this.step;
        } else {
            sb = StringBuilderCache.get();
            sb.append((Object) UInt.m2007toStringimpl(this.first));
            sb.append(" downTo ");
            sb.append((Object) UInt.m2007toStringimpl(this.last));
            sb.append(" step ");
            i = -this.step;
        }
        sb.append(i);
        return StringBuilderCache.release(sb);
    }

    public boolean equals(Object obj) {
        if (obj instanceof UIntProgression) {
            if (!isEmpty() || !((UIntProgression) obj).isEmpty()) {
                UIntProgression uIntProgression = (UIntProgression) obj;
                if (this.first == uIntProgression.first && this.last == uIntProgression.last && this.step == uIntProgression.step) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public UIntProgression(int i, int i2, int i3) {
        if (i3 != 0) {
            if (i3 != Integer.MIN_VALUE) {
                this.first = i;
                this.last = UProgressionUtilKt.m3079getProgressionLastElementNkh28Cs(i, i2, i3);
                this.step = i3;
                return;
            }
            throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
        }
        throw new IllegalArgumentException("Step must be non-zero.");
    }
}
