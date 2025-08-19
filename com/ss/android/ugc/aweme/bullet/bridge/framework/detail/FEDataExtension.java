package com.ss.android.ugc.aweme.bullet.bridge.framework.detail;

import X.InterfaceC1215910hda;
import X.InterfaceC2264641Ddj;
import com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes20.dex */
public final class FEDataExtension extends CommonDataExtension<FeedParam, FEDataContainer> implements InterfaceC1215910hda {
    public volatile Continuation<? super Unit> continuation;

    @DebugMetadata(c = "com.ss.android.ugc.aweme.bullet.bridge.framework.detail.FEDataExtension", f = "FEDataExtension.kt", i = {0}, l = {76}, m = "doLoadMore", n = {"this"}, s = {"L$0"})
    /* renamed from: com.ss.android.ugc.aweme.bullet.bridge.framework.detail.FEDataExtension$doLoadMore$1, reason: invalid class name */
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
            return FEDataExtension.this.doLoadMore(this);
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.bullet.bridge.framework.detail.FEDataExtension", f = "FEDataExtension.kt", i = {0}, l = {53}, m = "doRefresh", n = {"this"}, s = {"L$0"})
    /* renamed from: com.ss.android.ugc.aweme.bullet.bridge.framework.detail.FEDataExtension$doRefresh$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2430441 extends ContinuationImpl {
        public Object L$0;
        public int label;
        public /* synthetic */ Object result;

