package com.ss.android.ugc.aweme.payment.insert;

import X.C20028713Ic;
import com.ss.android.ugc.aweme.base.api.exceptions.ApiException;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.exp.PlayletInsertAdUnionExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

@DebugMetadata(c = "com.ss.android.ugc.aweme.payment.insert.PlayletInsertAdUnionHelper$requestAd$4", f = "PlayletInsertAdUnionHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class PlayletInsertAdUnionHelper$requestAd$4 extends SuspendLambda implements Function2<Throwable, Continuation<? super Boolean>, Object> {
    public final /* synthetic */ Aweme $currentAweme;
    public final /* synthetic */ C20028713Ic $param;
    public final /* synthetic */ Ref.LongRef $productId;
    public final /* synthetic */ Ref.IntRef $retryTime;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayletInsertAdUnionHelper$requestAd$4(C20028713Ic c20028713Ic, Ref.LongRef longRef, Ref.IntRef intRef, Aweme aweme, Continuation<? super PlayletInsertAdUnionHelper$requestAd$4> continuation) {
        super(2, continuation);
        this.$param = c20028713Ic;
        this.$productId = longRef;
        this.$retryTime = intRef;
        this.$currentAweme = aweme;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PlayletInsertAdUnionHelper$requestAd$4 playletInsertAdUnionHelper$requestAd$4 = new PlayletInsertAdUnionHelper$requestAd$4(this.$param, this.$productId, this.$retryTime, this.$currentAweme, continuation);
        playletInsertAdUnionHelper$requestAd$4.L$0 = obj;
        return playletInsertAdUnionHelper$requestAd$4;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Throwable th, Continuation<? super Boolean> continuation) {
        return ((BaseContinuationImpl) create(th, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ApiException apiException;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Throwable th = (Throwable) this.L$0;
            PlayletInsertAdUnionHelper playletInsertAdUnionHelper = PlayletInsertAdUnionHelper.LIZ;
            C20028713Ic c20028713Ic = this.$param;
            long j = this.$productId.element;
            int i = this.$retryTime.element;
            Aweme aweme = this.$currentAweme;
            playletInsertAdUnionHelper.getClass();
            PlayletInsertAdUnionHelper.LIZJ(th, c20028713Ic, j, i, aweme);
            boolean z = true;
            this.$retryTime.element++;
            if (PlayletInsertAdUnionExp.LIZ().LIZJ() && (th instanceof ApiServerException) && (apiException = (ApiException) th) != null && apiException.getErrorCode() == 8) {
                z = false;
            }
            return Boxing.boxBoolean(z);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
