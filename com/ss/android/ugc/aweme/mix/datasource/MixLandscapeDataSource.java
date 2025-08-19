package com.ss.android.ugc.aweme.mix.datasource;

import X.C0M2I;
import X.C0M2J;
import X.InterfaceC849330XDk;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStatisStruct;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.kiwi.viewpager.AsyncQListDataSource;
import com.ss.android.ugc.aweme.longervideo.service.ILandscapeDataSource;
import com.ss.android.ugc.aweme.longervideo.service.LandscapeListData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.LongRange;

/* loaded from: classes28.dex */
public final class MixLandscapeDataSource implements InterfaceC849330XDk {
    public final String LIZ;
    public MixStruct LIZIZ;
    public long LIZJ;
    public final List<Aweme> LIZLLL;
    public final Function1<MixStruct, Unit> LJ;
    public final Lazy LJFF;
    public LongRange LJI;
    public final int LJII;
    public final int LJIIIIZZ;
    public final int LJIIIZ;
    public boolean LJIIJ;
    public boolean LJIIJJI;
    public boolean LJIIL;
    public LandscapeListData LJIILIIL;
    public LandscapeListData LJIILJJIL;

    @DebugMetadata(c = "com.ss.android.ugc.aweme.mix.datasource.MixLandscapeDataSource", f = "MixLandscapeDataSource.kt", i = {0}, l = {111}, m = "loadLatest", n = {"this"}, s = {"L$0"})
    /* renamed from: com.ss.android.ugc.aweme.mix.datasource.MixLandscapeDataSource$loadLatest$1, reason: invalid class name */
    public static final class AnonymousClass1 extends ContinuationImpl {
        public Object L$0;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MixLandscapeDataSource.this.loadLatest(this);
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.mix.datasource.MixLandscapeDataSource", f = "MixLandscapeDataSource.kt", i = {0}, l = {126}, m = "loadMore", n = {"this"}, s = {"L$0"})
    /* renamed from: com.ss.android.ugc.aweme.mix.datasource.MixLandscapeDataSource$loadMore$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2432731 extends ContinuationImpl {
        public Object L$0;
        public int label;
        public /* synthetic */ Object result;

