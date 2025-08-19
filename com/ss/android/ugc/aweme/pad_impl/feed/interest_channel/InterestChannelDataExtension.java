package com.ss.android.ugc.aweme.pad_impl.feed.interest_channel;

import X.C1018430cV4;
import com.bytedance.ies.ugc.aweme.network.IRetrofitFactory;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.ArrayList;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class InterestChannelDataExtension extends CommonDataExtension<InterestTagDetailFeedParam, List<? extends Aweme>> {
    public static final C1018430cV4 Companion = new Object() { // from class: X.0cV4
    };
    public List<Aweme> awemeList;
    public boolean hasMore;
    public final InterestChannelDataApi interestChannelDataApi;

    @DebugMetadata(c = "com.ss.android.ugc.aweme.pad_impl.feed.interest_channel.InterestChannelDataExtension", f = "InterestChannelDataExtension.kt", i = {0}, l = {21}, m = "doRefresh", n = {"this"}, s = {"L$0"})
    /* renamed from: com.ss.android.ugc.aweme.pad_impl.feed.interest_channel.InterestChannelDataExtension$doRefresh$1, reason: invalid class name */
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
            return InterestChannelDataExtension.this.doRefresh(this);
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean hasLatest() {
        return false;
    }

    public final List<Aweme> getAwemeList() {
        return this.awemeList;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean hasMore() {
        return this.hasMore;
    }

    public InterestChannelDataExtension() {
        InterestChannelDataApi.LIZ.getClass();
        IRetrofitFactory iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append("aweme.snssdk.com");
        Object objCreate = iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin.createBuilder(StringBuilderCache.release(sb)).build().create(InterestChannelDataApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        this.interestChannelDataApi = (InterestChannelDataApi) objCreate;
        this.awemeList = new ArrayList();
        this.hasMore = true;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension
    public Object doLoadLatest(Continuation<? super List<? extends Aweme>> continuation) {
        return doRefresh(continuation);
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension
    public Object doLoadMore(Continuation<? super List<? extends Aweme>> continuation) {
        return doRefresh(continuation);
    }

    public final void setAwemeList(List<Aweme> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.awemeList = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0025  */
    @Override // com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object doRefresh(kotlin.coroutines.Continuation<? super java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme>> r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof com.ss.android.ugc.aweme.pad_impl.feed.interest_channel.InterestChannelDataExtension.AnonymousClass1
            if (r0 == 0) goto L25
            r5 = r8
            com.ss.android.ugc.aweme.pad_impl.feed.interest_channel.InterestChannelDataExtension$doRefresh$1 r5 = (com.ss.android.ugc.aweme.pad_impl.feed.interest_channel.InterestChannelDataExtension.AnonymousClass1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L25
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r1 = r5.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r6 = 0
            r3 = 1
            if (r0 == 0) goto L33
            if (r0 != r3) goto L2b
            java.lang.Object r5 = r5.L$0
            com.ss.android.ugc.aweme.pad_impl.feed.interest_channel.InterestChannelDataExtension r5 = (com.ss.android.ugc.aweme.pad_impl.feed.interest_channel.InterestChannelDataExtension) r5
            goto L5a
        L25:
            com.ss.android.ugc.aweme.pad_impl.feed.interest_channel.InterestChannelDataExtension$doRefresh$1 r5 = new com.ss.android.ugc.aweme.pad_impl.feed.interest_channel.InterestChannelDataExtension$doRefresh$1
            r5.<init>(r8)
            goto L12
        L2b:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L33:
            kotlin.ResultKt.throwOnFailure(r1)
            com.ss.android.ugc.aweme.pad_impl.feed.interest_channel.InterestChannelDataApi r2 = r7.interestChannelDataApi     // Catch: java.lang.Exception -> L75
            com.ss.android.ugc.aweme.feed.param.FeedParam r0 = r7.getFeedParam()     // Catch: java.lang.Exception -> L75
            com.ss.android.ugc.aweme.pad_impl.feed.interest_channel.InterestTagDetailFeedParam r0 = (com.ss.android.ugc.aweme.pad_impl.feed.interest_channel.InterestTagDetailFeedParam) r0     // Catch: java.lang.Exception -> L75
            java.lang.Integer r0 = r0.getTagId()     // Catch: java.lang.Exception -> L75
            if (r0 == 0) goto L53
            int r1 = r0.intValue()     // Catch: java.lang.Exception -> L75
        L48:
            r5.L$0 = r7     // Catch: java.lang.Exception -> L75
            r5.label = r3     // Catch: java.lang.Exception -> L75
            r0 = 20
            java.lang.Object r1 = r2.getAwemeList(r1, r0, r5)     // Catch: java.lang.Exception -> L75
            goto L55
        L53:
            r1 = 0
            goto L48
        L55:
            if (r1 != r4) goto L58
            return r4
        L58:
            r5 = r7
            goto L5d
        L5a:
            kotlin.ResultKt.throwOnFailure(r1)     // Catch: java.lang.Exception -> L73
        L5d:
            com.ss.android.ugc.aweme.pad_impl.feed.interest_channel.PadInterestFeedResponse r1 = (com.ss.android.ugc.aweme.pad_impl.feed.interest_channel.PadInterestFeedResponse) r1     // Catch: java.lang.Exception -> L73
            java.util.List r1 = r1.getAweme_list()     // Catch: java.lang.Exception -> L73
            if (r1 != 0) goto L69
            java.util.List r1 = kotlin.collections.CollectionsKt.emptyList()     // Catch: java.lang.Exception -> L73
        L69:
            boolean r0 = r1.isEmpty()     // Catch: java.lang.Exception -> L73
            if (r0 == 0) goto L70
            r3 = 0
        L70:
            r5.hasMore = r3     // Catch: java.lang.Exception -> L73
            return r1
        L73:
            r4 = move-exception
            goto L77
        L75:
            r4 = move-exception
            r5 = r7
        L77:
            java.lang.String r3 = "c.s.a.u.aw.pad.f.int57.int58"
            java.lang.String r2 = "doref"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            r5.hasMore = r6
            r4.getMessage()
            java.lang.String r0 = "InterestChannelData"
            X.C109X.LIZJ(r0, r4)
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.pad_impl.feed.interest_channel.InterestChannelDataExtension.doRefresh(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
