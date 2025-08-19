package com.ss.android.ugc.aweme.social.familiarrecommend;

import X.C0M0H;
import X.C0M38;
import X.InterfaceC2264641Ddj;
import androidx.core.view.MotionEventCompat;
import com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension;
import com.ss.android.ugc.aweme.detail.param.DetailFeedParam;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class FamiliarRecommendDataExtension extends CommonDataExtension<DetailFeedParam, FamiliarRecommendTabViewModel> {
    public final FamiliarRecommendDataExtension$interceptor$1 interceptor = new C0M38() { // from class: com.ss.android.ugc.aweme.social.familiarrecommend.FamiliarRecommendDataExtension$interceptor$1
        /* JADX WARN: Removed duplicated region for block: B:13:0x0045  */
        @Override // X.C0M38
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final boolean LIZIZ(X.C0LO6 r4, java.lang.String r5) {
            /*
                r3 = this;
                java.lang.String r0 = "param"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
                java.lang.String r0 = "sourceKey"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
                boolean r0 = r4 instanceof X.C0LO7
                if (r0 == 0) goto L45
                r1 = r4
                X.0LO7 r1 = (X.C0LO7) r1
                java.util.List<java.lang.String> r0 = r1.LIZIZ
                boolean r0 = r0.isEmpty()
                r0 = r0 ^ 1
                if (r0 == 0) goto L45
                java.util.List<java.lang.String> r1 = r1.LIZIZ
                r0 = 0
                java.lang.Object r2 = r1.get(r0)
                com.ss.android.ugc.aweme.social.familiarrecommend.FamiliarRecommendDataExtension r0 = r3.LIZ
                java.lang.String r2 = (java.lang.String) r2
                java.lang.Object r0 = r0.getInjectData()
                com.ss.android.ugc.aweme.social.familiarrecommend.FamiliarRecommendTabViewModel r0 = (com.ss.android.ugc.aweme.social.familiarrecommend.FamiliarRecommendTabViewModel) r0
                if (r0 == 0) goto L3a
                java.util.List<com.ss.android.ugc.aweme.feed.model.Aweme> r1 = r0.i
                if (r1 == 0) goto L3a
                com.ss.android.ugc.aweme.social.familiarrecommend.FamiliarRecommendDataExtension$interceptor$1$handleDelete$1$res$1 r0 = new com.ss.android.ugc.aweme.social.familiarrecommend.FamiliarRecommendDataExtension$interceptor$1$handleDelete$1$res$1
                r0.<init>()
                kotlin.collections.CollectionsKt.removeAll(r1, r0)
            L3a:
                com.ss.android.ugc.aweme.social.familiarrecommend.FamiliarRecommendDataExtension r0 = r3.LIZ
                X.1Ddj r0 = r0.getDetailPageView()
                boolean r0 = r0.E71(r4)
                return r0
            L45:
                boolean r0 = r4 instanceof X.C0LO5
                if (r0 == 0) goto L3a
                r0 = r4
                X.0LO5 r0 = (X.C0LO5) r0
                java.lang.String r0 = r0.LIZIZ
                boolean r0 = android.text.TextUtils.isEmpty(r0)
                if (r0 != 0) goto L3a
                com.ss.android.ugc.aweme.social.familiarrecommend.FamiliarRecommendDataExtension r0 = r3.LIZ
                java.lang.Object r0 = r0.getInjectData()
                com.ss.android.ugc.aweme.social.familiarrecommend.FamiliarRecommendTabViewModel r0 = (com.ss.android.ugc.aweme.social.familiarrecommend.FamiliarRecommendTabViewModel) r0
                if (r0 == 0) goto L3a
                java.util.List<com.ss.android.ugc.aweme.feed.model.Aweme> r2 = r0.i
                if (r2 == 0) goto L3a
                kotlin.jvm.internal.ALambdaS897S0100000_13 r1 = new kotlin.jvm.internal.ALambdaS897S0100000_13
                r0 = 646(0x286, float:9.05E-43)
                r1.<init>(r4, r0)
                kotlin.collections.CollectionsKt.removeAll(r2, r1)
                goto L3a
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.social.familiarrecommend.FamiliarRecommendDataExtension$interceptor$1.LIZIZ(X.0LO6, java.lang.String):boolean");
        }

        @Override // X.C0M38
        public final boolean LIZ(int i, String sourceKey, List awemeList) {
            Intrinsics.checkNotNullParameter(awemeList, "awemeList");
            Intrinsics.checkNotNullParameter(sourceKey, "sourceKey");
            return this.LIZ.getDetailPageView().hP(i, awemeList);
        }

        @Override // X.C0M38
        public final boolean LIZJ(int i, String sourceKey, List awemeList) {
            Intrinsics.checkNotNullParameter(awemeList, "awemeList");
            Intrinsics.checkNotNullParameter(sourceKey, "sourceKey");
            return this.LIZ.getDetailPageView().gA(i, awemeList);
        }
    };

    @DebugMetadata(c = "com.ss.android.ugc.aweme.social.familiarrecommend.FamiliarRecommendDataExtension", f = "FamiliarRecommendDataExtension.kt", i = {0}, l = {MotionEventCompat.AXIS_GENERIC_6}, m = "doLoadMore", n = {"this"}, s = {"L$0"})
    /* renamed from: com.ss.android.ugc.aweme.social.familiarrecommend.FamiliarRecommendDataExtension$doLoadMore$1, reason: invalid class name */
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
            return FamiliarRecommendDataExtension.this.doLoadMore(this);
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.social.familiarrecommend.FamiliarRecommendDataExtension", f = "FamiliarRecommendDataExtension.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_2}, m = "doRefresh", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.social.familiarrecommend.FamiliarRecommendDataExtension$doRefresh$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2433951 extends ContinuationImpl {
        public int label;
        public /* synthetic */ Object result;

        public C2433951(Continuation<? super C2433951> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FamiliarRecommendDataExtension.this.doRefresh(this);
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean hasLatest() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public C0M38 dataOperationInterceptor() {
        return this.interceptor;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public C0M0H getDetailDataConfig() {
        C0M0H c0m0h = new C0M0H();
        c0m0h.LIZJ = true;
        return c0m0h;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean hasMore() {
        FamiliarRecommendTabViewModel injectData = getInjectData();
        if (injectData != null) {
            return injectData.c;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public List<Aweme> initData() {
        FamiliarRecommendTabViewModel injectData = getInjectData();
        if (injectData != null) {
            return injectData.i;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension, com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean onInit(InterfaceC2264641Ddj view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onInit(view);
        if (getInjectData() != null) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x003d  */
    @Override // com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object doRefresh(kotlin.coroutines.Continuation<? super java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme>> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.ss.android.ugc.aweme.social.familiarrecommend.FamiliarRecommendDataExtension.C2433951
            if (r0 == 0) goto L3d
            r4 = r6
            com.ss.android.ugc.aweme.social.familiarrecommend.FamiliarRecommendDataExtension$doRefresh$1 r4 = (com.ss.android.ugc.aweme.social.familiarrecommend.FamiliarRecommendDataExtension.C2433951) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L3d
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r3 = r4.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r1 = 1
            if (r0 == 0) goto L29
            if (r0 != r1) goto L43
            kotlin.ResultKt.throwOnFailure(r3)
        L22:
            if (r3 != 0) goto L28
        L24:
            java.util.List r3 = kotlin.collections.CollectionsKt.emptyList()
        L28:
            return r3
        L29:
            kotlin.ResultKt.throwOnFailure(r3)
            java.lang.Object r0 = r5.getInjectData()
            com.ss.android.ugc.aweme.social.familiarrecommend.FamiliarRecommendTabViewModel r0 = (com.ss.android.ugc.aweme.social.familiarrecommend.FamiliarRecommendTabViewModel) r0
            if (r0 == 0) goto L24
            r4.label = r1
            java.lang.Object r3 = r0.hl1(r4)
            if (r3 != r2) goto L22
            return r2
        L3d:
            com.ss.android.ugc.aweme.social.familiarrecommend.FamiliarRecommendDataExtension$doRefresh$1 r4 = new com.ss.android.ugc.aweme.social.familiarrecommend.FamiliarRecommendDataExtension$doRefresh$1
            r4.<init>(r6)
            goto L12
        L43:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.social.familiarrecommend.FamiliarRecommendDataExtension.doRefresh(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00ca  */
    @Override // com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object doLoadMore(kotlin.coroutines.Continuation<? super java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme>> r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof com.ss.android.ugc.aweme.social.familiarrecommend.FamiliarRecommendDataExtension.AnonymousClass1
            if (r0 == 0) goto Lca
            r7 = r9
            com.ss.android.ugc.aweme.social.familiarrecommend.FamiliarRecommendDataExtension$doLoadMore$1 r7 = (com.ss.android.ugc.aweme.social.familiarrecommend.FamiliarRecommendDataExtension.AnonymousClass1) r7
            int r2 = r7.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto Lca
            int r2 = r2 - r1
            r7.label = r2
        L12:
            java.lang.Object r5 = r7.result
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r7.label
            r4 = 1
            if (r0 == 0) goto L9a
            if (r0 != r4) goto Ld6
            java.lang.Object r3 = r7.L$0
            com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension r3 = (com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension) r3
            kotlin.ResultKt.throwOnFailure(r5)
        L26:
            X.0Eg7 r5 = (X.C374880Eg7) r5
            java.lang.Object r1 = r3.getInjectData()
            com.ss.android.ugc.aweme.utils.BaseViewModel r1 = (com.ss.android.ugc.aweme.utils.BaseViewModel) r1
            if (r1 == 0) goto L36
            boolean r0 = r5.LIZ()
            r1.c = r0
        L36:
            java.lang.Object r2 = r3.getInjectData()
            com.ss.android.ugc.aweme.utils.BaseViewModel r2 = (com.ss.android.ugc.aweme.utils.BaseViewModel) r2
            if (r2 == 0) goto L44
            long r0 = r5.LIZIZ()
            r2.d = r0
        L44:
            java.util.List r2 = r5.LJFF()
            r1 = 0
            if (r2 == 0) goto L6f
            java.lang.Object r0 = r3.getInjectData()
            com.ss.android.ugc.aweme.social.familiarrecommend.FamiliarRecommendTabViewModel r0 = (com.ss.android.ugc.aweme.social.familiarrecommend.FamiliarRecommendTabViewModel) r0
            if (r0 == 0) goto L60
            java.util.List<com.ss.android.ugc.aweme.feed.model.Aweme> r0 = r0.i
            if (r0 == 0) goto L60
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            boolean r0 = r0.addAll(r2)
            kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r0)
        L60:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.social.familiarrecommend.FamiliarRecommendUtils.LIZ
            java.lang.Object r0 = r3.getInjectData()
            com.ss.android.ugc.aweme.social.familiarrecommend.FamiliarRecommendTabViewModel r0 = (com.ss.android.ugc.aweme.social.familiarrecommend.FamiliarRecommendTabViewModel) r0
            if (r0 == 0) goto L6c
            com.ss.android.ugc.aweme.profile.model.User r1 = r0.n
        L6c:
            com.ss.android.ugc.aweme.social.familiarrecommend.FamiliarRecommendUtils.LIZ(r1, r2)
        L6f:
            java.util.List r0 = r5.LJFF()
            if (r0 == 0) goto Ld1
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r2 = r0.iterator()
        L7e:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto Ld5
            java.lang.Object r1 = r2.next()
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = (com.ss.android.ugc.aweme.feed.model.Aweme) r1
            com.ss.android.ugc.aweme.awemeservice.api.IAwemeService r0 = com.ss.android.ugc.aweme.awemeservice.AwemeService.LJIJI()
            if (r0 == 0) goto L7e
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.LLIIIZ(r1)
            if (r0 == 0) goto L7e
            r3.add(r0)
            goto L7e
        L9a:
            kotlin.ResultKt.throwOnFailure(r5)
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.social.familiarrecommend.FamiliarRecommendRepository.LIZ
            java.lang.Object r0 = r8.getInjectData()
            com.ss.android.ugc.aweme.social.familiarrecommend.FamiliarRecommendTabViewModel r0 = (com.ss.android.ugc.aweme.social.familiarrecommend.FamiliarRecommendTabViewModel) r0
            if (r0 == 0) goto Lab
            java.lang.String r3 = r0.l
            if (r3 != 0) goto Lad
        Lab:
            java.lang.String r3 = ""
        Lad:
            java.lang.Object r0 = r8.getInjectData()
            com.ss.android.ugc.aweme.utils.BaseViewModel r0 = (com.ss.android.ugc.aweme.utils.BaseViewModel) r0
            if (r0 == 0) goto Lc4
            long r1 = r0.d
        Lb7:
            r7.L$0 = r8
            r7.label = r4
            r0 = 12
            java.lang.Object r5 = com.ss.android.ugc.aweme.social.familiarrecommend.FamiliarRecommendRepository.LIZ(r0, r3, r1, r7)
            if (r5 != r6) goto Lc7
            return r6
        Lc4:
            r1 = -1
            goto Lb7
        Lc7:
            r3 = r8
            goto L26
        Lca:
            com.ss.android.ugc.aweme.social.familiarrecommend.FamiliarRecommendDataExtension$doLoadMore$1 r7 = new com.ss.android.ugc.aweme.social.familiarrecommend.FamiliarRecommendDataExtension$doLoadMore$1
            r7.<init>(r9)
            goto L12
        Ld1:
            java.util.List r3 = kotlin.collections.CollectionsKt.emptyList()
        Ld5:
            return r3
        Ld6:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.social.familiarrecommend.FamiliarRecommendDataExtension.doLoadMore(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