        public C2432731(Continuation<? super C2432731> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MixLandscapeDataSource.this.loadMore(this);
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.mix.datasource.MixLandscapeDataSource", f = "MixLandscapeDataSource.kt", i = {0}, l = {92}, m = "refresh", n = {"this"}, s = {"L$0"})
    /* renamed from: com.ss.android.ugc.aweme.mix.datasource.MixLandscapeDataSource$refresh$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2432741 extends ContinuationImpl {
        public Object L$0;
        public int label;
        public /* synthetic */ Object result;

        public C2432741(Continuation<? super C2432741> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MixLandscapeDataSource.this.refresh(this);
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.viewpager.QListDataSource
    public final Object getKey() {
        return "MixLandscape";
    }

    @Override // com.ss.android.ugc.aweme.longervideo.service.ILandscapeDataSource
    public final LandscapeListData getInputListData() {
        return this.LJIILIIL;
    }

    @Override // com.ss.android.ugc.aweme.longervideo.service.ILandscapeDataSource
    public final LandscapeListData getOutputListData() {
        return this.LJIILJJIL;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.viewpager.QListDataSource
    public final boolean hasMore() {
        return this.LJIIJ;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.viewpager.QListDataSource
    public final boolean hasPre() {
        return this.LJIIJJI;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.viewpager.QListDataSource
    public final AsyncQListDataSource getAsyncQListDataSource() {
        return ILandscapeDataSource.DefaultImpls.getAsyncQListDataSource(this);
    }

    @Override // X.InterfaceC849330XDk
    public final void LIZIZ(long j) {
        this.LIZJ = j;
    }

    @Override // com.ss.android.ugc.aweme.longervideo.service.ILandscapeDataSource
    public final void setInputListData(LandscapeListData landscapeListData) {
        this.LJIILIIL = landscapeListData;
    }

    @Override // com.ss.android.ugc.aweme.longervideo.service.ILandscapeDataSource
    public final void setOutputListData(LandscapeListData landscapeListData) {
        this.LJIILJJIL = landscapeListData;
    }

    @Override // com.ss.android.ugc.aweme.longervideo.service.ILandscapeDataSource
    public final boolean checkItemValid(Aweme aweme) {
        String mixId;
        if (aweme != null) {
            mixId = aweme.getMixId();
        } else {
            mixId = null;
        }
        return Intrinsics.areEqual(mixId, this.LIZ);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.feed.model.MixStruct LIZJ(com.ss.android.ugc.aweme.mix.model.MixInfo r12) {
        /*
            r11 = this;
            com.ss.android.ugc.aweme.feed.model.MixStruct r1 = r12.mixInfo
            if (r1 == 0) goto Lb
            kotlin.jvm.functions.Function1<com.ss.android.ugc.aweme.feed.model.MixStruct, kotlin.Unit> r0 = r11.LJ
            if (r0 == 0) goto Lb
            r0.invoke(r1)
        Lb:
            int r0 = r12.statusCode
            r8 = 0
            if (r0 != 0) goto L58
            int r3 = X.C1699250uDA.LIZ(r1)
            if (r3 <= 0) goto L56
            com.ss.android.ugc.aweme.account.service.IAccountUserService r2 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            if (r1 == 0) goto L54
            com.ss.android.ugc.aweme.profile.model.User r0 = r1.author
            if (r0 == 0) goto L54
            java.lang.String r0 = r0.getUid()
        L24:
            boolean r0 = r2.isMe(r0)
            if (r0 != 0) goto L56
            com.ss.android.ugc.aweme.consumption.ConsumptionIllegalArgumentException r4 = new com.ss.android.ugc.aweme.consumption.ConsumptionIllegalArgumentException
            if (r1 == 0) goto L32
            java.lang.String r0 = r1.mixId
            if (r0 != 0) goto L34
        L32:
            java.lang.String r0 = ""
        L34:
            r4.<init>(r3, r0)
        L37:
            java.lang.String r3 = "enter_compilation_video_detail_monitor"
            com.ss.android.ugc.aweme.feed.model.LogPbBean r0 = r12.logPb
            if (r0 == 0) goto L52
            java.lang.String r5 = r0.getImprId()
        L41:
            r6 = 0
            r7 = 0
            if (r1 == 0) goto L4b
            int r0 = r1.mixType
            java.lang.Integer r8 = java.lang.Integer.valueOf(r0)
        L4b:
            r10 = 88
            r9 = r6
            X.C2178271A6s.LJ(r3, r4, r5, r6, r7, r8, r9, r10)
            return r1
        L52:
            r5 = r8
            goto L41
        L54:
            r0 = r8
            goto L24
        L56:
            r4 = r8
            goto L37
        L58:
            com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException r4 = new com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException
            int r0 = r12.statusCode
            r4.<init>(r0)
            goto L37
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.mix.datasource.MixLandscapeDataSource.LIZJ(com.ss.android.ugc.aweme.mix.model.MixInfo):com.ss.android.ugc.aweme.feed.model.MixStruct");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0084  */
    @Override // com.ss.android.ugc.aweme.kiwi.viewpager.QListDataSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object loadLatest(kotlin.coroutines.Continuation<? super java.util.List<? extends com.ss.android.ugc.aweme.kiwi.model.QModel>> r10) {
        /*
            r9 = this;
            boolean r0 = r10 instanceof com.ss.android.ugc.aweme.mix.datasource.MixLandscapeDataSource.AnonymousClass1
            r3 = r9
            if (r0 == 0) goto L84
            r8 = r10
            com.ss.android.ugc.aweme.mix.datasource.MixLandscapeDataSource$loadLatest$1 r8 = (com.ss.android.ugc.aweme.mix.datasource.MixLandscapeDataSource.AnonymousClass1) r8
            int r2 = r8.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L84
            int r2 = r2 - r1
            r8.label = r2
        L13:
            java.lang.Object r6 = r8.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r8.label
            r7 = 1
            if (r0 == 0) goto L6c
            if (r0 != r7) goto L91
            java.lang.Object r5 = r8.L$0
            com.ss.android.ugc.aweme.mix.datasource.MixLandscapeDataSource r5 = (com.ss.android.ugc.aweme.mix.datasource.MixLandscapeDataSource) r5
            kotlin.ResultKt.throwOnFailure(r6)
        L27:
            com.ss.android.ugc.aweme.mix.model.MixList r6 = (com.ss.android.ugc.aweme.mix.model.MixList) r6
            if (r6 == 0) goto L8f
            kotlin.ranges.LongRange r4 = new kotlin.ranges.LongRange
            long r2 = r6.minCursor
            kotlin.ranges.LongRange r0 = r5.LJI
            long r0 = r0.getLast()
            r4.<init>(r2, r0)
            r5.LJI = r4
            int r0 = r6.hasMore
            if (r0 == r7) goto L3f
            r7 = 0
        L3f:
            r5.LJIIJJI = r7
            java.util.List<com.ss.android.ugc.aweme.feed.model.Aweme> r1 = r6.awemeList
            if (r1 == 0) goto L8a
            java.util.ArrayList r3 = new java.util.ArrayList
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r0)
            r3.<init>(r0)
            java.util.Iterator r2 = r1.iterator()
        L54:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L8e
            java.lang.Object r1 = r2.next()
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = (com.ss.android.ugc.aweme.feed.model.Aweme) r1
            com.ss.android.ugc.aweme.longervideo.service.ILongerVideoLandscapeService r0 = com.ss.android.ugc.aweme.longervideo.service.LongerVideoProxyService.landscapeService()
            com.ss.android.ugc.aweme.kiwi.model.QModel r0 = r0.createLandscapeFeedItem(r1)
            r3.add(r0)
            goto L54
        L6c:
            kotlin.ResultKt.throwOnFailure(r6)
            kotlin.ranges.LongRange r0 = r3.LJI
            long r5 = r0.getFirst()
            int r4 = r3.LJII
            r8.L$0 = r3
            r8.label = r7
            java.lang.Object r6 = r3.LIZLLL(r4, r5, r7, r8)
            if (r6 != r1) goto L82
            return r1
        L82:
            r5 = r3
            goto L27
        L84:
            com.ss.android.ugc.aweme.mix.datasource.MixLandscapeDataSource$loadLatest$1 r8 = new com.ss.android.ugc.aweme.mix.datasource.MixLandscapeDataSource$loadLatest$1
            r8.<init>(r10)
            goto L13
        L8a:
            java.util.List r3 = kotlin.collections.CollectionsKt.emptyList()
        L8e:
            return r3
        L8f:
            r0 = 0
            return r0
        L91:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.mix.datasource.MixLandscapeDataSource.loadLatest(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0096  */
    @Override // com.ss.android.ugc.aweme.kiwi.viewpager.QListDataSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object loadMore(kotlin.coroutines.Continuation<? super java.util.List<? extends com.ss.android.ugc.aweme.kiwi.model.QModel>> r14) {
        /*
            r13 = this;
            r3 = r14
            boolean r0 = r3 instanceof com.ss.android.ugc.aweme.mix.datasource.MixLandscapeDataSource.C2432731
            r7 = r13
            if (r0 == 0) goto L96
            r12 = r3
            com.ss.android.ugc.aweme.mix.datasource.MixLandscapeDataSource$loadMore$1 r12 = (com.ss.android.ugc.aweme.mix.datasource.MixLandscapeDataSource.C2432731) r12
            int r2 = r12.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L96
            int r2 = r2 - r1
            r12.label = r2
        L14:
            java.lang.Object r8 = r12.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r12.label
            r6 = 1
            if (r0 == 0) goto L7d
            if (r0 != r6) goto La4
            java.lang.Object r9 = r12.L$0
            com.ss.android.ugc.aweme.mix.datasource.MixLandscapeDataSource r9 = (com.ss.android.ugc.aweme.mix.datasource.MixLandscapeDataSource) r9
            kotlin.ResultKt.throwOnFailure(r8)
        L28:
            com.ss.android.ugc.aweme.mix.model.MixList r8 = (com.ss.android.ugc.aweme.mix.model.MixList) r8
            if (r8 == 0) goto La2
            kotlin.ranges.LongRange r7 = new kotlin.ranges.LongRange
            kotlin.ranges.LongRange r0 = r9.LJI
            long r4 = r0.getFirst()
            kotlin.ranges.LongRange r0 = r9.LJI
            long r2 = r0.getLast()
            java.util.List<com.ss.android.ugc.aweme.feed.model.Aweme> r0 = r8.awemeList
            if (r0 == 0) goto L7b
            int r0 = r0.size()
        L42:
            long r0 = (long) r0
            long r2 = r2 + r0
            r7.<init>(r4, r2)
            r9.LJI = r7
            int r0 = r8.hasMore
            if (r0 == r6) goto L4e
            r6 = 0
        L4e:
            r9.LJIIJ = r6
            java.util.List<com.ss.android.ugc.aweme.feed.model.Aweme> r1 = r8.awemeList
            if (r1 == 0) goto L9d
            java.util.ArrayList r3 = new java.util.ArrayList
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r0)
            r3.<init>(r0)
            java.util.Iterator r2 = r1.iterator()
        L63:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto La1
            java.lang.Object r1 = r2.next()
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = (com.ss.android.ugc.aweme.feed.model.Aweme) r1
            com.ss.android.ugc.aweme.longervideo.service.ILongerVideoLandscapeService r0 = com.ss.android.ugc.aweme.longervideo.service.LongerVideoProxyService.landscapeService()
            com.ss.android.ugc.aweme.kiwi.model.QModel r0 = r0.createLandscapeFeedItem(r1)
            r3.add(r0)
            goto L63
        L7b:
            r0 = 0
            goto L42
        L7d:
            kotlin.ResultKt.throwOnFailure(r8)
            kotlin.ranges.LongRange r0 = r7.LJI
            long r9 = r0.getLast()
            int r8 = r7.LJII
            r11 = 2
            r12.L$0 = r7
            r12.label = r6
            java.lang.Object r8 = r7.LIZLLL(r8, r9, r11, r12)
            if (r8 != r1) goto L94
            return r1
        L94:
            r9 = r7
            goto L28
        L96:
            com.ss.android.ugc.aweme.mix.datasource.MixLandscapeDataSource$loadMore$1 r12 = new com.ss.android.ugc.aweme.mix.datasource.MixLandscapeDataSource$loadMore$1
            r12.<init>(r3)
            goto L14
        L9d:
            java.util.List r3 = kotlin.collections.CollectionsKt.emptyList()
        La1:
            return r3
        La2:
            r0 = 0
            return r0
        La4:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.mix.datasource.MixLandscapeDataSource.loadMore(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00cc  */
    @Override // com.ss.android.ugc.aweme.kiwi.viewpager.QListDataSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object refresh(kotlin.coroutines.Continuation<? super java.util.List<? extends com.ss.android.ugc.aweme.kiwi.model.QModel>> r19) {
        /*
            Method dump skipped, instructions count: 226
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.mix.datasource.MixLandscapeDataSource.refresh(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // X.InterfaceC849330XDk
    public final void LIZ(long j, long j2) {
        this.LJI = new LongRange(j - 1, j2);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:16|(2:111|17)|(3:104|19|(2:21|(5:23|45|(1:47)|49|(0)(0))))|26|108|27|113|28|106|29|(1:31)(1:32)) */
    /* JADX WARN: Can't wrap try/catch for region: R(12:16|111|17|(3:104|19|(2:21|(5:23|45|(1:47)|49|(0)(0))))|26|108|27|113|28|106|29|(1:31)(1:32)) */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0099, code lost:
    
        r3 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x009b, code lost:
    
        r3 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x009f, code lost:
    
        r3 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00a0, code lost:
    
        r0 = r29;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00e0 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ea A[Catch: all -> 0x01dc, TryCatch #4 {all -> 0x01dc, blocks: (B:48:0x00e1, B:49:0x00e4, B:51:0x00ea, B:53:0x00ee, B:54:0x00f2, B:56:0x00f8, B:59:0x010a, B:62:0x0111, B:64:0x0125, B:65:0x013c, B:71:0x0152, B:74:0x0161, B:76:0x0170, B:77:0x0176, B:79:0x0186, B:81:0x018c, B:82:0x0190, B:84:0x0195, B:85:0x019b, B:89:0x01ae, B:91:0x01bb, B:92:0x01bf, B:94:0x01c4, B:95:0x01ca, B:45:0x00bc), top: B:110:0x0030 }] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01ae A[Catch: all -> 0x01dc, TryCatch #4 {all -> 0x01dc, blocks: (B:48:0x00e1, B:49:0x00e4, B:51:0x00ea, B:53:0x00ee, B:54:0x00f2, B:56:0x00f8, B:59:0x010a, B:62:0x0111, B:64:0x0125, B:65:0x013c, B:71:0x0152, B:74:0x0161, B:76:0x0170, B:77:0x0176, B:79:0x0186, B:81:0x018c, B:82:0x0190, B:84:0x0195, B:85:0x019b, B:89:0x01ae, B:91:0x01bb, B:92:0x01bf, B:94:0x01c4, B:95:0x01ca, B:45:0x00bc), top: B:110:0x0030 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZLLL(int r30, long r31, int r33, kotlin.coroutines.Continuation r34) {
        /*
            Method dump skipped, instructions count: 500
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.mix.datasource.MixLandscapeDataSource.LIZLLL(int, long, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MixLandscapeDataSource(String mixId, MixStruct mixStruct, long j, List<? extends Aweme> list, Function1<? super MixStruct, Unit> function1) {
        long j2;
        long jMax;
        MixStatisStruct mixStatisStruct;
        boolean z;
        MixStatisStruct mixStatisStruct2;
        MixStatisStruct mixStatisStruct3;
        Intrinsics.checkNotNullParameter(mixId, "mixId");
        this.LIZ = mixId;
        this.LIZIZ = mixStruct;
        this.LIZJ = j;
        this.LIZLLL = list;
        this.LJ = function1;
        this.LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(392));
        long j3 = this.LIZJ;
        this.LJI = new LongRange(j3 - 1, j3 - 1);
        C0M2J c0m2j = C0M2I.LIZ;
        this.LJII = c0m2j.LIZIZ();
        this.LJIIIIZZ = c0m2j.LIZJ();
        this.LJIIIZ = c0m2j.LIZ();
        this.LJIIJ = true;
        this.LJIIJJI = true;
        if (list != 0 && (!list.isEmpty())) {
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
            if (arrayList.isEmpty()) {
                jMax = this.LIZJ - 1;
            } else {
                MixStruct mixInfo = ((Aweme) arrayList.get(0)).getMixInfo();
                if (mixInfo != null && (mixStatisStruct = mixInfo.statis) != null) {
                    j2 = mixStatisStruct.currentEpisode - 1;
                } else {
                    j2 = 0;
                }
                jMax = Math.max(j2, 0L);
            }
            this.LJI = new LongRange(jMax, arrayList.size() + jMax);
            MixStruct mixInfo2 = ((Aweme) CollectionsKt___CollectionsKt.last((List) arrayList)).getMixInfo();
            if (mixInfo2 != null && (mixStatisStruct3 = mixInfo2.statis) != null && mixStatisStruct3.currentEpisode < mixStatisStruct3.updatedToEpisode) {
                z = true;
            } else {
                z = false;
            }
            this.LJIIJ = z;
            MixStruct mixInfo3 = ((Aweme) CollectionsKt___CollectionsKt.first((List) arrayList)).getMixInfo();
            this.LJIIJJI = (mixInfo3 == null || (mixStatisStruct2 = mixInfo3.statis) == null || mixStatisStruct2.currentEpisode <= 1) ? false : true;
        }
    }
}
