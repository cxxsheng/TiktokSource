package com.ss.android.ugc.aweme.longervideo.landscape.split.fragment;

import X.InterfaceC849330XDk;
import com.bytedance.ies.ezlist.paging.EzPagingSource;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.viewpager.QListDataSource;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class EzPagingSourceAdapter implements EzPagingSource<Integer, QModel> {
    public final QListDataSource a;

    @DebugMetadata(c = "com.ss.android.ugc.aweme.longervideo.landscape.split.fragment.EzPagingSourceAdapter", f = "IPanelDataFragment.kt", i = {0}, l = {112}, m = "loadLatest", n = {"this"}, s = {"L$0"})
    /* renamed from: com.ss.android.ugc.aweme.longervideo.landscape.split.fragment.EzPagingSourceAdapter$loadLatest$1, reason: invalid class name */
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
            return EzPagingSourceAdapter.this.loadLatest(null, this);
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.longervideo.landscape.split.fragment.EzPagingSourceAdapter", f = "IPanelDataFragment.kt", i = {0}, l = {120}, m = "loadMore", n = {"this"}, s = {"L$0"})
    /* renamed from: com.ss.android.ugc.aweme.longervideo.landscape.split.fragment.EzPagingSourceAdapter$loadMore$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2432201 extends ContinuationImpl {
        public Object L$0;
        public int label;
        public /* synthetic */ Object result;

        public C2432201(Continuation<? super C2432201> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return EzPagingSourceAdapter.this.loadMore(null, this);
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.longervideo.landscape.split.fragment.EzPagingSourceAdapter", f = "IPanelDataFragment.kt", i = {0}, l = {128}, m = "refresh", n = {"this"}, s = {"L$0"})
    /* renamed from: com.ss.android.ugc.aweme.longervideo.landscape.split.fragment.EzPagingSourceAdapter$refresh$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2432211 extends ContinuationImpl {
        public Object L$0;
        public int label;
        public /* synthetic */ Object result;

        public C2432211(Continuation<? super C2432211> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return EzPagingSourceAdapter.this.refresh(null, this);
        }
    }

    @Override // com.bytedance.ies.ezlist.paging.EzPagingSource
    public final Object getKey() {
        return EzPagingSource.DefaultImpls.getKey(this);
    }

    public EzPagingSourceAdapter(InterfaceC849330XDk qListDataSource) {
        Intrinsics.checkNotNullParameter(qListDataSource, "qListDataSource");
        this.a = qListDataSource;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x004a  */
    @Override // com.bytedance.ies.ezlist.paging.EzPagingSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object loadLatest(X.C0XH1<java.lang.Integer> r7, kotlin.coroutines.Continuation<? super com.bytedance.ies.ezlist.paging.EzPagingResult<java.lang.Integer, com.ss.android.ugc.aweme.kiwi.model.QModel>> r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.ss.android.ugc.aweme.longervideo.landscape.split.fragment.EzPagingSourceAdapter.AnonymousClass1
            if (r0 == 0) goto L4a
            r3 = r8
            com.ss.android.ugc.aweme.longervideo.landscape.split.fragment.EzPagingSourceAdapter$loadLatest$1 r3 = (com.ss.android.ugc.aweme.longervideo.landscape.split.fragment.EzPagingSourceAdapter.AnonymousClass1) r3
            int r2 = r3.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L4a
            int r2 = r2 - r1
            r3.label = r2
        L12:
            java.lang.Object r5 = r3.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r3.label
            r4 = 1
            if (r0 == 0) goto L38
            if (r0 != r4) goto L72
            java.lang.Object r3 = r3.L$0
            com.ss.android.ugc.aweme.longervideo.landscape.split.fragment.EzPagingSourceAdapter r3 = (com.ss.android.ugc.aweme.longervideo.landscape.split.fragment.EzPagingSourceAdapter) r3
            kotlin.ResultKt.throwOnFailure(r5)
        L26:
            java.util.List r5 = (java.util.List) r5
            if (r5 != 0) goto L50
            com.bytedance.ies.ezlist.paging.EzPagingResult$Companion r2 = com.bytedance.ies.ezlist.paging.EzPagingResult.Companion
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "loadLatest: list is null"
            r1.<init>(r0)
            com.bytedance.ies.ezlist.paging.EzPagingResult$Error r0 = r2.error(r1)
            return r0
        L38:
            kotlin.ResultKt.throwOnFailure(r5)
            com.ss.android.ugc.aweme.kiwi.viewpager.QListDataSource r0 = r6.a
            r3.L$0 = r6
            r3.label = r4
            java.lang.Object r5 = r0.loadLatest(r3)
            if (r5 != r1) goto L48
            return r1
        L48:
            r3 = r6
            goto L26
        L4a:
            com.ss.android.ugc.aweme.longervideo.landscape.split.fragment.EzPagingSourceAdapter$loadLatest$1 r3 = new com.ss.android.ugc.aweme.longervideo.landscape.split.fragment.EzPagingSourceAdapter$loadLatest$1
            r3.<init>(r8)
            goto L12
        L50:
            com.ss.android.ugc.aweme.kiwi.viewpager.QListDataSource r0 = r3.a
            boolean r0 = r0.hasPre()
            r2 = 0
            if (r0 == 0) goto L70
            java.lang.Integer r1 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r4)
        L5d:
            com.ss.android.ugc.aweme.kiwi.viewpager.QListDataSource r0 = r3.a
            boolean r0 = r0.hasMore()
            if (r0 == 0) goto L69
            java.lang.Integer r2 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r4)
        L69:
            com.bytedance.ies.ezlist.paging.EzPagingResult$Companion r0 = com.bytedance.ies.ezlist.paging.EzPagingResult.Companion
            com.bytedance.ies.ezlist.paging.EzPagingResult$Success r0 = r0.success(r1, r2, r5)
            return r0
        L70:
            r1 = r2
            goto L5d
        L72:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.longervideo.landscape.split.fragment.EzPagingSourceAdapter.loadLatest(X.0XH1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x004a  */
    @Override // com.bytedance.ies.ezlist.paging.EzPagingSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object loadMore(X.C0XH1<java.lang.Integer> r7, kotlin.coroutines.Continuation<? super com.bytedance.ies.ezlist.paging.EzPagingResult<java.lang.Integer, com.ss.android.ugc.aweme.kiwi.model.QModel>> r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.ss.android.ugc.aweme.longervideo.landscape.split.fragment.EzPagingSourceAdapter.C2432201
            if (r0 == 0) goto L4a
            r3 = r8
            com.ss.android.ugc.aweme.longervideo.landscape.split.fragment.EzPagingSourceAdapter$loadMore$1 r3 = (com.ss.android.ugc.aweme.longervideo.landscape.split.fragment.EzPagingSourceAdapter.C2432201) r3
            int r2 = r3.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L4a
            int r2 = r2 - r1
            r3.label = r2
        L12:
            java.lang.Object r5 = r3.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r3.label
            r4 = 1
            if (r0 == 0) goto L38
            if (r0 != r4) goto L72
            java.lang.Object r3 = r3.L$0
            com.ss.android.ugc.aweme.longervideo.landscape.split.fragment.EzPagingSourceAdapter r3 = (com.ss.android.ugc.aweme.longervideo.landscape.split.fragment.EzPagingSourceAdapter) r3
            kotlin.ResultKt.throwOnFailure(r5)
        L26:
            java.util.List r5 = (java.util.List) r5
            if (r5 != 0) goto L50
            com.bytedance.ies.ezlist.paging.EzPagingResult$Companion r2 = com.bytedance.ies.ezlist.paging.EzPagingResult.Companion
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "loadMore: list is null"
            r1.<init>(r0)
            com.bytedance.ies.ezlist.paging.EzPagingResult$Error r0 = r2.error(r1)
            return r0
        L38:
            kotlin.ResultKt.throwOnFailure(r5)
            com.ss.android.ugc.aweme.kiwi.viewpager.QListDataSource r0 = r6.a
            r3.L$0 = r6
            r3.label = r4
            java.lang.Object r5 = r0.loadMore(r3)
            if (r5 != r1) goto L48
            return r1
        L48:
            r3 = r6
            goto L26
        L4a:
            com.ss.android.ugc.aweme.longervideo.landscape.split.fragment.EzPagingSourceAdapter$loadMore$1 r3 = new com.ss.android.ugc.aweme.longervideo.landscape.split.fragment.EzPagingSourceAdapter$loadMore$1
            r3.<init>(r8)
            goto L12
        L50:
            com.ss.android.ugc.aweme.kiwi.viewpager.QListDataSource r0 = r3.a
            boolean r0 = r0.hasPre()
            r2 = 0
            if (r0 == 0) goto L70
            java.lang.Integer r1 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r4)
        L5d:
            com.ss.android.ugc.aweme.kiwi.viewpager.QListDataSource r0 = r3.a
            boolean r0 = r0.hasMore()
            if (r0 == 0) goto L69
            java.lang.Integer r2 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r4)
        L69:
            com.bytedance.ies.ezlist.paging.EzPagingResult$Companion r0 = com.bytedance.ies.ezlist.paging.EzPagingResult.Companion
            com.bytedance.ies.ezlist.paging.EzPagingResult$Success r0 = r0.success(r1, r2, r5)
            return r0
        L70:
            r1 = r2
            goto L5d
        L72:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.longervideo.landscape.split.fragment.EzPagingSourceAdapter.loadMore(X.0XH1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x004a  */
    @Override // com.bytedance.ies.ezlist.paging.EzPagingSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object refresh(X.C0XH1<java.lang.Integer> r7, kotlin.coroutines.Continuation<? super com.bytedance.ies.ezlist.paging.EzPagingResult<java.lang.Integer, com.ss.android.ugc.aweme.kiwi.model.QModel>> r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.ss.android.ugc.aweme.longervideo.landscape.split.fragment.EzPagingSourceAdapter.C2432211
            if (r0 == 0) goto L4a
            r3 = r8
            com.ss.android.ugc.aweme.longervideo.landscape.split.fragment.EzPagingSourceAdapter$refresh$1 r3 = (com.ss.android.ugc.aweme.longervideo.landscape.split.fragment.EzPagingSourceAdapter.C2432211) r3
            int r2 = r3.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L4a
            int r2 = r2 - r1
            r3.label = r2
        L12:
            java.lang.Object r5 = r3.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r3.label
            r4 = 1
            if (r0 == 0) goto L38
            if (r0 != r4) goto L72
            java.lang.Object r3 = r3.L$0
            com.ss.android.ugc.aweme.longervideo.landscape.split.fragment.EzPagingSourceAdapter r3 = (com.ss.android.ugc.aweme.longervideo.landscape.split.fragment.EzPagingSourceAdapter) r3
            kotlin.ResultKt.throwOnFailure(r5)
        L26:
            java.util.List r5 = (java.util.List) r5
            if (r5 != 0) goto L50
            com.bytedance.ies.ezlist.paging.EzPagingResult$Companion r2 = com.bytedance.ies.ezlist.paging.EzPagingResult.Companion
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "refresh: list is null"
            r1.<init>(r0)
            com.bytedance.ies.ezlist.paging.EzPagingResult$Error r0 = r2.error(r1)
            return r0
        L38:
            kotlin.ResultKt.throwOnFailure(r5)
            com.ss.android.ugc.aweme.kiwi.viewpager.QListDataSource r0 = r6.a
            r3.L$0 = r6
            r3.label = r4
            java.lang.Object r5 = r0.refresh(r3)
            if (r5 != r1) goto L48
            return r1
        L48:
            r3 = r6
            goto L26
        L4a:
            com.ss.android.ugc.aweme.longervideo.landscape.split.fragment.EzPagingSourceAdapter$refresh$1 r3 = new com.ss.android.ugc.aweme.longervideo.landscape.split.fragment.EzPagingSourceAdapter$refresh$1
            r3.<init>(r8)
            goto L12
        L50:
            com.ss.android.ugc.aweme.kiwi.viewpager.QListDataSource r0 = r3.a
            boolean r0 = r0.hasPre()
            r2 = 0
            if (r0 == 0) goto L70
            java.lang.Integer r1 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r4)
        L5d:
            com.ss.android.ugc.aweme.kiwi.viewpager.QListDataSource r0 = r3.a
            boolean r0 = r0.hasMore()
            if (r0 == 0) goto L69
            java.lang.Integer r2 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r4)
        L69:
            com.bytedance.ies.ezlist.paging.EzPagingResult$Companion r0 = com.bytedance.ies.ezlist.paging.EzPagingResult.Companion
            com.bytedance.ies.ezlist.paging.EzPagingResult$Success r0 = r0.success(r1, r2, r5)
            return r0
        L70:
            r1 = r2
            goto L5d
        L72:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.longervideo.landscape.split.fragment.EzPagingSourceAdapter.refresh(X.0XH1, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
