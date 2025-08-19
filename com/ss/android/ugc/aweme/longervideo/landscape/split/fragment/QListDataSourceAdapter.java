package com.ss.android.ugc.aweme.longervideo.landscape.split.fragment;

import com.bytedance.ies.ezlist.paging.EzPagingSource;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.viewpager.AsyncQListDataSource;
import com.ss.android.ugc.aweme.kiwi.viewpager.QListDataSource;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class QListDataSourceAdapter<Key> implements QListDataSource {
    public final EzPagingSource<Key, ? extends QModel> LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;

    @DebugMetadata(c = "com.ss.android.ugc.aweme.longervideo.landscape.split.fragment.QListDataSourceAdapter", f = "IPanelDataFragment.kt", i = {0}, l = {73}, m = "loadLatest", n = {"this"}, s = {"L$0"})
    /* renamed from: com.ss.android.ugc.aweme.longervideo.landscape.split.fragment.QListDataSourceAdapter$loadLatest$1, reason: invalid class name */
    public static final class AnonymousClass1 extends ContinuationImpl {
        public Object L$0;
        public int label;
        public /* synthetic */ Object result;
        public final /* synthetic */ QListDataSourceAdapter<Key> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(QListDataSourceAdapter<Key> qListDataSourceAdapter, Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
            this.this$0 = qListDataSourceAdapter;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.loadLatest(this);
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.longervideo.landscape.split.fragment.QListDataSourceAdapter", f = "IPanelDataFragment.kt", i = {0}, l = {84}, m = "loadMore", n = {"this"}, s = {"L$0"})
    /* renamed from: com.ss.android.ugc.aweme.longervideo.landscape.split.fragment.QListDataSourceAdapter$loadMore$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2432221 extends ContinuationImpl {
        public Object L$0;
        public int label;
        public /* synthetic */ Object result;
        public final /* synthetic */ QListDataSourceAdapter<Key> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2432221(QListDataSourceAdapter<Key> qListDataSourceAdapter, Continuation<? super C2432221> continuation) {
            super(continuation);
            this.this$0 = qListDataSourceAdapter;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.loadMore(this);
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.longervideo.landscape.split.fragment.QListDataSourceAdapter", f = "IPanelDataFragment.kt", i = {0}, l = {61}, m = "refresh", n = {"this"}, s = {"L$0"})
    /* renamed from: com.ss.android.ugc.aweme.longervideo.landscape.split.fragment.QListDataSourceAdapter$refresh$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2432231 extends ContinuationImpl {
        public Object L$0;
        public int label;
        public /* synthetic */ Object result;
        public final /* synthetic */ QListDataSourceAdapter<Key> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2432231(QListDataSourceAdapter<Key> qListDataSourceAdapter, Continuation<? super C2432231> continuation) {
            super(continuation);
            this.this$0 = qListDataSourceAdapter;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.refresh(this);
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.viewpager.QListDataSource
    public final AsyncQListDataSource getAsyncQListDataSource() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.viewpager.QListDataSource
    public final boolean hasMore() {
        return this.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.viewpager.QListDataSource
    public final boolean hasPre() {
        return this.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.viewpager.QListDataSource
    public final Object getKey() {
        return this.LIZ.getKey();
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x005a  */
    @Override // com.ss.android.ugc.aweme.kiwi.viewpager.QListDataSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object loadLatest(kotlin.coroutines.Continuation<? super java.util.List<? extends com.ss.android.ugc.aweme.kiwi.model.QModel>> r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof com.ss.android.ugc.aweme.longervideo.landscape.split.fragment.QListDataSourceAdapter.AnonymousClass1
            if (r0 == 0) goto L5a
            r6 = r8
            com.ss.android.ugc.aweme.longervideo.landscape.split.fragment.QListDataSourceAdapter$loadLatest$1 r6 = (com.ss.android.ugc.aweme.longervideo.landscape.split.fragment.QListDataSourceAdapter.AnonymousClass1) r6
            int r2 = r6.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L5a
            int r2 = r2 - r1
            r6.label = r2
        L12:
            java.lang.Object r2 = r6.result
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            r4 = 0
            r3 = 1
            if (r0 == 0) goto L41
            if (r0 != r3) goto L60
            java.lang.Object r1 = r6.L$0
            com.ss.android.ugc.aweme.longervideo.landscape.split.fragment.QListDataSourceAdapter r1 = (com.ss.android.ugc.aweme.longervideo.landscape.split.fragment.QListDataSourceAdapter) r1
            kotlin.ResultKt.throwOnFailure(r2)
        L27:
            com.bytedance.ies.ezlist.paging.EzPagingResult r2 = (com.bytedance.ies.ezlist.paging.EzPagingResult) r2
            r2.getClass()
            boolean r0 = r2 instanceof com.bytedance.ies.ezlist.paging.EzPagingResult.Success
            if (r0 == 0) goto L40
            java.lang.String r0 = "null cannot be cast to non-null type com.bytedance.ies.ezlist.paging.EzPagingResult.Success<Key of com.ss.android.ugc.aweme.longervideo.landscape.split.fragment.QListDataSourceAdapter, out com.ss.android.ugc.aweme.kiwi.model.QModel>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r0)
            com.bytedance.ies.ezlist.paging.EzPagingResult$Success r2 = (com.bytedance.ies.ezlist.paging.EzPagingResult.Success) r2
            Key r0 = r2.LIZ
            if (r0 != 0) goto L3c
            r3 = 0
        L3c:
            r1.LIZIZ = r3
            java.util.List<Value> r4 = r2.LIZJ
        L40:
            return r4
        L41:
            kotlin.ResultKt.throwOnFailure(r2)
            com.bytedance.ies.ezlist.paging.EzPagingSource<Key, ? extends com.ss.android.ugc.aweme.kiwi.model.QModel> r2 = r7.LIZ
            X.0XH1 r1 = new X.0XH1
            r0 = 8
            r1.<init>(r0, r4)
            r6.L$0 = r7
            r6.label = r3
            java.lang.Object r2 = r2.loadLatest(r1, r6)
            if (r2 != r5) goto L58
            return r5
        L58:
            r1 = r7
            goto L27
        L5a:
            com.ss.android.ugc.aweme.longervideo.landscape.split.fragment.QListDataSourceAdapter$loadLatest$1 r6 = new com.ss.android.ugc.aweme.longervideo.landscape.split.fragment.QListDataSourceAdapter$loadLatest$1
            r6.<init>(r7, r8)
            goto L12
        L60:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.longervideo.landscape.split.fragment.QListDataSourceAdapter.loadLatest(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x005a  */
    @Override // com.ss.android.ugc.aweme.kiwi.viewpager.QListDataSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object loadMore(kotlin.coroutines.Continuation<? super java.util.List<? extends com.ss.android.ugc.aweme.kiwi.model.QModel>> r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof com.ss.android.ugc.aweme.longervideo.landscape.split.fragment.QListDataSourceAdapter.C2432221
            if (r0 == 0) goto L5a
            r6 = r8
            com.ss.android.ugc.aweme.longervideo.landscape.split.fragment.QListDataSourceAdapter$loadMore$1 r6 = (com.ss.android.ugc.aweme.longervideo.landscape.split.fragment.QListDataSourceAdapter.C2432221) r6
            int r2 = r6.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L5a
            int r2 = r2 - r1
            r6.label = r2
        L12:
            java.lang.Object r2 = r6.result
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            r4 = 0
            r3 = 1
            if (r0 == 0) goto L41
            if (r0 != r3) goto L60
            java.lang.Object r1 = r6.L$0
            com.ss.android.ugc.aweme.longervideo.landscape.split.fragment.QListDataSourceAdapter r1 = (com.ss.android.ugc.aweme.longervideo.landscape.split.fragment.QListDataSourceAdapter) r1
            kotlin.ResultKt.throwOnFailure(r2)
        L27:
            com.bytedance.ies.ezlist.paging.EzPagingResult r2 = (com.bytedance.ies.ezlist.paging.EzPagingResult) r2
            r2.getClass()
            boolean r0 = r2 instanceof com.bytedance.ies.ezlist.paging.EzPagingResult.Success
            if (r0 == 0) goto L40
            java.lang.String r0 = "null cannot be cast to non-null type com.bytedance.ies.ezlist.paging.EzPagingResult.Success<Key of com.ss.android.ugc.aweme.longervideo.landscape.split.fragment.QListDataSourceAdapter, out com.ss.android.ugc.aweme.kiwi.model.QModel>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r0)
            com.bytedance.ies.ezlist.paging.EzPagingResult$Success r2 = (com.bytedance.ies.ezlist.paging.EzPagingResult.Success) r2
            Key r0 = r2.LIZIZ
            if (r0 != 0) goto L3c
            r3 = 0
        L3c:
            r1.LIZJ = r3
            java.util.List<Value> r4 = r2.LIZJ
        L40:
            return r4
        L41:
            kotlin.ResultKt.throwOnFailure(r2)
            com.bytedance.ies.ezlist.paging.EzPagingSource<Key, ? extends com.ss.android.ugc.aweme.kiwi.model.QModel> r2 = r7.LIZ
            X.0XH1 r1 = new X.0XH1
            r0 = 8
            r1.<init>(r0, r4)
            r6.L$0 = r7
            r6.label = r3
            java.lang.Object r2 = r2.loadMore(r1, r6)
            if (r2 != r5) goto L58
            return r5
        L58:
            r1 = r7
            goto L27
        L5a:
            com.ss.android.ugc.aweme.longervideo.landscape.split.fragment.QListDataSourceAdapter$loadMore$1 r6 = new com.ss.android.ugc.aweme.longervideo.landscape.split.fragment.QListDataSourceAdapter$loadMore$1
            r6.<init>(r7, r8)
            goto L12
        L60:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.longervideo.landscape.split.fragment.QListDataSourceAdapter.loadMore(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0063  */
    @Override // com.ss.android.ugc.aweme.kiwi.viewpager.QListDataSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object refresh(kotlin.coroutines.Continuation<? super java.util.List<? extends com.ss.android.ugc.aweme.kiwi.model.QModel>> r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof com.ss.android.ugc.aweme.longervideo.landscape.split.fragment.QListDataSourceAdapter.C2432231
            if (r0 == 0) goto L63
            r6 = r8
            com.ss.android.ugc.aweme.longervideo.landscape.split.fragment.QListDataSourceAdapter$refresh$1 r6 = (com.ss.android.ugc.aweme.longervideo.landscape.split.fragment.QListDataSourceAdapter.C2432231) r6
            int r2 = r6.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L63
            int r2 = r2 - r1
            r6.label = r2
        L12:
            java.lang.Object r2 = r6.result
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            r4 = 0
            r3 = 1
            if (r0 == 0) goto L4a
            if (r0 != r3) goto L69
            java.lang.Object r1 = r6.L$0
            com.ss.android.ugc.aweme.longervideo.landscape.split.fragment.QListDataSourceAdapter r1 = (com.ss.android.ugc.aweme.longervideo.landscape.split.fragment.QListDataSourceAdapter) r1
            kotlin.ResultKt.throwOnFailure(r2)
        L27:
            com.bytedance.ies.ezlist.paging.EzPagingResult r2 = (com.bytedance.ies.ezlist.paging.EzPagingResult) r2
            r2.getClass()
            boolean r0 = r2 instanceof com.bytedance.ies.ezlist.paging.EzPagingResult.Success
            if (r0 == 0) goto L47
            java.lang.String r0 = "null cannot be cast to non-null type com.bytedance.ies.ezlist.paging.EzPagingResult.Success<Key of com.ss.android.ugc.aweme.longervideo.landscape.split.fragment.QListDataSourceAdapter, out com.ss.android.ugc.aweme.kiwi.model.QModel>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r0)
            com.bytedance.ies.ezlist.paging.EzPagingResult$Success r2 = (com.bytedance.ies.ezlist.paging.EzPagingResult.Success) r2
            Key r0 = r2.LIZIZ
            if (r0 == 0) goto L48
            r0 = 1
        L3c:
            r1.LIZJ = r0
            Key r0 = r2.LIZ
            if (r0 != 0) goto L43
            r3 = 0
        L43:
            r1.LIZIZ = r3
            java.util.List<Value> r4 = r2.LIZJ
        L47:
            return r4
        L48:
            r0 = 0
            goto L3c
        L4a:
            kotlin.ResultKt.throwOnFailure(r2)
            com.bytedance.ies.ezlist.paging.EzPagingSource<Key, ? extends com.ss.android.ugc.aweme.kiwi.model.QModel> r2 = r7.LIZ
            X.0XH1 r1 = new X.0XH1
            r0 = 8
            r1.<init>(r0, r4)
            r6.L$0 = r7
            r6.label = r3
            java.lang.Object r2 = r2.refresh(r1, r6)
            if (r2 != r5) goto L61
            return r5
        L61:
            r1 = r7
            goto L27
        L63:
            com.ss.android.ugc.aweme.longervideo.landscape.split.fragment.QListDataSourceAdapter$refresh$1 r6 = new com.ss.android.ugc.aweme.longervideo.landscape.split.fragment.QListDataSourceAdapter$refresh$1
            r6.<init>(r7, r8)
            goto L12
        L69:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.longervideo.landscape.split.fragment.QListDataSourceAdapter.refresh(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public QListDataSourceAdapter(EzPagingSource<Key, ? extends QModel> ezPagingSource, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(ezPagingSource, "ezPagingSource");
        this.LIZ = ezPagingSource;
        this.LIZIZ = z;
        this.LIZJ = z2;
    }
}
