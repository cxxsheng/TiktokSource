package com.ss.android.ugc.aweme.kiwi.viewpager.internal;

import com.bytedance.ies.ezlist.paging.EzPagingSource;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.viewpager.QListDataSource;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class EzPagingSourceWrapper implements EzPagingSource<Integer, QModel> {
    public final QListDataSource a;

    @DebugMetadata(c = "com.ss.android.ugc.aweme.kiwi.viewpager.internal.EzPagingSourceWrapper", f = "EzPagingSourceWrapper.kt", i = {0}, l = {40}, m = "loadLatest", n = {"this"}, s = {"L$0"})
    /* renamed from: com.ss.android.ugc.aweme.kiwi.viewpager.internal.EzPagingSourceWrapper$loadLatest$1, reason: invalid class name */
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
            return EzPagingSourceWrapper.this.loadLatest(null, this);
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.kiwi.viewpager.internal.EzPagingSourceWrapper", f = "EzPagingSourceWrapper.kt", i = {0}, l = {26}, m = "loadMore", n = {"this"}, s = {"L$0"})
    /* renamed from: com.ss.android.ugc.aweme.kiwi.viewpager.internal.EzPagingSourceWrapper$loadMore$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2432061 extends ContinuationImpl {
        public Object L$0;
        public int label;
        public /* synthetic */ Object result;

        public C2432061(Continuation<? super C2432061> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return EzPagingSourceWrapper.this.loadMore(null, this);
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.kiwi.viewpager.internal.EzPagingSourceWrapper", f = "EzPagingSourceWrapper.kt", i = {0}, l = {12}, m = "refresh", n = {"this"}, s = {"L$0"})
    /* renamed from: com.ss.android.ugc.aweme.kiwi.viewpager.internal.EzPagingSourceWrapper$refresh$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2432071 extends ContinuationImpl {
        public Object L$0;
        public int label;
        public /* synthetic */ Object result;

        public C2432071(Continuation<? super C2432071> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return EzPagingSourceWrapper.this.refresh(null, this);
        }
    }

    @Override // com.bytedance.ies.ezlist.paging.EzPagingSource
    public final Object getKey() {
        return this.a.getKey();
    }

    public EzPagingSourceWrapper(QListDataSource qSource) {
        Intrinsics.checkNotNullParameter(qSource, "qSource");
        this.a = qSource;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0024  */
    @Override // com.bytedance.ies.ezlist.paging.EzPagingSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object loadLatest(X.C0XH1<java.lang.Integer> r6, kotlin.coroutines.Continuation<? super com.bytedance.ies.ezlist.paging.EzPagingResult<java.lang.Integer, com.ss.android.ugc.aweme.kiwi.model.QModel>> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.ss.android.ugc.aweme.kiwi.viewpager.internal.EzPagingSourceWrapper.AnonymousClass1
            if (r0 == 0) goto L24
            r4 = r7
            com.ss.android.ugc.aweme.kiwi.viewpager.internal.EzPagingSourceWrapper$loadLatest$1 r4 = (com.ss.android.ugc.aweme.kiwi.viewpager.internal.EzPagingSourceWrapper.AnonymousClass1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L24
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r3 = r4.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r1 = 1
            if (r0 == 0) goto L32
            if (r0 != r1) goto L2a
            java.lang.Object r0 = r4.L$0
            com.ss.android.ugc.aweme.kiwi.viewpager.internal.EzPagingSourceWrapper r0 = (com.ss.android.ugc.aweme.kiwi.viewpager.internal.EzPagingSourceWrapper) r0
            goto L44
        L24:
            com.ss.android.ugc.aweme.kiwi.viewpager.internal.EzPagingSourceWrapper$loadLatest$1 r4 = new com.ss.android.ugc.aweme.kiwi.viewpager.internal.EzPagingSourceWrapper$loadLatest$1
            r4.<init>(r7)
            goto L12
        L2a:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L32:
            kotlin.ResultKt.throwOnFailure(r3)
            com.ss.android.ugc.aweme.kiwi.viewpager.QListDataSource r0 = r5.a     // Catch: java.lang.Throwable -> L6f
            r4.L$0 = r5     // Catch: java.lang.Throwable -> L6f
            r4.label = r1     // Catch: java.lang.Throwable -> L6f
            java.lang.Object r3 = r0.loadLatest(r4)     // Catch: java.lang.Throwable -> L6f
            if (r3 != r2) goto L42
            return r2
        L42:
            r0 = r5
            goto L47
        L44:
            kotlin.ResultKt.throwOnFailure(r3)     // Catch: java.lang.Throwable -> L6f
        L47:
            java.util.List r3 = (java.util.List) r3     // Catch: java.lang.Throwable -> L6f
            if (r3 != 0) goto L59
            com.bytedance.ies.ezlist.paging.EzPagingResult$Companion r2 = com.bytedance.ies.ezlist.paging.EzPagingResult.Companion     // Catch: java.lang.Throwable -> L6f
            java.lang.Throwable r1 = new java.lang.Throwable     // Catch: java.lang.Throwable -> L6f
            java.lang.String r0 = "error"
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L6f
            com.bytedance.ies.ezlist.paging.EzPagingResult$Error r0 = r2.error(r1)     // Catch: java.lang.Throwable -> L6f
            return r0
        L59:
            com.ss.android.ugc.aweme.kiwi.viewpager.QListDataSource r0 = r0.a     // Catch: java.lang.Throwable -> L6f
            boolean r0 = r0.hasPre()     // Catch: java.lang.Throwable -> L6f
            r2 = 0
            if (r0 == 0) goto L6d
            java.lang.Integer r1 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r1)     // Catch: java.lang.Throwable -> L6f
        L66:
            com.bytedance.ies.ezlist.paging.EzPagingResult$Companion r0 = com.bytedance.ies.ezlist.paging.EzPagingResult.Companion     // Catch: java.lang.Throwable -> L6f
            com.bytedance.ies.ezlist.paging.EzPagingResult$Success r0 = r0.success(r1, r2, r3)     // Catch: java.lang.Throwable -> L6f
            return r0
        L6d:
            r1 = r2
            goto L66
        L6f:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.kiw.vie4.in.ezp"
            java.lang.String r0 = "lolat"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            com.bytedance.ies.ezlist.paging.EzPagingResult$Companion r0 = com.bytedance.ies.ezlist.paging.EzPagingResult.Companion
            com.bytedance.ies.ezlist.paging.EzPagingResult$Error r0 = r0.error(r4)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.kiwi.viewpager.internal.EzPagingSourceWrapper.loadLatest(X.0XH1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0024  */
    @Override // com.bytedance.ies.ezlist.paging.EzPagingSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object loadMore(X.C0XH1<java.lang.Integer> r6, kotlin.coroutines.Continuation<? super com.bytedance.ies.ezlist.paging.EzPagingResult<java.lang.Integer, com.ss.android.ugc.aweme.kiwi.model.QModel>> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.ss.android.ugc.aweme.kiwi.viewpager.internal.EzPagingSourceWrapper.C2432061
            if (r0 == 0) goto L24
            r4 = r7
            com.ss.android.ugc.aweme.kiwi.viewpager.internal.EzPagingSourceWrapper$loadMore$1 r4 = (com.ss.android.ugc.aweme.kiwi.viewpager.internal.EzPagingSourceWrapper.C2432061) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L24
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r3 = r4.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r1 = 1
            if (r0 == 0) goto L32
            if (r0 != r1) goto L2a
            java.lang.Object r0 = r4.L$0
            com.ss.android.ugc.aweme.kiwi.viewpager.internal.EzPagingSourceWrapper r0 = (com.ss.android.ugc.aweme.kiwi.viewpager.internal.EzPagingSourceWrapper) r0
            goto L44
        L24:
            com.ss.android.ugc.aweme.kiwi.viewpager.internal.EzPagingSourceWrapper$loadMore$1 r4 = new com.ss.android.ugc.aweme.kiwi.viewpager.internal.EzPagingSourceWrapper$loadMore$1
            r4.<init>(r7)
            goto L12
        L2a:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L32:
            kotlin.ResultKt.throwOnFailure(r3)
            com.ss.android.ugc.aweme.kiwi.viewpager.QListDataSource r0 = r5.a     // Catch: java.lang.Throwable -> L6f
            r4.L$0 = r5     // Catch: java.lang.Throwable -> L6f
            r4.label = r1     // Catch: java.lang.Throwable -> L6f
            java.lang.Object r3 = r0.loadMore(r4)     // Catch: java.lang.Throwable -> L6f
            if (r3 != r2) goto L42
            return r2
        L42:
            r0 = r5
            goto L47
        L44:
            kotlin.ResultKt.throwOnFailure(r3)     // Catch: java.lang.Throwable -> L6f
        L47:
            java.util.List r3 = (java.util.List) r3     // Catch: java.lang.Throwable -> L6f
            if (r3 != 0) goto L59
            com.bytedance.ies.ezlist.paging.EzPagingResult$Companion r2 = com.bytedance.ies.ezlist.paging.EzPagingResult.Companion     // Catch: java.lang.Throwable -> L6f
            java.lang.Throwable r1 = new java.lang.Throwable     // Catch: java.lang.Throwable -> L6f
            java.lang.String r0 = "error"
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L6f
            com.bytedance.ies.ezlist.paging.EzPagingResult$Error r0 = r2.error(r1)     // Catch: java.lang.Throwable -> L6f
            return r0
        L59:
            com.ss.android.ugc.aweme.kiwi.viewpager.QListDataSource r0 = r0.a     // Catch: java.lang.Throwable -> L6f
            boolean r0 = r0.hasMore()     // Catch: java.lang.Throwable -> L6f
            r2 = 0
            if (r0 == 0) goto L6d
            java.lang.Integer r1 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r1)     // Catch: java.lang.Throwable -> L6f
        L66:
            com.bytedance.ies.ezlist.paging.EzPagingResult$Companion r0 = com.bytedance.ies.ezlist.paging.EzPagingResult.Companion     // Catch: java.lang.Throwable -> L6f
            com.bytedance.ies.ezlist.paging.EzPagingResult$Success r0 = r0.success(r2, r1, r3)     // Catch: java.lang.Throwable -> L6f
            return r0
        L6d:
            r1 = r2
            goto L66
        L6f:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.kiw.vie4.in.ezp"
            java.lang.String r0 = "lomor"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            com.bytedance.ies.ezlist.paging.EzPagingResult$Companion r0 = com.bytedance.ies.ezlist.paging.EzPagingResult.Companion
            com.bytedance.ies.ezlist.paging.EzPagingResult$Error r0 = r0.error(r4)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.kiwi.viewpager.internal.EzPagingSourceWrapper.loadMore(X.0XH1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0024  */
    @Override // com.bytedance.ies.ezlist.paging.EzPagingSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object refresh(X.C0XH1<java.lang.Integer> r6, kotlin.coroutines.Continuation<? super com.bytedance.ies.ezlist.paging.EzPagingResult<java.lang.Integer, com.ss.android.ugc.aweme.kiwi.model.QModel>> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.ss.android.ugc.aweme.kiwi.viewpager.internal.EzPagingSourceWrapper.C2432071
            if (r0 == 0) goto L24
            r4 = r7
            com.ss.android.ugc.aweme.kiwi.viewpager.internal.EzPagingSourceWrapper$refresh$1 r4 = (com.ss.android.ugc.aweme.kiwi.viewpager.internal.EzPagingSourceWrapper.C2432071) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L24
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r3 = r4.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r1 = 1
            if (r0 == 0) goto L32
            if (r0 != r1) goto L2a
            java.lang.Object r0 = r4.L$0
            com.ss.android.ugc.aweme.kiwi.viewpager.internal.EzPagingSourceWrapper r0 = (com.ss.android.ugc.aweme.kiwi.viewpager.internal.EzPagingSourceWrapper) r0
            goto L44
        L24:
            com.ss.android.ugc.aweme.kiwi.viewpager.internal.EzPagingSourceWrapper$refresh$1 r4 = new com.ss.android.ugc.aweme.kiwi.viewpager.internal.EzPagingSourceWrapper$refresh$1
            r4.<init>(r7)
            goto L12
        L2a:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L32:
            kotlin.ResultKt.throwOnFailure(r3)
            com.ss.android.ugc.aweme.kiwi.viewpager.QListDataSource r0 = r5.a     // Catch: java.lang.Throwable -> L6f
            r4.L$0 = r5     // Catch: java.lang.Throwable -> L6f
            r4.label = r1     // Catch: java.lang.Throwable -> L6f
            java.lang.Object r3 = r0.refresh(r4)     // Catch: java.lang.Throwable -> L6f
            if (r3 != r2) goto L42
            return r2
        L42:
            r0 = r5
            goto L47
        L44:
            kotlin.ResultKt.throwOnFailure(r3)     // Catch: java.lang.Throwable -> L6f
        L47:
            java.util.List r3 = (java.util.List) r3     // Catch: java.lang.Throwable -> L6f
            if (r3 != 0) goto L59
            com.bytedance.ies.ezlist.paging.EzPagingResult$Companion r2 = com.bytedance.ies.ezlist.paging.EzPagingResult.Companion     // Catch: java.lang.Throwable -> L6f
            java.lang.Throwable r1 = new java.lang.Throwable     // Catch: java.lang.Throwable -> L6f
            java.lang.String r0 = "error"
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L6f
            com.bytedance.ies.ezlist.paging.EzPagingResult$Error r0 = r2.error(r1)     // Catch: java.lang.Throwable -> L6f
            return r0
        L59:
            com.ss.android.ugc.aweme.kiwi.viewpager.QListDataSource r0 = r0.a     // Catch: java.lang.Throwable -> L6f
            boolean r0 = r0.hasMore()     // Catch: java.lang.Throwable -> L6f
            r2 = 0
            if (r0 == 0) goto L6d
            java.lang.Integer r1 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r1)     // Catch: java.lang.Throwable -> L6f
        L66:
            com.bytedance.ies.ezlist.paging.EzPagingResult$Companion r0 = com.bytedance.ies.ezlist.paging.EzPagingResult.Companion     // Catch: java.lang.Throwable -> L6f
            com.bytedance.ies.ezlist.paging.EzPagingResult$Success r0 = r0.success(r2, r1, r3)     // Catch: java.lang.Throwable -> L6f
            return r0
        L6d:
            r1 = r2
            goto L66
        L6f:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.kiw.vie4.in.ezp"
            java.lang.String r0 = "ref"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            com.bytedance.ies.ezlist.paging.EzPagingResult$Companion r0 = com.bytedance.ies.ezlist.paging.EzPagingResult.Companion
            com.bytedance.ies.ezlist.paging.EzPagingResult$Error r0 = r0.error(r4)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.kiwi.viewpager.internal.EzPagingSourceWrapper.refresh(X.0XH1, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
