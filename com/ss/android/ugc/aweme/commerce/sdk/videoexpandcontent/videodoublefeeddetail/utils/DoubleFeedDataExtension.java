package com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.utils;

import com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.DoubleFeedViewModel;
import com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* loaded from: classes42.dex */
public final class DoubleFeedDataExtension extends CommonDataExtension<FeedParam, DoubleFeedViewModel> {
    public boolean hasMore = true;

    @DebugMetadata(c = "com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.utils.DoubleFeedDataExtension", f = "DoubleFeedDataExtension.kt", i = {0, 0}, l = {32}, m = "doRequest", n = {"this", "awemeList"}, s = {"L$0", "L$1"})
    /* renamed from: com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.utils.DoubleFeedDataExtension$doRequest$1, reason: invalid class name */
    public static final class AnonymousClass1 extends ContinuationImpl {
        public Object L$0;
        public Object L$1;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DoubleFeedDataExtension.this.doRequest(this);
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean hasLatest() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public List<Aweme> initData() {
        DoubleFeedViewModel injectData = getInjectData();
        if (injectData != null) {
            return injectData.f9116m;
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [com.ss.android.ugc.aweme.feed.param.FeedParam] */
    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean hasMore() {
        if (this.hasMore && getFeedParam().getHasMore() == 0) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension
    public Object doLoadMore(Continuation<? super List<? extends Aweme>> continuation) {
        return doRequest(continuation);
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension
    public Object doRefresh(Continuation<? super List<? extends Aweme>> continuation) {
        return doRequest(continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0063  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object doRequest(kotlin.coroutines.Continuation<? super java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme>> r7) throws org.json.JSONException {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.utils.DoubleFeedDataExtension.AnonymousClass1
            if (r0 == 0) goto L63
            r5 = r7
            com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.utils.DoubleFeedDataExtension$doRequest$1 r5 = (com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.utils.DoubleFeedDataExtension.AnonymousClass1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L63
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r4 = r5.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r1 = 1
            if (r0 == 0) goto L44
            if (r0 != r1) goto L69
            java.lang.Object r2 = r5.L$1
            java.util.List r2 = (java.util.List) r2
            java.lang.Object r1 = r5.L$0
            com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.utils.DoubleFeedDataExtension r1 = (com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.utils.DoubleFeedDataExtension) r1
            kotlin.ResultKt.throwOnFailure(r4)
        L2a:
            kotlin.Pair r4 = (kotlin.Pair) r4
            if (r4 == 0) goto L43
            java.lang.Object r0 = r4.getFirst()
            java.util.Collection r0 = (java.util.Collection) r0
            r2.addAll(r0)
            java.lang.Object r0 = r4.getSecond()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r1.hasMore = r0
        L43:
            return r2
        L44:
            kotlin.ResultKt.throwOnFailure(r4)
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.lang.Object r0 = r6.getInjectData()
            com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.DoubleFeedViewModel r0 = (com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.DoubleFeedViewModel) r0
            if (r0 == 0) goto L43
            r5.L$0 = r6
            r5.L$1 = r2
            r5.label = r1
            java.lang.Object r4 = r0.Yk1(r5)
            if (r4 != r3) goto L61
            return r3
        L61:
            r1 = r6
            goto L2a
        L63:
            com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.utils.DoubleFeedDataExtension$doRequest$1 r5 = new com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.utils.DoubleFeedDataExtension$doRequest$1
            r5.<init>(r7)
            goto L12
        L69:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.utils.DoubleFeedDataExtension.doRequest(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
