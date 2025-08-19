package com.ss.ugc.aweme.visitor.impl.ui.view.aweme.list;

import X.InterfaceC1218030hh0;
import com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* loaded from: classes20.dex */
public final class VisitorProfileDataExt extends CommonDataExtension<FeedParam, InterfaceC1218030hh0> {

    @DebugMetadata(c = "com.ss.ugc.aweme.visitor.impl.ui.view.aweme.list.VisitorProfileDataExt", f = "VisitorProfileDataExt.kt", i = {}, l = {28}, m = "doLoadMore", n = {}, s = {})
    /* renamed from: com.ss.ugc.aweme.visitor.impl.ui.view.aweme.list.VisitorProfileDataExt$doLoadMore$1, reason: invalid class name */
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
            return VisitorProfileDataExt.this.doLoadMore(this);
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean hasLatest() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public List<Aweme> initData() {
        InterfaceC1218030hh0 injectData = getInjectData();
        if (injectData != null) {
            return injectData.initData();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean hasMore() {
        InterfaceC1218030hh0 injectData = getInjectData();
        if (injectData == null || !injectData.hasMore()) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x003d  */
    @Override // com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object doLoadMore(kotlin.coroutines.Continuation<? super java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme>> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.ss.ugc.aweme.visitor.impl.ui.view.aweme.list.VisitorProfileDataExt.AnonymousClass1
            if (r0 == 0) goto L3d
            r4 = r6
            com.ss.ugc.aweme.visitor.impl.ui.view.aweme.list.VisitorProfileDataExt$doLoadMore$1 r4 = (com.ss.ugc.aweme.visitor.impl.ui.view.aweme.list.VisitorProfileDataExt.AnonymousClass1) r4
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
            X.0hh0 r0 = (X.InterfaceC1218030hh0) r0
            if (r0 == 0) goto L24
            r4.label = r1
            java.lang.Object r3 = r0.LIZ()
            if (r3 != r2) goto L22
            return r2
        L3d:
            com.ss.ugc.aweme.visitor.impl.ui.view.aweme.list.VisitorProfileDataExt$doLoadMore$1 r4 = new com.ss.ugc.aweme.visitor.impl.ui.view.aweme.list.VisitorProfileDataExt$doLoadMore$1
            r4.<init>(r6)
            goto L12
        L43:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ugc.aweme.visitor.impl.ui.view.aweme.list.VisitorProfileDataExt.doLoadMore(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