        public C2430441(Continuation<? super C2430441> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FEDataExtension.this.doRefresh(this);
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension
    public Object buildFullLoadMoreData(List<? extends Aweme> list, Continuation<? super List<? extends Aweme>> continuation) {
        return list;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean hasLatest() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean hasMore() {
        return getDataContainer().j;
    }

    public final FEDataContainer getDataContainer() {
        FEDataContainer injectData = getInjectData();
        Intrinsics.checkNotNull(injectData);
        return injectData;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public List<Aweme> initData() {
        if (hasDataByInitAid()) {
            return getDataContainer().f;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension, com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public void onDestroy() {
        super.onDestroy();
        FEDataContainer injectData = getInjectData();
        if (injectData != null && Intrinsics.areEqual(injectData.l, this)) {
            injectData.l = null;
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.ss.android.ugc.aweme.feed.param.FeedParam] */
    private final boolean hasDataByInitAid() {
        String aid = getFeedParam().getAid();
        List<Aweme> list = getDataContainer().f;
        Intrinsics.checkNotNull(list);
        for (Object obj : list) {
            if (Intrinsics.areEqual(((Aweme) obj).getAid(), aid)) {
                if (obj != null) {
                    return true;
                }
                return false;
            }
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension, com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean onInit(InterfaceC2264641Ddj view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onInit(view);
        FEDataContainer injectData = getInjectData();
        if (injectData != null) {
            injectData.l = this;
        }
        if (getInjectData() != null) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1215910hda
    public void onUpdate(boolean z) {
        if (this.continuation != null) {
            Continuation<? super Unit> continuation = this.continuation;
            if (continuation != null) {
                Unit unit = Unit.INSTANCE;
                Result.m1866constructorimpl(unit);
                continuation.resumeWith(unit);
                return;
            }
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new C2430451(z, this, null), 3, null);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.bullet.bridge.framework.detail.FEDataExtension$onUpdate$1", f = "FEDataExtension.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.bullet.bridge.framework.detail.FEDataExtension$onUpdate$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2430451 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ boolean $insertBefore;
        public int label;
        public final /* synthetic */ FEDataExtension this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2430451(boolean z, FEDataExtension fEDataExtension, Continuation<? super C2430451> continuation) {
            super(2, continuation);
            this.$insertBefore = z;
            this.this$0 = fEDataExtension;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C2430451(this.$insertBefore, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                if (this.$insertBefore) {
                    this.this$0.getDetailPageView().onLoadLatestResult(this.this$0.getDataContainer().f, false);
                } else {
                    this.this$0.getDetailPageView().onLoadMoreResult(this.this$0.getDataContainer().f, this.this$0.getDataContainer().j);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x006e  */
    @Override // com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object doRefresh(kotlin.coroutines.Continuation<? super java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme>> r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof com.ss.android.ugc.aweme.bullet.bridge.framework.detail.FEDataExtension.C2430441
            if (r0 == 0) goto L6e
            r6 = r8
            com.ss.android.ugc.aweme.bullet.bridge.framework.detail.FEDataExtension$doRefresh$1 r6 = (com.ss.android.ugc.aweme.bullet.bridge.framework.detail.FEDataExtension.C2430441) r6
            int r2 = r6.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L6e
            int r2 = r2 - r1
            r6.label = r2
        L12:
            java.lang.Object r1 = r6.result
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            java.lang.String r4 = "<get-data>(...)"
            r3 = 1
            if (r0 == 0) goto L3b
            if (r0 != r3) goto L74
            java.lang.Object r2 = r6.L$0
            com.ss.android.ugc.aweme.bullet.bridge.framework.detail.FEDataExtension r2 = (com.ss.android.ugc.aweme.bullet.bridge.framework.detail.FEDataExtension) r2
            kotlin.ResultKt.throwOnFailure(r1)
        L28:
            r0 = 0
            r2.continuation = r0
            boolean r0 = r2.hasDataByInitAid()
            if (r0 == 0) goto L4f
            com.ss.android.ugc.aweme.bullet.bridge.framework.detail.FEDataContainer r0 = r2.getDataContainer()
            java.util.List<com.ss.android.ugc.aweme.feed.model.Aweme> r0 = r0.f
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r4)
            return r0
        L3b:
            kotlin.ResultKt.throwOnFailure(r1)
            boolean r0 = r7.hasDataByInitAid()
            if (r0 == 0) goto L4e
            com.ss.android.ugc.aweme.bullet.bridge.framework.detail.FEDataContainer r0 = r7.getDataContainer()
            java.util.List<com.ss.android.ugc.aweme.feed.model.Aweme> r0 = r0.f
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r4)
            return r0
        L4e:
            r2 = r7
        L4f:
            r6.L$0 = r2
            r6.label = r3
            kotlin.coroutines.SafeContinuation r1 = new kotlin.coroutines.SafeContinuation
            kotlin.coroutines.Continuation r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.intercepted(r6)
            r1.<init>(r0)
            r2.continuation = r1
            java.lang.Object r1 = r1.getOrThrow()
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r1 != r0) goto L6b
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r6)
        L6b:
            if (r1 != r5) goto L28
            return r5
        L6e:
            com.ss.android.ugc.aweme.bullet.bridge.framework.detail.FEDataExtension$doRefresh$1 r6 = new com.ss.android.ugc.aweme.bullet.bridge.framework.detail.FEDataExtension$doRefresh$1
            r6.<init>(r8)
            goto L12
        L74:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bullet.bridge.framework.detail.FEDataExtension.doRefresh(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00a1  */
    @Override // com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object doLoadMore(kotlin.coroutines.Continuation<? super java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme>> r11) throws org.json.JSONException {
        /*
            r10 = this;
            boolean r0 = r11 instanceof com.ss.android.ugc.aweme.bullet.bridge.framework.detail.FEDataExtension.AnonymousClass1
            if (r0 == 0) goto La1
            r5 = r11
            com.ss.android.ugc.aweme.bullet.bridge.framework.detail.FEDataExtension$doLoadMore$1 r5 = (com.ss.android.ugc.aweme.bullet.bridge.framework.detail.FEDataExtension.AnonymousClass1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto La1
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r2 = r5.result
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r5.label
            r0 = 1
            if (r1 == 0) goto L35
            if (r1 != r0) goto La8
            java.lang.Object r1 = r5.L$0
            com.ss.android.ugc.aweme.bullet.bridge.framework.detail.FEDataExtension r1 = (com.ss.android.ugc.aweme.bullet.bridge.framework.detail.FEDataExtension) r1
            kotlin.ResultKt.throwOnFailure(r2)
        L26:
            r0 = 0
            r1.continuation = r0
            com.ss.android.ugc.aweme.bullet.bridge.framework.detail.FEDataContainer r0 = r1.getDataContainer()
            java.util.List<com.ss.android.ugc.aweme.feed.model.Aweme> r1 = r0.f
            java.lang.String r0 = "<get-data>(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            return r1
        L35:
            kotlin.ResultKt.throwOnFailure(r2)
            r5.L$0 = r10
            r5.label = r0
            kotlin.coroutines.SafeContinuation r7 = new kotlin.coroutines.SafeContinuation
            kotlin.coroutines.Continuation r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.intercepted(r5)
            r7.<init>(r0)
            r10.continuation = r7
            com.ss.android.ugc.aweme.bullet.bridge.framework.detail.FEDataContainer r9 = r10.getDataContainer()
            int r0 = r9.h
            int r8 = r0 + 1
            java.util.List<java.lang.Integer> r1 = r9.i
            java.lang.Integer r0 = java.lang.Integer.valueOf(r8)
            boolean r0 = r1.contains(r0)
            if (r0 != 0) goto L67
            boolean r0 = r9.k
            if (r0 == 0) goto L77
            X.0hda r1 = r9.l
            if (r1 == 0) goto L67
            r0 = 0
            r1.onUpdate(r0)
        L67:
            java.lang.Object r1 = r7.getOrThrow()
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r1 != r0) goto L74
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r5)
        L74:
            if (r1 != r6) goto L9f
            return r6
        L77:
            X.0hdd r4 = r9.c
            org.json.JSONObject r3 = new org.json.JSONObject
            r3.<init>()
            org.json.JSONObject r2 = new org.json.JSONObject
            r2.<init>()
            java.lang.String r0 = "page"
            r2.put(r0, r8)
            java.lang.String r1 = "react_id"
            java.lang.String r0 = r9.d
            r2.put(r1, r0)
            java.lang.String r0 = "data"
            r3.put(r0, r2)
            java.lang.String r1 = "eventName"
            java.lang.String r0 = "load_feeds_more"
            r3.put(r1, r0)
            r4.LIZ(r3)
            goto L67
        L9f:
            r1 = r10
            goto L26
        La1:
            com.ss.android.ugc.aweme.bullet.bridge.framework.detail.FEDataExtension$doLoadMore$1 r5 = new com.ss.android.ugc.aweme.bullet.bridge.framework.detail.FEDataExtension$doLoadMore$1
            r5.<init>(r11)
            goto L12
        La8:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bullet.bridge.framework.detail.FEDataExtension.doLoadMore(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
