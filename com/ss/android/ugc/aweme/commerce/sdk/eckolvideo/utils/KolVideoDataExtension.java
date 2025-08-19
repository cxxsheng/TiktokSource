package com.ss.android.ugc.aweme.commerce.sdk.eckolvideo.utils;

import X.C14JJ;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.commerce.sdk.eckolvideo.viewmodel.ECKolVideoDoubleListVM;
import com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* loaded from: classes36.dex */
public final class KolVideoDataExtension extends CommonDataExtension<FeedParam, ECKolVideoDoubleListVM> {
    public static final C14JJ Companion = new Object() { // from class: X.14JJ
    };
    public boolean hasMore = true;

    @DebugMetadata(c = "com.ss.android.ugc.aweme.commerce.sdk.eckolvideo.utils.KolVideoDataExtension", f = "KolVideoDataExtension.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_7}, m = "doLoadMore", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.commerce.sdk.eckolvideo.utils.KolVideoDataExtension$doLoadMore$1, reason: invalid class name */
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
            return KolVideoDataExtension.this.doLoadMore(this);
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.commerce.sdk.eckolvideo.utils.KolVideoDataExtension", f = "KolVideoDataExtension.kt", i = {}, l = {32}, m = "doRefresh", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.commerce.sdk.eckolvideo.utils.KolVideoDataExtension$doRefresh$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2430541 extends ContinuationImpl {
        public int label;
        public /* synthetic */ Object result;

        public C2430541(Continuation<? super C2430541> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return KolVideoDataExtension.this.doRefresh(this);
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.commerce.sdk.eckolvideo.utils.KolVideoDataExtension", f = "KolVideoDataExtension.kt", i = {0, 0}, l = {49}, m = "doRequest", n = {"this", "awemeList"}, s = {"L$0", "L$1"})
    /* renamed from: com.ss.android.ugc.aweme.commerce.sdk.eckolvideo.utils.KolVideoDataExtension$doRequest$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2430551 extends ContinuationImpl {
        public Object L$0;
        public Object L$1;
        public int label;
        public /* synthetic */ Object result;

        public C2430551(Continuation<? super C2430551> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return KolVideoDataExtension.this.doRequest(this);
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean hasLatest() {
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [com.ss.android.ugc.aweme.feed.param.FeedParam] */
    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean hasMore() {
        if (this.hasMore && getFeedParam().getHasMore() == 0) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public List<Aweme> initData() {
        MutableLiveData<Pair<Boolean, List<Aweme>>> mutableLiveData;
        Pair<Boolean, List<Aweme>> value;
        List<Aweme> second;
        ArrayList arrayList = new ArrayList();
        ECKolVideoDoubleListVM injectData = getInjectData();
        if (injectData != null && (mutableLiveData = injectData.a) != null && (value = mutableLiveData.getValue()) != null && (second = value.getSecond()) != null) {
            arrayList.addAll(second);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initData size: ");
        sb.append(arrayList.size());
        ALog.i("KolVideoDataExtension", StringBuilderCache.release(sb));
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004a  */
    @Override // com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object doLoadMore(kotlin.coroutines.Continuation<? super java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme>> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.ss.android.ugc.aweme.commerce.sdk.eckolvideo.utils.KolVideoDataExtension.AnonymousClass1
            if (r0 == 0) goto L4a
            r4 = r6
            com.ss.android.ugc.aweme.commerce.sdk.eckolvideo.utils.KolVideoDataExtension$doLoadMore$1 r4 = (com.ss.android.ugc.aweme.commerce.sdk.eckolvideo.utils.KolVideoDataExtension.AnonymousClass1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L4a
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r3 = r4.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r4.label
            r0 = 1
            if (r1 == 0) goto L3e
            if (r1 != r0) goto L50
            kotlin.ResultKt.throwOnFailure(r3)
        L22:
            java.util.List r3 = (java.util.List) r3
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "doLoadMore size: "
            r1.append(r0)
            int r0 = r3.size()
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "KolVideoDataExtension"
            com.ss.android.agilelogger.ALog.i(r0, r1)
            return r3
        L3e:
            kotlin.ResultKt.throwOnFailure(r3)
            r4.label = r0
            java.lang.Object r3 = r5.doRequest(r4)
            if (r3 != r2) goto L22
            return r2
        L4a:
            com.ss.android.ugc.aweme.commerce.sdk.eckolvideo.utils.KolVideoDataExtension$doLoadMore$1 r4 = new com.ss.android.ugc.aweme.commerce.sdk.eckolvideo.utils.KolVideoDataExtension$doLoadMore$1
            r4.<init>(r6)
            goto L12
        L50:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.eckolvideo.utils.KolVideoDataExtension.doLoadMore(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004a  */
    @Override // com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object doRefresh(kotlin.coroutines.Continuation<? super java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme>> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.ss.android.ugc.aweme.commerce.sdk.eckolvideo.utils.KolVideoDataExtension.C2430541
            if (r0 == 0) goto L4a
            r4 = r6
            com.ss.android.ugc.aweme.commerce.sdk.eckolvideo.utils.KolVideoDataExtension$doRefresh$1 r4 = (com.ss.android.ugc.aweme.commerce.sdk.eckolvideo.utils.KolVideoDataExtension.C2430541) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L4a
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r3 = r4.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r4.label
            r0 = 1
            if (r1 == 0) goto L3e
            if (r1 != r0) goto L50
            kotlin.ResultKt.throwOnFailure(r3)
        L22:
            java.util.List r3 = (java.util.List) r3
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "doRefresh size: "
            r1.append(r0)
            int r0 = r3.size()
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "KolVideoDataExtension"
            com.ss.android.agilelogger.ALog.i(r0, r1)
            return r3
        L3e:
            kotlin.ResultKt.throwOnFailure(r3)
            r4.label = r0
            java.lang.Object r3 = r5.doRequest(r4)
            if (r3 != r2) goto L22
            return r2
        L4a:
            com.ss.android.ugc.aweme.commerce.sdk.eckolvideo.utils.KolVideoDataExtension$doRefresh$1 r4 = new com.ss.android.ugc.aweme.commerce.sdk.eckolvideo.utils.KolVideoDataExtension$doRefresh$1
            r4.<init>(r6)
            goto L12
        L50:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.eckolvideo.utils.KolVideoDataExtension.doRefresh(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0063  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object doRequest(kotlin.coroutines.Continuation<? super java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme>> r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.ss.android.ugc.aweme.commerce.sdk.eckolvideo.utils.KolVideoDataExtension.C2430551
            if (r0 == 0) goto L63
            r5 = r7
            com.ss.android.ugc.aweme.commerce.sdk.eckolvideo.utils.KolVideoDataExtension$doRequest$1 r5 = (com.ss.android.ugc.aweme.commerce.sdk.eckolvideo.utils.KolVideoDataExtension.C2430551) r5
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
            com.ss.android.ugc.aweme.commerce.sdk.eckolvideo.utils.KolVideoDataExtension r1 = (com.ss.android.ugc.aweme.commerce.sdk.eckolvideo.utils.KolVideoDataExtension) r1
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
            com.ss.android.ugc.aweme.commerce.sdk.eckolvideo.viewmodel.ECKolVideoDoubleListVM r0 = (com.ss.android.ugc.aweme.commerce.sdk.eckolvideo.viewmodel.ECKolVideoDoubleListVM) r0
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
            com.ss.android.ugc.aweme.commerce.sdk.eckolvideo.utils.KolVideoDataExtension$doRequest$1 r5 = new com.ss.android.ugc.aweme.commerce.sdk.eckolvideo.utils.KolVideoDataExtension$doRequest$1
            r5.<init>(r7)
            goto L12
        L69:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.eckolvideo.utils.KolVideoDataExtension.doRequest(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
