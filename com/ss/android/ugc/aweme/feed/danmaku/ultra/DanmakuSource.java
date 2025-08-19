package com.ss.android.ugc.aweme.feed.danmaku.ultra;

import X.C225300nA;
import com.GlobalProxyLancet;
import com.bytedance.common.ultra.danmaku.data.IDanmakuDataSource;
import com.bytedance.common.ultra.danmaku.data.IDanmakuSourceObservable;
import com.bytedance.common.ultra.danmaku.empty.ESHolderKey;
import com.bytedance.common.ultra.danmaku.empty.ESTrackCenter;
import com.bytedance.common.ultra.danmaku.model.IDanmakuItem;
import com.ss.android.ugc.aweme.feed.danmaku.model.DanmakuStruct;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.ugc.aweme.DanmakuControlStruct;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* loaded from: classes14.dex */
public final class DanmakuSource implements IDanmakuDataSource, IDanmakuSourceObservable {
    public static final Regex s = new Regex("\n+");
    public final /* synthetic */ IDanmakuSourceObservable.DefaultImpl a;
    public final Aweme b;
    public final List<Function1<DanmakuStruct, Boolean>> c;
    public final int d;
    public final ESHolderKey e;
    public final Function0<Boolean> f;
    public final int g;
    public final long h;
    public final Lazy i;
    public List<DanmakuStruct> j;
    public Function1<? super Continuation<? super List<DanmakuStruct>>, ? extends Object> k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final List<IDanmakuDataSource.Segment> f9834m;
    public final int n;
    public final Map<IDanmakuDataSource.Segment, Integer> o;
    public final Mutex p;
    public final CoroutineScope q;
    public long r;

    @DebugMetadata(c = "com.ss.android.ugc.aweme.feed.danmaku.ultra.DanmakuSource", f = "DanmakuSource.kt", i = {1, 1}, l = {97, 99, 99, 102}, m = "queryAllowNegative", n = {"this", "end"}, s = {"L$0", "J$0"})
    /* renamed from: com.ss.android.ugc.aweme.feed.danmaku.ultra.DanmakuSource$queryAllowNegative$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2431001 extends ContinuationImpl {
        public long J$0;
        public Object L$0;
        public int label;
        public /* synthetic */ Object result;

