package com.ss.android.ugc.aweme.ml.video.channel.inner;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* loaded from: classes42.dex */
public final class MLUGVideoChannelDetailDataExt extends MLVideoChannelDetailDataExt {
    public boolean isFirstRequest = true;

    @DebugMetadata(c = "com.ss.android.ugc.aweme.ml.video.channel.inner.MLUGVideoChannelDetailDataExt", f = "MLUGVideoChannelDetailDataExt.kt", i = {}, l = {30}, m = "doLoadMore", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.ml.video.channel.inner.MLUGVideoChannelDetailDataExt$doLoadMore$1, reason: invalid class name */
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
            return MLUGVideoChannelDetailDataExt.this.doLoadMore(this);
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.ml.video.channel.inner.MLUGVideoChannelDetailDataExt", f = "MLUGVideoChannelDetailDataExt.kt", i = {}, l = {52}, m = "doRefresh", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.ml.video.channel.inner.MLUGVideoChannelDetailDataExt$doRefresh$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2432791 extends ContinuationImpl {
        public int label;
        public /* synthetic */ Object result;

        public C2432791(Continuation<? super C2432791> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MLUGVideoChannelDetailDataExt.this.doRefresh(this);
        }
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.inner.MLVideoChannelDetailDataExt, com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public List<Aweme> initData() {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0064  */
    /* JADX WARN: Type inference failed for: r2v0, types: [com.ss.android.ugc.aweme.feed.param.FeedParam] */
    @Override // com.ss.android.ugc.aweme.ml.video.channel.inner.MLVideoChannelDetailDataExt, com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object doLoadMore(kotlin.coroutines.Continuation<? super java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme>> r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof com.ss.android.ugc.aweme.ml.video.channel.inner.MLUGVideoChannelDetailDataExt.AnonymousClass1
            if (r0 == 0) goto L64
            r5 = r8
            com.ss.android.ugc.aweme.ml.video.channel.inner.MLUGVideoChannelDetailDataExt$doLoadMore$1 r5 = (com.ss.android.ugc.aweme.ml.video.channel.inner.MLUGVideoChannelDetailDataExt.AnonymousClass1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L64
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r1 = r5.result
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r4 = 1
            if (r0 == 0) goto L29
            if (r0 != r4) goto L6a
            kotlin.ResultKt.throwOnFailure(r1)
        L22:
            if (r1 != 0) goto L28
        L24:
            java.util.List r1 = kotlin.collections.CollectionsKt.emptyList()
        L28:
            return r1
        L29:
            kotlin.ResultKt.throwOnFailure(r1)
            boolean r0 = r7.isFirstRequest
            if (r0 == 0) goto L61
            com.ss.android.ugc.aweme.ml.video.channel.repository.params.PullType r3 = com.ss.android.ugc.aweme.ml.video.channel.repository.params.PullType.FIRST_REQUEST_INNER
        L32:
            r0 = 0
            r7.isFirstRequest = r0
            com.ss.android.ugc.aweme.feed.param.FeedParam r2 = r7.getFeedParam()
            boolean r0 = r2 instanceof com.ss.android.ugc.aweme.detail.param.DetailFeedParam
            r1 = 0
            if (r0 == 0) goto L4c
            if (r2 == 0) goto L4c
            java.util.HashMap r2 = r2.getLogExtra()
            if (r2 == 0) goto L4c
            java.lang.String r0 = "play_method"
            java.lang.Object r1 = r2.get(r0)
        L4c:
            java.lang.String r0 = "auto"
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            com.ss.android.ugc.aweme.ml.video.channel.inner.MLVideoInnerFlowRepository r0 = r7.getRepository()
            if (r0 == 0) goto L24
            r5.label = r4
            java.lang.Object r1 = r0.LIZIZ(r3, r1, r5)
            if (r1 != r6) goto L22
            return r6
        L61:
            com.ss.android.ugc.aweme.ml.video.channel.repository.params.PullType r3 = com.ss.android.ugc.aweme.ml.video.channel.repository.params.PullType.LOAD_MORE_INNER
            goto L32
        L64:
            com.ss.android.ugc.aweme.ml.video.channel.inner.MLUGVideoChannelDetailDataExt$doLoadMore$1 r5 = new com.ss.android.ugc.aweme.ml.video.channel.inner.MLUGVideoChannelDetailDataExt$doLoadMore$1
            r5.<init>(r8)
            goto L12
        L6a:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ml.video.channel.inner.MLUGVideoChannelDetailDataExt.doLoadMore(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0067  */
    @Override // com.ss.android.ugc.aweme.ml.video.channel.inner.MLVideoChannelDetailDataExt, com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object doRefresh(kotlin.coroutines.Continuation<? super java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme>> r11) {
        /*
            Method dump skipped, instructions count: 248
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ml.video.channel.inner.MLUGVideoChannelDetailDataExt.doRefresh(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
