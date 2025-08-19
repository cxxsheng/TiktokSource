package com.ss.android.ugc.aweme.feed.detail.flashmob;

import com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes54.dex */
public final class FlashMobDetailAwemeDataExtension extends CommonDataExtension<FlashMobFeedParam, List<? extends Aweme>> {
    public long cursor;
    public final HashSet<String> awemeIdList = new HashSet<>();
    public final AtomicBoolean hasMore = new AtomicBoolean(true);

    @DebugMetadata(c = "com.ss.android.ugc.aweme.feed.detail.flashmob.FlashMobDetailAwemeDataExtension", f = "FlashMobDetailAwemeDataExtension.kt", i = {0}, l = {92}, m = "requestFlashMobDetail", n = {"this"}, s = {"L$0"})
    /* renamed from: com.ss.android.ugc.aweme.feed.detail.flashmob.FlashMobDetailAwemeDataExtension$requestFlashMobDetail$1, reason: invalid class name */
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
            return FlashMobDetailAwemeDataExtension.this.requestFlashMobDetail(false, this);
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean hasLatest() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean hasMore() {
        return this.hasMore.get();
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x002a  */
    /* JADX WARN: Type inference failed for: r0v0, types: [com.ss.android.ugc.aweme.feed.param.FeedParam] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.util.List<com.ss.android.ugc.aweme.feed.model.Aweme> queryAwemeListByIds() {
        /*
            r5 = this;
            com.ss.android.ugc.aweme.feed.param.FeedParam r0 = r5.getFeedParam()
            java.lang.String r4 = r0.getIds()
            r3 = 0
            if (r4 == 0) goto L2a
            r2 = 91
            r1 = 2
            r0 = 0
            boolean r0 = kotlin.text.StringsKt.contains$default(r4, r2, r3, r1, r0)
            if (r0 != 0) goto L2c
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r2)
            r1.append(r4)
            r0 = 93
            r1.append(r0)
            java.lang.String r4 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            if (r4 != 0) goto L2c
        L2a:
            java.lang.String r4 = ""
        L2c:
            int r0 = r4.length()
            if (r0 != 0) goto L37
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
            return r0
        L37:
            X.0FWR r0 = new X.0FWR
            r0.<init>()
            com.ss.android.ugc.aweme.DetailFeedService r3 = com.ss.android.ugc.aweme.DetailFeedServiceImpl.LIZ()
            if (r3 == 0) goto L55
            java.lang.String r2 = r0.LIZ
            java.lang.String r1 = r0.LIZIZ
            java.lang.String r0 = r0.LIZJ
            com.ss.android.ugc.aweme.detail.model.BatchDetailList r0 = r3.queryBatchAweme(r4, r2, r1, r0)
            if (r0 == 0) goto L55
            java.util.List r0 = r0.getItems()
            if (r0 == 0) goto L55
            return r0
        L55:
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.detail.flashmob.FlashMobDetailAwemeDataExtension.queryAwemeListByIds():java.util.List");
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [com.ss.android.ugc.aweme.feed.param.FeedParam] */
    /* JADX WARN: Type inference failed for: r0v7, types: [com.ss.android.ugc.aweme.feed.param.FeedParam] */
    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public List<Aweme> initData() {
        List<? extends Aweme> injectData = getInjectData();
        if (injectData != null) {
            Iterator<T> it = injectData.iterator();
            while (it.hasNext()) {
                String aid = ((Aweme) it.next()).getAid();
                if (aid != null) {
                    this.awemeIdList.add(aid);
                }
            }
        }
        String ids = getFeedParam().getIds();
        if (ids != null && ids.length() != 0) {
            HashSet<String> hashSet = this.awemeIdList;
            String ids2 = getFeedParam().getIds();
            Intrinsics.checkNotNullExpressionValue(ids2, "getIds(...)");
            hashSet.addAll(StringsKt__StringsKt.split$default((CharSequence) ids2, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null));
        }
        return (List) getInjectData();
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension
    public Object doLoadMore(Continuation<? super List<? extends Aweme>> continuation) {
        return requestFlashMobDetail(false, continuation);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.ss.android.ugc.aweme.feed.param.FeedParam] */
    @Override // com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension
    public Object doRefresh(Continuation<? super List<? extends Aweme>> continuation) {
        String ids = getFeedParam().getIds();
        if (ids != null && ids.length() != 0) {
            return queryAwemeListByIds();
        }
        return requestFlashMobDetail(true, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00c5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object requestFlashMobDetail(boolean r9, kotlin.coroutines.Continuation<? super java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme>> r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof com.ss.android.ugc.aweme.feed.detail.flashmob.FlashMobDetailAwemeDataExtension.AnonymousClass1
            if (r0 == 0) goto Lc5
            r5 = r10
            com.ss.android.ugc.aweme.feed.detail.flashmob.FlashMobDetailAwemeDataExtension$requestFlashMobDetail$1 r5 = (com.ss.android.ugc.aweme.feed.detail.flashmob.FlashMobDetailAwemeDataExtension.AnonymousClass1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto Lc5
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r3 = r5.result
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r7 = 0
            r4 = 1
            if (r0 == 0) goto L73
            if (r0 != r4) goto Le8
            java.lang.Object r4 = r5.L$0
            com.ss.android.ugc.aweme.feed.detail.flashmob.FlashMobDetailAwemeDataExtension r4 = (com.ss.android.ugc.aweme.feed.detail.flashmob.FlashMobDetailAwemeDataExtension) r4
            kotlin.ResultKt.throwOnFailure(r3)
        L27:
            kotlin.Triple r3 = (kotlin.Triple) r3
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.lang.Object r0 = r3.getFirst()
            java.util.List r0 = (java.util.List) r0
            if (r0 == 0) goto Lcc
            java.util.Iterator r6 = r0.iterator()
        L3a:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto Lcc
            java.lang.Object r5 = r6.next()
            com.ss.android.ugc.aweme.feed.model.Aweme r5 = (com.ss.android.ugc.aweme.feed.model.Aweme) r5
            java.lang.String r0 = r5.getAid()
            if (r0 == 0) goto L62
            int r0 = r0.length()
            if (r0 == 0) goto L62
            java.util.HashSet<java.lang.String> r1 = r4.awemeIdList
            java.lang.String r0 = r5.getAid()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            boolean r0 = r1.contains(r0)
            if (r0 == 0) goto L62
            goto L3a
        L62:
            r2.add(r5)
            java.util.HashSet<java.lang.String> r1 = r4.awemeIdList
            java.lang.String r0 = r5.getAid()
            if (r0 != 0) goto L6f
            java.lang.String r0 = ""
        L6f:
            r1.add(r0)
            goto L3a
        L73:
            kotlin.ResultKt.throwOnFailure(r3)
            com.ss.android.ugc.aweme.feed.param.FeedParam r0 = r8.getFeedParam()
            com.ss.android.ugc.aweme.feed.detail.flashmob.FlashMobFeedParam r0 = (com.ss.android.ugc.aweme.feed.detail.flashmob.FlashMobFeedParam) r0
            java.lang.String r0 = r0.getFlashMobId()
            if (r0 == 0) goto L99
            boolean r0 = kotlin.text.StringsKt.isBlank(r0)
            if (r0 != 0) goto L99
            r0 = 0
        L89:
            r1 = 0
            if (r0 == 0) goto L9b
            java.util.concurrent.atomic.AtomicBoolean r0 = r8.hasMore
            r0.set(r7)
            r8.cursor = r1
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
            return r0
        L99:
            r0 = 1
            goto L89
        L9b:
            if (r9 == 0) goto La4
            r8.cursor = r1
            java.util.concurrent.atomic.AtomicBoolean r0 = r8.hasMore
            r0.set(r4)
        La4:
            com.ss.android.ugc.aweme.sticker.IInteractStickerService r3 = com.ss.android.ugc.aweme.sticker.InteractStickerServiceImpl.LJII()
            com.ss.android.ugc.aweme.feed.param.FeedParam r0 = r8.getFeedParam()
            com.ss.android.ugc.aweme.feed.detail.flashmob.FlashMobFeedParam r0 = (com.ss.android.ugc.aweme.feed.detail.flashmob.FlashMobFeedParam) r0
            java.lang.String r2 = r0.getFlashMobId()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            long r0 = r8.cursor
            r5.L$0 = r8
            r5.label = r4
            java.lang.Object r3 = r3.LJFF(r0, r2, r5)
            if (r3 != r6) goto Lc2
            return r6
        Lc2:
            r4 = r8
            goto L27
        Lc5:
            com.ss.android.ugc.aweme.feed.detail.flashmob.FlashMobDetailAwemeDataExtension$requestFlashMobDetail$1 r5 = new com.ss.android.ugc.aweme.feed.detail.flashmob.FlashMobDetailAwemeDataExtension$requestFlashMobDetail$1
            r5.<init>(r10)
            goto L12
        Lcc:
            java.util.concurrent.atomic.AtomicBoolean r1 = r4.hasMore
            java.lang.Object r0 = r3.getSecond()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r1.set(r0)
            java.lang.Object r0 = r3.getThird()
            java.lang.Number r0 = (java.lang.Number) r0
            long r0 = r0.longValue()
            r4.cursor = r0
            return r2
        Le8:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.detail.flashmob.FlashMobDetailAwemeDataExtension.requestFlashMobDetail(boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
