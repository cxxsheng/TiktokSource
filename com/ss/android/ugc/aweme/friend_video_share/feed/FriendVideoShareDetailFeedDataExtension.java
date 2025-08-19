package com.ss.android.ugc.aweme.friend_video_share.feed;

import com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* loaded from: classes19.dex */
public final class FriendVideoShareDetailFeedDataExtension extends CommonDataExtension<FriendVideoShareFeedParams, Object> {
    public final AtomicBoolean hasMoreFeed = new AtomicBoolean(true);

    @DebugMetadata(c = "com.ss.android.ugc.aweme.friend_video_share.feed.FriendVideoShareDetailFeedDataExtension", f = "FriendVideoShareDetailFeedDataExtension.kt", i = {0}, l = {70}, m = "getFeedListInner", n = {"this"}, s = {"L$0"})
    /* renamed from: com.ss.android.ugc.aweme.friend_video_share.feed.FriendVideoShareDetailFeedDataExtension$getFeedListInner$1, reason: invalid class name */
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
            return FriendVideoShareDetailFeedDataExtension.this.getFeedListInner(this);
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean hasLatest() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public List<Aweme> initData() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean hasMore() {
        return this.hasMoreFeed.get();
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension, com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean isLoadingMore() {
        return super.isLoadingMore();
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension, com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean isRefreshing() {
        return super.isRefreshing();
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension
    public Object doLoadMore(Continuation<? super List<? extends Aweme>> continuation) {
        return getFeedListInner(continuation);
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension
    public Object doRefresh(Continuation<? super List<? extends Aweme>> continuation) {
        return getFeedListInner(continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getFeedListInner(kotlin.coroutines.Continuation<? super java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme>> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.ss.android.ugc.aweme.friend_video_share.feed.FriendVideoShareDetailFeedDataExtension.AnonymousClass1
            if (r0 == 0) goto L5c
            r4 = r6
            com.ss.android.ugc.aweme.friend_video_share.feed.FriendVideoShareDetailFeedDataExtension$getFeedListInner$1 r4 = (com.ss.android.ugc.aweme.friend_video_share.feed.FriendVideoShareDetailFeedDataExtension.AnonymousClass1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L5c
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r3 = r4.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r1 = 1
            if (r0 == 0) goto L48
            if (r0 != r1) goto L6a
            java.lang.Object r0 = r4.L$0
            com.ss.android.ugc.aweme.friend_video_share.feed.FriendVideoShareDetailFeedDataExtension r0 = (com.ss.android.ugc.aweme.friend_video_share.feed.FriendVideoShareDetailFeedDataExtension) r0
            kotlin.ResultKt.throwOnFailure(r3)
        L26:
            com.ss.android.ugc.aweme.feed.model.FeedItemList r3 = (com.ss.android.ugc.aweme.feed.model.FeedItemList) r3
            java.util.concurrent.atomic.AtomicBoolean r1 = r0.hasMoreFeed
            boolean r0 = r3.isHasMore()
            r1.set(r0)
            java.util.List r0 = r3.getItems()
            if (r0 == 0) goto L62
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L62
            java.util.List r0 = r3.getItems()
            if (r0 != 0) goto L47
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
        L47:
            return r0
        L48:
            kotlin.ResultKt.throwOnFailure(r3)
            com.ss.android.ugc.aweme.friend_video_share.net.IFriendVideoShareFeedApi r0 = X.C1140350ffi.LIZ
            r4.L$0 = r5
            r4.label = r1
            com.ss.android.ugc.aweme.friend_video_share.net.IFriendVideoShareFeedApi r0 = X.C1140350ffi.LIZ
            java.lang.Object r3 = r0.getFeed(r4)
            if (r3 != r2) goto L5a
            return r2
        L5a:
            r0 = r5
            goto L26
        L5c:
            com.ss.android.ugc.aweme.friend_video_share.feed.FriendVideoShareDetailFeedDataExtension$getFeedListInner$1 r4 = new com.ss.android.ugc.aweme.friend_video_share.feed.FriendVideoShareDetailFeedDataExtension$getFeedListInner$1
            r4.<init>(r6)
            goto L12
        L62:
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            java.lang.String r0 = "awemeList isNullOrEmpty"
            r1.<init>(r0)
            throw r1
        L6a:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.friend_video_share.feed.FriendVideoShareDetailFeedDataExtension.getFeedListInner(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