        public C2431001(Continuation<? super C2431001> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DanmakuSource.this.queryAllowNegative(0L, 0L, this);
        }
    }

    @Override // com.bytedance.common.ultra.danmaku.data.IDanmakuSourceObservable
    public final void addDataChangedObserver(IDanmakuSourceObservable.Observer observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.a.addDataChangedObserver(observer);
    }

    @Override // com.bytedance.common.ultra.danmaku.data.IDanmakuSourceObservable
    public final void notifyDataChanged(Function1<? super IDanmakuSourceObservable.Observer, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        this.a.notifyDataChanged(block);
    }

    @Override // com.bytedance.common.ultra.danmaku.data.IDanmakuSourceObservable
    public final void removeDataChangedObserver(IDanmakuSourceObservable.Observer observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.a.removeDataChangedObserver(observer);
    }

    @Override // com.bytedance.common.ultra.danmaku.data.IDanmakuDataSource
    public final long duration() {
        return this.h;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        boolean z = C225300nA.LIZ;
        if (C225300nA.LIZ) {
            CoroutineScopeKt.cancel$default(this.q, null, 1, null);
        }
    }

    public final void LIZIZ(boolean z) {
        BuildersKt__Builders_commonKt.launch$default(this.q, null, null, new DanmakuSource$invalid$1(this, z, null), 3, null);
    }

    public final void LJFF(long j) {
        this.r = j;
        DanmakuControlStruct danmakuControlStruct = this.b.danmakuControl;
        if (danmakuControlStruct != null) {
            danmakuControlStruct.danmakuCnt = j;
            boolean z = true;
            if (danmakuControlStruct != null && danmakuControlStruct.skipDanmaku) {
                if (j > 0) {
                    z = false;
                }
                danmakuControlStruct.skipDanmaku = z;
            }
        }
    }

    @Override // com.bytedance.common.ultra.danmaku.data.IDanmakuDataSource
    public final void addDanmaku(IDanmakuItem danmaku) {
        Intrinsics.checkNotNullParameter(danmaku, "danmaku");
        ESTrackCenter.INSTANCE.onSendDanmaku(this.e);
        BuildersKt__Builders_commonKt.launch$default(this.q, null, null, new AnonymousClass1(danmaku, null), 3, null);
    }

    @Override // com.bytedance.common.ultra.danmaku.data.IDanmakuDataSource
    public final void deleteDanmaku(IDanmakuItem danmaku) {
        Intrinsics.checkNotNullParameter(danmaku, "danmaku");
        BuildersKt__Builders_commonKt.launch$default(this.q, null, null, new C2430991(danmaku, null), 3, null);
    }

    @Override // com.bytedance.common.ultra.danmaku.data.IDanmakuDataSource
    public final void replaceDanmaku(IDanmakuItem danmaku) {
        Intrinsics.checkNotNullParameter(danmaku, "danmaku");
        BuildersKt__Builders_commonKt.launch$default(this.q, null, null, new C2431011(danmaku, null), 3, null);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.feed.danmaku.ultra.DanmakuSource$query$2", f = "DanmakuSource.kt", i = {}, l = {110}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.feed.danmaku.ultra.DanmakuSource$query$2, reason: invalid class name */
    /* loaded from: classes54.dex */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends IDanmakuItem>>, Object> {
        public final /* synthetic */ long $begin;
        public final /* synthetic */ long $end;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(long j, long j2, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$begin = j;
            this.$end = j2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DanmakuSource.this.new AnonymousClass2(this.$begin, this.$end, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends IDanmakuItem>> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                DanmakuSource danmakuSource = DanmakuSource.this;
                long j = this.$begin;
                long j2 = this.$end;
                this.label = 1;
                obj = danmakuSource.LJ(j, j2, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return obj;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZLLL(kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.ss.android.ugc.aweme.feed.danmaku.ultra.DanmakuSource$prepareMessageDanmakus$1
            if (r0 == 0) goto L51
            r4 = r6
            com.ss.android.ugc.aweme.feed.danmaku.ultra.DanmakuSource$prepareMessageDanmakus$1 r4 = (com.ss.android.ugc.aweme.feed.danmaku.ultra.DanmakuSource$prepareMessageDanmakus$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L51
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r3 = r4.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r1 = 1
            if (r0 == 0) goto L3a
            if (r0 != r1) goto L57
            java.lang.Object r0 = r4.L$1
            com.ss.android.ugc.aweme.feed.danmaku.ultra.DanmakuSource r0 = (com.ss.android.ugc.aweme.feed.danmaku.ultra.DanmakuSource) r0
            java.lang.Object r1 = r4.L$0
            com.ss.android.ugc.aweme.feed.danmaku.ultra.DanmakuSource r1 = (com.ss.android.ugc.aweme.feed.danmaku.ultra.DanmakuSource) r1
            kotlin.ResultKt.throwOnFailure(r3)
        L2a:
            java.util.List r3 = (java.util.List) r3
            if (r3 != 0) goto L32
            java.util.List r3 = kotlin.collections.CollectionsKt.emptyList()
        L32:
            r0.j = r3
            r0 = 0
            r1.k = r0
        L37:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L3a:
            kotlin.ResultKt.throwOnFailure(r3)
            kotlin.jvm.functions.Function1<? super kotlin.coroutines.Continuation<? super java.util.List<com.ss.android.ugc.aweme.feed.danmaku.model.DanmakuStruct>>, ? extends java.lang.Object> r0 = r5.k
            if (r0 == 0) goto L37
            r4.L$0 = r5
            r4.L$1 = r5
            r4.label = r1
            java.lang.Object r3 = r0.invoke(r4)
            if (r3 != r2) goto L4e
            return r2
        L4e:
            r1 = r5
            r0 = r5
            goto L2a
        L51:
            com.ss.android.ugc.aweme.feed.danmaku.ultra.DanmakuSource$prepareMessageDanmakus$1 r4 = new com.ss.android.ugc.aweme.feed.danmaku.ultra.DanmakuSource$prepareMessageDanmakus$1
            r4.<init>(r5, r6)
            goto L12
        L57:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.danmaku.ultra.DanmakuSource.LIZLLL(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.feed.danmaku.ultra.DanmakuSource$addDanmaku$1", f = "DanmakuSource.kt", i = {0}, l = {372}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv"}, s = {"L$0"})
    /* renamed from: com.ss.android.ugc.aweme.feed.danmaku.ultra.DanmakuSource$addDanmaku$1, reason: invalid class name */
    /* loaded from: classes54.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ IDanmakuItem $danmaku;
        public Object L$0;
        public Object L$1;
        public Object L$2;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(IDanmakuItem iDanmakuItem, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$danmaku = iDanmakuItem;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DanmakuSource.this.new AnonymousClass1(this.$danmaku, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            DanmakuSource danmakuSource;
            Mutex mutex;
            IDanmakuItem iDanmakuItem;
            int i;
            boolean z;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            boolean z2 = true;
            if (i2 != 0) {
                if (i2 == 1) {
                    iDanmakuItem = (IDanmakuItem) this.L$2;
                    danmakuSource = (DanmakuSource) this.L$1;
                    mutex = (Mutex) this.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                danmakuSource = DanmakuSource.this;
                mutex = danmakuSource.p;
                iDanmakuItem = this.$danmaku;
                this.L$0 = mutex;
                this.L$1 = danmakuSource;
                this.L$2 = iDanmakuItem;
                this.label = 1;
                if (mutex.lock(null, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            try {
                Iterator it = ((ArrayList) danmakuSource.f9834m).iterator();
                int i3 = 0;
                while (true) {
                    i = -1;
                    if (it.hasNext()) {
                        if (((IDanmakuDataSource.Segment) it.next()).contains(iDanmakuItem.getShowTime())) {
                            break;
                        }
                        i3++;
                    } else {
                        i3 = -1;
                        break;
                    }
                }
                if (i3 >= 0) {
                    IDanmakuDataSource.Segment segment = (IDanmakuDataSource.Segment) ((ArrayList) danmakuSource.f9834m).get(i3);
                    List<IDanmakuItem> data = segment.getData();
                    int size = segment.getData().size();
                    Iterator<IDanmakuItem> it2 = data.iterator();
                    int i4 = 0;
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        if (it2.next().getShowTime() < iDanmakuItem.getShowTime()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        if (z) {
                            i = i4;
                            break;
                        }
                        i4++;
                    }
                    Integer numBoxInt = Boxing.boxInt(i);
                    if (numBoxInt.intValue() < 0) {
                        z2 = false;
                    }
                    if (!z2) {
                        numBoxInt = null;
                    }
                    if (numBoxInt != null) {
                        size = numBoxInt.intValue();
                    }
                    List<IDanmakuDataSource.Segment> list = danmakuSource.f9834m;
                    List<? extends IDanmakuItem> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) segment.getData());
                    mutableList.add(size, iDanmakuItem);
                    ((ArrayList) list).set(i3, segment.copy(segment.begin, segment.end, mutableList));
                }
                danmakuSource.LJFF(danmakuSource.r + 1);
                mutex.unlock(null);
                DanmakuSource.this.notifyDataChanged(new ALambdaS892S0100000_8(this.$danmaku, 145));
                return Unit.INSTANCE;
            } catch (Throwable th) {
                mutex.unlock(null);
                throw th;
            }
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.feed.danmaku.ultra.DanmakuSource$deleteDanmaku$1", f = "DanmakuSource.kt", i = {0}, l = {372}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv"}, s = {"L$0"})
    /* renamed from: com.ss.android.ugc.aweme.feed.danmaku.ultra.DanmakuSource$deleteDanmaku$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes54.dex */
    public static final class C2430991 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ IDanmakuItem $danmaku;
        public Object L$0;
        public Object L$1;
        public Object L$2;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2430991(IDanmakuItem iDanmakuItem, Continuation<? super C2430991> continuation) {
            super(2, continuation);
            this.$danmaku = iDanmakuItem;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DanmakuSource.this.new C2430991(this.$danmaku, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            DanmakuSource danmakuSource;
            Mutex mutex;
            IDanmakuItem iDanmakuItem;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    danmakuSource = (DanmakuSource) this.L$2;
                    iDanmakuItem = (IDanmakuItem) this.L$1;
                    mutex = (Mutex) this.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                danmakuSource = DanmakuSource.this;
                mutex = danmakuSource.p;
                iDanmakuItem = this.$danmaku;
                this.L$0 = mutex;
                this.L$1 = iDanmakuItem;
                this.L$2 = danmakuSource;
                this.label = 1;
                if (mutex.lock(null, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            try {
                iDanmakuItem.setDelete(true);
                Iterator<IDanmakuDataSource.Segment> it = danmakuSource.f9834m.iterator();
                while (it.hasNext() && !it.next().contains(iDanmakuItem.getShowTime())) {
                }
                danmakuSource.LJFF(danmakuSource.r - 1);
                mutex.unlock(null);
                DanmakuSource.this.notifyDataChanged(new ALambdaS892S0100000_8(this.$danmaku, 146));
                this.$danmaku.release();
                return Unit.INSTANCE;
            } catch (Throwable th) {
                mutex.unlock(null);
                throw th;
            }
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.feed.danmaku.ultra.DanmakuSource$replaceDanmaku$1", f = "DanmakuSource.kt", i = {0}, l = {372}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv"}, s = {"L$0"})
    /* renamed from: com.ss.android.ugc.aweme.feed.danmaku.ultra.DanmakuSource$replaceDanmaku$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes54.dex */
    public static final class C2431011 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ IDanmakuItem $danmaku;
        public Object L$0;
        public Object L$1;
        public Object L$2;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2431011(IDanmakuItem iDanmakuItem, Continuation<? super C2431011> continuation) {
            super(2, continuation);
            this.$danmaku = iDanmakuItem;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DanmakuSource.this.new C2431011(this.$danmaku, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            DanmakuSource danmakuSource;
            Mutex mutex;
            IDanmakuItem iDanmakuItem;
            int i;
            boolean z;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            boolean z2 = true;
            if (i2 != 0) {
                if (i2 == 1) {
                    iDanmakuItem = (IDanmakuItem) this.L$2;
                    danmakuSource = (DanmakuSource) this.L$1;
                    mutex = (Mutex) this.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                danmakuSource = DanmakuSource.this;
                mutex = danmakuSource.p;
                iDanmakuItem = this.$danmaku;
                this.L$0 = mutex;
                this.L$1 = danmakuSource;
                this.L$2 = iDanmakuItem;
                this.label = 1;
                if (mutex.lock(null, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            try {
                Iterator it = ((ArrayList) danmakuSource.f9834m).iterator();
                int i3 = 0;
                int i4 = 0;
                while (true) {
                    i = -1;
                    if (it.hasNext()) {
                        List<IDanmakuItem> data = ((IDanmakuDataSource.Segment) it.next()).getData();
                        if (!(data instanceof Collection) || !data.isEmpty()) {
                            Iterator<T> it2 = data.iterator();
                            while (it2.hasNext()) {
                                if (Intrinsics.areEqual(((IDanmakuItem) it2.next()).getId(), iDanmakuItem.getId())) {
                                    z = true;
                                    break;
                                }
                            }
                        }
                        z = false;
                        if (z) {
                            break;
                        }
                        i4++;
                    } else {
                        i4 = -1;
                        break;
                    }
                }
                Integer numBoxInt = Boxing.boxInt(i4);
                if (numBoxInt.intValue() < 0) {
                    z2 = false;
                }
                if (!z2) {
                    numBoxInt = null;
                }
                if (numBoxInt != null) {
                    int iIntValue = numBoxInt.intValue();
                    IDanmakuDataSource.Segment segment = (IDanmakuDataSource.Segment) ((ArrayList) danmakuSource.f9834m).get(iIntValue);
                    List<? extends IDanmakuItem> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) segment.getData());
                    Iterator<? extends IDanmakuItem> it3 = mutableList.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            break;
                        }
                        if (!Intrinsics.areEqual(it3.next().getId(), iDanmakuItem.getId())) {
                            i3++;
                        } else {
                            i = i3;
                            break;
                        }
                    }
                    if (i >= 0) {
                        mutableList.get(i).release();
                        mutableList.set(i, iDanmakuItem);
                    }
                    ((ArrayList) danmakuSource.f9834m).set(iIntValue, segment.copy(segment.begin, segment.end, mutableList));
                }
                mutex.unlock(null);
                return Unit.INSTANCE;
            } catch (Throwable th) {
                mutex.unlock(null);
                throw th;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x011f A[PHI: r2
      0x011f: PHI (r2v3 java.lang.String) = (r2v2 java.lang.String), (r2v4 java.lang.String) binds: [B:42:0x00c8, B:47:0x00e8] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C0XAQ LJI(com.ss.android.ugc.aweme.feed.danmaku.model.DanmakuStruct r21) {
        /*
            Method dump skipped, instructions count: 324
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.danmaku.ultra.DanmakuSource.LJI(com.ss.android.ugc.aweme.feed.danmaku.model.DanmakuStruct):X.0XAQ");
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0104  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZJ(long r28, kotlin.coroutines.Continuation<? super com.ss.android.ugc.aweme.feed.danmaku.model.DanmakuListResp> r30) {
        /*
            Method dump skipped, instructions count: 275
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.danmaku.ultra.DanmakuSource.LIZJ(long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.bytedance.common.ultra.danmaku.data.IDanmakuDataSource
    public final Object query(long j, long j2, Continuation<? super List<? extends IDanmakuItem>> continuation) {
        boolean z = C225300nA.LIZ;
        if (!C225300nA.LIZ) {
            return LJ(j, j2, continuation);
        }
        return BuildersKt__Builders_commonKt.async$default(this.q, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new AnonymousClass2(j, j2, null), 2, null).await(continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x008a, code lost:
    
        r6.add(r5);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List LIZ(long r11, long r13, java.util.List r15) {
        /*
            r10 = this;
            java.util.List<com.ss.android.ugc.aweme.feed.danmaku.model.DanmakuStruct> r0 = r10.j
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ 1
            if (r0 == 0) goto Lae
            java.util.List<com.ss.android.ugc.aweme.feed.danmaku.model.DanmakuStruct> r0 = r10.j
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.Iterator r5 = r0.iterator()
        L15:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L32
            java.lang.Object r3 = r5.next()
            r0 = r3
            com.ss.android.ugc.aweme.feed.danmaku.model.DanmakuStruct r0 = (com.ss.android.ugc.aweme.feed.danmaku.model.DanmakuStruct) r0
            long r1 = r0.getOffsetTime()
            int r0 = (r11 > r1 ? 1 : (r11 == r1 ? 0 : -1))
            if (r0 > 0) goto L15
            int r0 = (r1 > r13 ? 1 : (r1 == r13 ? 0 : -1))
            if (r0 >= 0) goto L15
            r4.add(r3)
            goto L15
        L32:
            boolean r0 = r4.isEmpty()
            r0 = r0 ^ 1
            if (r0 == 0) goto Lae
            if (r15 == 0) goto L42
            java.util.List r6 = kotlin.collections.CollectionsKt.toMutableList(r15)
            if (r6 != 0) goto L47
        L42:
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
        L47:
            java.util.Iterator r9 = r4.iterator()
        L4b:
            boolean r0 = r9.hasNext()
            if (r0 == 0) goto Lad
            java.lang.Object r5 = r9.next()
            com.ss.android.ugc.aweme.feed.danmaku.model.DanmakuStruct r5 = (com.ss.android.ugc.aweme.feed.danmaku.model.DanmakuStruct) r5
            boolean r0 = r6 instanceof java.util.Collection
            if (r0 == 0) goto L8e
            r0 = r6
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L8e
        L64:
            java.util.Iterator r8 = r6.iterator()
            r7 = 0
        L69:
            boolean r0 = r8.hasNext()
            if (r0 == 0) goto L8a
            java.lang.Object r0 = r8.next()
            com.ss.android.ugc.aweme.feed.danmaku.model.DanmakuStruct r0 = (com.ss.android.ugc.aweme.feed.danmaku.model.DanmakuStruct) r0
            long r3 = r0.getOffsetTime()
            long r1 = r5.getOffsetTime()
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 < 0) goto L87
            if (r7 < 0) goto L8a
            r6.add(r7, r5)
            goto L4b
        L87:
            int r7 = r7 + 1
            goto L69
        L8a:
            r6.add(r5)
            goto L4b
        L8e:
            java.util.Iterator r2 = r6.iterator()
        L92:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L64
            java.lang.Object r0 = r2.next()
            com.ss.android.ugc.aweme.feed.danmaku.model.DanmakuStruct r0 = (com.ss.android.ugc.aweme.feed.danmaku.model.DanmakuStruct) r0
            java.lang.String r1 = r0.getDanmaKuId()
            java.lang.String r0 = r5.getDanmaKuId()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L92
            goto L4b
        Lad:
            return r6
        Lae:
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.danmaku.ultra.DanmakuSource.LIZ(long, long, java.util.List):java.util.List");
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x009f A[RETURN] */
    @Override // com.bytedance.common.ultra.danmaku.data.IDanmakuDataSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object queryAllowNegative(long r23, long r25, kotlin.coroutines.Continuation<? super java.util.List<? extends com.bytedance.common.ultra.danmaku.model.IDanmakuItem>> r27) {
        /*
            r22 = this;
            r3 = r27
            r13 = r25
            r11 = r23
            boolean r0 = r3 instanceof com.ss.android.ugc.aweme.feed.danmaku.ultra.DanmakuSource.C2431001
            r10 = r22
            if (r0 == 0) goto L5b
            r15 = r3
            com.ss.android.ugc.aweme.feed.danmaku.ultra.DanmakuSource$queryAllowNegative$1 r15 = (com.ss.android.ugc.aweme.feed.danmaku.ultra.DanmakuSource.C2431001) r15
            int r2 = r15.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L5b
            int r2 = r2 - r1
            r15.label = r2
        L1a:
            java.lang.Object r1 = r15.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r15.label
            r7 = 4
            r3 = 3
            r6 = 2
            r5 = 1
            if (r0 == 0) goto L34
            if (r0 == r5) goto L73
            if (r0 == r6) goto L69
            if (r0 == r3) goto La0
            if (r0 != r7) goto L61
            kotlin.ResultKt.throwOnFailure(r1)
        L33:
            return r1
        L34:
            kotlin.ResultKt.throwOnFailure(r1)
            r8 = 0
            int r0 = (r11 > r8 ? 1 : (r11 == r8 ? 0 : -1))
            if (r0 >= 0) goto L52
            long r1 = r10.h
            int r0 = (r1 > r8 ? 1 : (r1 == r8 ? 0 : -1))
            if (r0 <= 0) goto L52
            int r0 = (r13 > r8 ? 1 : (r13 == r8 ? 0 : -1))
            if (r0 > 0) goto L77
            long r11 = r11 + r1
            long r13 = r13 + r1
            r15.label = r5
            java.lang.Object r1 = r10.query(r11, r13, r15)
            if (r1 != r4) goto Lad
            return r4
        L52:
            r15.label = r7
            java.lang.Object r1 = r10.query(r11, r13, r15)
            if (r1 != r4) goto L33
            return r4
        L5b:
            com.ss.android.ugc.aweme.feed.danmaku.ultra.DanmakuSource$queryAllowNegative$1 r15 = new com.ss.android.ugc.aweme.feed.danmaku.ultra.DanmakuSource$queryAllowNegative$1
            r15.<init>(r3)
            goto L1a
        L61:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L69:
            long r13 = r15.J$0
            java.lang.Object r5 = r15.L$0
            com.ss.android.ugc.aweme.feed.danmaku.ultra.DanmakuSource r5 = (com.ss.android.ugc.aweme.feed.danmaku.ultra.DanmakuSource) r5
            kotlin.ResultKt.throwOnFailure(r1)
            goto L8e
        L73:
            kotlin.ResultKt.throwOnFailure(r1)
            return r1
        L77:
            long r11 = r11 + r1
            r15.L$0 = r10
            r15.J$0 = r13
            r15.label = r6
            r16 = r10
            r17 = r11
            r19 = r1
            r21 = r15
            java.lang.Object r1 = r16.query(r17, r19, r21)
            if (r1 != r4) goto L8d
            return r4
        L8d:
            r5 = r10
        L8e:
            r0 = r1
            java.util.Collection r0 = (java.util.Collection) r0
            r6 = 0
            r15.L$0 = r0
            r15.label = r3
            r8 = r13
            r10 = r15
            java.lang.Object r1 = r5.query(r6, r8, r10)
            if (r1 != r4) goto La7
            return r4
        La0:
            java.lang.Object r0 = r15.L$0
            java.util.Collection r0 = (java.util.Collection) r0
            kotlin.ResultKt.throwOnFailure(r1)
        La7:
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.List r1 = kotlin.collections.CollectionsKt.plus(r0, r1)
        Lad:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.danmaku.ultra.DanmakuSource.queryAllowNegative(long, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x00de, code lost:
    
        if (r14 > r4) goto L53;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x010b  */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v6, types: [java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIIJ(long r20, long r22, kotlin.coroutines.Continuation<? super com.bytedance.common.ultra.danmaku.data.IDanmakuDataSource.Segment> r24) {
        /*
            Method dump skipped, instructions count: 463
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.danmaku.ultra.DanmakuSource.LJIIJ(long, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:104:0x0201, code lost:
    
        r8.o.put(r13, kotlin.coroutines.jvm.internal.Boxing.boxInt(r11 + 1));
        r10.L$0 = r8;
        r10.L$1 = r7;
        r10.L$2 = r9;
        r10.J$0 = r0;
        r10.J$1 = r4;
        r10.I$0 = r6;
        r10.J$2 = r2;
        r10.label = 2;
        r13 = r8.LJIIJ(r17, r19, r10);
        r7 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x0228, code lost:
    
        if (r13 != r12) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x0291, code lost:
    
        return r12;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01d5 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x019c A[Catch: all -> 0x0292, TryCatch #0 {all -> 0x0292, blocks: (B:107:0x022b, B:54:0x00eb, B:56:0x00f5, B:58:0x0105, B:59:0x0117, B:61:0x011d, B:68:0x0135, B:69:0x0139, B:112:0x0246, B:114:0x0256, B:115:0x025e, B:120:0x0271, B:126:0x027e, B:72:0x014d, B:74:0x015f, B:79:0x016e, B:82:0x0192, B:84:0x019c, B:86:0x01b0, B:90:0x01b8, B:91:0x01c6, B:129:0x0288, B:97:0x01d7, B:99:0x01ee, B:100:0x01f2, B:102:0x01f6, B:104:0x0201, B:109:0x0237, B:25:0x0081, B:28:0x0089, B:30:0x008f, B:33:0x0097, B:34:0x00ac, B:36:0x00b2, B:38:0x00be, B:43:0x00cb, B:45:0x00cf, B:52:0x00e1, B:53:0x00e5), top: B:137:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01d7 A[Catch: all -> 0x0292, TryCatch #0 {all -> 0x0292, blocks: (B:107:0x022b, B:54:0x00eb, B:56:0x00f5, B:58:0x0105, B:59:0x0117, B:61:0x011d, B:68:0x0135, B:69:0x0139, B:112:0x0246, B:114:0x0256, B:115:0x025e, B:120:0x0271, B:126:0x027e, B:72:0x014d, B:74:0x015f, B:79:0x016e, B:82:0x0192, B:84:0x019c, B:86:0x01b0, B:90:0x01b8, B:91:0x01c6, B:129:0x0288, B:97:0x01d7, B:99:0x01ee, B:100:0x01f2, B:102:0x01f6, B:104:0x0201, B:109:0x0237, B:25:0x0081, B:28:0x0089, B:30:0x008f, B:33:0x0097, B:34:0x00ac, B:36:0x00b2, B:38:0x00be, B:43:0x00cb, B:45:0x00cf, B:52:0x00e1, B:53:0x00e5), top: B:137:0x0025 }] */
    /* JADX WARN: Type inference failed for: r7v0, types: [kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r7v1, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r7v9, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:105:0x0228 -> B:107:0x022b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJ(long r23, long r25, kotlin.coroutines.Continuation<? super java.util.List<? extends com.bytedance.common.ultra.danmaku.model.IDanmakuItem>> r27) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 664
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.danmaku.ultra.DanmakuSource.LJ(long, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DanmakuSource(Aweme aweme, List<? extends Function1<? super DanmakuStruct, Boolean>> interceptors, int i, ESHolderKey esHolderKey, Function0<Boolean> smartModeProvider) {
        long duration;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(interceptors, "interceptors");
        Intrinsics.checkNotNullParameter(esHolderKey, "esHolderKey");
        Intrinsics.checkNotNullParameter(smartModeProvider, "smartModeProvider");
        this.a = new IDanmakuSourceObservable.DefaultImpl();
        this.b = aweme;
        this.c = interceptors;
        this.d = i;
        this.e = esHolderKey;
        this.f = smartModeProvider;
        this.g = 32000;
        Video video = aweme.getVideo();
        if (video != null) {
            duration = video.getDuration();
        } else {
            duration = 0;
        }
        this.h = duration;
        this.i = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) AFLambdaS304S0000000_8.get$arr$(144));
        this.j = CollectionsKt__CollectionsKt.emptyList();
        this.l = true;
        this.f9834m = new ArrayList();
        this.n = 2;
        this.o = new LinkedHashMap();
        this.p = MutexKt.Mutex$default(false, 1, null);
        this.q = CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault().limitedParallelism(1));
        DanmakuControlStruct danmakuControlStruct = aweme.danmakuControl;
        this.r = danmakuControlStruct != null ? danmakuControlStruct.danmakuCnt : 0L;
    }
}
