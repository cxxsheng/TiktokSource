package com.ss.android.ugc.aweme.memories.data.pastmemory;

import X.InterfaceC1387650m6a;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.Memory;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;

/* loaded from: classes17.dex */
public final class AwemeMemoryOffer implements InterfaceC1387650m6a<Memory.AwemeMemory> {
    public final int LIZ;
    public int LIZIZ;
    public int LIZJ = 1;
    public Long LIZLLL;
    public final int LJ;
    public Disposable LJFF;
    public final Lazy LJI;

    @Override // X.InterfaceC1387650m6a
    public final Long LIZIZ() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC1387650m6a
    public final boolean hasMore() {
        if (this.LIZJ == 1) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1387650m6a
    public final void destroy() {
        Disposable disposable;
        Disposable disposable2 = this.LJFF;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.LJFF) != null) {
            disposable.dispose();
        }
        this.LIZIZ = 0;
        this.LIZJ = 1;
        this.LIZLLL = null;
    }

    public AwemeMemoryOffer(Integer num, int i) {
        int iIntValue;
        this.LIZ = i;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        this.LJ = iIntValue;
        this.LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(308));
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x005f  */
    @Override // X.InterfaceC1387650m6a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(int r7, kotlin.coroutines.jvm.internal.ContinuationImpl r8) {
        /*
            r6 = this;
            kotlin.coroutines.SafeContinuation r3 = new kotlin.coroutines.SafeContinuation
            kotlin.coroutines.Continuation r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.intercepted(r8)
            r3.<init>(r0)
            com.ss.android.ugc.aweme.services.social.memories.sharememories.ShareMemoryMockFav r0 = com.ss.android.ugc.aweme.services.social.memories.sharememories.ShareMemoryMockFav.INSTANCE
            boolean r0 = r0.mockFav()
            if (r0 == 0) goto L5f
            java.util.List<com.ss.android.ugc.aweme.feed.model.Aweme> r1 = com.ss.android.ugc.aweme.memories.data.MemoriesDataCenter.LJIIIIZZ
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            boolean r0 = r1.isEmpty()
            r0 = r0 ^ 1
            if (r0 == 0) goto L5f
            java.util.ArrayList r4 = new java.util.ArrayList
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r0)
            r4.<init>(r0)
            java.util.Iterator r2 = r1.iterator()
        L2c:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L41
            java.lang.Object r1 = r2.next()
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = (com.ss.android.ugc.aweme.feed.model.Aweme) r1
            com.ss.android.ugc.aweme.services.social.memories.sharememories.Memory$AwemeMemory r0 = new com.ss.android.ugc.aweme.services.social.memories.sharememories.Memory$AwemeMemory
            r0.<init>(r1)
            r4.add(r0)
            goto L2c
        L41:
            r2 = 0
            r6.LIZJ = r2
            int r0 = r4.size()
            long r0 = (long) r0
            java.lang.Long r0 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r0)
            r6.LIZLLL = r0
            kotlin.Pair r1 = new kotlin.Pair
            java.lang.Integer r0 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r2)
            r1.<init>(r0, r4)
            kotlin.Result.m1866constructorimpl(r1)
            r3.resumeWith(r1)
            goto La2
        L5f:
            kotlin.Lazy r0 = r6.LJI
            java.lang.Object r4 = r0.getValue()
            com.ss.android.ugc.aweme.memories.data.pastmemory.PastMemoriesRequest r4 = (com.ss.android.ugc.aweme.memories.data.pastmemory.PastMemoriesRequest) r4
            int r2 = r6.LJ
            int r1 = r6.LIZIZ
            int r0 = r6.LIZ
            io.reactivex.Observable r1 = r4.getPastMemoryList(r2, r1, r7, r0)
            io.reactivex.Scheduler r0 = io.reactivex.schedulers.Schedulers.io()
            io.reactivex.Observable r1 = r1.subscribeOn(r0)
            io.reactivex.Scheduler r0 = io.reactivex.android.schedulers.AndroidSchedulers.mainThread()
            io.reactivex.Observable r5 = r1.observeOn(r0)
            kotlin.jvm.internal.ALambdaS79S0201000_29 r1 = new kotlin.jvm.internal.ALambdaS79S0201000_29
            r0 = 3
            r1.<init>(r6, r7, r3, r0)
            Y.AConsumerS110S0100000_23 r4 = new Y.AConsumerS110S0100000_23
            r0 = 66
            r4.<init>(r1, r0)
            kotlin.jvm.internal.ALambdaS893S0100000_9 r2 = new kotlin.jvm.internal.ALambdaS893S0100000_9
            r0 = 227(0xe3, float:3.18E-43)
            r2.<init>(r3, r0)
            Y.AConsumerS110S0100000_23 r1 = new Y.AConsumerS110S0100000_23
            r0 = 66
            r1.<init>(r2, r0)
            io.reactivex.disposables.Disposable r0 = r5.subscribe(r4, r1)
            r6.LJFF = r0
        La2:
            java.lang.Object r1 = r3.getOrThrow()
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r1 != r0) goto Laf
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r8)
        Laf:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.memories.data.pastmemory.AwemeMemoryOffer.LIZ(int, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
