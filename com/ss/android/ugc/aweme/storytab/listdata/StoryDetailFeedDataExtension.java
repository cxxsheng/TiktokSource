package com.ss.android.ugc.aweme.storytab.listdata;

import X.C1002950c66;
import X.C2253271D1e;
import androidx.core.view.MotionEventCompat;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.storytab.data.Story24FeedListResp;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS854S0100000_23;

/* loaded from: classes17.dex */
public final class StoryDetailFeedDataExtension extends CommonDataExtension<FeedParam, C1002950c66> {
    public final Lazy source$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 436));

    @DebugMetadata(c = "com.ss.android.ugc.aweme.storytab.listdata.StoryDetailFeedDataExtension", f = "StoryDetailFeedDataExtension.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_6}, m = "doLoadMore", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.storytab.listdata.StoryDetailFeedDataExtension$doLoadMore$1, reason: invalid class name */
    public static final class AnonymousClass1 extends ContinuationImpl {
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return StoryDetailFeedDataExtension.this.doLoadMore(this);
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.storytab.listdata.StoryDetailFeedDataExtension", f = "StoryDetailFeedDataExtension.kt", i = {}, l = {31}, m = "doRefresh", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.storytab.listdata.StoryDetailFeedDataExtension$doRefresh$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2433991 extends ContinuationImpl {
        public int label;
        public /* synthetic */ Object result;

        public C2433991(Continuation<? super C2433991> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return StoryDetailFeedDataExtension.this.doRefresh(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public List<Aweme> rebuildData(List<? extends Aweme> list) {
        return list;
    }

    private final StoryFeedPageLoader getSource() {
        return (StoryFeedPageLoader) this.source$delegate.getValue();
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean hasLatest() {
        getSource().getClass();
        return false;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean hasMore() {
        Story24FeedListResp story24FeedListResp = getSource().LIZLLL;
        if (story24FeedListResp != null) {
            return story24FeedListResp.getHasMore();
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public List<Aweme> initData() {
        String strJoinToString$default;
        List<Aweme> list;
        C1002950c66 injectData = getInjectData();
        if (injectData != null && (list = injectData.LIZ) != null) {
            strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(list, null, null, null, 0, null, AFLambdaS356S0000000_4.get$arr$(585), 31, null);
        } else {
            strJoinToString$default = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StoryDetailFeedDataExtension initData:");
        sb.append(strJoinToString$default);
        sb.append(' ');
        C2253271D1e.LIZLLL(StringBuilderCache.release(sb));
        C1002950c66 injectData2 = getInjectData();
        if (injectData2 == null) {
            return null;
        }
        return injectData2.LIZ;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x004c  */
    @Override // com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object doLoadMore(kotlin.coroutines.Continuation<? super java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme>> r6) throws java.lang.Throwable {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.ss.android.ugc.aweme.storytab.listdata.StoryDetailFeedDataExtension.AnonymousClass1
            if (r0 == 0) goto L4c
            r4 = r6
            com.ss.android.ugc.aweme.storytab.listdata.StoryDetailFeedDataExtension$doLoadMore$1 r4 = (com.ss.android.ugc.aweme.storytab.listdata.StoryDetailFeedDataExtension.AnonymousClass1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L4c
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r3 = r4.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r1 = 1
            if (r0 == 0) goto L3c
            if (r0 != r1) goto L68
            kotlin.ResultKt.throwOnFailure(r3)
            kotlin.Result r3 = (kotlin.Result) r3
            java.lang.Object r1 = r3.m1875unboximpl()
        L28:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
            if (r0 == 0) goto L52
            java.lang.Throwable r1 = kotlin.Result.m1869exceptionOrNullimpl(r1)
            if (r1 != 0) goto L3b
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            java.lang.String r0 = "error, not reach here"
            r1.<init>(r0)
        L3b:
            throw r1
        L3c:
            kotlin.ResultKt.throwOnFailure(r3)
            com.ss.android.ugc.aweme.storytab.listdata.StoryFeedPageLoader r0 = r5.getSource()
            r4.label = r1
            java.lang.Object r1 = r0.LIZIZ(r1, r4)
            if (r1 != r2) goto L28
            return r2
        L4c:
            com.ss.android.ugc.aweme.storytab.listdata.StoryDetailFeedDataExtension$doLoadMore$1 r4 = new com.ss.android.ugc.aweme.storytab.listdata.StoryDetailFeedDataExtension$doLoadMore$1
            r4.<init>(r6)
            goto L12
        L52:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
            if (r0 == 0) goto L59
            r1 = 0
        L59:
            com.ss.android.ugc.aweme.storytab.data.Story24FeedListResp r1 = (com.ss.android.ugc.aweme.storytab.data.Story24FeedListResp) r1
            if (r1 == 0) goto L63
            java.util.List r0 = r1.getAwemeList()
            if (r0 != 0) goto L67
        L63:
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
        L67:
            return r0
        L68:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.storytab.listdata.StoryDetailFeedDataExtension.doLoadMore(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x004c  */
    @Override // com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object doRefresh(kotlin.coroutines.Continuation<? super java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme>> r6) throws java.lang.Throwable {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.ss.android.ugc.aweme.storytab.listdata.StoryDetailFeedDataExtension.C2433991
            if (r0 == 0) goto L4c
            r4 = r6
            com.ss.android.ugc.aweme.storytab.listdata.StoryDetailFeedDataExtension$doRefresh$1 r4 = (com.ss.android.ugc.aweme.storytab.listdata.StoryDetailFeedDataExtension.C2433991) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L4c
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r3 = r4.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r1 = 1
            if (r0 == 0) goto L3c
            if (r0 != r1) goto L68
            kotlin.ResultKt.throwOnFailure(r3)
            kotlin.Result r3 = (kotlin.Result) r3
            java.lang.Object r1 = r3.m1875unboximpl()
        L28:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
            if (r0 == 0) goto L52
            java.lang.Throwable r1 = kotlin.Result.m1869exceptionOrNullimpl(r1)
            if (r1 != 0) goto L3b
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            java.lang.String r0 = "error, not reach here"
            r1.<init>(r0)
        L3b:
            throw r1
        L3c:
            kotlin.ResultKt.throwOnFailure(r3)
            com.ss.android.ugc.aweme.storytab.listdata.StoryFeedPageLoader r0 = r5.getSource()
            r4.label = r1
            java.lang.Object r1 = r0.LJ(r1, r4)
            if (r1 != r2) goto L28
            return r2
        L4c:
            com.ss.android.ugc.aweme.storytab.listdata.StoryDetailFeedDataExtension$doRefresh$1 r4 = new com.ss.android.ugc.aweme.storytab.listdata.StoryDetailFeedDataExtension$doRefresh$1
            r4.<init>(r6)
            goto L12
        L52:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
            if (r0 == 0) goto L59
            r1 = 0
        L59:
            com.ss.android.ugc.aweme.storytab.data.Story24FeedListResp r1 = (com.ss.android.ugc.aweme.storytab.data.Story24FeedListResp) r1
            if (r1 == 0) goto L63
            java.util.List r0 = r1.getAwemeList()
            if (r0 != 0) goto L67
        L63:
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
        L67:
            return r0
        L68:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.storytab.listdata.StoryDetailFeedDataExtension.doRefresh(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
