package kotlin.text;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Pair;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.sequences.Sequence;

/* loaded from: classes39.dex */
public final class DelimitedRangesSequence implements Sequence<IntRange> {
    public final Function2<CharSequence, Integer, Pair<Integer, Integer>> getNextMatch;
    public final CharSequence input;
    public final int limit;
    public final int startIndex;

    /* renamed from: kotlin.text.DelimitedRangesSequence$iterator$1, reason: invalid class name */
    public static final class AnonymousClass1 implements Iterator<IntRange>, KMappedMarker {
        public int counter;
        public int currentStartIndex;
        public IntRange nextItem;
        public int nextSearchIndex;
        public int nextState = -1;

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public final int getCounter() {
            return this.counter;
        }

        public final int getCurrentStartIndex() {
            return this.currentStartIndex;
        }

        public final IntRange getNextItem() {
            return this.nextItem;
        }

        public final int getNextSearchIndex() {
            return this.nextSearchIndex;
        }

        public final int getNextState() {
            return this.nextState;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.nextState == -1) {
                calcNext();
            }
            if (this.nextState == 1) {
                return true;
            }
            return false;
        }

        @Override // java.util.Iterator
        public IntRange next() {
            if (this.nextState == -1) {
                calcNext();
            }
            if (this.nextState != 0) {
                IntRange intRange = this.nextItem;
                Intrinsics.checkNotNull(intRange, "null cannot be cast to non-null type kotlin.ranges.IntRange");
                this.nextItem = null;
                this.nextState = -1;
                return intRange;
            }
            throw new NoSuchElementException();
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x001b  */
        /* JADX WARN: Removed duplicated region for block: B:21:0x0073  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private final void calcNext() {
            /*
                r7 = this;
                int r6 = r7.nextSearchIndex
                r5 = 0
                if (r6 >= 0) goto Lb
                r7.nextState = r5
                r0 = 0
                r7.nextItem = r0
                return
            Lb:
                kotlin.text.DelimitedRangesSequence r2 = kotlin.text.DelimitedRangesSequence.this
                int r1 = r2.limit
                r4 = -1
                r3 = 1
                if (r1 <= 0) goto L1b
                int r0 = r7.counter
                int r0 = r0 + 1
                r7.counter = r0
                if (r0 >= r1) goto L73
            L1b:
                java.lang.CharSequence r0 = r2.input
                int r0 = r0.length()
                if (r6 > r0) goto L73
                kotlin.text.DelimitedRangesSequence r0 = kotlin.text.DelimitedRangesSequence.this
                kotlin.jvm.functions.Function2<java.lang.CharSequence, java.lang.Integer, kotlin.Pair<java.lang.Integer, java.lang.Integer>> r2 = r0.getNextMatch
                java.lang.CharSequence r1 = r0.input
                int r0 = r7.nextSearchIndex
                java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                java.lang.Object r1 = r2.invoke(r1, r0)
                kotlin.Pair r1 = (kotlin.Pair) r1
                if (r1 != 0) goto L4d
                kotlin.ranges.IntRange r2 = new kotlin.ranges.IntRange
                int r1 = r7.currentStartIndex
                kotlin.text.DelimitedRangesSequence r0 = kotlin.text.DelimitedRangesSequence.this
                java.lang.CharSequence r0 = r0.input
                int r0 = kotlin.text.StringsKt.getLastIndex(r0)
                r2.<init>(r1, r0)
                r7.nextItem = r2
                r7.nextSearchIndex = r4
            L4a:
                r7.nextState = r3
                return
            L4d:
                java.lang.Object r0 = r1.getFirst()
                java.lang.Number r0 = (java.lang.Number) r0
                int r2 = r0.intValue()
                java.lang.Object r0 = r1.getSecond()
                java.lang.Number r0 = (java.lang.Number) r0
                int r1 = r0.intValue()
                int r0 = r7.currentStartIndex
                kotlin.ranges.IntRange r0 = kotlin.ranges.RangesKt.until(r0, r2)
                r7.nextItem = r0
                int r2 = r2 + r1
                r7.currentStartIndex = r2
                if (r1 != 0) goto L6f
                r5 = 1
            L6f:
                int r2 = r2 + r5
                r7.nextSearchIndex = r2
                goto L4a
            L73:
                kotlin.ranges.IntRange r2 = new kotlin.ranges.IntRange
                int r1 = r7.currentStartIndex
                kotlin.text.DelimitedRangesSequence r0 = kotlin.text.DelimitedRangesSequence.this
                java.lang.CharSequence r0 = r0.input
                int r0 = kotlin.text.StringsKt.getLastIndex(r0)
                r2.<init>(r1, r0)
                r7.nextItem = r2
                r7.nextSearchIndex = r4
                goto L4a
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.text.DelimitedRangesSequence.AnonymousClass1.calcNext():void");
        }

        public final void setCounter(int i) {
            this.counter = i;
        }

        public final void setCurrentStartIndex(int i) {
            this.currentStartIndex = i;
        }

        public final void setNextItem(IntRange intRange) {
            this.nextItem = intRange;
        }

        public final void setNextSearchIndex(int i) {
            this.nextSearchIndex = i;
        }

        public final void setNextState(int i) {
            this.nextState = i;
        }

        public AnonymousClass1() {
            int iCoerceIn = RangesKt___RangesKt.coerceIn(DelimitedRangesSequence.this.startIndex, 0, DelimitedRangesSequence.this.input.length());
            this.currentStartIndex = iCoerceIn;
            this.nextSearchIndex = iCoerceIn;
        }
    }

    @Override // kotlin.sequences.Sequence
    public Iterator<IntRange> iterator() {
        return new AnonymousClass1();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DelimitedRangesSequence(CharSequence input, int i, int i2, Function2<? super CharSequence, ? super Integer, Pair<Integer, Integer>> getNextMatch) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(getNextMatch, "getNextMatch");
        this.input = input;
        this.startIndex = i;
        this.limit = i2;
        this.getNextMatch = getNextMatch;
    }
}
