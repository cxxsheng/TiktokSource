package kotlin.time;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes47.dex */
public final class TestTimeSource extends AbstractLongTimeSource {
    public long reading;

    @Override // kotlin.time.AbstractLongTimeSource
    public long read() {
        return this.reading;
    }

    public TestTimeSource() {
        super(DurationUnit.NANOSECONDS);
        markNow();
    }

    /* renamed from: overflow-LRDsOJo, reason: not valid java name */
    private final void m3476overflowLRDsOJo(long j) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TestTimeSource will overflow if its reading ");
        sb.append(this.reading);
        sb.append(DurationUnitKt__DurationUnitKt.shortName(getUnit()));
        sb.append(" is advanced by ");
        sb.append((Object) Duration.m3390toStringimpl(j));
        sb.append('.');
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }

    /* renamed from: plusAssign-LRDsOJo, reason: not valid java name */
    public final void m3477plusAssignLRDsOJo(long j) {
        long jM3387toLongimpl = Duration.m3387toLongimpl(j, getUnit());
        if (((jM3387toLongimpl - 1) | 1) == Long.MAX_VALUE) {
            long jM3344divUwyO8pc = Duration.m3344divUwyO8pc(j, 2);
            if ((1 | (Duration.m3387toLongimpl(jM3344divUwyO8pc, getUnit()) - 1)) == Long.MAX_VALUE) {
                m3476overflowLRDsOJo(j);
                return;
            }
            long j2 = this.reading;
            try {
                m3477plusAssignLRDsOJo(jM3344divUwyO8pc);
                m3477plusAssignLRDsOJo(Duration.m3376minusLRDsOJo(j, jM3344divUwyO8pc));
                return;
            } catch (IllegalStateException e) {
                this.reading = j2;
                throw e;
            }
        }
        long j3 = this.reading;
        long j4 = j3 + jM3387toLongimpl;
        if ((jM3387toLongimpl ^ j3) >= 0 && (j3 ^ j4) < 0) {
            m3476overflowLRDsOJo(j);
        }
        this.reading = j4;
    }
}
