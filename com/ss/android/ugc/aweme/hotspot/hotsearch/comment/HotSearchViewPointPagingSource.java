package com.ss.android.ugc.aweme.hotspot.hotsearch.comment;

import X.C0XH1;
import androidx.core.view.MotionEventCompat;
import com.bytedance.ies.ezlist.paging.EzPagingResult;
import com.bytedance.ies.ezlist.paging.EzPagingSource;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.hotspot.hotflow.data.model.HotViewPointItem;
import com.ss.android.ugc.aweme.hotspot.hotsearch.comment.intent.HotSearchCommentParam;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class HotSearchViewPointPagingSource implements EzPagingSource<Long, HotViewPointItem> {
    public final HotSearchViewPointViewModel a;

    @DebugMetadata(c = "com.ss.android.ugc.aweme.hotspot.hotsearch.comment.HotSearchViewPointPagingSource", f = "HotSearchViewPointViewModel.kt", i = {0}, l = {71}, m = "loadMore", n = {"this"}, s = {"L$0"})
    /* renamed from: com.ss.android.ugc.aweme.hotspot.hotsearch.comment.HotSearchViewPointPagingSource$loadMore$1, reason: invalid class name */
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
            return HotSearchViewPointPagingSource.this.loadMore(null, this);
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.hotspot.hotsearch.comment.HotSearchViewPointPagingSource", f = "HotSearchViewPointViewModel.kt", i = {0, 0}, l = {MotionEventCompat.AXIS_GENERIC_15}, m = "refresh", n = {"this", "cursor"}, s = {"L$0", "J$0"})
    /* renamed from: com.ss.android.ugc.aweme.hotspot.hotsearch.comment.HotSearchViewPointPagingSource$refresh$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2431361 extends ContinuationImpl {
        public long J$0;
        public Object L$0;
        public int label;
        public /* synthetic */ Object result;

        public C2431361(Continuation<? super C2431361> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HotSearchViewPointPagingSource.this.refresh(null, this);
        }
    }

    @Override // com.bytedance.ies.ezlist.paging.EzPagingSource
    public final Object getKey() {
        return EzPagingSource.DefaultImpls.getKey(this);
    }

    public HotSearchViewPointPagingSource(HotSearchViewPointViewModel vm) {
        Intrinsics.checkNotNullParameter(vm, "vm");
        this.a = vm;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Iterable, java.util.List<com.ss.android.ugc.aweme.hotspot.hotflow.data.model.HotViewPointItem>] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.ArrayList] */
    public final List<HotViewPointItem> LIZ(ArrayList<HotViewPointItem> arrayList) {
        String previousPage;
        int i;
        ?? EmptyList;
        HotSearchCommentParam hotSearchCommentParam = this.a.h;
        if (hotSearchCommentParam != null) {
            previousPage = hotSearchCommentParam.getPreviousPage();
        } else {
            previousPage = null;
        }
        if (Intrinsics.areEqual(previousPage, "search_discussion_tab")) {
            i = 1;
        } else {
            i = 2;
        }
        if (arrayList != null) {
            EmptyList = new ArrayList();
            Iterator<HotViewPointItem> it = arrayList.iterator();
            while (it.hasNext()) {
                HotViewPointItem next = it.next();
                ArrayList<Comment> comments = next.getComments();
                if (comments != null && comments.size() >= i) {
                    EmptyList.add(next);
                }
            }
        } else {
            EmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        Iterator it2 = EmptyList.iterator();
        while (it2.hasNext()) {
            ((HotViewPointItem) it2.next()).setCardType(0);
        }
        return EmptyList;
    }

    @Override // com.bytedance.ies.ezlist.paging.EzPagingSource
    public final Object loadLatest(C0XH1<Long> c0xh1, Continuation<? super EzPagingResult<Long, HotViewPointItem>> continuation) {
        EzPagingResult.Companion.getClass();
        return EzPagingResult.Companion.LIZ();
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00a6  */
    @Override // com.bytedance.ies.ezlist.paging.EzPagingSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object loadMore(X.C0XH1<java.lang.Long> r12, kotlin.coroutines.Continuation<? super com.bytedance.ies.ezlist.paging.EzPagingResult<java.lang.Long, com.ss.android.ugc.aweme.hotspot.hotflow.data.model.HotViewPointItem>> r13) {
        /*
            r11 = this;
            boolean r0 = r13 instanceof com.ss.android.ugc.aweme.hotspot.hotsearch.comment.HotSearchViewPointPagingSource.AnonymousClass1
            if (r0 == 0) goto La6
            r10 = r13
            com.ss.android.ugc.aweme.hotspot.hotsearch.comment.HotSearchViewPointPagingSource$loadMore$1 r10 = (com.ss.android.ugc.aweme.hotspot.hotsearch.comment.HotSearchViewPointPagingSource.AnonymousClass1) r10
            int r2 = r10.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto La6
            int r2 = r2 - r1
            r10.label = r2
        L12:
            java.lang.Object r4 = r10.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r10.label
            r3 = 1
            if (r0 == 0) goto L65
            if (r0 != r3) goto Ld4
            java.lang.Object r3 = r10.L$0
            com.ss.android.ugc.aweme.hotspot.hotsearch.comment.HotSearchViewPointPagingSource r3 = (com.ss.android.ugc.aweme.hotspot.hotsearch.comment.HotSearchViewPointPagingSource) r3
            kotlin.ResultKt.throwOnFailure(r4)
        L26:
            com.ss.android.ugc.aweme.hotspot.hotflow.data.model.HotFlowListStruct r4 = (com.ss.android.ugc.aweme.hotspot.hotflow.data.model.HotFlowListStruct) r4
            java.lang.Integer r0 = r4.getStatusCode()
            if (r0 == 0) goto Lc0
            int r0 = r0.intValue()
            if (r0 != 0) goto Lc0
            java.util.ArrayList r0 = r4.getViewpointList()
            r2 = 0
            if (r0 == 0) goto Lad
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto Lad
            java.lang.Boolean r1 = r4.getHasMore()
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r2)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto Lad
            com.bytedance.ies.ezlist.paging.EzPagingResult$Companion r2 = com.bytedance.ies.ezlist.paging.EzPagingResult.Companion
            java.lang.Long r1 = r4.getCursor()
            java.util.ArrayList r0 = r4.getViewpointList()
            java.util.List r0 = r3.LIZ(r0)
            r2.getClass()
            com.bytedance.ies.ezlist.paging.EzPagingResult$Success r0 = com.bytedance.ies.ezlist.paging.EzPagingResult.Companion.LIZIZ(r1, r0)
            return r0
        L65:
            kotlin.ResultKt.throwOnFailure(r4)
            com.ss.android.ugc.aweme.hotspot.hotsearch.comment.HotSearchViewPointAPI$Companion r2 = com.ss.android.ugc.aweme.hotspot.hotsearch.comment.HotSearchViewPointAPI.LIZ
            com.ss.android.ugc.aweme.hotspot.hotsearch.comment.HotSearchViewPointViewModel r0 = r11.a
            java.lang.String r4 = r0.d
            java.util.HashMap<java.lang.String, java.lang.String> r5 = r0.e
            Key r0 = r12.LIZIZ
            java.lang.Long r0 = (java.lang.Long) r0
            if (r0 == 0) goto La1
            long r6 = r0.longValue()
        L7a:
            com.ss.android.ugc.aweme.hotspot.hotsearch.comment.HotSearchViewPointViewModel r0 = r11.a
            java.lang.String r8 = r0.f
            kotlin.Lazy r0 = r0.g
            java.lang.Object r9 = r0.getValue()
            java.lang.String r9 = (java.lang.String) r9
            r10.L$0 = r11
            r10.label = r3
            r2.getClass()
            kotlin.Lazy<com.ss.android.ugc.aweme.hotspot.hotsearch.comment.HotSearchViewPointAPI> r0 = com.ss.android.ugc.aweme.hotspot.hotsearch.comment.HotSearchViewPointAPI.Companion.LIZIZ
            java.lang.Object r3 = r0.getValue()
            java.lang.String r0 = "getValue(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
            com.ss.android.ugc.aweme.hotspot.hotsearch.comment.HotSearchViewPointAPI r3 = (com.ss.android.ugc.aweme.hotspot.hotsearch.comment.HotSearchViewPointAPI) r3
            java.lang.Object r4 = r3.getHotViewPointApi(r4, r5, r6, r8, r9, r10)
            if (r4 != r1) goto La4
            return r1
        La1:
            r6 = 0
            goto L7a
        La4:
            r3 = r11
            goto L26
        La6:
            com.ss.android.ugc.aweme.hotspot.hotsearch.comment.HotSearchViewPointPagingSource$loadMore$1 r10 = new com.ss.android.ugc.aweme.hotspot.hotsearch.comment.HotSearchViewPointPagingSource$loadMore$1
            r10.<init>(r13)
            goto L12
        Lad:
            com.bytedance.ies.ezlist.paging.EzPagingResult$Companion r2 = com.bytedance.ies.ezlist.paging.EzPagingResult.Companion
            java.util.ArrayList r0 = r4.getViewpointList()
            java.util.List r1 = r3.LIZ(r0)
            r2.getClass()
            r0 = 0
            com.bytedance.ies.ezlist.paging.EzPagingResult$Success r0 = com.bytedance.ies.ezlist.paging.EzPagingResult.Companion.LIZIZ(r0, r1)
            return r0
        Lc0:
            com.bytedance.ies.ezlist.paging.EzPagingResult$Companion r2 = com.bytedance.ies.ezlist.paging.EzPagingResult.Companion
            com.ss.android.ugc.aweme.hotspot.hotsearch.comment.CustomErrorException r1 = new com.ss.android.ugc.aweme.hotspot.hotsearch.comment.CustomErrorException
            java.lang.String r0 = r4.getStatusMsg()
            if (r0 != 0) goto Lcc
            java.lang.String r0 = ""
        Lcc:
            r1.<init>(r0)
            com.bytedance.ies.ezlist.paging.EzPagingResult$Error r0 = r2.error(r1)
            return r0
        Ld4:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.hotspot.hotsearch.comment.HotSearchViewPointPagingSource.loadMore(X.0XH1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00b1  */
    @Override // com.bytedance.ies.ezlist.paging.EzPagingSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object refresh(X.C0XH1<java.lang.Long> r13, kotlin.coroutines.Continuation<? super com.bytedance.ies.ezlist.paging.EzPagingResult<java.lang.Long, com.ss.android.ugc.aweme.hotspot.hotflow.data.model.HotViewPointItem>> r14) {
        /*
            r12 = this;
            boolean r0 = r14 instanceof com.ss.android.ugc.aweme.hotspot.hotsearch.comment.HotSearchViewPointPagingSource.C2431361
            if (r0 == 0) goto Lb1
            r11 = r14
            com.ss.android.ugc.aweme.hotspot.hotsearch.comment.HotSearchViewPointPagingSource$refresh$1 r11 = (com.ss.android.ugc.aweme.hotspot.hotsearch.comment.HotSearchViewPointPagingSource.C2431361) r11
            int r2 = r11.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto Lb1
            int r2 = r2 - r1
            r11.label = r2
        L12:
            java.lang.Object r5 = r11.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r11.label
            r1 = 1
            if (r0 == 0) goto L6f
            if (r0 != r1) goto Ld6
            long r7 = r11.J$0
            java.lang.Object r6 = r11.L$0
            com.ss.android.ugc.aweme.hotspot.hotsearch.comment.HotSearchViewPointPagingSource r6 = (com.ss.android.ugc.aweme.hotspot.hotsearch.comment.HotSearchViewPointPagingSource) r6
            kotlin.ResultKt.throwOnFailure(r5)
        L28:
            com.ss.android.ugc.aweme.hotspot.hotflow.data.model.HotFlowListStruct r5 = (com.ss.android.ugc.aweme.hotspot.hotflow.data.model.HotFlowListStruct) r5
            java.lang.Integer r0 = r5.getStatusCode()
            if (r0 == 0) goto Lc2
            int r0 = r0.intValue()
            if (r0 != 0) goto Lc2
            java.util.ArrayList r0 = r5.getViewpointList()
            if (r0 == 0) goto Lb8
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto Lb8
            com.bytedance.ies.ezlist.paging.EzPagingResult$Companion r4 = com.bytedance.ies.ezlist.paging.EzPagingResult.Companion
            java.lang.Long r3 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r7)
            java.lang.Boolean r2 = r5.getHasMore()
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r1)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 == 0) goto L6d
            java.lang.Long r0 = r5.getCursor()
            if (r0 == 0) goto L6d
            java.lang.Long r1 = r5.getCursor()
        L60:
            java.util.ArrayList r0 = r5.getViewpointList()
            java.util.List r0 = r6.LIZ(r0)
            com.bytedance.ies.ezlist.paging.EzPagingResult$Success r0 = r4.success(r3, r1, r0)
            return r0
        L6d:
            r1 = 0
            goto L60
        L6f:
            kotlin.ResultKt.throwOnFailure(r5)
            Key r0 = r13.LIZIZ
            java.lang.Long r0 = (java.lang.Long) r0
            if (r0 == 0) goto Lab
            long r7 = r0.longValue()
        L7c:
            com.ss.android.ugc.aweme.hotspot.hotsearch.comment.HotSearchViewPointAPI$Companion r3 = com.ss.android.ugc.aweme.hotspot.hotsearch.comment.HotSearchViewPointAPI.LIZ
            com.ss.android.ugc.aweme.hotspot.hotsearch.comment.HotSearchViewPointViewModel r0 = r12.a
            java.lang.String r5 = r0.d
            java.util.HashMap<java.lang.String, java.lang.String> r6 = r0.e
            java.lang.String r9 = r0.f
            kotlin.Lazy r0 = r0.g
            java.lang.Object r10 = r0.getValue()
            java.lang.String r10 = (java.lang.String) r10
            r11.L$0 = r12
            r11.J$0 = r7
            r11.label = r1
            r3.getClass()
            kotlin.Lazy<com.ss.android.ugc.aweme.hotspot.hotsearch.comment.HotSearchViewPointAPI> r0 = com.ss.android.ugc.aweme.hotspot.hotsearch.comment.HotSearchViewPointAPI.Companion.LIZIZ
            java.lang.Object r4 = r0.getValue()
            java.lang.String r0 = "getValue(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r0)
            com.ss.android.ugc.aweme.hotspot.hotsearch.comment.HotSearchViewPointAPI r4 = (com.ss.android.ugc.aweme.hotspot.hotsearch.comment.HotSearchViewPointAPI) r4
            java.lang.Object r5 = r4.getHotViewPointApi(r5, r6, r7, r9, r10, r11)
            if (r5 != r2) goto Lae
            return r2
        Lab:
            r7 = 0
            goto L7c
        Lae:
            r6 = r12
            goto L28
        Lb1:
            com.ss.android.ugc.aweme.hotspot.hotsearch.comment.HotSearchViewPointPagingSource$refresh$1 r11 = new com.ss.android.ugc.aweme.hotspot.hotsearch.comment.HotSearchViewPointPagingSource$refresh$1
            r11.<init>(r14)
            goto L12
        Lb8:
            com.bytedance.ies.ezlist.paging.EzPagingResult$Companion r0 = com.bytedance.ies.ezlist.paging.EzPagingResult.Companion
            r0.getClass()
            com.bytedance.ies.ezlist.paging.EzPagingResult$Success r0 = com.bytedance.ies.ezlist.paging.EzPagingResult.Companion.LIZ()
            return r0
        Lc2:
            com.bytedance.ies.ezlist.paging.EzPagingResult$Companion r2 = com.bytedance.ies.ezlist.paging.EzPagingResult.Companion
            com.ss.android.ugc.aweme.hotspot.hotsearch.comment.CustomErrorException r1 = new com.ss.android.ugc.aweme.hotspot.hotsearch.comment.CustomErrorException
            java.lang.String r0 = r5.getStatusMsg()
            if (r0 != 0) goto Lce
            java.lang.String r0 = ""
        Lce:
            r1.<init>(r0)
            com.bytedance.ies.ezlist.paging.EzPagingResult$Error r0 = r2.error(r1)
            return r0
        Ld6:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.hotspot.hotsearch.comment.HotSearchViewPointPagingSource.refresh(X.0XH1, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
