package com.ss.android.ugc.aweme.projectscreen_impl.inner.extension;

import X.C0M0H;
import com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* loaded from: classes20.dex */
public final class CastInnerDataExtension extends CommonDataExtension<FeedParam, List<? extends Aweme>> {

    @DebugMetadata(c = "com.ss.android.ugc.aweme.projectscreen_impl.inner.extension.CastInnerDataExtension", f = "CastInnerDataExtension.kt", i = {}, l = {26}, m = "doLoadMore", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.projectscreen_impl.inner.extension.CastInnerDataExtension$doLoadMore$1, reason: invalid class name */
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
            return CastInnerDataExtension.this.doLoadMore(this);
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean hasLatest() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean hasMore() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public List<Aweme> initData() {
        return (List) getInjectData();
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public C0M0H getDetailDataConfig() {
        C0M0H c0m0h = new C0M0H();
        c0m0h.LIZLLL = true;
        c0m0h.LIZJ = true;
        return c0m0h;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0038  */
    @Override // com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object doLoadMore(kotlin.coroutines.Continuation<? super java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme>> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.ss.android.ugc.aweme.projectscreen_impl.inner.extension.CastInnerDataExtension.AnonymousClass1
            if (r0 == 0) goto L38
            r4 = r6
            com.ss.android.ugc.aweme.projectscreen_impl.inner.extension.CastInnerDataExtension$doLoadMore$1 r4 = (com.ss.android.ugc.aweme.projectscreen_impl.inner.extension.CastInnerDataExtension.AnonymousClass1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L38
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r3 = r4.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r4.label
            r0 = 1
            if (r1 == 0) goto L29
            if (r1 != r0) goto L3e
            kotlin.ResultKt.throwOnFailure(r3)
        L22:
            if (r3 != 0) goto L28
            java.util.List r3 = kotlin.collections.CollectionsKt.emptyList()
        L28:
            return r3
        L29:
            kotlin.ResultKt.throwOnFailure(r3)
            com.ss.android.ugc.aweme.projectscreen_impl.inner.data.CastInnerDataHelper r1 = com.ss.android.ugc.aweme.projectscreen_impl.inner.data.CastInnerDataHelper.LIZ
            r4.label = r0
            r0 = 2
            java.lang.Object r3 = r1.LIZLLL(r0, r4)
            if (r3 != r2) goto L22
            return r2
        L38:
            com.ss.android.ugc.aweme.projectscreen_impl.inner.extension.CastInnerDataExtension$doLoadMore$1 r4 = new com.ss.android.ugc.aweme.projectscreen_impl.inner.extension.CastInnerDataExtension$doLoadMore$1
            r4.<init>(r6)
            goto L12
        L3e:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.projectscreen_impl.inner.extension.CastInnerDataExtension.doLoadMore(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
