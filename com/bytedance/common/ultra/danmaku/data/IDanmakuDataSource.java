package com.bytedance.common.ultra.danmaku.data;

import com.bytedance.common.ultra.danmaku.data.IDanmakuSourceObservable;
import com.bytedance.common.ultra.danmaku.model.IDanmakuItem;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.Closeable;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public interface IDanmakuDataSource extends IDanmakuSourceObservable, Closeable {
    public static final Companion Companion = Companion.$$INSTANCE;

    void addDanmaku(IDanmakuItem iDanmakuItem);

    void deleteDanmaku(IDanmakuItem iDanmakuItem);

    long duration();

    Object query(long j, long j2, Continuation<? super List<? extends IDanmakuItem>> continuation);

    Object queryAllowNegative(long j, long j2, Continuation<? super List<? extends IDanmakuItem>> continuation);

    void replaceDanmaku(IDanmakuItem iDanmakuItem);

    /* loaded from: classes54.dex */
    public static final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final Segment EMPTY_SEGMENT = new Segment(0, 0, CollectionsKt__CollectionsKt.emptyList());
        public static final IDanmakuDataSource EMPTY = new IDanmakuDataSource() { // from class: com.bytedance.common.ultra.danmaku.data.IDanmakuDataSource$Companion$EMPTY$1
            @Override // com.bytedance.common.ultra.danmaku.data.IDanmakuDataSource
            public void addDanmaku(IDanmakuItem danmaku) {
                Intrinsics.checkNotNullParameter(danmaku, "danmaku");
            }

            @Override // com.bytedance.common.ultra.danmaku.data.IDanmakuSourceObservable
            public void addDataChangedObserver(IDanmakuSourceObservable.Observer observer) {
                Intrinsics.checkNotNullParameter(observer, "observer");
            }

            @Override // java.io.Closeable, java.lang.AutoCloseable
            public void close() {
            }

            @Override // com.bytedance.common.ultra.danmaku.data.IDanmakuDataSource
            public void deleteDanmaku(IDanmakuItem danmaku) {
                Intrinsics.checkNotNullParameter(danmaku, "danmaku");
            }

            @Override // com.bytedance.common.ultra.danmaku.data.IDanmakuDataSource
            public long duration() {
                return 0L;
            }

            @Override // com.bytedance.common.ultra.danmaku.data.IDanmakuSourceObservable
            public void notifyDataChanged(Function1<? super IDanmakuSourceObservable.Observer, Unit> block) {
                Intrinsics.checkNotNullParameter(block, "block");
            }

            @Override // com.bytedance.common.ultra.danmaku.data.IDanmakuSourceObservable
            public void removeDataChangedObserver(IDanmakuSourceObservable.Observer observer) {
                Intrinsics.checkNotNullParameter(observer, "observer");
            }

            @Override // com.bytedance.common.ultra.danmaku.data.IDanmakuDataSource
            public void replaceDanmaku(IDanmakuItem danmaku) {
                Intrinsics.checkNotNullParameter(danmaku, "danmaku");
            }

            @Override // com.bytedance.common.ultra.danmaku.data.IDanmakuDataSource
            public Object query(long j, long j2, Continuation<? super List<? extends IDanmakuItem>> continuation) {
                return CollectionsKt__CollectionsKt.emptyList();
            }

            @Override // com.bytedance.common.ultra.danmaku.data.IDanmakuDataSource
            public Object queryAllowNegative(long j, long j2, Continuation<? super List<? extends IDanmakuItem>> continuation) {
                return CollectionsKt__CollectionsKt.emptyList();
            }
        };

        public final IDanmakuDataSource getEMPTY() {
            return EMPTY;
        }

        public final Segment getEMPTY_SEGMENT() {
            return EMPTY_SEGMENT;
        }
    }

    /* loaded from: classes54.dex */
    public static final class Segment {
        public static final int $stable = 8;
        public final long begin;
        public final List<IDanmakuItem> data;
        public final long end;

        public final Segment copy(long j, long j2, List<? extends IDanmakuItem> data) {
            Intrinsics.checkNotNullParameter(data, "data");
            return new Segment(j, j2, data);
        }

        public int hashCode() {
            long j = this.begin;
            int i = ((int) (j ^ (j >>> 32))) * 31;
            long j2 = this.end;
            return ((i + ((int) ((j2 >>> 32) ^ j2))) * 31) + this.data.hashCode();
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Segment(begin=");
            sb.append(this.begin);
            sb.append(", end=");
            sb.append(this.end);
            sb.append(", data=");
            sb.append(this.data);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final long getBegin() {
            return this.begin;
        }

        public final List<IDanmakuItem> getData() {
            return this.data;
        }

        public final long getEnd() {
            return this.end;
        }

        public final boolean contains(long j) {
            long j2 = this.begin;
            if (j >= this.end || j2 > j) {
                return false;
            }
            return true;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof Segment)) {
                return false;
            }
            Segment segment = (Segment) obj;
            if (this.begin != segment.begin || this.end != segment.end) {
                return false;
            }
            return true;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public Segment(long j, long j2, List<? extends IDanmakuItem> data) {
            Intrinsics.checkNotNullParameter(data, "data");
            this.begin = j;
            this.end = j2;
            this.data = data;
        }
    }
}
