package kotlin.time;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class TimedValue<T> {
    public final long duration;
    public final T value;

    public /* synthetic */ TimedValue(Object obj, long j, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj, j);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: copy-RFiDyg4$default, reason: not valid java name */
    public static /* synthetic */ TimedValue m3499copyRFiDyg4$default(TimedValue timedValue, Object obj, long j, int i, Object obj2) {
        if ((i & 1) != 0) {
            obj = timedValue.value;
        }
        if ((i & 2) != 0) {
            j = timedValue.duration;
        }
        return timedValue.m3500copyRFiDyg4(obj, j);
    }

    /* renamed from: copy-RFiDyg4, reason: not valid java name */
    public final TimedValue<T> m3500copyRFiDyg4(T t2, long j) {
        return new TimedValue<>(t2, j, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TimedValue)) {
            return false;
        }
        TimedValue timedValue = (TimedValue) obj;
        return Intrinsics.areEqual(this.value, timedValue.value) && Duration.m3346equalsimpl0(this.duration, timedValue.duration);
    }

    public int hashCode() {
        T t2 = this.value;
        return ((t2 == null ? 0 : t2.hashCode()) * 31) + Duration.m3369hashCodeimpl(this.duration);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TimedValue(value=");
        sb.append(this.value);
        sb.append(", duration=");
        sb.append((Object) Duration.m3390toStringimpl(this.duration));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* renamed from: getDuration-UwyO8pc, reason: not valid java name */
    public final long m3501getDurationUwyO8pc() {
        return this.duration;
    }

    public final T getValue() {
        return this.value;
    }

    public TimedValue(T t2, long j) {
        this.value = t2;
        this.duration = j;
    }
}
