package kotlin.ranges;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import kotlin.ULong;
import kotlin.internal.UProgressionUtilKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.markers.KMappedMarker;

/* loaded from: classes49.dex */
public class ULongProgression implements Iterable<ULong>, KMappedMarker {
    public static final Companion Companion = new Companion(null);
    public final long first;
    public final long last;
    public final long step;

    public /* synthetic */ ULongProgression(long j, long j2, long j3, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, j2, j3);
    }

    /* renamed from: getFirst-s-VKNKU, reason: not valid java name */
    public final long m3248getFirstsVKNKU() {
        return this.first;
    }

    /* renamed from: getLast-s-VKNKU, reason: not valid java name */
    public final long m3249getLastsVKNKU() {
        return this.last;
    }

    public final long getStep() {
        return this.step;
    }

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        /* renamed from: fromClosedRange-7ftBX0g, reason: not valid java name */
        public final ULongProgression m3250fromClosedRange7ftBX0g(long j, long j2, long j3) {
            return new ULongProgression(j, j2, j3, null);
        }
    }

    @Override // java.lang.Iterable
    public final Iterator<ULong> iterator() {
        return new ULongProgressionIterator(this.first, this.last, this.step, null);
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        long j = this.first;
        long j2 = j >>> 32;
        ULong.m2040constructorimpl(j2);
        long j3 = j ^ j2;
        ULong.m2040constructorimpl(j3);
        int i = ((int) j3) * 31;
        long j4 = this.last;
        long j5 = j4 >>> 32;
        ULong.m2040constructorimpl(j5);
        long j6 = j4 ^ j5;
        ULong.m2040constructorimpl(j6);
        long j7 = this.step;
        return ((i + ((int) j6)) * 31) + ((int) ((j7 >>> 32) ^ j7));
    }

    public boolean isEmpty() {
        long j = this.step;
        long j2 = this.first ^ Long.MIN_VALUE;
        long j3 = Long.MIN_VALUE ^ this.last;
        if (j > 0) {
            if (Long.compare(j2, j3) > 0) {
                return true;
            }
            return false;
        }
        if (Long.compare(j2, j3) < 0) {
            return true;
        }
        return false;
    }

    public String toString() {
        StringBuilder sb;
        long j;
        if (this.step > 0) {
            sb = StringBuilderCache.get();
            sb.append((Object) ULong.m2086toStringimpl(this.first));
            sb.append("..");
            sb.append((Object) ULong.m2086toStringimpl(this.last));
            sb.append(" step ");
            j = this.step;
        } else {
            sb = StringBuilderCache.get();
            sb.append((Object) ULong.m2086toStringimpl(this.first));
            sb.append(" downTo ");
            sb.append((Object) ULong.m2086toStringimpl(this.last));
            sb.append(" step ");
            j = -this.step;
        }
        sb.append(j);
        return StringBuilderCache.release(sb);
    }

    public boolean equals(Object obj) {
        if (obj instanceof ULongProgression) {
            if (!isEmpty() || !((ULongProgression) obj).isEmpty()) {
                ULongProgression uLongProgression = (ULongProgression) obj;
                if (this.first == uLongProgression.first && this.last == uLongProgression.last && this.step == uLongProgression.step) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public ULongProgression(long j, long j2, long j3) {
        if (j3 != 0) {
            if (j3 != Long.MIN_VALUE) {
                this.first = j;
                this.last = UProgressionUtilKt.m3078getProgressionLastElement7ftBX0g(j, j2, j3);
                this.step = j3;
                return;
            }
            throw new IllegalArgumentException("Step must be greater than Long.MIN_VALUE to avoid overflow on negation.");
        }
        throw new IllegalArgumentException("Step must be non-zero.");
    }
}
