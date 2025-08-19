package com.ss.android.ugc.aweme.lvideo.theater;

import X.C09KN;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.lvideo.theater.LVTheaterPageFragmentV2$initBackground$1", f = "LVTheaterPageFragmentV2.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class LVTheaterPageFragmentV2$initBackground$1 extends SuspendLambda implements Function2<C09KN, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ LVTheaterPageFragmentV2 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LVTheaterPageFragmentV2$initBackground$1(LVTheaterPageFragmentV2 lVTheaterPageFragmentV2, Continuation<? super LVTheaterPageFragmentV2$initBackground$1> continuation) {
        super(2, continuation);
        this.this$0 = lVTheaterPageFragmentV2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        LVTheaterPageFragmentV2$initBackground$1 lVTheaterPageFragmentV2$initBackground$1 = new LVTheaterPageFragmentV2$initBackground$1(this.this$0, continuation);
        lVTheaterPageFragmentV2$initBackground$1.L$0 = obj;
        return lVTheaterPageFragmentV2$initBackground$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(C09KN c09kn, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(c09kn, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0085  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r7.label
            if (r0 != 0) goto Ldb
            kotlin.ResultKt.throwOnFailure(r8)
            java.lang.Object r3 = r7.L$0
            X.09KN r3 = (X.C09KN) r3
            r2 = 1
            r4 = 2131402738(0x7f0a9ff2, float:1.8426395E38)
            if (r3 == 0) goto L87
            com.ss.android.ugc.aweme.lvideo.theater.LVTheaterPageFragmentV2 r5 = r7.this$0
            r5.F = r2
            android.content.Context r0 = r5.getContext()
            boolean r0 = X.C19404910pA.LIZ(r0)
            r1 = 0
            if (r0 == 0) goto L7a
            X.09KO r0 = r3.LIZ()
            if (r0 == 0) goto L85
            com.ss.android.ugc.aweme.share.command.UrlStruct r6 = r0.LIZ()
        L2d:
            android.content.Context r0 = r5.getContext()
            boolean r0 = X.C19404910pA.LIZ(r0)
            if (r0 == 0) goto L6d
            X.09KO r0 = r3.LIZ()
            if (r0 == 0) goto L78
            java.lang.String r3 = r0.LIZIZ()
        L41:
            android.view.View r2 = r5._$_findCachedViewById(r4)
            r0 = 0
            r2.setVisibility(r0)
            if (r6 == 0) goto L55
            java.util.List r0 = r6.getUrlListImpl()
            if (r0 == 0) goto L55
            java.lang.Object r1 = kotlin.collections.CollectionsKt.firstOrNull(r0)
        L55:
            com.bytedance.lighten.core.LightenImageRequestBuilder r1 = com.bytedance.lighten.core.Lighten.load(r1)
            android.view.View r0 = r5._$_findCachedViewById(r4)
            com.bytedance.lighten.core.ISmartImageView r0 = (com.bytedance.lighten.core.ISmartImageView) r0
            r1.into(r0)
            X.09KY r0 = new X.09KY
            r0.<init>()
            r1.display(r0)
        L6a:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L6d:
            X.09KO r0 = r3.LIZIZ()
            if (r0 == 0) goto L78
            java.lang.String r3 = r0.LIZIZ()
            goto L41
        L78:
            r3 = r1
            goto L41
        L7a:
            X.09KO r0 = r3.LIZIZ()
            if (r0 == 0) goto L85
            com.ss.android.ugc.aweme.share.command.UrlStruct r6 = r0.LIZ()
            goto L2d
        L85:
            r6 = r1
            goto L2d
        L87:
            com.ss.android.ugc.aweme.lvideo.theater.LVTheaterPageFragmentV2 r3 = r7.this$0
            androidx.fragment.app.FragmentActivity r1 = r3.requireActivity()
            java.lang.String r0 = "requireActivity(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            android.content.Context r0 = r3.getContext()
            boolean r0 = X.C19404910pA.LIZ(r0)
            r2 = r2 ^ r0
            X.C853520XTn.LJIIIZ(r1, r2)
            android.view.View r0 = r3._$_findCachedViewById(r4)
            r1 = 8
            r0.setVisibility(r1)
            android.content.Context r0 = r3.getContext()
            boolean r0 = X.C19404910pA.LIZ(r0)
            if (r0 == 0) goto L6a
            r0 = 2131393779(0x7f0a7cf3, float:1.8408224E38)
            android.view.View r0 = r3._$_findCachedViewById(r0)
            r0.setVisibility(r1)
            com.ss.android.ugc.aweme.lvideo.theater.model.PageEntityType r1 = r3.n
            com.ss.android.ugc.aweme.lvideo.theater.model.PageEntityType r0 = com.ss.android.ugc.aweme.lvideo.theater.model.PageEntityType.Channel
            if (r1 != r0) goto L6a
            kotlin.Lazy r0 = r3.j
            java.lang.Object r0 = r0.getValue()
            X.09Jn r0 = (X.C2394009Jn) r0
            androidx.lifecycle.MutableLiveData<com.ss.android.ugc.aweme.lvideo.theater.model.BlockItem> r2 = r0.a
            kotlin.jvm.internal.ALambdaS888S0100000_4 r1 = new kotlin.jvm.internal.ALambdaS888S0100000_4
            r0 = 547(0x223, float:7.67E-43)
            r1.<init>(r3, r0)
            X.09KM r0 = new X.09KM
            r0.<init>(r1)
            r2.observe(r3, r0)
            goto L6a
        Ldb:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.lvideo.theater.LVTheaterPageFragmentV2$initBackground$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
