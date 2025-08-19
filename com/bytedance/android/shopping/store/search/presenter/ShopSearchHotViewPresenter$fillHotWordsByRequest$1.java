package com.bytedance.android.shopping.store.search.presenter;

import X.C0E4R;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.android.shopping.store.search.presenter.ShopSearchHotViewPresenter$fillHotWordsByRequest$1", f = "ShopSearchHotViewPresenter.kt", i = {}, l = {133, 143}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes53.dex */
public final class ShopSearchHotViewPresenter$fillHotWordsByRequest$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ C0E4R this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShopSearchHotViewPresenter$fillHotWordsByRequest$1(C0E4R c0e4r, Continuation<? super ShopSearchHotViewPresenter$fillHotWordsByRequest$1> continuation) {
        super(2, continuation);
        this.this$0 = c0e4r;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ShopSearchHotViewPresenter$fillHotWordsByRequest$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.bytedance.android.shopping.store.search.presenter.ShopSearchHotViewPresenter$fillHotWordsByRequest$1$1", f = "ShopSearchHotViewPresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.android.shopping.store.search.presenter.ShopSearchHotViewPresenter$fillHotWordsByRequest$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;
        public final /* synthetic */ C0E4R this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(C0E4R c0e4r, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = c0e4r;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, continuation);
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
                this.this$0.U();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00b5 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00b6  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) throws org.json.JSONException {
        /*
            r9 = this;
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r9.label
            java.lang.String r7 = "ec_perf_duration_shop_search"
            r5 = 2
            r8 = 1
            r3 = 0
            if (r0 == 0) goto L17
            if (r0 == r8) goto L5a
            if (r0 != r5) goto Lb8
            kotlin.ResultKt.throwOnFailure(r10)
        L14:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L17:
            kotlin.ResultKt.throwOnFailure(r10)
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: java.lang.Exception -> L60
            r2.<init>()     // Catch: java.lang.Exception -> L60
            X.0E4R r0 = r9.this$0     // Catch: java.lang.Exception -> L60
            java.lang.String r1 = "shop_id"
            com.bytedance.android.shopping.store.search.viewmodel.ShopSearchViewModel r0 = r0.g     // Catch: java.lang.Exception -> L60
            if (r0 != 0) goto L2d
            java.lang.String r0 = "viewModel"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)     // Catch: java.lang.Exception -> L60
            r0 = r3
        L2d:
            java.lang.String r0 = r0.a     // Catch: java.lang.Exception -> L60
            r2.put(r1, r0)     // Catch: java.lang.Exception -> L60
            java.lang.String r6 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r2)     // Catch: java.lang.Exception -> L60
            java.lang.String r0 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r0)     // Catch: java.lang.Exception -> L60
            java.lang.String r2 = "request_start"
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> L60
            X.C0E4T.LIZ(r0, r7, r2)     // Catch: java.lang.Exception -> L60
            X.0E4U r0 = com.bytedance.android.shopping.store.repository.api.StoreSearchV3Api.LIZ     // Catch: java.lang.Exception -> L60
            r0.getClass()     // Catch: java.lang.Exception -> L60
            com.bytedance.android.shopping.store.repository.api.StoreSearchV3Api r2 = X.C0E4U.LIZJ     // Catch: java.lang.Exception -> L60
            if (r2 == 0) goto L6c
            java.lang.String r1 = "30073"
            r9.label = r8     // Catch: java.lang.Exception -> L60
            r0 = 48
            java.lang.Object r10 = r2.getSuggestWords(r1, r6, r0, r9)     // Catch: java.lang.Exception -> L60
            if (r10 != r4) goto L5d
            goto Lc0
        L5a:
            kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Exception -> L60
        L5d:
            com.bytedance.android.shopping.store.repository.vo.SearchSuggestWordResponse r10 = (com.bytedance.android.shopping.store.repository.vo.SearchSuggestWordResponse) r10     // Catch: java.lang.Exception -> L60
            goto L6d
        L60:
            r8 = move-exception
            java.lang.String r6 = "c.b.a.sh.sto.sea.pre.ShopSearchHotViewPresenter$fillHotWordsByRequest$1"
            java.lang.String r2 = "invokeSuspend"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r8, r6, r2, r1, r0)
        L6c:
            r10 = r3
        L6d:
            X.0E4R r6 = r9.this$0
            r6.getClass()
            if (r10 == 0) goto La2
            java.lang.String r2 = "request_end"
            long r0 = java.lang.System.currentTimeMillis()
            X.C0E4T.LIZ(r0, r7, r2)
            java.util.List r0 = r10.getData()
            if (r0 == 0) goto Lb6
            java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            com.bytedance.android.shopping.store.repository.vo.PromotionSearchSuggestWord r0 = (com.bytedance.android.shopping.store.repository.vo.PromotionSearchSuggestWord) r0
            if (r0 == 0) goto Lb6
            java.util.List r1 = r0.getWords()
            if (r1 == 0) goto Lb6
            boolean r0 = r1.isEmpty()
            r0 = r0 ^ 1
            if (r0 != 0) goto L9a
            r1 = r3
        L9a:
            if (r1 == 0) goto Lb6
            java.util.List r0 = kotlin.collections.CollectionsKt.toMutableList(r1)
        La0:
            r6.b = r0
        La2:
            kotlinx.coroutines.MainCoroutineDispatcher r2 = kotlinx.coroutines.Dispatchers.getMain()
            com.bytedance.android.shopping.store.search.presenter.ShopSearchHotViewPresenter$fillHotWordsByRequest$1$1 r1 = new com.bytedance.android.shopping.store.search.presenter.ShopSearchHotViewPresenter$fillHotWordsByRequest$1$1
            X.0E4R r0 = r9.this$0
            r1.<init>(r0, r3)
            r9.label = r5
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r2, r1, r9)
            if (r0 != r4) goto L14
            return r4
        Lb6:
            r0 = r3
            goto La0
        Lb8:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        Lc0:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.store.search.presenter.ShopSearchHotViewPresenter$fillHotWordsByRequest$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
