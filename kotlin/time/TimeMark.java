package kotlin.time;

/* loaded from: classes47.dex */
public interface TimeMark {
    /* renamed from: elapsedNow-UwyO8pc */
    long mo3331elapsedNowUwyO8pc();

    boolean hasNotPassedNow();

    boolean hasPassedNow();

    /* renamed from: minus-LRDsOJo */
    TimeMark mo3332minusLRDsOJo(long j);

    /* renamed from: plus-LRDsOJo */
    TimeMark mo3334plusLRDsOJo(long j);

    public static final class DefaultImpls {
        public static boolean hasNotPassedNow(TimeMark timeMark) {
            return Duration.m3374isNegativeimpl(timeMark.mo3331elapsedNowUwyO8pc());
        }

        public static boolean hasPassedNow(TimeMark timeMark) {
            return !Duration.m3374isNegativeimpl(timeMark.mo3331elapsedNowUwyO8pc());
        }

        /* renamed from: plus-LRDsOJo, reason: not valid java name */
        public static TimeMark m3479plusLRDsOJo(TimeMark timeMark, long j) {
            return new AdjustedTimeMark(timeMark, j, null);
        }

        /* renamed from: minus-LRDsOJo, reason: not valid java name */
        public static TimeMark m3478minusLRDsOJo(TimeMark timeMark, long j) {
            return timeMark.mo3334plusLRDsOJo(Duration.m3394unaryMinusUwyO8pc(j));
        }
    }
}
