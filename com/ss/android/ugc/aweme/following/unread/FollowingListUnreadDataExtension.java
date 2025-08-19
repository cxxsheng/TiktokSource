package com.ss.android.ugc.aweme.following.unread;

import X.C411930Fym;
import androidx.core.view.MotionEventCompat;
import com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* loaded from: classes22.dex */
public final class FollowingListUnreadDataExtension extends CommonDataExtension<FollowingListUnreadParam, C411930Fym> {

    @DebugMetadata(c = "com.ss.android.ugc.aweme.following.unread.FollowingListUnreadDataExtension", f = "FollowingListUnreadDataExtension.kt", i = {0}, l = {MotionEventCompat.AXIS_BRAKE}, m = "doRefresh", n = {"this"}, s = {"L$0"})
    /* renamed from: com.ss.android.ugc.aweme.following.unread.FollowingListUnreadDataExtension$doRefresh$1, reason: invalid class name */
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
            return FollowingListUnreadDataExtension.this.doRefresh(this);
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean hasLatest() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean hasMore() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0091  */
    /* JADX WARN: Type inference failed for: r2v1, types: [X.0M3l] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.util.ArrayList] */
    @Override // com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object doRefresh(kotlin.coroutines.Continuation<? super java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme>> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.ss.android.ugc.aweme.following.unread.FollowingListUnreadDataExtension.AnonymousClass1
            if (r0 == 0) goto L91
            r3 = r6
            com.ss.android.ugc.aweme.following.unread.FollowingListUnreadDataExtension$doRefresh$1 r3 = (com.ss.android.ugc.aweme.following.unread.FollowingListUnreadDataExtension.AnonymousClass1) r3
            int r2 = r3.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L91
            int r2 = r2 - r1
            r3.label = r2
        L12:
            java.lang.Object r1 = r3.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r3.label
            r2 = 1
            if (r0 == 0) goto L53
            if (r0 != r2) goto Lb7
            java.lang.Object r4 = r3.L$0
            com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension r4 = (com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension) r4
            kotlin.ResultKt.throwOnFailure(r1)
        L26:
            X.01gO r1 = (X.C438101gO) r1
            java.util.List r0 = r1.LIZ()
            if (r0 == 0) goto L98
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r2 = r0.iterator()
        L37:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L9c
            java.lang.Object r1 = r2.next()
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = (com.ss.android.ugc.aweme.feed.model.Aweme) r1
            com.ss.android.ugc.aweme.awemeservice.api.IAwemeService r0 = com.ss.android.ugc.aweme.awemeservice.AwemeService.LJIJI()
            if (r0 == 0) goto L37
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.LLIIIZ(r1)
            if (r0 == 0) goto L37
            r3.add(r0)
            goto L37
        L53:
            kotlin.ResultKt.throwOnFailure(r1)
            X.0kWu r0 = com.ss.android.ugc.aweme.following.unread.FollowingListUnreadFeedApi.LIZ
            r0.getClass()
            r0 = 0
            com.bytedance.ies.ugc.aweme.network.IRetrofitFactory r1 = com.bytedance.ies.ugc.aweme.network.RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(r0)
            java.lang.String r0 = com.ss.android.constants.CommonConstants.LIZIZ
            com.bytedance.ies.ugc.aweme.network.IRetrofit r1 = r1.create(r0)
            java.lang.Class<com.ss.android.ugc.aweme.following.unread.FollowingListUnreadFeedApi> r0 = com.ss.android.ugc.aweme.following.unread.FollowingListUnreadFeedApi.class
            java.lang.Object r1 = r1.create(r0)
            java.lang.String r0 = "create(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            com.ss.android.ugc.aweme.following.unread.FollowingListUnreadFeedApi r1 = (com.ss.android.ugc.aweme.following.unread.FollowingListUnreadFeedApi) r1
            java.lang.Object r0 = r5.getInjectData()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            X.0Fym r0 = (X.C411930Fym) r0
            java.util.Map r0 = r0.LIZIZ()
            kotlinx.coroutines.Deferred r0 = r1.fetchAsync(r0)
            r3.L$0 = r5
            r3.label = r2
            java.lang.Object r1 = r0.await(r3)
            if (r1 != r4) goto L8f
            return r4
        L8f:
            r4 = r5
            goto L26
        L91:
            com.ss.android.ugc.aweme.following.unread.FollowingListUnreadDataExtension$doRefresh$1 r3 = new com.ss.android.ugc.aweme.following.unread.FollowingListUnreadDataExtension$doRefresh$1
            r3.<init>(r6)
            goto L12
        L98:
            java.util.List r3 = kotlin.collections.CollectionsKt.emptyList()
        L9c:
            X.0M3l r2 = X.C566460M3l.LIZ
            java.lang.Object r0 = r4.getInjectData()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            X.0Fym r0 = (X.C411930Fym) r0
            java.lang.String r1 = r0.LIZIZ
            com.ss.android.ugc.aweme.feed.param.FeedParam r0 = r4.getFeedParam()
            com.ss.android.ugc.aweme.following.unread.FollowingListUnreadParam r0 = (com.ss.android.ugc.aweme.following.unread.FollowingListUnreadParam) r0
            boolean r0 = r0.getFromFollowedUnreadWithRecentUpdateOrder()
            r2.onFollowingListUnreadFeedRefreshed(r1, r3, r0)
            return r3
        Lb7:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.following.unread.FollowingListUnreadDataExtension.doRefresh(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
