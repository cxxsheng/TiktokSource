package com.ss.android.ugc.aweme.choosemusic.fragment;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.choosemusic.fragment.ChooseMusicDataModel$fetchLocalAudio$1", f = "ChooseMusicDataModel.kt", i = {0, 1}, l = {759, 760}, m = "invokeSuspend", n = {"list", "list"}, s = {"L$0", "L$0"})
/* loaded from: classes54.dex */
public final class ChooseMusicDataModel$fetchLocalAudio$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public Object L$0;
    public Object L$1;
    public int label;
    public final /* synthetic */ ChooseMusicDataModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChooseMusicDataModel$fetchLocalAudio$1(ChooseMusicDataModel chooseMusicDataModel, Continuation<? super ChooseMusicDataModel$fetchLocalAudio$1> continuation) {
        super(2, continuation);
        this.this$0 = chooseMusicDataModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChooseMusicDataModel$fetchLocalAudio$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0030  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            java.lang.Object r7 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r9.label
            r6 = 0
            r8 = 2
            r5 = 1
            if (r0 == 0) goto L52
            if (r0 == r5) goto L77
            if (r0 != r8) goto Lb1
            java.lang.Object r0 = r9.L$1
            java.util.List r0 = (java.util.List) r0
            java.lang.Object r4 = r9.L$0
            java.util.List r4 = (java.util.List) r4
            kotlin.ResultKt.throwOnFailure(r10)
        L1a:
            java.util.Collection r10 = (java.util.Collection) r10
            r0.addAll(r10)
            com.ss.android.ugc.aweme.choosemusic.fragment.ChooseMusicDataModel r0 = r9.this$0
            X.0EiK r1 = r0.p
            r0 = 0
            r1.LIZ = r0
            r1.LIZIZ = r5
            boolean r0 = r4.isEmpty()
            r0 = r0 ^ 1
            if (r0 == 0) goto L4f
            com.ss.android.ugc.aweme.choosemusic.fragment.ChooseMusicDataModel r0 = r9.this$0
            X.0EiK r1 = r0.p
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.LIZJ = r0
            com.ss.android.ugc.aweme.choosemusic.fragment.ChooseMusicDataModel r0 = r9.this$0
            X.0EiK r0 = r0.p
            java.util.List<X.0Knv> r0 = r0.LIZJ
            if (r0 == 0) goto L4a
            boolean r0 = r0.addAll(r4)
            kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r0)
        L4a:
            com.ss.android.ugc.aweme.choosemusic.fragment.ChooseMusicDataModel r0 = r9.this$0
            r0.ll1(r5)
        L4f:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L52:
            kotlin.ResultKt.throwOnFailure(r10)
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            com.ss.android.ugc.aweme.choosemusic.fragment.ChooseMusicDataModel r2 = r9.this$0
            r9.L$0 = r4
            r9.L$1 = r4
            r9.label = r5
            r2.getClass()
            kotlinx.coroutines.CoroutineDispatcher r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()
            com.ss.android.ugc.aweme.choosemusic.fragment.ChooseMusicDataModel$fetchExtractAudio$2 r0 = new com.ss.android.ugc.aweme.choosemusic.fragment.ChooseMusicDataModel$fetchExtractAudio$2
            r0.<init>(r2, r6)
            java.lang.Object r10 = kotlinx.coroutines.BuildersKt.withContext(r1, r0, r9)
            if (r10 != r7) goto L75
            return r7
        L75:
            r0 = r4
            goto L82
        L77:
            java.lang.Object r0 = r9.L$1
            java.util.List r0 = (java.util.List) r0
            java.lang.Object r4 = r9.L$0
            java.util.List r4 = (java.util.List) r4
            kotlin.ResultKt.throwOnFailure(r10)
        L82:
            java.util.Collection r10 = (java.util.Collection) r10
            r0.addAll(r10)
            com.ss.android.ugc.aweme.choosemusic.fragment.ChooseMusicDataModel r1 = r9.this$0
            android.app.Application r3 = r1.getApplication()
            r0 = 170(0xaa, float:2.38E-43)
            kotlin.jvm.internal.AFLambdaS365S0000000_12 r2 = kotlin.jvm.internal.AFLambdaS365S0000000_12.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS365S0000000_12 r2 = (kotlin.jvm.internal.AFLambdaS365S0000000_12) r2
            r9.L$0 = r4
            r9.L$1 = r4
            r9.label = r8
            r1.getClass()
            kotlinx.coroutines.CoroutineDispatcher r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()
            com.ss.android.ugc.aweme.choosemusic.fragment.ChooseMusicDataModel$fetchLocalAudio$3 r0 = new com.ss.android.ugc.aweme.choosemusic.fragment.ChooseMusicDataModel$fetchLocalAudio$3
            r0.<init>(r3, r2, r6)
            java.lang.Object r10 = kotlinx.coroutines.BuildersKt.withContext(r1, r0, r9)
            if (r10 != r7) goto Lae
            return r7
        Lae:
            r0 = r4
            goto L1a
        Lb1:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.choosemusic.fragment.ChooseMusicDataModel$fetchLocalAudio$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
